package X;

import android.content.Context;
import com.bytedance.ad.common.uaid.identity.UAIDDelegate;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HMJ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HMJ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Context a;
    public final /* synthetic */ C0HML b;

    public C0HMJ(Context context, C443930HMe c443930HMe) {
        this.a = context;
        this.b = c443930HMe;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C0HMQ c0hmq = UAIDDelegate.LIZ;
            String strLIZ = UAIDDelegate.LIZ(this.a);
            if (Intrinsics.areEqual(strLIZ, "41128")) {
                C0HMM c0hmm = (C0HMM) ((Map) UAIDDelegate.LIZIZ.getValue()).get(C0HMB.LIZ(this.a));
                if (c0hmm != null) {
                    if (Intrinsics.areEqual(c0hmm.LIZIZ.LIZIZ, "-11128")) {
                        C0HMG.LIZ(this.a).LIZIZ(new C0HMK(this, c0hmm));
                        return;
                    }
                    C0HML c0hml = this.b;
                    if (c0hml != null) {
                        c0hml.LIZ(c0hmm.LIZIZ);
                        return;
                    }
                    return;
                }
                C0HML c0hml2 = this.b;
                if (c0hml2 != null) {
                    c0hml2.LIZ(new C443940HMf("11128"));
                    return;
                }
                return;
            }
            C0HML c0hml3 = this.b;
            if (c0hml3 != null) {
                c0hml3.LIZ(new C443940HMf(strLIZ));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ad.com.uaid.identity.UAIDDelegate$getUAIDInfoAsync$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
            C0HML c0hml4 = this.b;
            if (c0hml4 != null) {
                String message = e.getMessage();
                if (message == null) {
                    message = "unknow";
                }
                c0hml4.LIZ(new C443940HMf(message));
            }
        }
    }
}
