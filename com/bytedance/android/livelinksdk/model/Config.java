package com.bytedance.android.livelinksdk.model;

import X.C640660Oxp;
import X.C640720Oxv;
import X.C640880OyB;
import android.content.Context;
import android.opengl.EGLContext;
import android.os.Handler;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.avframework.utils.AVLog;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class Config {
    public Handler LIZ;
    public Context LIZIZ;
    public EGLContext LIZJ;
    public boolean LJIILL;
    public boolean LJIJ;
    public boolean LJIJJLI;
    public int LJJ;
    public boolean LJJI;
    public boolean LJJIFFI;
    public int LJJIIJ;
    public C640660Oxp LJJIJ;
    public boolean LJJIZ;
    public String LIZLLL = "{}";
    public String LJ = "";
    public String LJFF = "";
    public String LJI = "";
    public String LJII = "";
    public String LJIIIIZZ = "";
    public String LJIIIZ = "";
    public Type LJIIJ = Type.VIDEO;
    public Character LJIIJJI = Character.GUEST;
    public ViewType LJIIL = ViewType.SURFACE_VIEW;
    public C640880OyB LJIILIIL = C640880OyB.LJII;
    public InteractMode LJIILJJIL = InteractMode.NORMAL;
    public boolean LJIILLIIL = true;
    public boolean LJIIZILJ = true;
    public boolean LJIJI = true;
    public boolean LJIJJ = true;
    public List<Integer> LJIL = new ArrayList();
    public boolean LJJII = true;
    public boolean LJJIII = true;
    public int LJJIIJZLJL = 1000;
    public boolean LJJIIZ = false;
    public int LJJIIZI = 5;
    public MixStreamType LJJIJIIJI = MixStreamType.NONE;
    public ChannelProfile LJJIJIIJIL = ChannelProfile.CHANNEL_PROFILE_LIVE_BROADCASTING;
    public boolean LJJIJIL = true;
    public int LJJIJL = 0;
    public final boolean LJJIJLIJ = true;
    public Env LJJIL = Env.ENV_PRODUCT;
    public boolean LJJJ = true;
    public String LJJJI = "";
    public ChorusCharacter LJJJIL = ChorusCharacter.NO_USE;
    public boolean LJJJJ = false;
    public String LJJJJI = "";
    public boolean LJJJJIZL = true;
    public boolean LJJJJJ = true;
    public boolean LJJJJJL = true;
    public boolean LJJJJL = true;
    public boolean LJJJJLI = true;
    public int LJJJJLL = LivePhotoEditExperiments.DEFAULT;
    public String LJJJJZ = "";
    public int LJJJJZI = 0;

    public enum AudioProfile {
        LC,
        HE
    }

    public enum AudioSampleRate {
        SAMPLE_RATE_16K,
        SAMPLE_RATE_32K,
        SAMPLE_RATE_44K,
        SAMPLE_RATE_48K
    }

    public enum Character {
        ANCHOR,
        GUEST
    }

    public enum ChorusCharacter {
        NO_USE,
        MAIN_SINGER,
        OTHER_SINGER,
        LISTEN_CHORUS
    }

    public enum Env {
        ENV_PRODUCT,
        ENV_BOE,
        ENV_TEST
    }

    public enum Type {
        AUDIO,
        VIDEO
    }

    public enum VideoCodec {
        H264,
        BYTEVC1
    }

    public enum VideoOutputFormat {
        PIXEL_FORMAT_UNKNOWN,
        PIXEL_FORMAT_I420,
        PIXEL_FORMAT_NV12,
        PIXEL_FORMAT_NV21,
        PIXEL_FORMAT_BGRA32,
        PIXEL_FORMAT_RGBA32,
        PIXEL_FORMAT_ARGB32,
        PIXEL_FORMAT_ABGR32,
        TEXTURE_2D,
        TEXTURE_OES
    }

    public enum VideoProfile {
        BASELINE,
        MAIN,
        HIGH
    }

    public enum ViewType {
        SURFACE_VIEW,
        TEXTURE_VIEW
    }

    public enum InteractMode {
        PK(0, "pk"),
        NORMAL(1, LiveAudienceAvatarConfig.DEFAULT),
        FM(2, "fm"),
        VIDEO_TALK(3, "video_talk"),
        VIDEO_TALK_CAMERA(4, "video_talk_camera"),
        MULTI_ANCHOR(5, "multi_anchor"),
        SHARE_VIDEO(6, "share_video"),
        SHARE_VIDEO_PRI(7, "share_video_pri"),
        KTV(8, "ktv"),
        KTV_CAMERA(9, "ktv_camera"),
        KTV_PRI(10, "ktv_pri"),
        EQUAL_TALK_ROOM(11, "equal_talk_room"),
        MVP(12, "mvp"),
        GAME_AUDIO(13, "game_audio"),
        PK_CROSS(14, "pk_cross");

        public String name;
        public int value;

        public int getValue() {
            return this.value;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.name;
        }

        InteractMode(int i, String str) {
            this.value = i;
            this.name = str;
        }
    }

    public enum MixStreamType {
        NONE(0, "none"),
        SERVER_MIX(1, "server"),
        CLIENT_MIX(2, "client"),
        RTC_CLIENT_MIX(3, "rtc_client");

        public String name;
        public int value;

        @Override // java.lang.Enum
        public String toString() {
            return this.name;
        }

        MixStreamType(int i, String str) {
            this.value = i;
            this.name = str;
        }
    }

    public enum Vendor {
        UNKNOWN(0),
        AGORA(1),
        ZEGO(2),
        BYTE(4);

        public int value;

        public int getValue() {
            return this.value;
        }

        public String getName() {
            int i = C640720Oxv.LIZ[ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return "unknown";
                    }
                    return "byte";
                }
                return "zego";
            }
            return "agora";
        }

        public static Vendor fromValue(int i) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        return UNKNOWN;
                    }
                    return BYTE;
                }
                return ZEGO;
            }
            return AGORA;
        }

        Vendor(int i) {
            this.value = i;
        }
    }

    public enum ChannelProfile {
        CHANNEL_PROFILE_COMMUNICATION(0),
        CHANNEL_PROFILE_LIVE_BROADCASTING(1),
        CHANNEL_PROFILE_GAME(2),
        CHANNEL_PROFILE_CLOUD_GAME(3);

        public int channelProfileNumber;

        public String getStringNum() {
            return Integer.toString(this.channelProfileNumber);
        }

        ChannelProfile(int i) {
            this.channelProfileNumber = i;
        }
    }

    public final C640660Oxp LIZ() {
        if (this.LJJIJ == null) {
            this.LJJIJ = new C640660Oxp();
        }
        return this.LJJIJ;
    }

    public final boolean LIZIZ() {
        MixStreamType mixStreamType = this.LJJIJIIJI;
        if (mixStreamType != MixStreamType.CLIENT_MIX && mixStreamType != MixStreamType.RTC_CLIENT_MIX) {
            return false;
        }
        return true;
    }

    public final void LIZJ(ChannelProfile channelProfile) {
        this.LJJIJIIJIL = channelProfile;
    }

    public final void LIZLLL(Character character) {
        this.LJIIJJI = character;
    }

    public final void LJ(ChorusCharacter chorusCharacter) {
        this.LJJJIL = chorusCharacter;
    }

    public final void LJFF(InteractMode interactMode) {
        this.LJIILJJIL = interactMode;
    }

    public final void LJIIIIZZ(Env env) {
        this.LJJIL = env;
    }

    public final void LJIIIZ(Type type) {
        this.LJIIJ = type;
    }

    public final void LJIIJJI(ViewType viewType) {
        this.LJIIL = viewType;
    }

    public final void LJII(boolean z) {
        this.LJJIII = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setIsAutoSubscribeVideo:");
        sb.append(z);
        sb.append(" source:");
        sb.append("");
        AVLog.ioi("Config", StringBuilderCache.release(sb));
    }

    public final void LJIIJ(C640880OyB c640880OyB) {
        int i;
        int i2 = c640880OyB.LIZ;
        boolean z = this.LJIJI;
        int i3 = 16;
        if (z) {
            i = 16;
        } else {
            i = 2;
        }
        int i4 = (((i2 + i) - 1) / i) * i;
        int i5 = c640880OyB.LIZIZ;
        if (!z) {
            i3 = 2;
        }
        this.LJIILIIL = new C640880OyB(i4, (((i5 + i3) - 1) / i3) * i3, c640880OyB.LJ, c640880OyB.LJFF);
    }

    public final void LJI(String str, boolean z) {
        this.LJJII = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setIsAutoSubscribeAudio:");
        sb.append(z);
        sb.append(" source:");
        sb.append(str);
        AVLog.ioi("Config", StringBuilderCache.release(sb));
    }
}
