package X;

import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0crY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1032370crY {
    @JvmStatic
    public static final void LIZ(AwemeRawAd awemeRawAd) {
        if (awemeRawAd == null) {
            return;
        }
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("background_ad", awemeRawAd, "click", null);
        c19818112ZcLJ.LIZLLL("pic_draw", "refer");
        c19818112ZcLJ.LIZJ("bonus", "click_type");
        c19818112ZcLJ.LJIIIZ();
        ISendTrackService.LIZ.getClass();
        C930390aD4.LIZ().LIZ("click", awemeRawAd.getClickTrackUrlList(), awemeRawAd.getCreativeId(), awemeRawAd.getLogExtra());
    }

    @JvmStatic
    public static final void LIZIZ(AwemeRawAd awemeRawAd) {
        if (awemeRawAd == null) {
            return;
        }
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("background_ad", awemeRawAd, "othershow", null);
        c19818112ZcLJ.LIZLLL("pic_draw", "refer");
        c19818112ZcLJ.LIZJ("bonus", "click_type");
        c19818112ZcLJ.LJIIIZ();
    }
}
