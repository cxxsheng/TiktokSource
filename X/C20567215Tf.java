package X;

import android.text.TextUtils;
import com.bytedance.android.ec.model.response.PromotionProductCommentAppendDTO;
import com.bytedance.android.ec.model.response.anchorv3.PromotionVideoInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Tf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20567215Tf {
    public static boolean LIZ(PromotionProductCommentAppendDTO appendComment) {
        List<PromotionVideoInfo> videos;
        Intrinsics.checkNotNullParameter(appendComment, "appendComment");
        if (!TextUtils.isEmpty(appendComment.getContent()) || ((videos = appendComment.getVideos()) != null && (!videos.isEmpty()))) {
            return true;
        }
        if (appendComment.getPhotos() != null && (!r0.isEmpty())) {
            return true;
        }
        return false;
    }
}
