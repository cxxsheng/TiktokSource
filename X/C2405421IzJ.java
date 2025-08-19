package X;

import android.ss.com.vboost.CapabilityType;
import android.ss.com.vboost.CustomScene;

/* renamed from: X.1IzJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public /* synthetic */ class C2405421IzJ {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[CustomScene.values().length];
        LIZIZ = iArr;
        try {
            iArr[CustomScene.COMMON_APP_START.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZIZ[CustomScene.COMMON_WINDOW_SWITCH.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZIZ[CustomScene.COMMON_TAB_SWITCH.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            LIZIZ[CustomScene.COMMON_CAMERA_START.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            LIZIZ[CustomScene.DY_GO_DUET.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            LIZIZ[CustomScene.DY_GO_REACTION.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            LIZIZ[CustomScene.DY_TAB_LIVING_LOAD.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            LIZIZ[CustomScene.DY_TAB_NEARBY_LOAD.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            LIZIZ[CustomScene.DY_TAB_FOLLOW_LOAD.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            LIZIZ[CustomScene.DY_TAB_SEARCH_LOAD.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            LIZIZ[CustomScene.DY_TAB_HOME_LOAD.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            LIZIZ[CustomScene.DY_TAB_FAMILIAR_LOAD.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            LIZIZ[CustomScene.DY_TAB_PUBLISH_LOAD.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            LIZIZ[CustomScene.DY_TAB_NOTIFICATION_LOAD.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            LIZIZ[CustomScene.DY_TAB_USER_LOAD.ordinal()] = 15;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            LIZIZ[CustomScene.DY_CONCURRENT_UPLOAD_COMPILE.ordinal()] = 16;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            LIZIZ[CustomScene.DY_FEED_SCROLL.ordinal()] = 17;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            LIZIZ[CustomScene.DY_COMMENT_LOAD.ordinal()] = 18;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            LIZIZ[CustomScene.DY_TAB_MUSIC.ordinal()] = 19;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            LIZIZ[CustomScene.DY_15S_CAPTURE_START.ordinal()] = 20;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            LIZIZ[CustomScene.DY_LIVING_SCROLL.ordinal()] = 21;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            LIZIZ[CustomScene.DY_LIVING_ENTER_GIFT_PANEL.ordinal()] = 22;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            LIZIZ[CustomScene.DY_LIVING_ENTER_GOODS_LIST.ordinal()] = 23;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            LIZIZ[CustomScene.TO_FIRST_FRAME_DRAW.ordinal()] = 24;
        } catch (NoSuchFieldError unused24) {
        }
        try {
            LIZIZ[CustomScene.TO_TAB_SWITCH.ordinal()] = 25;
        } catch (NoSuchFieldError unused25) {
        }
        try {
            LIZIZ[CustomScene.TO_CLICK_NEWS.ordinal()] = 26;
        } catch (NoSuchFieldError unused26) {
        }
        try {
            LIZIZ[CustomScene.TO_SCROLL_NEWS.ordinal()] = 27;
        } catch (NoSuchFieldError unused27) {
        }
        try {
            LIZIZ[CustomScene.TO_VIDEO_FIRST_FRAME.ordinal()] = 28;
        } catch (NoSuchFieldError unused28) {
        }
        try {
            LIZIZ[CustomScene.TL_FIRST_FRAME_DRAW.ordinal()] = 29;
        } catch (NoSuchFieldError unused29) {
        }
        try {
            LIZIZ[CustomScene.TL_TAB_SWITCH.ordinal()] = 30;
        } catch (NoSuchFieldError unused30) {
        }
        try {
            LIZIZ[CustomScene.TL_CLICK_NEWS.ordinal()] = 31;
        } catch (NoSuchFieldError unused31) {
        }
        try {
            LIZIZ[CustomScene.TL_SCROLL_NEWS.ordinal()] = 32;
        } catch (NoSuchFieldError unused32) {
        }
        try {
            LIZIZ[CustomScene.DC_SCROLL_HOME.ordinal()] = 33;
        } catch (NoSuchFieldError unused33) {
        }
        try {
            LIZIZ[CustomScene.DC_TAB_SWITCH.ordinal()] = 34;
        } catch (NoSuchFieldError unused34) {
        }
        try {
            LIZIZ[CustomScene.DC_SCROLL_MOMENTS.ordinal()] = 35;
        } catch (NoSuchFieldError unused35) {
        }
        try {
            LIZIZ[CustomScene.DC_VIDEO_FIRST_DRAW.ordinal()] = 36;
        } catch (NoSuchFieldError unused36) {
        }
        try {
            LIZIZ[CustomScene.TT_GO_DUET.ordinal()] = 37;
        } catch (NoSuchFieldError unused37) {
        }
        try {
            LIZIZ[CustomScene.TT_GO_REACTION.ordinal()] = 38;
        } catch (NoSuchFieldError unused38) {
        }
        try {
            LIZIZ[CustomScene.TT_TAB_LIVING_LOAD.ordinal()] = 39;
        } catch (NoSuchFieldError unused39) {
        }
        try {
            LIZIZ[CustomScene.TT_TAB_NEARBY_LOAD.ordinal()] = 40;
        } catch (NoSuchFieldError unused40) {
        }
        try {
            LIZIZ[CustomScene.TT_TAB_FOLLOW_LOAD.ordinal()] = 41;
        } catch (NoSuchFieldError unused41) {
        }
        try {
            LIZIZ[CustomScene.TT_TAB_SEARCH_LOAD.ordinal()] = 42;
        } catch (NoSuchFieldError unused42) {
        }
        try {
            LIZIZ[CustomScene.TT_TAB_HOME_LOAD.ordinal()] = 43;
        } catch (NoSuchFieldError unused43) {
        }
        try {
            LIZIZ[CustomScene.TT_TAB_FAMILIAR_LOAD.ordinal()] = 44;
        } catch (NoSuchFieldError unused44) {
        }
        try {
            LIZIZ[CustomScene.TT_TAB_PUBLISH_LOAD.ordinal()] = 45;
        } catch (NoSuchFieldError unused45) {
        }
        try {
            LIZIZ[CustomScene.TT_TAB_NOTIFICATION_LOAD.ordinal()] = 46;
        } catch (NoSuchFieldError unused46) {
        }
        try {
            LIZIZ[CustomScene.TT_TAB_USER_LOAD.ordinal()] = 47;
        } catch (NoSuchFieldError unused47) {
        }
        try {
            LIZIZ[CustomScene.TT_CONCURRENT_UPLOAD_COMPILE.ordinal()] = 48;
        } catch (NoSuchFieldError unused48) {
        }
        try {
            LIZIZ[CustomScene.TT_FEED_SCROLL.ordinal()] = 49;
        } catch (NoSuchFieldError unused49) {
        }
        try {
            LIZIZ[CustomScene.TT_COMMENT_LOAD.ordinal()] = 50;
        } catch (NoSuchFieldError unused50) {
        }
        try {
            LIZIZ[CustomScene.TT_TAB_MUSIC.ordinal()] = 51;
        } catch (NoSuchFieldError unused51) {
        }
        try {
            LIZIZ[CustomScene.TT_15S_CAPTURE_START.ordinal()] = 52;
        } catch (NoSuchFieldError unused52) {
        }
        try {
            LIZIZ[CustomScene.TT_LIVING_SCROLL.ordinal()] = 53;
        } catch (NoSuchFieldError unused53) {
        }
        try {
            LIZIZ[CustomScene.TT_LIVING_ENTER_GIFT_PANEL.ordinal()] = 54;
        } catch (NoSuchFieldError unused54) {
        }
        try {
            LIZIZ[CustomScene.TT_LIVING_ENTER_GOODS_LIST.ordinal()] = 55;
        } catch (NoSuchFieldError unused55) {
        }
        int[] iArr2 = new int[CapabilityType.values().length];
        LIZ = iArr2;
        try {
            iArr2[CapabilityType.CPU_FREQ_MAX.ordinal()] = 1;
        } catch (NoSuchFieldError unused56) {
        }
        try {
            LIZ[CapabilityType.GPU_FREQ_MAX.ordinal()] = 2;
        } catch (NoSuchFieldError unused57) {
        }
        try {
            LIZ[CapabilityType.BUS_FREQ_MAX.ordinal()] = 3;
        } catch (NoSuchFieldError unused58) {
        }
        try {
            LIZ[CapabilityType.CPU_FREQ_MIN.ordinal()] = 4;
        } catch (NoSuchFieldError unused59) {
        }
        try {
            LIZ[CapabilityType.GPU_FREQ_MIN.ordinal()] = 5;
        } catch (NoSuchFieldError unused60) {
        }
        try {
            LIZ[CapabilityType.BUS_FREQ_MIN.ordinal()] = 6;
        } catch (NoSuchFieldError unused61) {
        }
        try {
            LIZ[CapabilityType.CPU_CORE_MAX.ordinal()] = 7;
        } catch (NoSuchFieldError unused62) {
        }
        try {
            LIZ[CapabilityType.CPU_CORE_MIN.ordinal()] = 8;
        } catch (NoSuchFieldError unused63) {
        }
        try {
            LIZ[CapabilityType.TASK_PRIORITY.ordinal()] = 9;
        } catch (NoSuchFieldError unused64) {
        }
        try {
            LIZ[CapabilityType.CPU_AFFINITY.ordinal()] = 10;
        } catch (NoSuchFieldError unused65) {
        }
        try {
            LIZ[CapabilityType.PRESET_SCENE.ordinal()] = 11;
        } catch (NoSuchFieldError unused66) {
        }
        try {
            LIZ[CapabilityType.IDLE_STATE.ordinal()] = 12;
        } catch (NoSuchFieldError unused67) {
        }
    }
}
