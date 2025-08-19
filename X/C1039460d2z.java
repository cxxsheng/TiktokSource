package X;

import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.commercialize.LegacyCommercializeServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;

/* renamed from: X.0d2z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039460d2z {
    public static final /* synthetic */ int LIZ = 0;

    public static Aweme LIZ(String str) {
        if (str != null) {
            IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
            Aweme awemeLJI = iAwemeServiceLJIJI.LJI(str);
            Aweme awemeById = iAwemeServiceLJIJI.getAwemeById(str);
            if (awemeLJI == null) {
                return awemeById;
            }
            return awemeLJI;
        }
        return null;
    }

    public static void LIZIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            LegacyCommercializeServiceImpl.LIZ().LJIIJ(awemeRawAdLIZIZ.getClickTrackUrlList(), awemeRawAdLIZIZ.getCreativeId(), awemeRawAdLIZIZ.getLogExtra());
        }
    }
}
