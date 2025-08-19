package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.17HF, reason: invalid class name */
/* loaded from: classes39.dex */
public abstract class C17HF<INPUT, OUTPUT> implements C17HH<INPUT, OUTPUT> {
    public final C17HJ<INPUT, OUTPUT, C17HF<INPUT, OUTPUT>> LIZ = new C17HJ<>();

    public abstract void LIZIZ(INPUT input);

    @Override // X.C17HH
    public final void LIZ(INPUT input) {
        try {
            LIZIZ(input);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev4.mul21.api.AbsTask", "pr", "java/lang/Exception", ProfileManager.VERSION);
            C14SN c14sn = new C14SN(e);
            C17HJ<INPUT, OUTPUT, C17HF<INPUT, OUTPUT>> c17hj = this.LIZ;
            c17hj.getClass();
            c17hj.LIZLLL.transition(new C17HL(c14sn), null);
        }
    }
}
