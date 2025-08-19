package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.experiment.ImagePublishConfig;

@ABKey("comment_image_publish_config")
/* renamed from: X.0d3v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1040040d3v {
    public static final ImagePublishConfig LIZ = (ImagePublishConfig) ABManager.getInstance().getValueSafely(true, "comment_image_publish_config", 31744, ImagePublishConfig.class, new ImagePublishConfig());

    public static boolean LIZ() {
        Integer commentEntry;
        ImagePublishConfig imagePublishConfig = LIZ;
        if (imagePublishConfig != null && (commentEntry = imagePublishConfig.getCommentEntry()) != null && commentEntry.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        ImagePublishConfig imagePublishConfig;
        Integer noticeEntry;
        if (LIZ() || ((imagePublishConfig = LIZ) != null && (noticeEntry = imagePublishConfig.getNoticeEntry()) != null && noticeEntry.intValue() == 1)) {
            return true;
        }
        return false;
    }
}
