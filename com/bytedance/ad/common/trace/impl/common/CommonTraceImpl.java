package com.bytedance.ad.common.trace.impl.common;

import X.InterfaceC939210aRI;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS151S1200000_22;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.ALambdaS83S0210000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class CommonTraceImpl {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Lazy LIZLLL;
    public final CommonTraceImpl$syncRunnable$1 LJ;
    public final Lazy LJFF;
    public HashMap<String, JSONObject> LJI;
    public volatile boolean LJII;
    public final String LJIIIIZZ;
    public final InterfaceC939210aRI LJIIIZ;
    public final boolean LJIIJ;
    public final Function1<JSONObject, Unit> LJIIJJI;

    public final void LJIIIIZZ() {
        QmiHandler.removeCallbacks2((Handler) this.LJFF.getValue(), this.LJ);
        ((Handler) this.LJFF.getValue()).postDelayed(this.LJ, 1000L);
    }

    public final void LIZIZ() {
        String str;
        if (this.LJII) {
            return;
        }
        this.LJII = true;
        String string = this.LJIIIZ.getString(this.LIZ);
        if (string == null) {
            string = this.LIZIZ;
        }
        Iterator<T> it = this.LJIIIZ.getStringSet(string).iterator();
        while (it.hasNext()) {
            try {
                JSONObject jSONObject = new JSONObject((String) it.next());
                String strOptString = jSONObject.optString("inner_key");
                Function1<JSONObject, Unit> function1 = this.LJIIJJI;
                if (function1 != null) {
                    function1.invoke(jSONObject);
                }
                Result.m1866constructorimpl(this.LJI.put(strOptString, jSONObject));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ad.com.tra2.im.com.CommonTraceImpl", "chin", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        this.LJIIIZ.LIZ(string, SetsKt__SetsKt.emptySet());
        InterfaceC939210aRI interfaceC939210aRI = this.LJIIIZ;
        String str2 = this.LIZ;
        if (Intrinsics.areEqual(string, this.LIZIZ)) {
            str = this.LIZJ;
        } else {
            str = this.LIZIZ;
        }
        interfaceC939210aRI.storeString(str2, str);
    }

    public final void LIZLLL(Function1<? super JSONObject, Unit> function1) {
        LJII(new ALambdaS547S0200000_22(this, function1, 0));
    }

    public final void LJII(final Function0<Unit> function0) {
        if (this.LJIIJ) {
            ((ExecutorService) this.LIZLLL.getValue()).execute(new Runnable() { // from class: X.07nJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    Intrinsics.checkNotNullExpressionValue(function0.invoke(), "invoke(...)");
                }
            });
        } else {
            function0.invoke();
        }
    }

    public final JSONObject LIZJ(String key) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            jSONObject = this.LJI.get(key);
            try {
                Result.m1866constructorimpl(Unit.INSTANCE);
                return jSONObject;
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.b.ad.com.tra2.im.com.CommonTraceImpl", "getTraceModel", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return jSONObject;
            }
        } catch (Throwable th2) {
            th = th2;
            jSONObject = null;
        }
    }

    public final void LJ(String key, Function1<? super JSONObject, Unit> function1) {
        Intrinsics.checkNotNullParameter(key, "key");
        LJII(new ALambdaS151S1200000_22(this, key, function1, 1));
    }

    public final void LJFF(String key, Function1<? super JSONObject, Unit> function1) {
        Intrinsics.checkNotNullParameter(key, "key");
        LJII(new ALambdaS151S1200000_22(this, key, function1, 2));
    }

    public final void LJI(Map<String, ? extends JSONObject> dataMap, boolean z) {
        Intrinsics.checkNotNullParameter(dataMap, "dataMap");
        LJII(new ALambdaS83S0210000_22(this, dataMap, z, 0));
    }

    public final void LIZ(String key, JSONObject model) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(model, "model");
        LJII(new ALambdaS151S1200000_22(this, key, model, 0));
    }

    public final void LJIIIZ(String key, Function1<? super JSONObject, Unit> updateBlock) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(updateBlock, "updateBlock");
        LJII(new ALambdaS151S1200000_22(this, key, updateBlock, 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CommonTraceImpl(String eventName, InterfaceC939210aRI depend, boolean z, Function1<? super JSONObject, Unit> function1) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(depend, "depend");
        this.LJIIIIZZ = eventName;
        this.LJIIIZ = depend;
        this.LJIIJ = z;
        this.LJIIJJI = function1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(eventName);
        sb.append("_key");
        this.LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(eventName);
        sb2.append("_A");
        this.LIZIZ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(eventName);
        sb3.append("_B");
        this.LIZJ = StringBuilderCache.release(sb3);
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(0));
        this.LJ = new CommonTraceImpl$syncRunnable$1(this);
        this.LJFF = LazyKt__LazyJVMKt.lazy((CommonTraceImpl$handler$2) new Function0<Handler>() { // from class: com.bytedance.ad.common.trace.impl.common.CommonTraceImpl$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "CommonTraceImpl$handler$2_invoke");
                return transmitHandler;
            }
        });
        this.LJI = new HashMap<>();
        LIZIZ();
    }
}
