package X;

import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.livelink.kmp.api.base.rtc.Env;
import com.bytedance.live.livelink.kmp.api.core.mixer.AudioProfile;
import com.bytedance.live.livelink.kmp.api.core.mixer.AudioSampleRate;
import com.bytedance.live.livelink.kmp.api.core.mixer.VideoCodec;
import com.bytedance.live.livelink.kmp.api.core.mixer.VideoProfile;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0P1G, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0P1G {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;
    public static final /* synthetic */ int[] LIZLLL;
    public static final /* synthetic */ int[] LJ;
    public static final /* synthetic */ int[] LJFF;

    static {
        int[] iArr = new int[Env.values().length];
        try {
            iArr[Env.ENV_PRODUCT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Env.ENV_BOE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Env.ENV_TEST.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[Config.InteractMode.values().length];
        try {
            iArr2[Config.InteractMode.FM.ordinal()] = 1;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Config.InteractMode.PK.ordinal()] = 2;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Config.InteractMode.PK_CROSS.ordinal()] = 3;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Config.InteractMode.KTV.ordinal()] = 4;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Config.InteractMode.MVP.ordinal()] = 5;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Config.InteractMode.EQUAL_TALK_ROOM.ordinal()] = 6;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Config.InteractMode.KTV_PRI.ordinal()] = 7;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Config.InteractMode.KTV_CAMERA.ordinal()] = 8;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Config.InteractMode.GAME_AUDIO.ordinal()] = 9;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Config.InteractMode.NORMAL.ordinal()] = 10;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Config.InteractMode.VIDEO_TALK_CAMERA.ordinal()] = 11;
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Config.InteractMode.VIDEO_TALK.ordinal()] = 12;
        } catch (NoSuchFieldError e15) {
            CatcherTrace.reportThrowable(e15, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Config.InteractMode.MULTI_ANCHOR.ordinal()] = 13;
        } catch (NoSuchFieldError e16) {
            CatcherTrace.reportThrowable(e16, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Config.InteractMode.SHARE_VIDEO.ordinal()] = 14;
        } catch (NoSuchFieldError e17) {
            CatcherTrace.reportThrowable(e17, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Config.InteractMode.SHARE_VIDEO_PRI.ordinal()] = 15;
        } catch (NoSuchFieldError e18) {
            CatcherTrace.reportThrowable(e18, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
        int[] iArr3 = new int[Config.MixStreamType.values().length];
        try {
            iArr3[Config.MixStreamType.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError e19) {
            CatcherTrace.reportThrowable(e19, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[Config.MixStreamType.SERVER_MIX.ordinal()] = 2;
        } catch (NoSuchFieldError e20) {
            CatcherTrace.reportThrowable(e20, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[Config.MixStreamType.CLIENT_MIX.ordinal()] = 3;
        } catch (NoSuchFieldError e21) {
            CatcherTrace.reportThrowable(e21, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[Config.MixStreamType.RTC_CLIENT_MIX.ordinal()] = 4;
        } catch (NoSuchFieldError e22) {
            CatcherTrace.reportThrowable(e22, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZJ = iArr3;
        int[] iArr4 = new int[Config.ChannelProfile.values().length];
        try {
            iArr4[Config.ChannelProfile.CHANNEL_PROFILE_COMMUNICATION.ordinal()] = 1;
        } catch (NoSuchFieldError e23) {
            CatcherTrace.reportThrowable(e23, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr4[Config.ChannelProfile.CHANNEL_PROFILE_GAME.ordinal()] = 2;
        } catch (NoSuchFieldError e24) {
            CatcherTrace.reportThrowable(e24, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr4[Config.ChannelProfile.CHANNEL_PROFILE_LIVE_BROADCASTING.ordinal()] = 3;
        } catch (NoSuchFieldError e25) {
            CatcherTrace.reportThrowable(e25, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZLLL = iArr4;
        int[] iArr5 = new int[Config.Env.values().length];
        try {
            iArr5[Config.Env.ENV_BOE.ordinal()] = 1;
        } catch (NoSuchFieldError e26) {
            CatcherTrace.reportThrowable(e26, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr5[Config.Env.ENV_TEST.ordinal()] = 2;
        } catch (NoSuchFieldError e27) {
            CatcherTrace.reportThrowable(e27, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr5[Config.Env.ENV_PRODUCT.ordinal()] = 3;
        } catch (NoSuchFieldError e28) {
            CatcherTrace.reportThrowable(e28, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LJ = iArr5;
        int[] iArr6 = new int[Config.ChorusCharacter.values().length];
        try {
            iArr6[Config.ChorusCharacter.MAIN_SINGER.ordinal()] = 1;
        } catch (NoSuchFieldError e29) {
            CatcherTrace.reportThrowable(e29, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr6[Config.ChorusCharacter.LISTEN_CHORUS.ordinal()] = 2;
        } catch (NoSuchFieldError e30) {
            CatcherTrace.reportThrowable(e30, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr6[Config.ChorusCharacter.NO_USE.ordinal()] = 3;
        } catch (NoSuchFieldError e31) {
            CatcherTrace.reportThrowable(e31, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr6[Config.ChorusCharacter.OTHER_SINGER.ordinal()] = 4;
        } catch (NoSuchFieldError e32) {
            CatcherTrace.reportThrowable(e32, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LJFF = iArr6;
        VideoProfile.values();
        try {
            VideoProfile.HIGH.ordinal();
        } catch (NoSuchFieldError e33) {
            CatcherTrace.reportThrowable(e33, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            VideoProfile.MAIN.ordinal();
        } catch (NoSuchFieldError e34) {
            CatcherTrace.reportThrowable(e34, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            VideoProfile.BASELINE.ordinal();
        } catch (NoSuchFieldError e35) {
            CatcherTrace.reportThrowable(e35, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        VideoCodec.values();
        try {
            VideoCodec.H264.ordinal();
        } catch (NoSuchFieldError e36) {
            CatcherTrace.reportThrowable(e36, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            VideoCodec.BYTEVC1.ordinal();
        } catch (NoSuchFieldError e37) {
            CatcherTrace.reportThrowable(e37, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        AudioSampleRate.values();
        try {
            AudioSampleRate.SAMPLE_RATE_16K.ordinal();
        } catch (NoSuchFieldError e38) {
            CatcherTrace.reportThrowable(e38, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            AudioSampleRate.SAMPLE_RATE_32K.ordinal();
        } catch (NoSuchFieldError e39) {
            CatcherTrace.reportThrowable(e39, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            AudioSampleRate.SAMPLE_RATE_44K.ordinal();
        } catch (NoSuchFieldError e40) {
            CatcherTrace.reportThrowable(e40, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            AudioSampleRate.SAMPLE_RATE_48K.ordinal();
        } catch (NoSuchFieldError e41) {
            CatcherTrace.reportThrowable(e41, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        AudioProfile.values();
        try {
            AudioProfile.LC.ordinal();
        } catch (NoSuchFieldError e42) {
            CatcherTrace.reportThrowable(e42, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            AudioProfile.HE.ordinal();
        } catch (NoSuchFieldError e43) {
            CatcherTrace.reportThrowable(e43, "c.b.l.liv92.km.api.ba.con1.Config_live_link_kmp_apiKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
