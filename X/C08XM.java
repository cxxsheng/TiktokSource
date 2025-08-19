package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.experiment.FeedLandscapeLargeFontExp;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08XM, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08XM {
    public static final Keva LIZ;

    static {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("danmaku_elder_mode", 0);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public static Integer LIZ() {
        Integer numValueOf = Integer.valueOf(LIZ.getInt("elder_text_size_index", 3));
        numValueOf.intValue();
        if (!LargeFontModeService.LIZ().isElderModeEnable()) {
            C21620319cc c21620319cc = C21620319cc.LIZIZ;
            if (!c21620319cc.LIZLLL() || !FeedLandscapeLargeFontExp.LIZ() || c21620319cc.LIZIZ() != FeedFontMode.SCALE_130) {
                return null;
            }
        }
        return numValueOf;
    }
}
