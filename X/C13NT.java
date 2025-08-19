package X;

import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;

/* renamed from: X.13NT, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13NT {
    public static int LIZIZ(VideoUrlModel videoUrlModel) {
        Integer numValueOf;
        if (videoUrlModel == null) {
            return -1;
        }
        C13NO hitBitrate = videoUrlModel.getHitBitrate();
        if (hitBitrate == null || (numValueOf = Integer.valueOf(hitBitrate.getQualityType())) == null) {
            numValueOf = -1;
        }
        return numValueOf.intValue();
    }

    public static Integer LIZ(VideoUrlModel videoUrlModel) {
        if (videoUrlModel != null) {
            if (videoUrlModel.getHitBitrate() != null) {
                return Integer.valueOf(videoUrlModel.getHitBitrate().getBitRate());
            }
            if (videoUrlModel.getBitRate() != null && videoUrlModel.getBitRate().size() >= 1 && videoUrlModel.getBitRate().get(0) != null) {
                return Integer.valueOf(videoUrlModel.getBitRate().get(0).getBitRate());
            }
            return null;
        }
        return null;
    }
}
