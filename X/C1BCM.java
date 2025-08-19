package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.ugc.aweme.FallCardStruct;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BCM, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BCM {
    public static final boolean LJIILLIIL(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        if (!aweme.isC2RecallCard && !LJIIL(aweme)) {
            return false;
        }
        return true;
    }

    public static final void LJIL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        aweme.putOtherParams("C2_PLAYABLE_CARD_MARKED_NORMAL", Boolean.TRUE);
    }

    public static final String LIZLLL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        String str = (String) aweme.getOtherParam("C2_CARD_SHOW_TYPE");
        if (str == null) {
            return "new_load";
        }
        return str;
    }

    public static final String LJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        String str = (String) aweme.getOtherParam("C2_INSERT_REASON");
        if (str == null) {
            return "";
        }
        return str;
    }

    public static final int LJFF(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Integer num = (Integer) aweme.getOtherParam("C2_LIST_REQ_CNT");
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final boolean LJI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Boolean bool = (Boolean) aweme.getOtherParam("C2_PLAYABLE");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean LJII(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Boolean bool = (Boolean) aweme.getOtherParam("C2_PLAYABLE_CARD_SHOULD_PLAY");
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public static final int LJIIIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Integer num = (Integer) aweme.getOtherParam("C2_RESUME_PLAY_INIT_POSITION");
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public static final boolean LJIIJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Boolean bool = (Boolean) aweme.getOtherParam("C2_RESUME_PLAY_RECOVER_PLAYABLE");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean LJIIJJI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Boolean bool = (Boolean) aweme.getOtherParam("C2_RESUME_PLAY_STATUS_PAUSED");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean LJIIL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Boolean bool = (Boolean) aweme.getOtherParam("IS_C2_RECALL_DIVIDER");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean LJIILIIL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Boolean bool = (Boolean) aweme.getOtherParam("IS_C2_FIRST_REFRESH");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean LJIILJJIL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Boolean bool = (Boolean) aweme.getOtherParam("IS_FORCE_INSERT_DATA");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean LJIILL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Boolean bool = (Boolean) aweme.getOtherParam("IS_FROM_C1_CACHE");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean LJIIZILJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Boolean bool = (Boolean) aweme.getOtherParam("IS_OUT_OF_TIME");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean LJIJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Boolean bool = (Boolean) aweme.getOtherParam("IS_OUTER_C2_CACHE");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getAwemeType() != 100 && aweme.getAwemeType() != 107 && aweme.getAwemeType() != 128 && aweme.getAwemeType() != 14 && aweme.getAwemeType() != 15 && !aweme.isStory() && !MusicCardExtKt.LIZIZ(aweme)) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(Aweme aweme) {
        Boolean boolValueOf;
        FallCardStruct fallCardStruct;
        if (aweme != null) {
            boolValueOf = Boolean.valueOf(aweme.isLive());
        } else {
            boolValueOf = null;
        }
        if (!C098S.LIZIZ(boolValueOf)) {
            Set<String> set = C1675600tb1.LIZ;
            if (C1675600tb1.LIZJ(aweme) || aweme == null || (fallCardStruct = aweme.fallCardStruct) == null || !fallCardStruct.canSwitchToFall) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static final boolean LIZJ(Aweme aweme) {
        FallCardStruct fallCardStruct;
        if (aweme == null || !LIZ(aweme) || aweme.isAd() || C2272281Dq3.LIZIZ.LIZJ(aweme) || (fallCardStruct = aweme.fallCardStruct) == null || !fallCardStruct.canExtendPlay) {
            return false;
        }
        if (!C21629519e6.LJJLIIJ(aweme) && !C21629519e6.LJJJIL(aweme)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<com.ss.ugc.aweme.CommonReasonInfo> LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.Aweme r9) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1BCM.LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.Aweme):java.util.List");
    }

    public static final void LJIJI(Aweme aweme, String value) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        aweme.putOtherParams("C2_CARD_SHOW_TYPE", value);
    }

    public static final void LJIJJ(int i, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        aweme.putOtherParams("C2_LIST_REQ_CNT", Integer.valueOf(i));
    }

    public static final void LJIJJLI(Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        aweme.putOtherParams("C2_PLAYABLE", Boolean.valueOf(z));
    }

    public static final void LJJ(Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        aweme.putOtherParams("C2_PLAYABLE_CARD_SHOULD_PLAY", Boolean.valueOf(z));
    }

    public static final void LJJI(int i, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        aweme.putOtherParams("C2_RESUME_PLAY_INIT_POSITION", Integer.valueOf(i));
    }

    public static final void LJJIFFI(Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        aweme.putOtherParams("C2_RESUME_PLAY_RECOVER_PLAYABLE", Boolean.valueOf(z));
    }

    public static final void LJJII(Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        aweme.putOtherParams("IS_C2_FIRST_REFRESH", Boolean.valueOf(z));
    }

    public static final void LJJIII(Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        aweme.putOtherParams("IS_FROM_PREVIEW_DIRECT_ENTER", Boolean.valueOf(z));
    }

    public static final void LJJIIJ(Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        aweme.putOtherParams("IS_OUTER_C2_CACHE", Boolean.valueOf(z));
    }

    public static final void LJJIIJZLJL(Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        aweme.putOtherParams("IS_WAIT_FEED_CLIENT_SHOW", Boolean.valueOf(z));
    }
}
