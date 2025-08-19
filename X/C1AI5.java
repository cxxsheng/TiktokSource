package X;

import com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.preview.AIGCPhotoPreviewScene;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AI5, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AI5 {
    public final AIGCPhotoPreviewScene.PreviewMode LIZ;
    public final List<String> LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1AI5) {
            return CheckNpe.checkEqual(((C1AI5) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIGCPhotoPreviewSceneStates:%s,%s,%s,%s,%s", LIZIZ());
    }

    public C1AI5(AIGCPhotoPreviewScene.PreviewMode uiMode, List<String> imagePathList, boolean z, int i, int i2) {
        Intrinsics.checkNotNullParameter(uiMode, "uiMode");
        Intrinsics.checkNotNullParameter(imagePathList, "imagePathList");
        this.LIZ = uiMode;
        this.LIZIZ = imagePathList;
        this.LIZJ = z;
        this.LIZLLL = i;
        this.LJ = i2;
    }

    public static C1AI5 LIZ(C1AI5 c1ai5, AIGCPhotoPreviewScene.PreviewMode previewMode, List list, boolean z, int i, int i2, int i3) {
        int i4 = i2;
        int i5 = i;
        boolean z2 = z;
        List imagePathList = list;
        AIGCPhotoPreviewScene.PreviewMode uiMode = previewMode;
        if ((i3 & 1) != 0) {
            uiMode = c1ai5.LIZ;
        }
        if ((i3 & 2) != 0) {
            imagePathList = c1ai5.LIZIZ;
        }
        if ((i3 & 4) != 0) {
            z2 = c1ai5.LIZJ;
        }
        if ((i3 & 8) != 0) {
            i5 = c1ai5.LIZLLL;
        }
        if ((i3 & 16) != 0) {
            i4 = c1ai5.LJ;
        }
        c1ai5.getClass();
        Intrinsics.checkNotNullParameter(uiMode, "uiMode");
        Intrinsics.checkNotNullParameter(imagePathList, "imagePathList");
        return new C1AI5(uiMode, imagePathList, z2, i5, i4);
    }
}
