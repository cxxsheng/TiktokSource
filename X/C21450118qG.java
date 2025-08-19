package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18qG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21450118qG extends UploadSpeedProbe.StateMachine.State {
    public final C21444718pO LIZIZ;

    @Override // com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe.StateMachine.State
    public final String LIZIZ() {
        return "FastResult";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe.StateMachine.State
    public final void LIZJ() {
        UploadSpeedProbe.LJ("invalid on fast result");
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FastResult:");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe.StateMachine.State
    public final void LIZ() {
        UploadSpeedProbe.StateMachine stateMachine = this.LIZ;
        C21444718pO c21444718pO = this.LIZIZ;
        stateMachine.getClass();
        stateMachine.LIZLLL(new C21450418qJ(stateMachine, c21444718pO));
        ThreadPoolHelper.getSerialExecutor().execute(new RunnableC21450818qN(new ALambdaS875S0100000_44(stateMachine, 541)));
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21450118qG(UploadSpeedProbe.StateMachine stateMachine, C21444718pO result) {
        super(stateMachine);
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZIZ = result;
    }
}
