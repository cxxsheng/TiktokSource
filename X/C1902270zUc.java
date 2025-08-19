package X;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Video;

/* renamed from: X.0zUc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1902270zUc {
    public static boolean LIZ(UrlModel urlModel) {
        if (urlModel == null || CollectionUtils.isEmpty(urlModel.getUrlList()) || TextUtils.isEmpty(urlModel.getUrlList().get(0))) {
            return false;
        }
        return true;
    }

    public static Pair<Integer, UrlModel> LIZIZ(Video video) {
        if (LIZ(video.blurCover)) {
            return new Pair<>(8, video.blurCover);
        }
        return new Pair<>(7, video.getCover());
    }

    public static Pair<Integer, UrlModel> LIZJ(Video video) {
        if (LIZ(video.getOptimizedCover())) {
            return new Pair<>(1, video.getOptimizedCover());
        }
        return new Pair<>(7, video.getCover());
    }

    public static Pair<Integer, UrlModel> LIZLLL(Video video) {
        if (LIZ(video.getResetCover())) {
            return new Pair<>(3, video.getResetCover());
        }
        return new Pair<>(7, video.getCover());
    }

    public static Pair<Integer, UrlModel> LJ(Video video, boolean z) {
        if (z && LIZ(video.getUniversalCoverUltimate())) {
            return new Pair<>(13, video.getUniversalCoverUltimate());
        }
        return LIZJ(video);
    }
}
