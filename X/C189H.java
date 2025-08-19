package X;

import com.bytedance.android.livesdkapi.announcement.OpenAnnounceBaseConfig;

/* renamed from: X.189H, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C189H {
    public static String LIZ(Integer num) {
        OpenAnnounceBaseConfig.Companion companion = OpenAnnounceBaseConfig.LIZLLL;
        int feTrendHomePage = companion.getFeTrendHomePage();
        if (num == null || num.intValue() != feTrendHomePage) {
            int feTrendAnnounceList = companion.getFeTrendAnnounceList();
            if (num == null || num.intValue() != feTrendAnnounceList) {
                int feTrendDetail = companion.getFeTrendDetail();
                if (num != null && num.intValue() == feTrendDetail) {
                    return "live_trend_page";
                }
                int feCenterGrow = companion.getFeCenterGrow();
                if (num != null && num.intValue() == feCenterGrow) {
                    return "center";
                }
                int liveStartPage = companion.getLiveStartPage();
                if (num != null && num.intValue() == liveStartPage) {
                    return "live_take_page";
                }
                if (C189G.LIZLLL(num)) {
                    return "live_detail_page";
                }
                int i = OpenAnnounceBaseConfig.LJIIL;
                if (num == null || num.intValue() != i) {
                    int i2 = OpenAnnounceBaseConfig.LJIILL;
                    if (num != null && num.intValue() == i2) {
                        return "video_sticker";
                    }
                    int i3 = OpenAnnounceBaseConfig.LJIILIIL;
                    if (num != null && num.intValue() == i3) {
                        return "anchor_point";
                    }
                    int i4 = OpenAnnounceBaseConfig.LJIILLIIL;
                    if (num != null && num.intValue() == i4) {
                        return "fangroup_more";
                    }
                    int i5 = OpenAnnounceBaseConfig.LJIIZILJ;
                    if (num != null && num.intValue() == i5) {
                        return "fangroup_quick";
                    }
                    int i6 = OpenAnnounceBaseConfig.LJIILJJIL;
                    if (num != null && num.intValue() == i6) {
                        return "live_end";
                    }
                    int i7 = OpenAnnounceBaseConfig.LJII;
                    if (num != null && num.intValue() == i7) {
                        return "fans_group";
                    }
                    int i8 = OpenAnnounceBaseConfig.LJIJ;
                    if (num != null && num.intValue() == i8) {
                        return "red_envelope";
                    }
                    return "";
                }
                return "video_sticker";
            }
            return "live_trend_page";
        }
        return "live_trend_page";
    }
}
