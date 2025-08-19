package X;

import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qws, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1573830qws {
    public static final /* synthetic */ int LIZ = 0;

    public static C19818112Zc LIZIZ(AwemeRawAd awemeRawAd, String str) {
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("attention_ad", awemeRawAd, str, null);
        c19818112ZcLJ.LIZLLL(Long.valueOf(C1672940tWj.LIZ()), "duration");
        return c19818112ZcLJ;
    }

    public static void LIZ(AwemeRawAd awemeRawAd, String direction, int i) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        C19818112Zc c19818112ZcLIZIZ = LIZIZ(awemeRawAd, "slide");
        c19818112ZcLIZIZ.LIZLLL("image", "refer");
        c19818112ZcLIZIZ.LIZJ(direction, "slide_direction");
        c19818112ZcLIZIZ.LIZJ(Integer.valueOf(i), "image_list");
        c19818112ZcLIZIZ.LJIIIZ();
    }
}
