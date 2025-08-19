package X;

import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qwb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1573660qwb {
    @JvmStatic
    public static final void LIZIZ(Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(aweme), "show_personal_compliance_button_click", null);
        c19818112ZcLJ.LIZLLL("personal_compliance", "refer");
        c19818112ZcLJ.LIZJ(14, "advanced_creative_type");
        c19818112ZcLJ.LIZJ(Integer.valueOf(!z ? 1 : 0), "show_compliance");
        c19818112ZcLJ.LJIIIZ();
    }

    @JvmStatic
    public static final void LIZ(int i, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        int i2 = 1;
        if (i == 1) {
            i2 = 0;
        }
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(aweme), "personal_compliance_click", null);
        c19818112ZcLJ.LIZLLL("personal_compliance", "refer");
        c19818112ZcLJ.LIZJ(14, "advanced_creative_type");
        c19818112ZcLJ.LIZJ(Integer.valueOf(i2), "agree");
        c19818112ZcLJ.LIZJ(0, "have_other_page");
        c19818112ZcLJ.LJIIIZ();
    }

    @JvmStatic
    public static final void LIZJ(Aweme aweme, String str) {
        int i;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (str != null && str.length() != 0) {
            i = 0;
        } else {
            i = 1;
        }
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(aweme), "show_result", null);
        c19818112ZcLJ.LIZLLL("personal_compliance", "refer");
        c19818112ZcLJ.LIZJ(14, "advanced_creative_type");
        c19818112ZcLJ.LIZJ(Integer.valueOf(1 ^ i), "result");
        c19818112ZcLJ.LIZJ(str, MiPushCommandMessage.KEY_REASON);
        c19818112ZcLJ.LJIIIZ();
    }
}
