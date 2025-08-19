package com.bytedance.android.live.room.discovery.sensor;

import X.C1456150nt4;
import X.C1456160nt5;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mobsec.metasec.ml.MSManager;
import com.bytedance.mobsec.metasec.ml.MSManagerUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class DataCollector {
    public static MSManager LIZIZ;
    public static WeakReference<Context> LIZJ;
    public static CompositeDisposable LIZLLL;
    public static C1456150nt4 LJ;
    public static C1456160nt5 LIZ = new C1456160nt5(false, 30, 10, 5, 600);
    public static boolean LJFF = true;

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ() {
        int i;
        List<String> list;
        long jLongValue;
        Long l;
        JSONObject jSONObject = new JSONObject();
        try {
            C1456150nt4 c1456150nt4 = LJ;
            int iAreEqual = 0;
            if (c1456150nt4 != null && Intrinsics.areEqual(c1456150nt4.LIZ, Boolean.FALSE)) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("st", i);
            C1456150nt4 c1456150nt42 = LJ;
            if (c1456150nt42 != null) {
                iAreEqual = Intrinsics.areEqual(c1456150nt42.LIZIZ, Boolean.TRUE);
            }
            jSONObject.put("bm", iAreEqual);
            C1456150nt4 c1456150nt43 = LJ;
            if (c1456150nt43 != null) {
                list = c1456150nt43.LIZJ;
            } else {
                list = null;
            }
            jSONObject.put("vol", list);
            C1456150nt4 c1456150nt44 = LJ;
            if (c1456150nt44 != null && (l = c1456150nt44.LIZLLL) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = -1;
            }
            jSONObject.put("ts", jLongValue);
            Result.m1866constructorimpl(jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.r.dis.sen16.dat24", "flu", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        HashMap map = new HashMap();
        map.put("live_mic", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        MSManager mSManager = LIZIZ;
        if (mSManager != null) {
            mSManager.setCustomInfo(map, true);
        }
        ALogger.i("DataCollector", "flush data = " + map);
        LJ = null;
    }

    public static void LIZJ(boolean z) {
        Context context;
        Context context2;
        if (z) {
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putCharSequence("appID", String.valueOf(((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).appId()));
            bundle.putCharSequence("type", "background");
            intent.putExtra("live_tes", bundle);
            intent.setAction("com.bytedance.metasec.notification.live.on");
            WeakReference<Context> weakReference = LIZJ;
            if (weakReference != null && (context2 = weakReference.get()) != null) {
                LocalBroadcastManager.getInstance(context2).sendBroadcast(intent);
                return;
            }
            return;
        }
        Intent intent2 = new Intent();
        intent2.setAction("com.bytedance.metasec.notification.live.off");
        WeakReference<Context> weakReference2 = LIZJ;
        if (weakReference2 == null || (context = weakReference2.get()) == null) {
            return;
        }
        LocalBroadcastManager.getInstance(context).sendBroadcast(intent2);
    }

    public static void LIZIZ(Context context) {
        C1456160nt5 value = new SSettingKey<C1456160nt5>() { // from class: X.0nt6
            {
                new C1456160nt5(false, 30, 10, 5, 600);
                new C1456160nt5(false, 30, 10, 5, 600);
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        C1456160nt5 c1456160nt5 = value;
        LIZ = c1456160nt5;
        if (!c1456160nt5.LIZ()) {
            ALogger.i("DataCollector", "data collector is disabled");
            return;
        }
        LIZLLL = new CompositeDisposable();
        LIZJ = new WeakReference<>(context);
        LIZIZ = MSManagerUtils.get(String.valueOf(((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).appId()));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("rep_interval", LIZ.LIZIZ() * 1000);
            jSONObject.put("tes_interval", LIZ.LJ() * 1000);
            jSONObject.put("tes_duration", LIZ.LIZLLL() * 1000);
            Result.m1866constructorimpl(jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.r.dis.sen16.dat24", "inmsman5", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        HashMap map = new HashMap();
        map.put("live_conf", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        MSManager mSManager = LIZIZ;
        if (mSManager != null) {
            mSManager.setCustomInfo(map, true);
        }
        LIZJ(true);
        LJFF = true;
        Disposable disposableSubscribe = Observable.timer(LIZ.LIZIZ(), TimeUnit.SECONDS).repeat().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(257), 437), new AConsumerS117S0100000_30((Function1) AFLambdaS386S0000000_28.get$arr$(5), 437));
        CompositeDisposable compositeDisposable = LIZLLL;
        if (compositeDisposable != null) {
            compositeDisposable.add(disposableSubscribe);
        }
    }
}
