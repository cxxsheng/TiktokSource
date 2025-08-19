package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0iEq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1239010iEq {
    public static void LIZ(final String str, final String str2, final String str3) {
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            new AbstractC1516870pT0(str, str2, str3) { // from class: X.0iEp
                public static final /* synthetic */ int LIZ = 0;

                static {
                    new C1239010iEq();
                }

                @Override // X.AbstractC1516870pT0
                public final String LIZ() {
                    return "rifle_exception";
                }

                {
                    put("type", "delay_init");
                    if (str2 != null && str2.length() > 0) {
                        put("origin_url", str2);
                    }
                    if (str != null && str.length() > 0) {
                        put(Scene.SCENE_SERVICE, str);
                    }
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("func_name", str3);
                        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                        Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
                        String name = threadCurrentThread.getName();
                        jSONObject.put("thread_name", name == null ? "" : name);
                        put(MiPushMessage.KEY_EXTRA, jSONObject);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.mon.RifleDelayInitMonitorModel", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    HashMap map = new HashMap();
                    IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
                    if (iAppLogDepend != null) {
                        iAppLogDepend.putCommonParams(map, false);
                    }
                    if (!map.isEmpty()) {
                        for (Map.Entry entry : map.entrySet()) {
                            put((String) entry.getKey(), entry.getValue());
                        }
                    }
                }
            }.LIZIZ();
        }
    }
}
