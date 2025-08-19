package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0i6Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1233870i6Y implements Runnable {
    public static final RunnableC1233870i6Y a = new RunnableC1233870i6Y();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        if (C1233890i6a.LIZ) {
            InterfaceC20123613hn interfaceC20123613hnLIZJ = C19353610gt.LIZJ("homepage_follow");
            if (interfaceC20123613hnLIZJ.isValid()) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry<String, Object> entry : C1233880i6Z.LIZIZ.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                    long start = interfaceC20123613hnLIZJ.getStart();
                    for (Map.Entry<String, Long> entry2 : C1233880i6Z.LIZ.entrySet()) {
                        jSONObject.put(entry2.getKey(), entry2.getValue().longValue() - start);
                    }
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    interfaceC20123613hnLIZJ.LJIIL("follow_launch_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.uti.fol44", "r", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            C1233880i6Z.LIZ.clear();
            C1233880i6Z.LIZIZ.clear();
        }
    }
}
