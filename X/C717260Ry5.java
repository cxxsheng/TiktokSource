package X;

import com.ss.android.vesdk.VEEditor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ry5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C717260Ry5 extends AbstractC717190Rxy {
    public final String[] LIZ;
    public final VEEditor.VIDEO_RATIO LIZIZ;

    @Override // X.AbstractC717190Rxy
    public final int LIZ(VEEditor editor, boolean z) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        return editor.initWithAlgorithm(this.LIZ, this.LIZIZ);
    }

    public C717260Ry5(String[] videoFilePaths, VEEditor.VIDEO_RATIO videoOutRes) {
        Intrinsics.checkNotNullParameter(videoFilePaths, "videoFilePaths");
        Intrinsics.checkNotNullParameter(videoOutRes, "videoOutRes");
        this.LIZ = videoFilePaths;
        this.LIZIZ = videoOutRes;
    }
}
