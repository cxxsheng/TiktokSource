package X;

import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.RelatedMediaSourceStruct;

/* renamed from: X.0kdV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1331180kdV {
    public static String LIZ(Challenge challenge) {
        RelatedMediaSourceStruct mediaSource;
        Integer numValueOf;
        RelatedMediaSourceStruct mediaSource2 = null;
        if (challenge != null) {
            mediaSource2 = challenge.getMediaSource();
        }
        if (mediaSource2 == null || (mediaSource = challenge.getMediaSource()) == null || (numValueOf = Integer.valueOf(mediaSource.getMediaType())) == null) {
            return "tag_detail";
        }
        if (numValueOf.intValue() == 3) {
            return "movie_detail";
        }
        if (numValueOf.intValue() == 1) {
            return "series_detail";
        }
        if (numValueOf.intValue() != 4) {
            return "tag_detail";
        }
        return "variety_detail";
    }
}
