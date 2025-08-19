package X;

import android.opengl.EGLContext;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.live.livelink.kmp.api.base.config.ChannelProfile;
import com.bytedance.live.livelink.kmp.api.base.config.Character;
import com.bytedance.live.livelink.kmp.api.base.config.InteractMode;
import com.bytedance.live.livelink.kmp.api.base.config.StreamType;
import com.bytedance.live.livelink.kmp.api.base.rtc.Env;
import com.bytedance.live.livelink.kmp.api.base.video.ViewType;
import com.bytedance.live.livelink.kmp.api.core.mixer.MixStreamType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.live.MixedStreamPushMode;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P1F, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P1F {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void LIZIZ(C0P1M config, C0P32 c0p32, String key, Object obj) {
        C641020OyP c641020OyP;
        C641020OyP c641020OyP2;
        C641020OyP c641020OyP3;
        C641020OyP c641020OyP4;
        C641020OyP c641020OyP5;
        C641020OyP c641020OyP6;
        C641020OyP c641020OyP7;
        C641020OyP c641020OyP8;
        C641020OyP c641020OyP9;
        C641020OyP c641020OyP10;
        C641020OyP c641020OyP11;
        C641020OyP c641020OyP12;
        C641020OyP c641020OyP13;
        C641020OyP c641020OyP14;
        C641020OyP c641020OyP15;
        C641020OyP c641020OyP16;
        C641020OyP c641020OyP17;
        C641020OyP c641020OyP18;
        C641020OyP c641020OyP19;
        C641020OyP c641020OyP20;
        C641020OyP c641020OyP21;
        C641020OyP c641020OyP22;
        C641020OyP c641020OyP23;
        C641020OyP c641020OyP24;
        C641020OyP c641020OyP25;
        C641020OyP c641020OyP26;
        C641020OyP c641020OyP27;
        C641020OyP c641020OyP28;
        C641020OyP c641020OyP29;
        C641020OyP c641020OyP30;
        C641020OyP c641020OyP31;
        C641020OyP c641020OyP32;
        C641020OyP c641020OyP33;
        C641020OyP c641020OyP34;
        C641020OyP c641020OyP35;
        C641020OyP c641020OyP36;
        C641020OyP c641020OyP37;
        C641020OyP c641020OyP38;
        C641020OyP c641020OyP39;
        C641020OyP c641020OyP40;
        C641020OyP c641020OyP41;
        C641020OyP c641020OyP42;
        C641020OyP c641020OyP43;
        C641020OyP c641020OyP44;
        C641020OyP c641020OyP45;
        C641020OyP c641020OyP46;
        C0P34 c0p34;
        C642360P1j c642360P1jLIZ;
        C641020OyP c641020OyP47;
        C641020OyP c641020OyP48;
        C641020OyP c641020OyP49;
        C641020OyP c641020OyP50;
        C641020OyP c641020OyP51;
        C641020OyP c641020OyP52;
        C641020OyP c641020OyP53;
        C641020OyP c641020OyP54;
        Config.Env env;
        C641020OyP c641020OyP55;
        C641020OyP c641020OyP56;
        C641020OyP c641020OyP57;
        C641020OyP c641020OyP58;
        C641020OyP c641020OyP59;
        C641020OyP c641020OyP60;
        C641020OyP c641020OyP61;
        C641020OyP c641020OyP62;
        C641020OyP c641020OyP63;
        C641020OyP c641020OyP64;
        C641020OyP c641020OyP65;
        C641020OyP c641020OyP66;
        C641020OyP c641020OyP67;
        C641020OyP c641020OyP68;
        C641020OyP c641020OyP69;
        C641020OyP c641020OyP70;
        C641020OyP c641020OyP71;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(key, "key");
        c642360P1j = null;
        c642360P1j = null;
        c642360P1j = null;
        C642360P1j c642360P1j = null;
        Config.ChorusCharacter chorusCharacter = null;
        switch (key.hashCode()) {
            case -2119084034:
                if (key.equals("ignoreMixCheck")) {
                    if (c0p32 == null || (c641020OyP = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP.LJJLIIJ = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case -2094878551:
                if (key.equals("enableStartMixTimeOpt")) {
                    if (c0p32 == null || (c641020OyP71 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP71.LJJLIIIJL = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case -2069202087:
                if (key.equals("performanceProfile")) {
                    if (c0p32 == null || (c641020OyP70 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                    c641020OyP70.LJJIJL = ((Integer) obj).intValue();
                    return;
                }
                break;
            case -2040435292:
                if (key.equals("enableStackTraceLog")) {
                    if (c0p32 == null || (c641020OyP69 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP69.LJJLIIIJLJLI = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case -1969989498:
                if (key.equals("projectKey")) {
                    if (c0p32 == null || (c641020OyP68 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    c641020OyP68.LJ = (String) obj;
                    return;
                }
                break;
            case -1946449358:
                if (key.equals("needCheckClientMixerParams")) {
                    if (c0p32 == null || (c641020OyP67 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP67.LJJIJIL = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case -1557485044:
                if (key.equals("enableProcStatics")) {
                    if (c0p32 == null || (c641020OyP66 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP66.LJJLIIIIJ = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case -1511388316:
                if (key.equals("volumeCallbackInterval")) {
                    if (c0p32 == null || (c641020OyP65 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                    c641020OyP65.LJJ = ((Integer) obj).intValue();
                    return;
                }
                break;
            case -1508782504:
                if (key.equals("syncClientAudioMixLengthMs")) {
                    if (c0p32 == null || (c641020OyP64 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                    c641020OyP64.LJJLL = ((Integer) obj).intValue();
                    return;
                }
                break;
            case -1411026608:
                if (key.equals("needAutoPublishAudioOnJoinRoom")) {
                    if (c0p32 == null || (c641020OyP63 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP63.LJJJJL = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case -1401221158:
                if (key.equals("forceAlignTo16")) {
                    if (c0p32 == null || (c641020OyP62 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP62.LJIJI = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case -1334455722:
                if (key.equals("mixStreamType")) {
                    if (c0p32 == null || (c641020OyP61 = c0p32.LIZ) == null) {
                        return;
                    }
                    c641020OyP61.LJJIJIIJI = obj == MixStreamType.NONE ? Config.MixStreamType.NONE : obj == MixStreamType.SERVER_MIX ? Config.MixStreamType.SERVER_MIX : obj == MixStreamType.CLIENT_MIX ? Config.MixStreamType.CLIENT_MIX : obj == MixStreamType.RTC_CLIENT_MIX ? Config.MixStreamType.RTC_CLIENT_MIX : Config.MixStreamType.NONE;
                    return;
                }
                break;
            case -1268100561:
                if (key.equals("needSubRemoteVideoOnJoinRoom")) {
                    if (c0p32 == null || (c641020OyP60 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP60.LJJJJJL = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case -1194749222:
                if (key.equals("streamType")) {
                    if (c0p32 == null || (c641020OyP59 = c0p32.LIZ) == null) {
                        return;
                    }
                    c641020OyP59.LJIIIZ(obj == StreamType.VIDEO ? Config.Type.VIDEO : Config.Type.AUDIO);
                    return;
                }
                break;
            case -1178596066:
                if (key.equals("defaultAudioRoutetoSpeakerphone")) {
                    return;
                }
                break;
            case -1144858311:
                if (key.equals("enableRtcAudioDiagnosis")) {
                    if (c0p32 == null || (c641020OyP58 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP58.LJIJJ = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case -1125610714:
                if (key.equals("channelProfile")) {
                    if (c0p32 == null || (c641020OyP57 = c0p32.LIZ) == null) {
                        return;
                    }
                    c641020OyP57.LIZJ(obj == ChannelProfile.CHANNEL_PROFILE_COMMUNICATION ? Config.ChannelProfile.CHANNEL_PROFILE_COMMUNICATION : obj == ChannelProfile.CHANNEL_PROFILE_GAME ? Config.ChannelProfile.CHANNEL_PROFILE_GAME : obj == ChannelProfile.CHANNEL_PROFILE_LIVE_BROADCASTING ? Config.ChannelProfile.CHANNEL_PROFILE_LIVE_BROADCASTING : Config.ChannelProfile.CHANNEL_PROFILE_LIVE_BROADCASTING);
                    return;
                }
                break;
            case -1060428891:
                if (key.equals("samiArrayObjectOpt")) {
                    if (c0p32 == null || (c641020OyP56 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP56.LJIJJLI = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case -998186602:
                if (key.equals("enableSetupAudioPushStream")) {
                    if (c0p32 == null || (c641020OyP55 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP55.LJIIZILJ = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case -921096500:
                if (key.equals("rtcEnv")) {
                    if (c0p32 == null || (c641020OyP54 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.live.livelink.kmp.api.base.rtc.Env");
                    int i = C0P1G.LIZ[((Env) obj).ordinal()];
                    if (i == 1) {
                        env = Config.Env.ENV_PRODUCT;
                    } else if (i == 2) {
                        env = Config.Env.ENV_BOE;
                    } else {
                        if (i != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        env = Config.Env.ENV_TEST;
                    }
                    c641020OyP54.LJIIIIZZ(env);
                    return;
                }
                break;
            case -860862242:
                if (key.equals("rtcDeliverType")) {
                    if (c0p32 == null || (c641020OyP53 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                    c641020OyP53.LJJLIIIJJI = ((Integer) obj).intValue();
                    return;
                }
                break;
            case -744487376:
                if (key.equals("enableAudioOnStart")) {
                    if (c0p32 == null || (c641020OyP52 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP52.LJIILLIIL = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case -675943046:
                if (key.equals("optServerMixSwitch")) {
                    if (c0p32 == null || (c641020OyP51 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP51.LJL = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case -659221707:
                if (key.equals("renderViewType")) {
                    if (c0p32 == null || (c641020OyP50 = c0p32.LIZ) == null) {
                        return;
                    }
                    c641020OyP50.LJIIJJI(obj == ViewType.SURFACE_VIEW ? Config.ViewType.SURFACE_VIEW : Config.ViewType.TEXTURE_VIEW);
                    return;
                }
                break;
            case -642172399:
                if (key.equals("enableRemoteUserStatics")) {
                    if (c0p32 == null || (c641020OyP49 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP49.LJJLI = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case -631662954:
                if (key.equals("enableVad")) {
                    if (c0p32 == null || (c641020OyP48 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP48.LJJI = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case -542659933:
                if (key.equals("updateTalkSeiAB")) {
                    if (c0p32 == null || (c641020OyP47 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP47.LJJIIZ = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case -506106994:
                if (key.equals("mixerCallBack")) {
                    if (c0p32 == null || (c641020OyP46 = c0p32.LIZ) == null) {
                        return;
                    }
                    if ((obj instanceof C0P34) && (c0p34 = (C0P34) obj) != null && c0p32 != null && (c642360P1jLIZ = c0p32.LIZ()) != null) {
                        c642360P1jLIZ.LIZJ(c0p34);
                        c642360P1j = c642360P1jLIZ;
                    }
                    c641020OyP46.LJIILJJIL(c642360P1j);
                    return;
                }
                break;
            case -284604788:
                if (key.equals("enableMixInterceptor")) {
                    if (c0p32 == null || (c641020OyP45 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP45.LJLIIIL = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case -202008748:
                if (key.equals("videoFrameLogFrequencyControlSize")) {
                    if (c0p32 == null || (c641020OyP44 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                    c641020OyP44.LJJZ = ((Integer) obj).intValue();
                    return;
                }
                break;
            case -133114845:
                if (key.equals("chorusCharacter")) {
                    if (c0p32 == null || (c641020OyP43 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.live.livelink.kmp.api.extend.ChorusCharacter");
                    if (Intrinsics.areEqual(obj, C642810P3c.LIZIZ)) {
                        chorusCharacter = Config.ChorusCharacter.MAIN_SINGER;
                    } else if (Intrinsics.areEqual(obj, C642820P3d.LIZIZ)) {
                        chorusCharacter = Config.ChorusCharacter.NO_USE;
                    } else if (Intrinsics.areEqual(obj, C642800P3b.LIZIZ)) {
                        chorusCharacter = Config.ChorusCharacter.LISTEN_CHORUS;
                    } else if (Intrinsics.areEqual(obj, C642830P3e.LIZIZ)) {
                        chorusCharacter = Config.ChorusCharacter.OTHER_SINGER;
                    }
                    c641020OyP43.LJ(chorusCharacter);
                    return;
                }
                break;
            case -89488921:
                if (key.equals("updateTalkSeiInterval")) {
                    if (c0p32 == null || (c641020OyP42 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                    c641020OyP42.LJJIIJZLJL = ((Integer) obj).intValue();
                    return;
                }
                break;
            case -22871284:
                if (key.equals("enableByteBufferSEI")) {
                    if (c0p32 == null || (c641020OyP41 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP41.LJJIFFI = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case 93028124:
                if (key.equals("appId")) {
                    if (c0p32 == null || (c641020OyP40 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    c641020OyP40.LJII = (String) obj;
                    return;
                }
                break;
            case 108691659:
                if (key.equals("roiOn")) {
                    if (c0p32 == null || (c641020OyP39 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP39.LJIJ = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case 114928796:
                if (key.equals("stackTraceLogDepth")) {
                    if (c0p32 == null || (c641020OyP38 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                    c641020OyP38.LJJLIIIJLLLLLLLZ = ((Integer) obj).intValue();
                    return;
                }
                break;
            case 177644490:
                if (key.equals("needSubRemoteAudioOnJoinRoom")) {
                    if (c0p32 == null || (c641020OyP37 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP37.LJJJJJ = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case 321520672:
                if (key.equals("enableAudioOnBackground")) {
                    if (c0p32 == null || (c641020OyP36 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP36.LJIILL = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case 504058884:
                if (key.equals("videoQuality")) {
                    if (c0p32 == null || (c641020OyP35 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.live.livelink.kmp.api.base.video.VideoQuality");
                    C0P1X c0p1x = (C0P1X) obj;
                    c641020OyP35.LJIIJ(new C640880OyB(c0p1x.LIZ, c0p1x.LIZIZ, c0p1x.LIZJ, c0p1x.LIZLLL));
                    return;
                }
                break;
            case 559858478:
                if (key.equals("enableInteractConnectionStatics")) {
                    if (c0p32 == null || (c641020OyP34 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP34.LJJL = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case 572217057:
                if (key.equals("createClientStack")) {
                    if (c0p32 == null || (c641020OyP33 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    c641020OyP33.LJJJZ = (String) obj;
                    return;
                }
                break;
            case 609736328:
                if (key.equals("audioMetricDisableSceneList")) {
                    if (c0p32 == null || (c641020OyP32 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Int>");
                    c641020OyP32.LJIL = (List) obj;
                    return;
                }
                break;
            case 958662862:
                if (key.equals("rtcExtInfo")) {
                    if (c0p32 == null || (c641020OyP31 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    c641020OyP31.LIZLLL = (String) obj;
                    return;
                }
                break;
            case 1004215057:
                if (key.equals("mainChorusUid")) {
                    if (c0p32 == null || (c641020OyP30 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    c641020OyP30.LJJJJI = (String) obj;
                    return;
                }
                break;
            case 1029765547:
                if (key.equals("bizChannelId")) {
                    if (c0p32 == null || (c641020OyP29 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    c641020OyP29.LJJZZI = (String) obj;
                    return;
                }
                break;
            case 1077108597:
                if (key.equals("chorusOnlySendPts")) {
                    if (c0p32 == null || (c641020OyP28 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP28.LJJJJ = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case 1109191185:
                if (key.equals("deviceId")) {
                    if (c0p32 == null || (c641020OyP27 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    c641020OyP27.LJFF = (String) obj;
                    return;
                }
                break;
            case 1183026983:
                if (key.equals("appMinVersion")) {
                    if (c0p32 == null || (c641020OyP26 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    c641020OyP26.LJIIIZ = (String) obj;
                    return;
                }
                break;
            case 1287124693:
                if (key.equals("backgroundColor")) {
                    if (c0p32 == null || (c641020OyP25 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    c641020OyP25.LJJJLZIJ = (String) obj;
                    return;
                }
                break;
            case 1319820270:
                if (key.equals("targetPushStreamMode")) {
                    if (c0p32 == null || (c641020OyP24 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.bytertc.engine.live.MixedStreamPushMode");
                    c641020OyP24.LJJLJ = (MixedStreamPushMode) obj;
                    return;
                }
                break;
            case 1321137782:
                if (key.equals("rtcAbTestConfig")) {
                    if (c0p32 == null || (c641020OyP23 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    c641020OyP23.LJJLIIIJ = (String) obj;
                    return;
                }
                break;
            case 1331837177:
                if (key.equals("interactMode")) {
                    if (c0p32 == null || (c641020OyP22 = c0p32.LIZ) == null) {
                        return;
                    }
                    c641020OyP22.LJFF(obj == InteractMode.FM ? Config.InteractMode.FM : obj == InteractMode.PK ? Config.InteractMode.PK : obj == InteractMode.PK_CROSS ? Config.InteractMode.PK_CROSS : obj == InteractMode.KTV ? Config.InteractMode.KTV : obj == InteractMode.MVP ? Config.InteractMode.MVP : obj == InteractMode.EQUAL_TALK_ROOM ? Config.InteractMode.EQUAL_TALK_ROOM : obj == InteractMode.KTV_PRI ? Config.InteractMode.KTV_PRI : obj == InteractMode.KTV_CAMERA ? Config.InteractMode.KTV_CAMERA : obj == InteractMode.GAME_AUDIO ? Config.InteractMode.GAME_AUDIO : obj == InteractMode.NORMAL ? Config.InteractMode.NORMAL : obj == InteractMode.VIDEO_TALK_CAMERA ? Config.InteractMode.VIDEO_TALK_CAMERA : obj == InteractMode.VIDEO_TALK ? Config.InteractMode.VIDEO_TALK : obj == InteractMode.MULTI_ANCHOR ? Config.InteractMode.MULTI_ANCHOR : obj == InteractMode.SHARE_VIDEO ? Config.InteractMode.SHARE_VIDEO : obj == InteractMode.SHARE_VIDEO_PRI ? Config.InteractMode.SHARE_VIDEO_PRI : Config.InteractMode.NORMAL);
                    return;
                }
                break;
            case 1334229121:
                if (key.equals("seiVersion")) {
                    if (c0p32 == null || (c641020OyP21 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                    c641020OyP21.LJJJJZI = ((Integer) obj).intValue();
                    return;
                }
                break;
            case 1432422927:
                if (key.equals("needResetLayoutAfterInteract")) {
                    if (c0p32 == null || (c641020OyP20 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP20.LJJJ = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case 1484112759:
                if (key.equals("appVersion")) {
                    if (c0p32 == null || (c641020OyP19 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    c641020OyP19.LJIIIIZZ = (String) obj;
                    return;
                }
                break;
            case 1492770963:
                if (key.equals("enableVideoFrameMemOpt")) {
                    if (c0p32 == null || (c641020OyP18 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP18.LJJLIIIJJIZ = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case 1506946640:
                if (key.equals("singleViewMode")) {
                    if (c0p32 == null || (c641020OyP17 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP17.LJJIZ = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case 1564195625:
                if (key.equals("character")) {
                    if (c0p32 == null || (c641020OyP16 = c0p32.LIZ) == null) {
                        return;
                    }
                    c641020OyP16.LIZLLL(obj == Character.ANCHOR ? Config.Character.ANCHOR : Config.Character.GUEST);
                    return;
                }
                break;
            case 1601337969:
                if (key.equals("volumeThreshold")) {
                    if (c0p32 == null || (c641020OyP15 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                    c641020OyP15.LJJIIJ = ((Integer) obj).intValue();
                    return;
                }
                break;
            case 1655747562:
                if (key.equals("linkerSessionId")) {
                    if (c0p32 == null || (c641020OyP14 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    c641020OyP14.LJJJJZ = (String) obj;
                    return;
                }
                break;
            case 1685457437:
                if (key.equals("rtcClientMixUseOriginStream")) {
                    if (c0p32 == null || (c641020OyP13 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP13.LJJLIIIJILLIZJL = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case 1702091003:
                if (key.equals("businessId")) {
                    if (c0p32 == null || (c641020OyP12 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    c641020OyP12.LJJJI = (String) obj;
                    return;
                }
                break;
            case 1728544005:
                if (key.equals("enableMixStreamDropFrame")) {
                    if (c0p32 == null || (c641020OyP11 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP11.LJJJJLI = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case 1771005541:
                if (key.equals("EGLContext")) {
                    if (c0p32 == null || (c641020OyP10 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.opengl.EGLContext");
                    c641020OyP10.LIZJ = (EGLContext) obj;
                    return;
                }
                break;
            case 1803017249:
                if (key.equals("rtcSyncQueueLengthMs")) {
                    if (c0p32 == null || (c641020OyP9 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                    c641020OyP9.LJJLJLI = ((Integer) obj).intValue();
                    return;
                }
                break;
            case 1810552252:
                if (key.equals("enableSetPushStreamMode")) {
                    if (c0p32 == null || (c641020OyP8 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP8.LJJLIL = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case 1821334318:
                if (key.equals("mixStreamRtmpUrl")) {
                    if (c0p32 == null || (c641020OyP7 = c0p32.LIZ) == null) {
                        return;
                    }
                    c641020OyP7.LJIILIIL(obj instanceof String ? (String) obj : null);
                    return;
                }
                break;
            case 1871455138:
                if (key.equals("appChannel")) {
                    if (c0p32 == null || (c641020OyP6 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    c641020OyP6.LJI = (String) obj;
                    return;
                }
                break;
            case 1943907077:
                if (key.equals("isAutoSubscribeAudio")) {
                    if (c0p32 == null || (c641020OyP5 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP5.LJI("", ((Boolean) obj).booleanValue());
                    return;
                }
                break;
            case 1962943402:
                if (key.equals("isAutoSubscribeVideo")) {
                    if (c0p32 == null || (c641020OyP4 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP4.LJII(((Boolean) obj).booleanValue());
                    return;
                }
                break;
            case 2033629857:
                if (key.equals("isUserVisibleOnJoinRoom")) {
                    if (c0p32 == null || (c641020OyP3 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    c641020OyP3.LJJJJIZL = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case 2053083773:
                if (key.equals("logReportInterval")) {
                    if (c0p32 == null || (c641020OyP2 = c0p32.LIZ) == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                    c641020OyP2.LJJIIZI = ((Integer) obj).intValue();
                    return;
                }
                break;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPlatformConfigValue ");
        sb.append(key);
        sb.append(" not found");
        throw new UnsupportedOperationException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Object LIZ(C0P1M config, C0P32 c0p32, String key) {
        C641020OyP c641020OyP;
        C641020OyP c641020OyP2;
        C641020OyP c641020OyP3;
        C641020OyP c641020OyP4;
        C641020OyP c641020OyP5;
        C641020OyP c641020OyP6;
        C641020OyP c641020OyP7;
        C641020OyP c641020OyP8;
        C641020OyP c641020OyP9;
        C641020OyP c641020OyP10;
        C641020OyP c641020OyP11;
        C641020OyP c641020OyP12;
        C641020OyP c641020OyP13;
        Config.MixStreamType mixStreamType;
        C641020OyP c641020OyP14;
        C641020OyP c641020OyP15;
        C641020OyP c641020OyP16;
        C641020OyP c641020OyP17;
        C641020OyP c641020OyP18;
        Config.ChannelProfile channelProfile;
        C641020OyP c641020OyP19;
        C641020OyP c641020OyP20;
        C641020OyP c641020OyP21;
        Config.Env env;
        int i;
        C641020OyP c641020OyP22;
        C641020OyP c641020OyP23;
        C641020OyP c641020OyP24;
        C641020OyP c641020OyP25;
        C641020OyP c641020OyP26;
        C641020OyP c641020OyP27;
        C641020OyP c641020OyP28;
        C641020OyP c641020OyP29;
        InterfaceC641520OzD interfaceC641520OzD;
        C641020OyP c641020OyP30;
        C641020OyP c641020OyP31;
        C641020OyP c641020OyP32;
        Config.ChorusCharacter chorusCharacter;
        C641020OyP c641020OyP33;
        C641020OyP c641020OyP34;
        C641020OyP c641020OyP35;
        C641020OyP c641020OyP36;
        C641020OyP c641020OyP37;
        C641020OyP c641020OyP38;
        C641020OyP c641020OyP39;
        C641020OyP c641020OyP40;
        C640880OyB c640880OyB;
        C641020OyP c641020OyP41;
        C641020OyP c641020OyP42;
        C641020OyP c641020OyP43;
        C641020OyP c641020OyP44;
        C641020OyP c641020OyP45;
        C641020OyP c641020OyP46;
        C641020OyP c641020OyP47;
        C641020OyP c641020OyP48;
        C641020OyP c641020OyP49;
        C641020OyP c641020OyP50;
        C641020OyP c641020OyP51;
        C641020OyP c641020OyP52;
        C641020OyP c641020OyP53;
        C641020OyP c641020OyP54;
        Config.InteractMode interactMode;
        C641020OyP c641020OyP55;
        C641020OyP c641020OyP56;
        C641020OyP c641020OyP57;
        C641020OyP c641020OyP58;
        C641020OyP c641020OyP59;
        C641020OyP c641020OyP60;
        C641020OyP c641020OyP61;
        C641020OyP c641020OyP62;
        C641020OyP c641020OyP63;
        C641020OyP c641020OyP64;
        C641020OyP c641020OyP65;
        C641020OyP c641020OyP66;
        C641020OyP c641020OyP67;
        C641020OyP c641020OyP68;
        C641020OyP c641020OyP69;
        C641020OyP c641020OyP70;
        C641020OyP c641020OyP71;
        C641020OyP c641020OyP72;
        C641020OyP c641020OyP73;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(key, "key");
        Enum r1 = null;
        switch (key.hashCode()) {
            case -2119084034:
                if (key.equals("ignoreMixCheck")) {
                    if (c0p32 == null || (c641020OyP2 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP2.LJJLIIJ);
                }
                break;
            case -2094878551:
                if (key.equals("enableStartMixTimeOpt")) {
                    if (c0p32 == null || (c641020OyP3 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP3.LJJLIIIJL);
                }
                break;
            case -2069202087:
                if (key.equals("performanceProfile")) {
                    if (c0p32 == null || (c641020OyP4 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Integer.valueOf(c641020OyP4.LJJIJL);
                }
                break;
            case -2040435292:
                if (key.equals("enableStackTraceLog")) {
                    if (c0p32 == null || (c641020OyP5 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP5.LJJLIIIJLJLI);
                }
                break;
            case -1969989498:
                if (key.equals("projectKey")) {
                    if (c0p32 == null || (c641020OyP6 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return c641020OyP6.LJ;
                }
                break;
            case -1946449358:
                if (key.equals("needCheckClientMixerParams")) {
                    if (c0p32 == null || (c641020OyP7 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP7.LJJIJIL);
                }
                break;
            case -1557485044:
                if (key.equals("enableProcStatics")) {
                    if (c0p32 == null || (c641020OyP8 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP8.LJJLIIIIJ);
                }
                break;
            case -1511388316:
                if (key.equals("volumeCallbackInterval")) {
                    if (c0p32 == null || (c641020OyP9 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Integer.valueOf(c641020OyP9.LJJ);
                }
                break;
            case -1508782504:
                if (key.equals("syncClientAudioMixLengthMs")) {
                    if (c0p32 == null || (c641020OyP10 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Integer.valueOf(c641020OyP10.LJJLL);
                }
                break;
            case -1411026608:
                if (key.equals("needAutoPublishAudioOnJoinRoom")) {
                    if (c0p32 == null || (c641020OyP11 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP11.LJJJJL);
                }
                break;
            case -1401221158:
                if (key.equals("forceAlignTo16")) {
                    if (c0p32 == null || (c641020OyP12 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP12.LJIJI);
                }
                break;
            case -1334455722:
                if (key.equals("mixStreamType")) {
                    if (c0p32 == null || (c641020OyP13 = c0p32.LIZ) == null || (mixStreamType = c641020OyP13.LJJIJIIJI) == null) {
                        return null;
                    }
                    int i2 = C0P1G.LIZJ[mixStreamType.ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    return null;
                                }
                                return MixStreamType.RTC_CLIENT_MIX;
                            }
                            return MixStreamType.CLIENT_MIX;
                        }
                        return MixStreamType.SERVER_MIX;
                    }
                    return MixStreamType.NONE;
                }
                break;
            case -1268100561:
                if (key.equals("needSubRemoteVideoOnJoinRoom")) {
                    if (c0p32 == null || (c641020OyP14 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP14.LJJJJJL);
                }
                break;
            case -1194749222:
                if (key.equals("streamType")) {
                    if (c0p32 != null && (c641020OyP15 = c0p32.LIZ) != null) {
                        r1 = c641020OyP15.LJIIJ;
                    }
                    if (r1 == Config.Type.VIDEO) {
                        return StreamType.VIDEO;
                    }
                    return StreamType.AUDIO;
                }
                break;
            case -1178596066:
                if (key.equals("defaultAudioRoutetoSpeakerphone")) {
                    if (c0p32 == null || (c641020OyP16 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP16.LJJIJLIJ);
                }
                break;
            case -1144858311:
                if (key.equals("enableRtcAudioDiagnosis")) {
                    if (c0p32 == null || (c641020OyP17 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP17.LJIJJ);
                }
                break;
            case -1125610714:
                if (key.equals("channelProfile")) {
                    if (c0p32 == null || (c641020OyP18 = c0p32.LIZ) == null || (channelProfile = c641020OyP18.LJJIJIIJIL) == null) {
                        return null;
                    }
                    int i3 = C0P1G.LIZLLL[channelProfile.ordinal()];
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                return null;
                            }
                            return ChannelProfile.CHANNEL_PROFILE_LIVE_BROADCASTING;
                        }
                        return ChannelProfile.CHANNEL_PROFILE_GAME;
                    }
                    return ChannelProfile.CHANNEL_PROFILE_COMMUNICATION;
                }
                break;
            case -1060428891:
                if (key.equals("samiArrayObjectOpt")) {
                    if (c0p32 == null || (c641020OyP19 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP19.LJIJJLI);
                }
                break;
            case -998186602:
                if (key.equals("enableSetupAudioPushStream")) {
                    if (c0p32 == null || (c641020OyP20 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP20.LJIIZILJ);
                }
                break;
            case -921096500:
                if (key.equals("rtcEnv")) {
                    if (c0p32 != null && (c641020OyP21 = c0p32.LIZ) != null && (env = c641020OyP21.LJJIL) != null && (i = C0P1G.LJ[env.ordinal()]) != -1) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    return Env.ENV_PRODUCT;
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                            return Env.ENV_TEST;
                        }
                        return Env.ENV_BOE;
                    }
                    return Env.ENV_PRODUCT;
                }
                break;
            case -860862242:
                if (key.equals("rtcDeliverType")) {
                    if (c0p32 == null || (c641020OyP22 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Integer.valueOf(c641020OyP22.LJJLIIIJJI);
                }
                break;
            case -744487376:
                if (key.equals("enableAudioOnStart")) {
                    if (c0p32 == null || (c641020OyP23 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP23.LJIILLIIL);
                }
                break;
            case -675943046:
                if (key.equals("optServerMixSwitch")) {
                    if (c0p32 == null || (c641020OyP24 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP24.LJL);
                }
                break;
            case -659221707:
                if (key.equals("renderViewType")) {
                    if (c0p32 != null && (c641020OyP25 = c0p32.LIZ) != null) {
                        r1 = c641020OyP25.LJIIL;
                    }
                    if (r1 == Config.ViewType.SURFACE_VIEW) {
                        return ViewType.SURFACE_VIEW;
                    }
                    return ViewType.TEXTURE_VIEW;
                }
                break;
            case -642172399:
                if (key.equals("enableRemoteUserStatics")) {
                    if (c0p32 == null || (c641020OyP26 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP26.LJJLI);
                }
                break;
            case -631662954:
                if (key.equals("enableVad")) {
                    if (c0p32 == null || (c641020OyP27 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP27.LJJI);
                }
                break;
            case -542659933:
                if (key.equals("updateTalkSeiAB")) {
                    if (c0p32 == null || (c641020OyP28 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP28.LJJIIZ);
                }
                break;
            case -506106994:
                if (key.equals("mixerCallBack")) {
                    if (c0p32 == null || (c641020OyP29 = c0p32.LIZ) == null || (interfaceC641520OzD = c641020OyP29.LJJJLL) == null) {
                        return null;
                    }
                    C642350P1i c642350P1i = c0p32.LIZJ;
                    c642350P1i.getClass();
                    c642350P1i.LIZ = interfaceC641520OzD;
                    return c642350P1i;
                }
                break;
            case -284604788:
                if (key.equals("enableMixInterceptor")) {
                    if (c0p32 == null || (c641020OyP30 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP30.LJLIIIL);
                }
                break;
            case -202008748:
                if (key.equals("videoFrameLogFrequencyControlSize")) {
                    if (c0p32 == null || (c641020OyP31 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Integer.valueOf(c641020OyP31.LJJZ);
                }
                break;
            case -133114845:
                if (key.equals("chorusCharacter")) {
                    if (c0p32 == null || (c641020OyP32 = c0p32.LIZ) == null || (chorusCharacter = c641020OyP32.LJJJIL) == null) {
                        return null;
                    }
                    int i4 = C0P1G.LJFF[chorusCharacter.ordinal()];
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 != 3) {
                                if (i4 != 4) {
                                    return null;
                                }
                                return C642830P3e.LIZIZ;
                            }
                            return C642820P3d.LIZIZ;
                        }
                        return C642800P3b.LIZIZ;
                    }
                    return C642810P3c.LIZIZ;
                }
                break;
            case -89488921:
                if (key.equals("updateTalkSeiInterval")) {
                    if (c0p32 == null || (c641020OyP33 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Integer.valueOf(c641020OyP33.LJJIIJZLJL);
                }
                break;
            case -22871284:
                if (key.equals("enableByteBufferSEI")) {
                    if (c0p32 == null || (c641020OyP34 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP34.LJJIFFI);
                }
                break;
            case 93028124:
                if (key.equals("appId")) {
                    if (c0p32 == null || (c641020OyP35 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return c641020OyP35.LJII;
                }
                break;
            case 108691659:
                if (key.equals("roiOn")) {
                    if (c0p32 == null || (c641020OyP36 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP36.LJIJ);
                }
                break;
            case 114928796:
                if (key.equals("stackTraceLogDepth")) {
                    if (c0p32 == null || (c641020OyP37 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Integer.valueOf(c641020OyP37.LJJLIIIJLLLLLLLZ);
                }
                break;
            case 177644490:
                if (key.equals("needSubRemoteAudioOnJoinRoom")) {
                    if (c0p32 == null || (c641020OyP38 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP38.LJJJJJ);
                }
                break;
            case 321520672:
                if (key.equals("enableAudioOnBackground")) {
                    if (c0p32 == null || (c641020OyP39 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP39.LJIILL);
                }
                break;
            case 504058884:
                if (key.equals("videoQuality")) {
                    if (c0p32 == null || (c641020OyP40 = c0p32.LIZ) == null || (c640880OyB = c641020OyP40.LJIILIIL) == null) {
                        return null;
                    }
                    return new C0P1X(c640880OyB.LIZ, c640880OyB.LIZIZ, c640880OyB.LJ, c640880OyB.LJFF);
                }
                break;
            case 559858478:
                if (key.equals("enableInteractConnectionStatics")) {
                    if (c0p32 == null || (c641020OyP41 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP41.LJJL);
                }
                break;
            case 572217057:
                if (key.equals("createClientStack")) {
                    if (c0p32 == null || (c641020OyP42 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return c641020OyP42.LJJJZ;
                }
                break;
            case 609736328:
                if (key.equals("audioMetricDisableSceneList")) {
                    if (c0p32 == null || (c641020OyP43 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return c641020OyP43.LJIL;
                }
                break;
            case 951530927:
                if (key.equals("context")) {
                    if (c0p32 == null || (c641020OyP44 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return c641020OyP44.LIZIZ;
                }
                break;
            case 958662862:
                if (key.equals("rtcExtInfo")) {
                    if (c0p32 == null || (c641020OyP45 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return c641020OyP45.LIZLLL;
                }
                break;
            case 1004215057:
                if (key.equals("mainChorusUid")) {
                    if (c0p32 == null || (c641020OyP46 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return c641020OyP46.LJJJJI;
                }
                break;
            case 1029765547:
                if (key.equals("bizChannelId")) {
                    if (c0p32 == null || (c641020OyP47 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return c641020OyP47.LJJZZI;
                }
                break;
            case 1077108597:
                if (key.equals("chorusOnlySendPts")) {
                    if (c0p32 == null || (c641020OyP48 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP48.LJJJJ);
                }
                break;
            case 1109191185:
                if (key.equals("deviceId")) {
                    if (c0p32 == null || (c641020OyP49 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return c641020OyP49.LJFF;
                }
                break;
            case 1183026983:
                if (key.equals("appMinVersion")) {
                    if (c0p32 == null || (c641020OyP50 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return c641020OyP50.LJIIIZ;
                }
                break;
            case 1287124693:
                if (key.equals("backgroundColor")) {
                    if (c0p32 == null || (c641020OyP51 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return c641020OyP51.LJJJLZIJ;
                }
                break;
            case 1319820270:
                if (key.equals("targetPushStreamMode")) {
                    if (c0p32 == null || (c641020OyP52 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return c641020OyP52.LJJLJ;
                }
                break;
            case 1321137782:
                if (key.equals("rtcAbTestConfig")) {
                    if (c0p32 == null || (c641020OyP53 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return c641020OyP53.LJJLIIIJ;
                }
                break;
            case 1331837177:
                if (key.equals("interactMode")) {
                    if (c0p32 == null || (c641020OyP54 = c0p32.LIZ) == null || (interactMode = c641020OyP54.LJIILJJIL) == null) {
                        return null;
                    }
                    switch (C0P1G.LIZIZ[interactMode.ordinal()]) {
                        case 1:
                            return InteractMode.FM;
                        case 2:
                            return InteractMode.PK;
                        case 3:
                            return InteractMode.PK_CROSS;
                        case 4:
                            return InteractMode.KTV;
                        case 5:
                            return InteractMode.MVP;
                        case 6:
                            return InteractMode.EQUAL_TALK_ROOM;
                        case 7:
                            return InteractMode.KTV_PRI;
                        case 8:
                            return InteractMode.KTV_CAMERA;
                        case 9:
                            return InteractMode.GAME_AUDIO;
                        case 10:
                            return InteractMode.NORMAL;
                        case 11:
                            return InteractMode.VIDEO_TALK_CAMERA;
                        case 12:
                            return InteractMode.VIDEO_TALK;
                        case 13:
                            return InteractMode.MULTI_ANCHOR;
                        case 14:
                            return InteractMode.SHARE_VIDEO;
                        case 15:
                            return InteractMode.SHARE_VIDEO_PRI;
                        default:
                            return null;
                    }
                }
                break;
            case 1334229121:
                if (key.equals("seiVersion")) {
                    if (c0p32 == null || (c641020OyP55 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Integer.valueOf(c641020OyP55.LJJJJZI);
                }
                break;
            case 1432422927:
                if (key.equals("needResetLayoutAfterInteract")) {
                    if (c0p32 == null || (c641020OyP56 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP56.LJJJ);
                }
                break;
            case 1484112759:
                if (key.equals("appVersion")) {
                    if (c0p32 == null || (c641020OyP57 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return c641020OyP57.LJIIIIZZ;
                }
                break;
            case 1492770963:
                if (key.equals("enableVideoFrameMemOpt")) {
                    if (c0p32 == null || (c641020OyP58 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP58.LJJLIIIJJIZ);
                }
                break;
            case 1506946640:
                if (key.equals("singleViewMode")) {
                    if (c0p32 == null || (c641020OyP59 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP59.LJJIZ);
                }
                break;
            case 1564195625:
                if (key.equals("character")) {
                    if (c0p32 != null && (c641020OyP60 = c0p32.LIZ) != null) {
                        r1 = c641020OyP60.LJIIJJI;
                    }
                    if (r1 == Config.Character.ANCHOR) {
                        return Character.ANCHOR;
                    }
                    return Character.GUEST;
                }
                break;
            case 1601337969:
                if (key.equals("volumeThreshold")) {
                    if (c0p32 == null || (c641020OyP61 = c0p32.LIZ) == null) {
                        return null;
                    }
                    int i5 = c641020OyP61.LJJIIJ;
                    if (i5 <= 0) {
                        i5 = 30;
                    }
                    return Integer.valueOf(i5);
                }
                break;
            case 1655747562:
                if (key.equals("linkerSessionId")) {
                    if (c0p32 == null || (c641020OyP62 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return c641020OyP62.LJJJJZ;
                }
                break;
            case 1685457437:
                if (key.equals("rtcClientMixUseOriginStream")) {
                    if (c0p32 == null || (c641020OyP63 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP63.LJJLIIIJILLIZJL);
                }
                break;
            case 1702091003:
                if (key.equals("businessId")) {
                    if (c0p32 == null || (c641020OyP64 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return c641020OyP64.LJJJI;
                }
                break;
            case 1728544005:
                if (key.equals("enableMixStreamDropFrame")) {
                    if (c0p32 == null || (c641020OyP65 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP65.LJJJJLI);
                }
                break;
            case 1771005541:
                if (key.equals("EGLContext")) {
                    if (c0p32 == null || (c641020OyP66 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return c641020OyP66.LIZJ;
                }
                break;
            case 1803017249:
                if (key.equals("rtcSyncQueueLengthMs")) {
                    if (c0p32 == null || (c641020OyP67 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Integer.valueOf(c641020OyP67.LJJLJLI);
                }
                break;
            case 1810552252:
                if (key.equals("enableSetPushStreamMode")) {
                    if (c0p32 == null || (c641020OyP68 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP68.LJJLIL);
                }
                break;
            case 1821334318:
                if (key.equals("mixStreamRtmpUrl")) {
                    if (c0p32 == null || (c641020OyP69 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return c641020OyP69.LJJJLIIL;
                }
                break;
            case 1871455138:
                if (key.equals("appChannel")) {
                    if (c0p32 == null || (c641020OyP70 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return c641020OyP70.LJI;
                }
                break;
            case 1943907077:
                if (key.equals("isAutoSubscribeAudio")) {
                    if (c0p32 == null || (c641020OyP71 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP71.LJJII);
                }
                break;
            case 1962943402:
                if (key.equals("isAutoSubscribeVideo")) {
                    if (c0p32 == null || (c641020OyP72 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP72.LJJIII);
                }
                break;
            case 2033629857:
                if (key.equals("isUserVisibleOnJoinRoom")) {
                    if (c0p32 == null || (c641020OyP73 = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Boolean.valueOf(c641020OyP73.LJJJJIZL);
                }
                break;
            case 2053083773:
                if (key.equals("logReportInterval")) {
                    if (c0p32 == null || (c641020OyP = c0p32.LIZ) == null) {
                        return null;
                    }
                    return Integer.valueOf(c641020OyP.LJJIIZI);
                }
                break;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPlatformConfigValue ");
        sb.append(key);
        sb.append(" not found");
        throw new UnsupportedOperationException(StringBuilderCache.release(sb));
    }
}
