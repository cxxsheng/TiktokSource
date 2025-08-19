package X;

import O.O;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.byted.cast.linkcommon.cybergarage.upnp.UPnP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.abrmodule.DefaultABRModule;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.texturerender.TextureRenderConfig;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttm.player.TTPlayerConfiger;
import com.ss.ttvideoengine.EngineGlobalConfig;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0ILy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C469350ILy implements InterfaceC2378251Hwa {
    public final WeakReference<C468760IJr> LIZ;
    public final WeakReference<InterfaceC469340ILx> LIZIZ;

    @Override // X.InterfaceC2378251Hwa
    public final Map LIZJ() {
        C0IM4 c0im4;
        C468760IJr c468760IJr = this.LIZ.get();
        if (c468760IJr == null || (c0im4 = c468760IJr.o7) == null) {
            return null;
        }
        return c0im4.LIZ();
    }

    @Override // X.InterfaceC2378251Hwa
    public final ArrayList LIZLLL() {
        C0IM4 c0im4;
        C468760IJr c468760IJr = this.LIZ.get();
        if (c468760IJr != null && (c0im4 = c468760IJr.o7) != null) {
            c0im4.getInfo();
            return null;
        }
        return null;
    }

    @Override // X.InterfaceC2378251Hwa
    public final String LJII() {
        C468760IJr c468760IJr = this.LIZ.get();
        InterfaceC469340ILx interfaceC469340ILx = this.LIZIZ.get();
        if (c468760IJr != null && c468760IJr.LIZIZ(BalanceExecutionNormalLow.ID, c468760IJr.L8) != 0 && interfaceC469340ILx != null) {
            return interfaceC469340ILx.LIZLLL(c468760IJr.o3.LJJIFFI);
        }
        return null;
    }

    @Override // X.InterfaceC2378251Hwa
    public final Map<String, Long> LJFF() {
        MediaPlayer mediaPlayer;
        C468760IJr c468760IJr = this.LIZ.get();
        if (c468760IJr == null || (mediaPlayer = c468760IJr.e) == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("vds", Long.valueOf(mediaPlayer.getLongOption(45, 0L)));
        map.put("vps", Long.valueOf(mediaPlayer.getLongOption(46, 0L)));
        map.put("download_speed", Long.valueOf(mediaPlayer.getLongOption(63, -1L)));
        map.put("vlen", Long.valueOf(mediaPlayer.getLongOption(72, -1L)));
        map.put("alen", Long.valueOf(mediaPlayer.getLongOption(73, -1L)));
        map.put("vDecLen", Long.valueOf(mediaPlayer.getLongOption(602, -1L)));
        map.put("aDecLen", Long.valueOf(mediaPlayer.getLongOption(603, -1L)));
        map.put("vBaseLen", Long.valueOf(mediaPlayer.getLongOption(604, -1L)));
        map.put("aBaseLen", Long.valueOf(mediaPlayer.getLongOption(605, -1L)));
        map.put("avGap", Long.valueOf(mediaPlayer.getLongOption(606, -1L)));
        map.put("single_vds", Long.valueOf(mediaPlayer.getLongOption(145, 0L)));
        map.put("accu_vds", Long.valueOf(mediaPlayer.getLongOption(476, 0L)));
        return map;
    }

    @Override // X.InterfaceC2378251Hwa
    public final Map<String, String> LJI() {
        C468760IJr c468760IJr = this.LIZ.get();
        if (c468760IJr == null) {
            return null;
        }
        HashMap map = new HashMap();
        String value = TTPlayerConfiger.getValue(14, "");
        int i = c468760IJr.g;
        if (i != 0 && i != 1) {
            if (i == 2) {
                map.put("sv", "5.6");
                map.put("pv", "1.0");
                map.put("pc", "0");
                map.put("sdk_version", "1.10.174.1");
            } else if (i == 5) {
                map.put("sv", "5.6");
                map.put("pv", "5.0");
                map.put("pc", "5");
                map.put("sdk_version", "1.10.174.1");
            } else {
                map.put("sv", "5.6");
                map.put("pv", "4.0");
                map.put("pc", value);
                map.put("sdk_version", "1.10.174.1");
            }
        } else {
            map.put("sv", "5.6");
            MediaPlayer mediaPlayer = c468760IJr.e;
            if (mediaPlayer != null) {
                String stringOption = mediaPlayer.getStringOption(1095);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.i(AbstractC468780IJt.LJFF(c468760IJr), O.C("playerLibName:", stringOption));
                }
                if ("ttmplayerbeta" == stringOption) {
                    map.put("pv", "3.0-beta");
                } else if ("ttmplayerpgo" == stringOption) {
                    map.put("pv", "3.0-pgo");
                } else {
                    map.put("pv", UPnP.VERSION);
                }
            } else {
                map.put("pv", UPnP.VERSION);
            }
            map.put("pc", value);
            map.put("sdk_version", "1.10.174.1");
        }
        map.put("trv", TextureRenderConfig.getValue(24));
        try {
            map.put("ffv", (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.ttffmpeg.FFmpegLibLoaderWrapper").getMethod("getFFmpegVersion", new Class[0]), null, new Object[0]));
            return map;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.ttv8", "vei", "java/lang/Throwable", ProfileManager.VERSION);
            TTVideoEngineLog.w(AbstractC468780IJt.LJFF(c468760IJr), O.C("get ffmpeg version error: ", th.toString()));
            return map;
        }
    }

    @Override // X.InterfaceC2378251Hwa
    public final float LJIIIIZZ(int i) {
        MediaPlayer mediaPlayer;
        C468760IJr c468760IJr = this.LIZ.get();
        if (c468760IJr == null || (mediaPlayer = c468760IJr.e) == null) {
            return -1.0f;
        }
        if (i != 82) {
            if (i != 83) {
                return -1.0f;
            }
            return mediaPlayer.getFloatOption(150, -1.0f);
        }
        return mediaPlayer.getFloatOption(151, -1.0f);
    }

    @Override // X.InterfaceC2378251Hwa
    public final long LIZIZ(int i) {
        C468760IJr c468760IJr = this.LIZ.get();
        if (c468760IJr == null) {
            return -1L;
        }
        if (i != 95) {
            MediaPlayer mediaPlayer = c468760IJr.e;
            if (mediaPlayer == null) {
                return -1L;
            }
            if (i != 91) {
                if (i != 92) {
                    if (i != 137) {
                        if (i != 138) {
                            if (i != 140) {
                                if (i != 141) {
                                    if (i != 7) {
                                        if (i != 45) {
                                            if (i != 66) {
                                                if (i != 68) {
                                                    if (i != 75) {
                                                        if (i != 96) {
                                                            if (i != 112) {
                                                                int i2 = -1;
                                                                if (i != 144) {
                                                                    if (i != 149) {
                                                                        if (i != 150) {
                                                                            if (i != 152) {
                                                                                if (i != 153) {
                                                                                    if (i != 160) {
                                                                                        if (i != 161) {
                                                                                            switch (i) {
                                                                                                case 10:
                                                                                                    break;
                                                                                                case 11:
                                                                                                    break;
                                                                                                case 12:
                                                                                                    break;
                                                                                                case 13:
                                                                                                    break;
                                                                                                case 14:
                                                                                                    break;
                                                                                                case 15:
                                                                                                    break;
                                                                                                case 16:
                                                                                                    break;
                                                                                                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                                                                                    break;
                                                                                                case 18:
                                                                                                    break;
                                                                                                case 19:
                                                                                                    break;
                                                                                                default:
                                                                                                    switch (i) {
                                                                                                        case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                                                                                                            break;
                                                                                                        case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                                                                                                            break;
                                                                                                        case 40:
                                                                                                            break;
                                                                                                        case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                                                                                                            break;
                                                                                                        default:
                                                                                                            switch (i) {
                                                                                                                case 51:
                                                                                                                    break;
                                                                                                                case 52:
                                                                                                                    break;
                                                                                                                case 53:
                                                                                                                    break;
                                                                                                                case 54:
                                                                                                                    break;
                                                                                                                default:
                                                                                                                    switch (i) {
                                                                                                                        case 56:
                                                                                                                            break;
                                                                                                                        case 57:
                                                                                                                            break;
                                                                                                                        case 58:
                                                                                                                            break;
                                                                                                                        default:
                                                                                                                            switch (i) {
                                                                                                                                case 70:
                                                                                                                                    break;
                                                                                                                                case 71:
                                                                                                                                    break;
                                                                                                                                case 72:
                                                                                                                                    break;
                                                                                                                                case 73:
                                                                                                                                    break;
                                                                                                                                default:
                                                                                                                                    switch (i) {
                                                                                                                                        case 104:
                                                                                                                                            break;
                                                                                                                                        case 105:
                                                                                                                                            break;
                                                                                                                                        case 106:
                                                                                                                                            break;
                                                                                                                                        case 107:
                                                                                                                                            break;
                                                                                                                                        case 108:
                                                                                                                                            break;
                                                                                                                                        default:
                                                                                                                                            switch (i) {
                                                                                                                                            }
                                                                                                                                    }
                                                                                                                            }
                                                                                                                    }
                                                                                                            }
                                                                                                    }
                                                                                            }
                                                                                            return -1L;
                                                                                        }
                                                                                        return mediaPlayer.getLongOption(4018, -1L);
                                                                                    }
                                                                                    return mediaPlayer.getLongOption(4019, -1L);
                                                                                }
                                                                                return mediaPlayer.getLongOption(1353, -1L);
                                                                            }
                                                                            return mediaPlayer.getLongOption(1352, -1L);
                                                                        }
                                                                        return mediaPlayer.getLongOption(759, -1L);
                                                                    }
                                                                    if (c468760IJr.LIZIZ(742, c468760IJr.pa) != 0) {
                                                                        i2 = -3;
                                                                    }
                                                                    return mediaPlayer.getLongOption(757, i2);
                                                                }
                                                                if (c468760IJr.LIZIZ(742, c468760IJr.pa) != 0) {
                                                                    i2 = -2;
                                                                }
                                                                return mediaPlayer.getLongOption(757, i2);
                                                            }
                                                            return c468760IJr.ra;
                                                        }
                                                        return mediaPlayer.getLongOption(526, -1L);
                                                    }
                                                    return mediaPlayer.getLongOption(171, -1L);
                                                }
                                                return mediaPlayer.getLongOption(72, -1L);
                                            }
                                            return mediaPlayer.getLongOption(517, -1L);
                                        }
                                        return mediaPlayer.getLongOption(152, -1L);
                                    }
                                    return mediaPlayer.getLongOption(68, -1L);
                                }
                                return mediaPlayer.getLongOption(753, -1L);
                            }
                            return mediaPlayer.getLongOption(752, -1L);
                        }
                        return mediaPlayer.getLongOption(856, -1L);
                    }
                    return mediaPlayer.getLongOption(1801, -1L);
                }
                return c468760IJr.G7;
            }
            return c468760IJr.x1;
        }
        C0IM4 c0im4 = c468760IJr.o7;
        if (c0im4 == null) {
            return -1L;
        }
        c0im4.getInfo();
        return -1L;
    }

    @Override // X.InterfaceC2378251Hwa
    public final String LJ(int i) throws IOException {
        MediaPlayer mediaPlayer;
        C468760IJr c468760IJr = this.LIZ.get();
        InterfaceC469340ILx interfaceC469340ILx = this.LIZIZ.get();
        String str = "";
        if (c468760IJr == null) {
            return "";
        }
        String str2 = "unknown_codec";
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                if (i != 110) {
                                    if (i != 111) {
                                        switch (i) {
                                            case 29:
                                                C0IKU c0iku = c468760IJr.y;
                                                if (!c0iku.LIZ()) {
                                                    return null;
                                                }
                                                return ((C0ILL) c0iku).LJIIJJI;
                                            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                                                return interfaceC469340ILx.getStringValue();
                                            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                                                C2378381Hwn c2378381Hwn = c468760IJr.s7;
                                                if (c2378381Hwn == null) {
                                                    return "";
                                                }
                                                return c2378381Hwn.LJJLIIIJ;
                                            case 55:
                                                MediaPlayer mediaPlayer2 = c468760IJr.e;
                                                if (mediaPlayer2 != null) {
                                                    return mediaPlayer2.getStringOption(609);
                                                }
                                            case 65:
                                                MediaPlayer mediaPlayer3 = c468760IJr.e;
                                                if (mediaPlayer3 != null) {
                                                    return mediaPlayer3.getStringOption(516);
                                                }
                                            case 76:
                                                VideoInfo videoInfoLIZ = C469000IKp.LIZ(c468760IJr.y);
                                                if (videoInfoLIZ == null) {
                                                    return "";
                                                }
                                                return videoInfoLIZ.getValueStr(7);
                                            case 78:
                                                MediaPlayer mediaPlayer4 = c468760IJr.e;
                                                if (mediaPlayer4 != null) {
                                                    return mediaPlayer4.getStringOption(825);
                                                }
                                            case 80:
                                                MediaPlayer mediaPlayer5 = c468760IJr.e;
                                                if (mediaPlayer5 != null) {
                                                    return mediaPlayer5.getStringOption(824);
                                                }
                                            case 102:
                                                return c468760IJr.Hb;
                                            case 139:
                                                if (c468760IJr.LIZIZ(1402, c468760IJr.cg ? 1 : 0) != 1) {
                                                    return null;
                                                }
                                                String str3 = c468760IJr.y.LIZ;
                                                String groupId = interfaceC469340ILx.getGroupId();
                                                if (!TextUtils.isEmpty(groupId)) {
                                                    str3 = groupId;
                                                }
                                                return interfaceC469340ILx.LJIIJ(str3);
                                            case 143:
                                                if (c468760IJr.LIZIZ(1215, c468760IJr.Fe) != 1 || (mediaPlayer = c468760IJr.e) == null) {
                                                    return "";
                                                }
                                                return mediaPlayer.getStringOption(755);
                                            case 146:
                                                MediaPlayer mediaPlayer6 = c468760IJr.e;
                                                if (mediaPlayer6 != null) {
                                                    String stringOption = mediaPlayer6.getStringOption(479);
                                                    if (!TextUtils.isEmpty(stringOption)) {
                                                        str2 = stringOption;
                                                    }
                                                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                                        TTVideoEngineLog.i(AbstractC468780IJt.LJFF(c468760IJr), O.C("audio codec: ", str2));
                                                    }
                                                    return str2;
                                                }
                                            case 151:
                                                MediaPlayer mediaPlayer7 = c468760IJr.e;
                                                if (mediaPlayer7 != null) {
                                                    return mediaPlayer7.getStringOption(481);
                                                }
                                            case 157:
                                                MediaPlayer mediaPlayer8 = c468760IJr.e;
                                                if (mediaPlayer8 != null) {
                                                    return mediaPlayer8.getStringOption(848);
                                                }
                                            case 162:
                                                MediaPlayer mediaPlayer9 = c468760IJr.e;
                                                if (mediaPlayer9 != null) {
                                                    return mediaPlayer9.getStringOption(4017);
                                                }
                                            case 173:
                                                MediaPlayer mediaPlayer10 = c468760IJr.e;
                                                if (mediaPlayer10 != null) {
                                                    return mediaPlayer10.getStringOption(4013);
                                                }
                                            case 178:
                                                MediaPlayer mediaPlayer11 = c468760IJr.e;
                                                if (mediaPlayer11 != null) {
                                                    return mediaPlayer11.getStringOption(4029);
                                                }
                                            default:
                                                switch (i) {
                                                    case 31:
                                                        try {
                                                            return Build.BOARD;
                                                        } catch (Exception e) {
                                                            CatcherTrace.reportThrowable(e, "c.s.tt.ttv8", "glvastr2", "java/lang/Exception", ProfileManager.VERSION);
                                                            TTVideoEngineLog.d(e);
                                                            return "";
                                                        }
                                                    case 32:
                                                        try {
                                                            return Build.HARDWARE;
                                                        } catch (Exception e2) {
                                                            CatcherTrace.reportThrowable(e2, "c.s.tt.ttv8", "glvastr2", "java/lang/Exception", ProfileManager.VERSION);
                                                            TTVideoEngineLog.d(e2);
                                                            return "";
                                                        }
                                                    case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                                                        MediaPlayer mediaPlayer12 = c468760IJr.e;
                                                        if (mediaPlayer12 != null) {
                                                            return mediaPlayer12.getStringOption(CameraPositionSearchWaitTime.DEFAULT);
                                                        }
                                                    default:
                                                        return "";
                                                }
                                        }
                                    } else {
                                        if (C468760IJr.Ig == null) {
                                            try {
                                                BufferedReader bufferedReader = new BufferedReader(new FileReader("proc/cpuinfo"));
                                                String line = bufferedReader.readLine();
                                                while (true) {
                                                    if (line == null) {
                                                        break;
                                                    }
                                                    if (line.contains("Hardware")) {
                                                        String[] strArrSplit = line.split(Constants.COLON_SEPARATOR);
                                                        if (strArrSplit.length > 1) {
                                                            str = strArrSplit[1];
                                                        }
                                                    } else {
                                                        line = bufferedReader.readLine();
                                                    }
                                                }
                                                C468760IJr.Ig = str.trim();
                                            } catch (Exception e3) {
                                                CatcherTrace.reportThrowable(e3, "c.s.tt.ttv8", "glvastr2", "java/lang/Exception", ProfileManager.VERSION);
                                                TTVideoEngineLog.d(e3);
                                            }
                                        }
                                        return C468760IJr.Ig;
                                    }
                                } else {
                                    MediaPlayer mediaPlayer13 = c468760IJr.e;
                                    if (mediaPlayer13 != null) {
                                        return mediaPlayer13.getStringOption(467);
                                    }
                                }
                            } else {
                                MediaPlayer mediaPlayer14 = c468760IJr.e;
                                if (mediaPlayer14 != null) {
                                    return mediaPlayer14.getStringOption(71);
                                }
                            }
                        } else {
                            if (c468760IJr.getNetClientSetByUser() == null) {
                                return "own";
                            }
                            return "user";
                        }
                    } else {
                        return c468760IJr.N7;
                    }
                } else {
                    MediaPlayer mediaPlayer15 = c468760IJr.e;
                    if (mediaPlayer15 != null) {
                        return mediaPlayer15.getStringOption(5002);
                    }
                }
            } else {
                MediaPlayer mediaPlayer16 = c468760IJr.e;
                if (mediaPlayer16 != null) {
                    int intOption = mediaPlayer16.getIntOption(139, -1);
                    if (intOption != 0) {
                        if (intOption == 1) {
                            return "nativewindow";
                        }
                    } else {
                        return "opengl";
                    }
                }
            }
        } else {
            MediaPlayer mediaPlayer17 = c468760IJr.e;
            if (mediaPlayer17 != null) {
                String stringOption2 = mediaPlayer17.getStringOption(478);
                int intOption2 = c468760IJr.e.getIntOption(141, -1);
                if (intOption2 == 1) {
                    stringOption2 = "bytevc1";
                } else if (intOption2 == 33) {
                    stringOption2 = "bytevc2";
                }
                if (!c468760IJr.isInHousePlayer() && intOption2 == 0) {
                    stringOption2 = "h264";
                }
                if (!TextUtils.isEmpty(stringOption2)) {
                    str2 = stringOption2;
                }
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.i(AbstractC468780IJt.LJFF(c468760IJr), O.C("video codec: ", str2));
                }
                return str2;
            }
        }
        return "";
    }

    @Override // X.InterfaceC2378251Hwa
    public final int LJIIIZ(int i) {
        C468760IJr c468760IJr = this.LIZ.get();
        if (c468760IJr == null) {
            return -1;
        }
        switch (i) {
            case 21:
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                break;
            case 24:
                MediaPlayer mediaPlayer = c468760IJr.e;
                if (mediaPlayer != null) {
                    C0IKE c0ike = c468760IJr.o3;
                    if (c0ike.LJI < 0) {
                        c0ike.LJI = mediaPlayer.getIntOption(157, -1);
                    }
                    break;
                }
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                MediaPlayer mediaPlayer2 = c468760IJr.e;
                if (mediaPlayer2 != null) {
                    if (c468760IJr.C1 < 0) {
                        c468760IJr.C1 = mediaPlayer2.getIntOption(158, -1);
                    }
                    break;
                }
                break;
            case 26:
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                MediaPlayer mediaPlayer3 = c468760IJr.e;
                if (mediaPlayer3 != null) {
                    if (mediaPlayer3.isMute()) {
                    }
                }
                break;
            case 30:
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                MediaPlayer mediaPlayer4 = c468760IJr.e;
                if (mediaPlayer4 != null) {
                    break;
                }
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                MediaPlayer mediaPlayer5 = c468760IJr.e;
                if (mediaPlayer5 != null) {
                    break;
                }
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                MediaPlayer mediaPlayer6 = c468760IJr.e;
                if (mediaPlayer6 != null) {
                    break;
                }
                break;
            case 49:
                MediaPlayer mediaPlayer7 = c468760IJr.e;
                if (mediaPlayer7 != null) {
                    break;
                }
                break;
            case 61:
                MediaPlayer mediaPlayer8 = c468760IJr.e;
                if (mediaPlayer8 != null) {
                    break;
                }
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                int i2 = c468760IJr.Pd;
                if (i2 == -1) {
                    MediaPlayer mediaPlayer9 = c468760IJr.e;
                    if (mediaPlayer9 != null) {
                        c468760IJr.Pd = mediaPlayer9.getIntOption(403, -1);
                    }
                    break;
                }
                break;
            case 64:
                int i3 = c468760IJr.Od;
                if (i3 == -1) {
                    MediaPlayer mediaPlayer10 = c468760IJr.e;
                    if (mediaPlayer10 != null) {
                        c468760IJr.Od = mediaPlayer10.getIntOption(402, -1);
                    }
                    break;
                }
                break;
            case 67:
                int i4 = c468760IJr.Md;
                if (i4 <= 0) {
                    MediaPlayer mediaPlayer11 = c468760IJr.e;
                    if (mediaPlayer11 != null) {
                        break;
                    }
                }
                break;
            case 69:
                MediaPlayer mediaPlayer12 = c468760IJr.e;
                if (mediaPlayer12 != null) {
                    break;
                }
                break;
            case 77:
                MediaPlayer mediaPlayer13 = c468760IJr.e;
                if (mediaPlayer13 != null) {
                    break;
                }
                break;
            case 79:
                MediaPlayer mediaPlayer14 = c468760IJr.e;
                if (mediaPlayer14 != null) {
                    break;
                }
                break;
            case 81:
                MediaPlayer mediaPlayer15 = c468760IJr.e;
                if (mediaPlayer15 != null) {
                    break;
                }
                break;
            case 84:
                MediaPlayer mediaPlayer16 = c468760IJr.e;
                if (mediaPlayer16 != null) {
                    break;
                }
                break;
            case 85:
                EngineGlobalConfig.getInstance().getClass();
                break;
            case 87:
                if (c468760IJr.i == null) {
                }
                break;
            case 88:
                break;
            case 89:
                C0IO8 c0io8 = c468760IJr.t7;
                if (c0io8 != null) {
                    break;
                }
                break;
            case 90:
                C0IO8 c0io82 = c468760IJr.t7;
                if (c0io82 != null) {
                    break;
                }
                break;
            case 94:
                C0IM4 c0im4 = c468760IJr.o7;
                if (c0im4 != null) {
                    c0im4.getInfo();
                    break;
                }
                break;
            case 97:
                MediaPlayer mediaPlayer17 = c468760IJr.e;
                if (mediaPlayer17 != null) {
                    break;
                }
                break;
            case 98:
                MediaPlayer mediaPlayer18 = c468760IJr.e;
                if (mediaPlayer18 != null) {
                    break;
                }
                break;
            case 100:
                break;
            case 101:
                break;
            case 103:
                MediaPlayer mediaPlayer19 = c468760IJr.e;
                if (mediaPlayer19 != null) {
                    break;
                }
                break;
            case 109:
                DefaultABRModule defaultABRModule = c468760IJr.Pb;
                if (defaultABRModule != null) {
                    break;
                }
                break;
            case 113:
                int i5 = c468760IJr.sa;
                c468760IJr.sa = 0;
                break;
            case 114:
                MediaPlayer mediaPlayer20 = c468760IJr.e;
                if (mediaPlayer20 != null) {
                    break;
                }
                break;
            case BuildConfig.VERSION_CODE /* 121 */:
                break;
            case 122:
                break;
            case 142:
                MediaPlayer mediaPlayer21 = c468760IJr.e;
                if (mediaPlayer21 != null) {
                    break;
                }
                break;
            case 145:
                MediaPlayer mediaPlayer22 = c468760IJr.e;
                if (mediaPlayer22 != null) {
                    break;
                }
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                MediaPlayer mediaPlayer23 = c468760IJr.e;
                if (mediaPlayer23 != null) {
                    break;
                }
                break;
            case 148:
                break;
            case 154:
                MediaPlayer mediaPlayer24 = c468760IJr.e;
                if (mediaPlayer24 != null) {
                    break;
                }
                break;
            case 156:
                MediaPlayer mediaPlayer25 = c468760IJr.e;
                if (mediaPlayer25 != null) {
                    break;
                }
                break;
            case 158:
                MediaPlayer mediaPlayer26 = c468760IJr.e;
                if (mediaPlayer26 != null) {
                    break;
                }
                break;
            case 159:
                MediaPlayer mediaPlayer27 = c468760IJr.e;
                if (mediaPlayer27 != null) {
                    break;
                }
                break;
            case 163:
                MediaPlayer mediaPlayer28 = c468760IJr.e;
                if (mediaPlayer28 != null) {
                    break;
                }
                break;
            case 164:
                MediaPlayer mediaPlayer29 = c468760IJr.e;
                if (mediaPlayer29 != null) {
                    break;
                }
                break;
            case 165:
                MediaPlayer mediaPlayer30 = c468760IJr.e;
                if (mediaPlayer30 != null) {
                    break;
                }
                break;
            case 166:
                MediaPlayer mediaPlayer31 = c468760IJr.e;
                if (mediaPlayer31 != null) {
                    break;
                }
                break;
            case 167:
                MediaPlayer mediaPlayer32 = c468760IJr.e;
                if (mediaPlayer32 != null) {
                    break;
                }
                break;
            case 168:
                MediaPlayer mediaPlayer33 = c468760IJr.e;
                if (mediaPlayer33 != null) {
                    break;
                }
                break;
            case 169:
                MediaPlayer mediaPlayer34 = c468760IJr.e;
                if (mediaPlayer34 != null) {
                    break;
                }
                break;
            case 170:
                MediaPlayer mediaPlayer35 = c468760IJr.e;
                if (mediaPlayer35 != null) {
                    break;
                }
                break;
            case 171:
                MediaPlayer mediaPlayer36 = c468760IJr.e;
                if (mediaPlayer36 != null) {
                    break;
                }
                break;
            case 172:
                MediaPlayer mediaPlayer37 = c468760IJr.e;
                if (mediaPlayer37 != null) {
                    break;
                }
                break;
            case 174:
                break;
            case 175:
                MediaPlayer mediaPlayer38 = c468760IJr.e;
                if (mediaPlayer38 != null) {
                    break;
                }
                break;
            case 176:
                MediaPlayer mediaPlayer39 = c468760IJr.e;
                if (mediaPlayer39 != null) {
                    break;
                }
                break;
            case 177:
                MediaPlayer mediaPlayer40 = c468760IJr.e;
                if (mediaPlayer40 != null) {
                    break;
                }
                break;
            case 179:
                MediaPlayer mediaPlayer41 = c468760IJr.e;
                if (mediaPlayer41 != null) {
                    break;
                }
                break;
        }
        return -1;
    }

    public C469350ILy(C468760IJr c468760IJr, InterfaceC469340ILx interfaceC469340ILx) {
        this.LIZ = new WeakReference<>(c468760IJr);
        this.LIZIZ = new WeakReference<>(interfaceC469340ILx);
    }

    @Override // X.InterfaceC2378251Hwa
    public final void LIZ(int i, Map map) {
        C468760IJr c468760IJr = this.LIZ.get();
        switch (i) {
            case 0:
                if (c468760IJr != null && c468760IJr.l7 != null) {
                    VideoEngineInfos videoEngineInfos = new VideoEngineInfos();
                    videoEngineInfos.setKey("bufferStartInfos");
                    videoEngineInfos.setObject(map);
                    c468760IJr.LLJJJJJIL(videoEngineInfos, false);
                    break;
                }
                break;
            case 1:
                if (c468760IJr != null && c468760IJr.l7 != null) {
                    VideoEngineInfos videoEngineInfos2 = new VideoEngineInfos();
                    videoEngineInfos2.setKey("bufferEndInfos");
                    videoEngineInfos2.setObject(map);
                    c468760IJr.LLJJJJJIL(videoEngineInfos2, false);
                    break;
                }
                break;
            case 2:
                if (c468760IJr != null && c468760IJr.l7 != null) {
                    JSONObject jSONObject = new JSONObject(map);
                    VideoEngineInfos videoEngineInfos3 = new VideoEngineInfos();
                    videoEngineInfos3.setKey("firstframe_split");
                    videoEngineInfos3.setObject(jSONObject);
                    videoEngineInfos3.setGroupID(c468760IJr.g8);
                    c468760IJr.LLJJJJJIL(videoEngineInfos3, true);
                    break;
                }
                break;
            case 3:
                if (c468760IJr != null && c468760IJr.l7 != null) {
                    VideoEngineInfos videoEngineInfos4 = new VideoEngineInfos();
                    videoEngineInfos4.setKey("outsyncStartInfos");
                    videoEngineInfos4.setObject(map);
                    c468760IJr.LLJJJJJIL(videoEngineInfos4, false);
                    break;
                }
                break;
            case 4:
                if (c468760IJr != null && c468760IJr.l7 != null) {
                    VideoEngineInfos videoEngineInfos5 = new VideoEngineInfos();
                    videoEngineInfos5.setKey("outsyncEndInfos");
                    videoEngineInfos5.setObject(map);
                    c468760IJr.LLJJJJJIL(videoEngineInfos5, false);
                    break;
                }
                break;
            case 5:
                if (c468760IJr != null && c468760IJr.l7 != null) {
                    VideoEngineInfos videoEngineInfos6 = new VideoEngineInfos();
                    videoEngineInfos6.setKey("noRenderStartInfos");
                    videoEngineInfos6.setObject(map);
                    c468760IJr.LLJJJJJIL(videoEngineInfos6, false);
                    break;
                }
                break;
            case 6:
                if (c468760IJr != null && c468760IJr.l7 != null) {
                    VideoEngineInfos videoEngineInfos7 = new VideoEngineInfos();
                    videoEngineInfos7.setKey("noRenderEndInfos");
                    videoEngineInfos7.setObject(map);
                    c468760IJr.LLJJJJJIL(videoEngineInfos7, false);
                    break;
                }
                break;
        }
    }
}
