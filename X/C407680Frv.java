package X;

import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Video;

/* renamed from: X.0Frv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407680Frv {
    public static UrlModel LIZIZ(Video video) {
        if (LIZ(video.getOptimizedCover())) {
            return video.getOptimizedCover();
        }
        return video.getCover();
    }

    public static boolean LIZ(UrlModel urlModel) {
        if (urlModel == null || CollectionUtils.isEmpty(urlModel.getUrlList()) || TextUtils.isEmpty(urlModel.getUrlList().get(0))) {
            return false;
        }
        return true;
    }
}
