package X;

import com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18qH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21450218qH extends UploadSpeedProbe.StateMachine.State {
    public final String toString() {
        return "Running";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe.StateMachine.State
    public final void LIZJ() {
        UploadSpeedProbe.LJ("invalid on running");
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe.StateMachine.State
    public final void LJFF() {
        final UploadSpeedProbe.StateMachine stateMachine = this.LIZ;
        stateMachine.LIZ(new AbstractC21450318qI(stateMachine) { // from class: X.18qM
            public final String toString() {
                return "Failed";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(stateMachine);
                Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe.StateMachine.State
    public final void LIZ() {
        UploadSpeedProbe.StateMachine stateMachine = this.LIZ;
        stateMachine.getClass();
        stateMachine.LIZLLL(new C21450418qJ(stateMachine, null));
        ThreadPoolHelper.getSerialExecutor().execute(new RunnableC21450818qN(new ALambdaS875S0100000_44(stateMachine, 541)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21450218qH(UploadSpeedProbe.StateMachine stateMachine) {
        super(stateMachine);
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe.StateMachine.State
    public final void LJ(UploadSpeedProbe.StateMachine.State.Complete result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ.LIZIZ(result);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe.StateMachine.State
    public final void LJI(C21450118qG result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ.LIZ(result);
    }
}
