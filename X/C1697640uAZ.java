package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.common.SeriesMaterialType;
import com.ss.ugc.aweme.SeriesMaterialInfo;

/* renamed from: X.0uAZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1697640uAZ {
    public static final boolean LIZ(Aweme aweme) {
        Integer numValueOf;
        if (aweme == null || !aweme.isSeriesAweme()) {
            return false;
        }
        SeriesMaterialInfo seriesMaterialInfo = aweme.seriesMaterialInfo;
        if (seriesMaterialInfo != null) {
            numValueOf = Integer.valueOf(seriesMaterialInfo.materialType);
        } else {
            numValueOf = null;
        }
        int value = SeriesMaterialType.AuthorMain.getValue();
        if (numValueOf == null || numValueOf.intValue() != value) {
            int value2 = SeriesMaterialType.AuthorClip.getValue();
            if (numValueOf == null || numValueOf.intValue() != value2) {
                return false;
            }
        }
        return true;
    }

    public static final boolean LIZIZ(Aweme aweme) {
        Integer numValueOf;
        if (aweme == null || !aweme.isSeriesAweme()) {
            return false;
        }
        SeriesMaterialInfo seriesMaterialInfo = aweme.seriesMaterialInfo;
        if (seriesMaterialInfo != null) {
            numValueOf = Integer.valueOf(seriesMaterialInfo.materialType);
        } else {
            numValueOf = null;
        }
        int value = SeriesMaterialType.AuthorMain.getValue();
        if (numValueOf == null || numValueOf.intValue() != value) {
            int value2 = SeriesMaterialType.AuthorClip.getValue();
            if (numValueOf == null || numValueOf.intValue() != value2) {
                int value3 = SeriesMaterialType.PlatformHighlight_SingleEpisode.getValue();
                if (numValueOf == null || numValueOf.intValue() != value3) {
                    return false;
                }
            }
        }
        return true;
    }
}
