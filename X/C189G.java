package X;

import com.bytedance.android.livesdkapi.announcement.OpenAnnounceBaseConfig;

/* renamed from: X.189G, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C189G {
    public static boolean LIZLLL(Integer num) {
        OpenAnnounceBaseConfig.Companion companion = OpenAnnounceBaseConfig.LIZLLL;
        int liveMore = companion.getLiveMore();
        if (num == null || num.intValue() != liveMore) {
            int liveSticker = companion.getLiveSticker();
            if (num != null && num.intValue() == liveSticker) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean LJ(Integer num) {
        int liveStartPage = OpenAnnounceBaseConfig.LIZLLL.getLiveStartPage();
        if (num != null && num.intValue() == liveStartPage) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(Integer num) {
        OpenAnnounceBaseConfig.LIZLLL.getClass();
        int i = OpenAnnounceBaseConfig.LJIIL;
        if (num == null || num.intValue() != i) {
            int i2 = OpenAnnounceBaseConfig.LJIILIIL;
            if (num == null || num.intValue() != i2) {
                int i3 = OpenAnnounceBaseConfig.LJIILL;
                if (num != null && num.intValue() == i3) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean LIZIZ(Integer num) {
        OpenAnnounceBaseConfig.Companion companion = OpenAnnounceBaseConfig.LIZLLL;
        int feTrendHomePage = companion.getFeTrendHomePage();
        if (num == null || num.intValue() != feTrendHomePage) {
            int feTrendAnnounceList = companion.getFeTrendAnnounceList();
            if (num == null || num.intValue() != feTrendAnnounceList) {
                int feTrendDetail = companion.getFeTrendDetail();
                if (num == null || num.intValue() != feTrendDetail) {
                    int feCenterGrow = companion.getFeCenterGrow();
                    if (num != null && num.intValue() == feCenterGrow) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public static boolean LIZJ(Integer num) {
        OpenAnnounceBaseConfig.LIZLLL.getClass();
        int i = OpenAnnounceBaseConfig.LJII;
        if (num == null || num.intValue() != i) {
            int i2 = OpenAnnounceBaseConfig.LJIILLIIL;
            if (num == null || num.intValue() != i2) {
                int i3 = OpenAnnounceBaseConfig.LJIIZILJ;
                if (num != null && num.intValue() == i3) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }
}
