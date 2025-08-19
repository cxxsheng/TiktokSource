package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DJs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2258091DJs<INPUT, OUTPUT> extends C1DKR<INPUT, OUTPUT> {
    public abstract void LIZJ(INPUT input);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2258091DJs(AbstractC2257781DIn id) {
        super(id);
        Intrinsics.checkNotNullParameter(id, "id");
    }

    @Override // X.AnonymousClass1813
    public final void LIZ(INPUT input) {
        try {
            LIZJ(input);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.u.l.sd.ms.ut.ta.SafeTask", "pr", "java/lang/Throwable", ProfileManager.VERSION);
            LIZIZ(C19865812hJ.LIZ(th));
        }
    }
}
