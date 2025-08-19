package com.bytedance.android.livesdk.chatroom.monitor;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public abstract class ActivityBaseTimeMonitor {
    public static final /* synthetic */ int LIZIZ = 0;
    public final Map<String, Long> LIZ = new LinkedHashMap();

    public JSONObject LIZ() {
        return null;
    }

    public abstract String LIZIZ();

    public JSONObject LIZJ() {
        return null;
    }

    public abstract JSONObject LJ(Map<String, Long> map);

    public final void LJI() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.LIZ);
        ((LinkedHashMap) this.LIZ).clear();
        final ALambdaS547S0200000_22 aLambdaS547S0200000_22 = new ALambdaS547S0200000_22(this, (ActivityBaseTimeMonitor) linkedHashMap, (LinkedHashMap<String, Long>) 91);
        if (new SSettingKey<Boolean>() { // from class: X.04Xg
            {
                Boolean bool = Boolean.FALSE;
                Boolean bool2 = Boolean.TRUE;
            }
        }.getValue().booleanValue() && Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            Intrinsics.checkNotNull(Schedulers.computation().scheduleDirect(new Runnable(aLambdaS547S0200000_22) { // from class: X.0aaV
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS547S0200000_22, "function");
                    this.a = aLambdaS547S0200000_22;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            }));
        } else {
            aLambdaS547S0200000_22.invoke();
        }
    }

    public void LIZLLL(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!LiveInfraSettingKeys.LIVE_ACTIVIY_TIME_MONITOR_SWITCH.getValue().booleanValue()) {
            return;
        }
        this.LIZ.put(name, Long.valueOf(System.currentTimeMillis()));
    }

    public static void LJFF(JSONObject jSONObject, String str, Object obj) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (obj != null) {
            try {
                jSONObject.put(str, obj);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.mon.act29", "safpu", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
    }
}
