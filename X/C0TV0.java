package X;

import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.effectmanager.common.utils.FileUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TV0, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TV0 {
    public static final boolean LIZ(CoverPublishModel coverPublishModel) {
        Intrinsics.checkNotNullParameter(coverPublishModel, "<this>");
        String videoCropCoverPath = coverPublishModel.getVideoCropCoverPath();
        if (videoCropCoverPath == null || videoCropCoverPath.length() == 0 || !FileUtils.INSTANCE.checkFileExists(coverPublishModel.getVideoCropCoverPath())) {
            return false;
        }
        return true;
    }
}
