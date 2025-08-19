package X;

import com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe;

/* renamed from: X.18qI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21450318qI extends UploadSpeedProbe.StateMachine.State {
    @Override // com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe.StateMachine.State
    public final void LJII() {
        if (UploadSpeedProbe.LIZIZ == 0) {
            this.LIZ.LJFF();
        } else {
            this.LIZ.LJ();
        }
    }

    public AbstractC21450318qI(UploadSpeedProbe.StateMachine stateMachine) {
        super(stateMachine);
    }
}
