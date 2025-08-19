package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONObject;

/* renamed from: X.01a8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class CallableC399301a8<V> implements Callable {
    public final /* synthetic */ boolean a;

    public CallableC399301a8(boolean z) {
        this.a = z;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str;
        try {
            boolean z = this.a;
            try {
                JSONObject jSONObject = new JSONObject();
                if (z) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                jSONObject.put("zipUrlIsNull", str);
                TerminalMonitor.monitorStatusRate("hash_tag_zip_url", 0, jSONObject);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.pu.ZipUrlMonitor$monitorZipUrl$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pu.ZipUrlMonitor$monitorZipUrl$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return Unit.INSTANCE;
    }
}
