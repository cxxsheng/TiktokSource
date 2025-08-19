package X;

import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.vesdk.VEImageDetectUtils;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QYp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C676480QYp {
    public VEImageDetectUtils LIZ;

    public final void LIZIZ() {
        VEImageDetectUtils vEImageDetectUtils = this.LIZ;
        if (vEImageDetectUtils != null) {
            vEImageDetectUtils.stopDetectImagesContentIfNeed();
        }
    }

    public final synchronized void LIZ(String imagePath, List scanAlgorithmList, VEImageDetectUtils.IDetectImageResultListener listener) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(scanAlgorithmList, "scanAlgorithmList");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C399501aA.LIZ("", scanAlgorithmList, CollectionsKt__CollectionsKt.mutableListOf(imagePath));
        VEImageDetectUtils vEImageDetectUtils = new VEImageDetectUtils();
        vEImageDetectUtils.init();
        vEImageDetectUtils.setDetectImageContentListener(listener);
        vEImageDetectUtils.detectImageContent("", imagePath, scanAlgorithmList, OpenOptimizeTakePhotoMaxH.OPTION_H, OpenOptimizeTakePhotoMaxH.OPTION_H);
        vEImageDetectUtils.destroy();
        this.LIZ = vEImageDetectUtils;
    }
}
