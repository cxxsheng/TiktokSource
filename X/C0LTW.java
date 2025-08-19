package X;

import com.bytedance.android.anniex.detect.DetectionPipeline;
import com.bytedance.android.anniex.detect.SnapshotPipeline;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LTW, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LTW {
    public final SnapshotPipeline LIZ;
    public final DetectionPipeline LIZIZ;

    public C0LTW(SnapshotPipeline snapShotPipeline, DetectionPipeline detectPipeline) {
        Intrinsics.checkNotNullParameter(snapShotPipeline, "snapShotPipeline");
        Intrinsics.checkNotNullParameter(detectPipeline, "detectPipeline");
        this.LIZ = snapShotPipeline;
        this.LIZIZ = detectPipeline;
    }
}
