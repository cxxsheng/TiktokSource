package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18qJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21450418qJ extends AbstractC21450318qI {
    public final C21444718pO LIZIZ;

    @Override // com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe.StateMachine.State
    public final String LIZIZ() {
        return "Cancel";
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cancel:");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21450418qJ(UploadSpeedProbe.StateMachine stateMachine, C21444718pO c21444718pO) {
        super(stateMachine);
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        this.LIZIZ = c21444718pO;
    }
}
