package X;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.ugc.aweme.creative.ShareContentType;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TRP, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TRP {
    public static boolean LIZ(CreationData creationData) {
        ShareContentType shareContentType;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        ShareToStoryModel shareToStoryModel = creationData.getShareToStoryModel();
        if (shareToStoryModel != null) {
            shareContentType = shareToStoryModel.getShareContentType();
        } else {
            shareContentType = null;
        }
        if (shareContentType == ShareContentType.IMAGE && !CreationReviewerExtKt.a(creationData)) {
            return true;
        }
        return false;
    }
}
