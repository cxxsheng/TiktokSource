package X;

import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeExtensionsKt;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.LinkedHashMap;
import org.json.JSONObject;

/* renamed from: X.18ih, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21403218ih {
    public static final C21403218ih LIZ = new C21403218ih();

    public static void LIZIZ(Aweme aweme) {
        C21403318ii c21403318ii;
        String string;
        String logExtra;
        Long creativeId;
        String aid = aweme.getAid();
        if (aid == null || (c21403318ii = (C21403318ii) ((LinkedHashMap) C21403418ij.LIZ).get(aid)) == null) {
            return;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        String string2 = null;
        if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
            string = creativeId.toString();
        } else {
            string = null;
            if (awemeRawAdLIZIZ == null) {
                logExtra = null;
            }
            C18TE c18teLIZ = C18TC.LIZ(new C18TD("draw_ad", "receive", string, logExtra, string2));
            c18teLIZ.LIZIZ = Integer.valueOf(c21403318ii.LIZ);
            c18teLIZ.LIZJ = Integer.valueOf(c21403318ii.LIZIZ);
            c18teLIZ.LIZLLL = c21403318ii.LIZJ;
            c18teLIZ.LJ = c21403318ii.LIZLLL;
            c18teLIZ.LJI = Integer.valueOf(c21403318ii.LJ);
            c18teLIZ.LJII = Integer.valueOf(c21403318ii.LJFF);
            c18teLIZ.LJFF = Integer.valueOf(C1259500ilt.LIZLLL + 1);
            c18teLIZ.LJIIIIZZ = Integer.valueOf(c21403318ii.LJIIJJI);
            c18teLIZ.LJIIIZ = Integer.valueOf(c21403318ii.LJIILIIL);
            c18teLIZ.LJIIJ = Integer.valueOf(c21403318ii.LJIILJJIL);
            c18teLIZ.LJIIJJI = Boolean.valueOf(c21403318ii.LJIJI);
            c18teLIZ.LIZ();
        }
        logExtra = awemeRawAdLIZIZ.getLogExtra();
        Long groupId = awemeRawAdLIZIZ.getGroupId();
        if (groupId != null) {
            string2 = groupId.toString();
        }
        C18TE c18teLIZ2 = C18TC.LIZ(new C18TD("draw_ad", "receive", string, logExtra, string2));
        c18teLIZ2.LIZIZ = Integer.valueOf(c21403318ii.LIZ);
        c18teLIZ2.LIZJ = Integer.valueOf(c21403318ii.LIZIZ);
        c18teLIZ2.LIZLLL = c21403318ii.LIZJ;
        c18teLIZ2.LJ = c21403318ii.LIZLLL;
        c18teLIZ2.LJI = Integer.valueOf(c21403318ii.LJ);
        c18teLIZ2.LJII = Integer.valueOf(c21403318ii.LJFF);
        c18teLIZ2.LJFF = Integer.valueOf(C1259500ilt.LIZLLL + 1);
        c18teLIZ2.LJIIIIZZ = Integer.valueOf(c21403318ii.LJIIJJI);
        c18teLIZ2.LJIIIZ = Integer.valueOf(c21403318ii.LJIILIIL);
        c18teLIZ2.LJIIJ = Integer.valueOf(c21403318ii.LJIILJJIL);
        c18teLIZ2.LJIIJJI = Boolean.valueOf(c21403318ii.LJIJI);
        c18teLIZ2.LIZ();
    }

    public static void LIZ(C21403218ih c21403218ih, Aweme aweme, int i, int i2, boolean z, int i3) {
        String str;
        String str2;
        int originalSystemOrigin;
        int adSourceType;
        JSONObject logExtraJSONObject;
        boolean z2 = z;
        int i4 = i;
        if ((i3 & 2) != 0) {
            i4 = 40001;
        }
        if ((i3 & 8) != 0) {
            z2 = false;
        }
        String aid = aweme.getAid();
        if (aid != null) {
            int iLIZ = C21403518ik.LIZ(AwemeRawAdExtensions.LIZIZ(aweme));
            if (iLIZ == 3) {
                str = "dou_ad";
            } else {
                str = "feed_ad";
            }
            if (!CommonAdDataBaseUtils.LJJL(aweme) && !aweme.isLive() && !C21403518ik.LIZIZ(aweme)) {
                str2 = "";
            } else {
                if (C21403518ik.LIZIZ(aweme)) {
                    str2 = "feeds_vs";
                } else if (aweme.isLive()) {
                    str2 = "feeds_live";
                } else {
                    str2 = "video_live";
                }
                str = "live_ad";
            }
            int awemeType = aweme.getAwemeType();
            int type = AwemeExtensionsKt.LIZLLL(aweme).getType();
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                originalSystemOrigin = awemeRawAdLIZIZ.getOriginalSystemOrigin();
            } else {
                originalSystemOrigin = -1;
            }
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null) {
                adSourceType = awemeRawAdLIZIZ2.getAdSourceType();
            } else {
                adSourceType = -1;
            }
            C21403318ii c21403318ii = new C21403318ii(i4, iLIZ, str, str2, awemeType, type, null, AwemeExtensionsKt.LIZIZ(aweme), AwemeExtensionsKt.LIZJ(aweme), i2, originalSystemOrigin, adSourceType, z2, C191S.LIZJ(aweme).LIZ, AwemeAdRankUtilsKt.LIZIZ(aweme), 63411776);
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ3 != null && (logExtraJSONObject = awemeRawAdLIZIZ3.getLogExtraJSONObject()) != null && C193I.LJIIIIZZ(aweme)) {
                c21403318ii.LJIL = logExtraJSONObject.optString("compilation_id", "");
                c21403318ii.LJJ = logExtraJSONObject.optString("playlet_id", "");
                c21403318ii.LJJI = logExtraJSONObject.optString("author_ies_user_id", "");
            }
            C21403418ij.LIZ.put(aid, c21403318ii);
        }
    }
}
