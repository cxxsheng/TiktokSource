package X;

import android.app.Application;
import android.hardware.display.DisplayManager;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.Display;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.util.MediaCodecUtil;
import com.ss.android.ugc.aweme.simkit.SimKitService;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import com.ss.android.ugc.playerkit.model.Config;
import com.ss.android.ugc.playerkit.model.MetaInfo;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.radar.trace.TraceDumpManager;
import com.ss.android.ugc.playerkit.session.Session;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimUrlModel;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoExtra;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.android.ugc.playerkit.videoview.urlselector.IVideoSelectHook;
import com.ss.android.ugc.playerkit.videoview.urlselector.Input;
import com.ss.android.ugc.playerkit.videoview.urlselector.Output;
import com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13O2, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13O2 implements InterfaceC20047513Pi {
    public static volatile String LIZLLL = null;
    public static int LJ = -1;
    public final List<VideoUrlHook> LIZ = new ArrayList();
    public final List<VideoUrlHook> LIZIZ = new ArrayList();
    public IVideoSelectHook LIZJ;

    public C13O2() {
        if (this.LIZJ == null) {
            this.LIZJ = (IVideoSelectHook) InjectedConfigManager.getConfig(IVideoSelectHook.class);
        }
        if (this.LIZJ == null) {
            this.LIZJ = IVideoSelectHook.DEF;
        }
    }

    @Override // X.InterfaceC20047513Pi
    public final C13O3 LJFF(C13O3 c13o3) {
        if (c13o3 == null) {
            return null;
        }
        if (!TextUtils.isEmpty((String) c13o3.LIZ)) {
            C13U1.LIZ().LJJLL();
            if (!TextUtils.isEmpty(null)) {
                c13o3.LIZ = null;
            }
        }
        return c13o3;
    }

    public static void LJIIJ(SimVideoUrlModel simVideoUrlModel) {
        ArrayList arrayList = new ArrayList();
        for (SimBitRate simBitRate : simVideoUrlModel.getBitRate()) {
            if (simBitRate != null && simBitRate.getHdrType() != 3) {
                arrayList.add(simBitRate);
            }
        }
        if (arrayList.size() != 0) {
            simVideoUrlModel.setBitRate(arrayList);
        }
    }

    @Override // X.InterfaceC20047513Pi
    public final C13OG LIZJ(C13OA c13oa) throws Settings.SettingNotFoundException {
        Session sessionLIZJ;
        SimVideoUrlModel simVideoUrlModel = c13oa.LIZ;
        boolean z = c13oa.LIZIZ;
        boolean z2 = c13oa.LIZJ;
        LJII(c13oa);
        C13O4 bitrateManager = C01VX.LIZ().getBitrateManager();
        C13OG c13og = new C13OG();
        if (Config.getInstance().isDynamicBitrateEnable() && !z) {
            return bitrateManager.LIZ(simVideoUrlModel, c13oa.LIZLLL, z2, c13oa.LJI, c13oa.LJII);
        }
        if (simVideoUrlModel == null || (sessionLIZJ = SessionManager.LJJIIZ.LIZJ(simVideoUrlModel.getUri())) == null) {
            return c13og;
        }
        sessionLIZJ.preSuperResolution = 5;
        return c13og;
    }

    @Override // X.InterfaceC20047513Pi
    public final void LJ(SimVideoUrlModel simVideoUrlModel) {
        List<SimBitRate> bitRate = simVideoUrlModel.getBitRate();
        ArrayList arrayList = new ArrayList();
        if (bitRate != null) {
            ArrayList arrayList2 = new ArrayList(bitRate);
            for (int i = 0; i < arrayList2.size(); i++) {
                if (arrayList2.get(i) != null && ((SimBitRate) arrayList2.get(i)).getHdrType() == 0) {
                    arrayList.add(arrayList2.get(i));
                }
            }
            if (arrayList.size() != 0) {
                simVideoUrlModel.setBitRate(arrayList);
            }
        }
    }

    public final void LJII(C13OA c13oa) throws Settings.SettingNotFoundException {
        int i;
        Display display;
        int[] supportedHdrTypes;
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        int iIntValue;
        SimVideoUrlModel simVideoUrlModel = c13oa.LIZ;
        if (simVideoUrlModel == null) {
            return;
        }
        if (!PlayerSettingCenter.getEnableHdrInSimPlayer()) {
            LJ(simVideoUrlModel);
            return;
        }
        boolean z = c13oa.LJIIIIZZ;
        SimVideoUrlModel simVideoUrlModel2 = c13oa.LIZ;
        int i2 = 0;
        if (z && TextUtils.isEmpty(LIZLLL)) {
            if (simVideoUrlModel2 != null) {
                LIZLLL = simVideoUrlModel2.getSourceId();
            }
        } else if (simVideoUrlModel2 == null || !TextUtils.equals(simVideoUrlModel2.getSourceId(), LIZLLL)) {
            if (!simVideoUrlModel.isHaveHdr()) {
                return;
            }
            if (!SimKitService.INSTANCE().getConfig().getCommonConfig().enableSurfaceView(simVideoUrlModel.getSubTag())) {
                LJ(simVideoUrlModel);
                return;
            }
            if (Config.getInstance().getVideoEffectInfo(simVideoUrlModel.getSourceId()) != null) {
                LJ(simVideoUrlModel);
                return;
            }
            if (PlayerSettingCenter.getFilterNoHdrBitratesForTest()) {
                List<SimBitRate> bitRate = simVideoUrlModel.getBitRate();
                ArrayList arrayList = new ArrayList();
                if (bitRate != null) {
                    for (int i3 = 0; i3 < bitRate.size(); i3++) {
                        if (bitRate.get(i3) != null && bitRate.get(i3).getHdrType() != 0) {
                            arrayList.add(bitRate.get(i3));
                        }
                    }
                    if (arrayList.size() != 0) {
                        simVideoUrlModel.setBitRate(arrayList);
                    }
                }
            }
            int enableHdrWhenAboveCertainBrightness = PlayerSettingCenter.getEnableHdrWhenAboveCertainBrightness();
            if (enableHdrWhenAboveCertainBrightness <= 0) {
                LJ(simVideoUrlModel);
                return;
            }
            if (LJ <= 0) {
                Application application = C20059413Tx.LIZ;
                try {
                    iIntValue = ((Integer) PowerManager.class.getDeclaredField("BRIGHTNESS_ON").get(null)).intValue();
                } catch (IllegalAccessException | NoSuchFieldException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.vid7.ur.vid122", "getMaxScreenBrightness", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    iIntValue = 255;
                }
                LJ = iIntValue;
            }
            try {
                i = Settings.System.getInt(C20059413Tx.LIZ.getContentResolver(), "screen_brightness");
            } catch (Settings.SettingNotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.pla3.vid7.ur.vid122", "getCurrentScreenBrightness", "android/provider/Settings$SettingNotFoundException", ProfileManager.VERSION);
                i = 0;
            }
            int i4 = LJ;
            if (i4 != 0 && (i * 100) / i4 < enableHdrWhenAboveCertainBrightness) {
                LJ(simVideoUrlModel);
                return;
            }
            if (!simVideoUrlModel.isHaveHdrDolbyVision()) {
                return;
            }
            Application application2 = C20059413Tx.LIZ;
            ArrayList arrayList2 = new ArrayList();
            MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
            int length = codecInfos.length;
            int i5 = 0;
            while (i5 < length) {
                MediaCodecInfo mediaCodecInfo = codecInfos[i5];
                if (!mediaCodecInfo.isEncoder() && Build.VERSION.SDK_INT >= 24) {
                    for (String str : mediaCodecInfo.getSupportedTypes()) {
                        if (str.equalsIgnoreCase("video/hevc") && (capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str)) != null) {
                            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : capabilitiesForType.profileLevels) {
                                int i6 = codecProfileLevel.profile;
                                if (i6 == 4096 || (Build.VERSION.SDK_INT >= 29 && i6 == 8192)) {
                                    arrayList2.add(mediaCodecInfo);
                                    break;
                                }
                            }
                        }
                    }
                }
                i5++;
                i2 = 0;
            }
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            if (Build.VERSION.SDK_INT >= 24 && (display = ((DisplayManager) application2.getSystemService("display")).getDisplay(i2)) != null && (supportedHdrTypes = display.getHdrCapabilities().getSupportedHdrTypes()) != null && supportedHdrTypes.length > 0 && arrayList2 != null && !arrayList2.isEmpty()) {
                if (MediaCodecUtil.LIZIZ() == null) {
                    LJIIJ(simVideoUrlModel);
                    return;
                }
                return;
            }
            LJIIJ(simVideoUrlModel);
            return;
        }
        LJ(simVideoUrlModel);
    }

    @Override // X.InterfaceC20047513Pi
    public final C13O3 LJI(C13OA c13oa) throws Settings.SettingNotFoundException {
        String str;
        String[] strArr;
        C20044813Oh c20044813Oh;
        SimVideoExtra simVideoExtra;
        Input input;
        Output outputProceed;
        SimBitRate simBitRate;
        C13O3 c13o3 = null;
        if (c13oa.LIZ == null) {
            return null;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        SimVideoUrlModel simVideoUrlModel = c13oa.LIZ;
        boolean z = c13oa.LIZIZ;
        boolean z2 = c13oa.LIZJ;
        if (!PlayerSettingCenter.getUrlProtocolHook().booleanValue() && simVideoUrlModel != null && simVideoUrlModel.getUrlList() != null && simVideoUrlModel.getUrlList().size() > 0 && !TextUtils.isEmpty(simVideoUrlModel.getUrlList().get(0)) && (simVideoUrlModel.getBitRate() == null || simVideoUrlModel.getBitRate().size() == 0)) {
            String str2 = simVideoUrlModel.getUrlList().get(0);
            if (!str2.startsWith("http") && !str2.startsWith("mdl:")) {
                C13O3 c13o32 = new C13O3();
                c13o32.LIZ = str2;
                return c13o32;
            }
        }
        LJII(c13oa);
        List<VideoUrlHook> videoUrlHooks = SimKitService.INSTANCE().getConfig().getCommonConfig().getVideoUrlHooks(simVideoUrlModel, c13oa);
        if (videoUrlHooks == null) {
            videoUrlHooks = Collections.singletonList(VideoUrlHook.S1);
        }
        if (!C13QW.LIZ(videoUrlHooks) && (!PlayerSettingCenter.getCheckHookerIsAdded() || ((ArrayList) this.LIZIZ).isEmpty())) {
            if (PlayerSettingCenter.getEnableVideoUrlHookOpt().booleanValue()) {
                for (VideoUrlHook videoUrlHook : videoUrlHooks) {
                    if (videoUrlHook.hookBeforeSelect()) {
                        ((ArrayList) this.LIZ).add(videoUrlHook);
                    } else {
                        ((ArrayList) this.LIZIZ).add(videoUrlHook);
                    }
                }
            } else {
                ((ArrayList) this.LIZIZ).addAll(videoUrlHooks);
            }
        }
        if (simVideoUrlModel != null && simVideoUrlModel.getUrlList() != null && (outputProceed = new C20042313Ni(this.LIZ, input, 0, c13oa.LJ).proceed((input = new Input(simVideoUrlModel, simVideoUrlModel.getUrlKey(), (String[]) simVideoUrlModel.getUrlList().toArray(new String[0]), c13oa.LJFF)))) != null && outputProceed.LIZIZ != null) {
            C13O3 c13o33 = new C13O3();
            c13o33.LIZ = outputProceed.LIZIZ;
            c13o33.LJII = outputProceed.LJ;
            c13o33.LIZIZ = simVideoUrlModel.getRatio();
            c13o33.LJJI = outputProceed.LIZ();
            C20042513Nk c20042513Nk = outputProceed.LIZLLL;
            if (c20042513Nk != null) {
                c13o33.LJJ = c20042513Nk.LIZ;
                c13o33.LIZJ = c20042513Nk.LIZIZ;
                C13NO c13no = c20042513Nk.LIZLLL;
                if (c13no != null) {
                    c13o33.LIZLLL = LJIIIIZZ(c13no, simVideoUrlModel);
                }
                c13o33.LJ = c20042513Nk.LIZJ;
                c13o33.LJI = c20042513Nk.LJIILL;
                c13o33.LJIIIZ = c20042513Nk.LJFF;
                c13o33.LJIIJ = c20042513Nk.LJI;
                c13o33.LJIIIIZZ = c20042513Nk.LJII;
                c13o33.LJIIJJI = c20042513Nk.LJIIIIZZ;
                c13o33.LJIIL = c20042513Nk.LJIIIZ;
                c13o33.LJIILIIL = c20042513Nk.LJIIJ;
                c13o33.LJIILL = c20042513Nk.LJIIJJI;
                c13o33.LJIIZILJ = c20042513Nk.LJIILIIL;
                c13o33.LJIILLIIL = c20042513Nk.LJIIL;
                InterfaceC20043313Ns interfaceC20043313Ns = c20042513Nk.LJIILJJIL;
                if (interfaceC20043313Ns != null) {
                    c13o33.LJIJ = interfaceC20043313Ns.LIZJ();
                    c13o33.LJIJI = interfaceC20043313Ns.LIZLLL();
                    c13o33.LJIJJ = interfaceC20043313Ns.LJ();
                    c13o33.LJIJJLI = interfaceC20043313Ns.LIZIZ();
                    c13o33.LJIL = interfaceC20043313Ns.getMinBitrate();
                }
            } else {
                c13o33.LJJ = null;
                c13o33.LIZJ = simVideoUrlModel.getCodecType();
                c13o33.LIZLLL = null;
                if (simVideoUrlModel.getBitRate() != null && simVideoUrlModel.getBitRate().size() > 0 && (simBitRate = simVideoUrlModel.getBitRate().get(0)) != null) {
                    c13o33.LIZLLL = LJIIIIZZ(simBitRate, simVideoUrlModel);
                }
                c13o33.LJ = simVideoUrlModel.getUrlKey();
                c13o33.LJIIIZ = false;
                c13o33.LJIILL = -1;
                c13o33.LJIIZILJ = -2;
                c13o33.LJFF = simVideoUrlModel.getFileCheckSum();
            }
            c13o3 = c13o33;
        }
        if (c13o3 != null) {
            Session sessionLIZJ = SessionManager.LJJIIZ.LIZJ(simVideoUrlModel.getUri());
            if (sessionLIZJ != null && (c20044813Oh = c13o3.LIZLLL) != null && (simVideoExtra = c20044813Oh.LJIIIIZZ) != null) {
                sessionLIZJ.mvmaf = simVideoExtra.getMvmaf();
            }
            final String str3 = c13o3.LJ;
            final String sourceId = simVideoUrlModel.getSourceId();
            SimRadar.eventScan("scalpel_select_url", new C137N() { // from class: X.12m4
                @Override // X.C137N
                public final JSONObject write() throws JSONException {
                    String str4 = sourceId;
                    String str5 = str3;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("source_id", str4);
                        jSONObject.put("select_type", 1);
                        jSONObject.put("select_result", str5);
                        return jSONObject;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.vid7.ur.vid122", "lam6besel11", "java/lang/Exception", ProfileManager.VERSION);
                        return jSONObject;
                    }
                }
            });
            return c13o3;
        }
        final C20042513Nk c20042513NkLIZ = LIZ(c13oa.LJII, simVideoUrlModel, z, z2, false);
        final C13O3 c13o34 = new C13O3();
        Input input2 = new Input(simVideoUrlModel, c20042513NkLIZ.LIZJ, c20042513NkLIZ.LIZ, c13oa.LJFF);
        Output outputProceed2 = new C20042313Ni(this.LIZIZ, input2, 0, c13oa.LJ).proceed(input2);
        c13o34.LIZ = outputProceed2.LIZIZ;
        c13o34.LJJ = c20042513NkLIZ.LIZ;
        c13o34.LJII = outputProceed2.LJ;
        c13o34.LIZJ = c20042513NkLIZ.LIZIZ;
        C20042013Nf c20042013NfLIZ = outputProceed2.LIZ();
        c13o34.LJJI = c20042013NfLIZ;
        if (c20042513NkLIZ.LJIILLIIL) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c20042013NfLIZ.LIZ("url_filtered_by_expired", str);
        C13NO c13no2 = c20042513NkLIZ.LIZLLL;
        if (c13no2 != null) {
            c13o34.LIZLLL = LJIIIIZZ(c13no2, simVideoUrlModel);
        }
        c13o34.LIZIZ = simVideoUrlModel.getRatio();
        c13o34.LJ = c20042513NkLIZ.LIZJ;
        c13o34.LJI = c20042513NkLIZ.LJIILL;
        c13o34.LJIIIZ = c20042513NkLIZ.LJFF;
        c13o34.LJIIJ = c20042513NkLIZ.LJI;
        c13o34.LJIIIIZZ = c20042513NkLIZ.LJII;
        c13o34.LJIIJJI = c20042513NkLIZ.LJIIIIZZ;
        c13o34.LJIIL = c20042513NkLIZ.LJIIIZ;
        c13o34.LJIILIIL = c20042513NkLIZ.LJIIJ;
        c13o34.LJIILL = c20042513NkLIZ.LJIIJJI;
        c13o34.LJIIZILJ = c20042513NkLIZ.LJIILIIL;
        c13o34.LJIILLIIL = c20042513NkLIZ.LJIIL;
        InterfaceC20043313Ns interfaceC20043313Ns2 = c20042513NkLIZ.LJIILJJIL;
        if (interfaceC20043313Ns2 != null) {
            c13o34.LJIJ = interfaceC20043313Ns2.LIZJ();
            c13o34.LJIJI = interfaceC20043313Ns2.LIZLLL();
            c13o34.LJIJJ = interfaceC20043313Ns2.LJ();
            c13o34.LJIJJLI = interfaceC20043313Ns2.LIZIZ();
            c13o34.LJIL = interfaceC20043313Ns2.getMinBitrate();
        }
        if (c20042513NkLIZ.LIZLLL != null) {
            c13o34.LJFF = c20042513NkLIZ.LJ;
        } else {
            c13o34.LJFF = simVideoUrlModel.getFileCheckSum();
        }
        Session sessionLIZJ2 = SessionManager.LJJIIZ.LIZJ(simVideoUrlModel.getUri());
        if (sessionLIZJ2 != null && (strArr = c20042513NkLIZ.LIZ) != null) {
            sessionLIZJ2.cdnUrlCandidatesNum = strArr.length;
        }
        final String sourceId2 = simVideoUrlModel.getSourceId();
        SimRadar.eventScan("scalpel_select_url", new C137N() { // from class: X.12mR
            @Override // X.C137N
            public final JSONObject write() throws JSONException {
                C20042513Nk c20042513Nk2 = c20042513NkLIZ;
                C13O3 c13o35 = c13o34;
                String str4 = sourceId2;
                long j = jCurrentTimeMillis;
                JSONObject jSONObject = new JSONObject();
                if (c20042513Nk2 != null) {
                    try {
                        C13NO c13no3 = c20042513Nk2.LIZLLL;
                        if (c13no3 != null) {
                            jSONObject.put("select_bitrate", c13no3.getUrlKey());
                            if (!c20042513Nk2.LIZLLL.getUrlKey().equals(c13o35.LJ)) {
                                jSONObject.put("select_type", 2);
                            } else {
                                jSONObject.put("select_type", 3);
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.vid7.ur.vid122", "lam6selres16", "java/lang/Exception", ProfileManager.VERSION);
                        return jSONObject;
                    }
                }
                jSONObject.put("source_id", str4);
                jSONObject.put("select_result", c13o35.LIZ);
                jSONObject.put("select_url_duration", System.currentTimeMillis() - j);
                return jSONObject;
            }
        });
        return c13o34;
    }

    @Override // X.InterfaceC20047513Pi
    public final C20042513Nk LIZLLL(SimVideoUrlModel simVideoUrlModel, PlayerConfig.Type type) {
        return LIZ(2, simVideoUrlModel, false, PlayerSettingCenter.INSTANCE.getOpenSrForAllScene(), false);
    }

    public static C20044813Oh LJIIIIZZ(C13NO c13no, SimVideoUrlModel simVideoUrlModel) {
        SimVideoExtra simVideoExtra;
        List<SimBitRate> bitRate;
        int bitRate2 = c13no.getBitRate();
        String gearName = c13no.getGearName();
        int qualityType = c13no.getQualityType();
        int iIsBytevc1 = c13no.isBytevc1();
        String urlKey = c13no.getUrlKey();
        List<String> listUrlList = c13no.urlList();
        String checksum = c13no.getChecksum();
        long size = c13no.getSize();
        if (c13no instanceof SimBitRate) {
            simVideoExtra = ((SimBitRate) c13no).getSimVideoExtra();
        } else {
            simVideoExtra = null;
            if (simVideoUrlModel != null && (bitRate = simVideoUrlModel.getBitRate()) != null && bitRate.size() != 0) {
                Iterator<SimBitRate> it = bitRate.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    SimBitRate next = it.next();
                    if (next != null && next.getBitRate() == c13no.getBitRate()) {
                        simVideoExtra = next.getSimVideoExtra();
                        break;
                    }
                }
            }
        }
        return new C20044813Oh(bitRate2, gearName, qualityType, iIsBytevc1, urlKey, listUrlList, checksum, size, simVideoExtra, c13no.getHdrType(), c13no.getHdrBit(), c13no.getFps(), c13no.getVideoWidth(), c13no.getVideoHeight());
    }

    @Override // X.InterfaceC20047513Pi
    public final List LIZIZ(long j, long j2, String[] strArr) {
        return LJIIIZ(strArr, j, j2, null);
    }

    public static List<String> LJIIIZ(String[] strArr, long j, long j2, MetaInfo metaInfo) {
        String strLIZ;
        boolean zBooleanValue = PlayerSettingCenter.isEnableProcessUrlAddParams().booleanValue();
        long defaultCDNTimeoutTime = C01VX.LIZ().getConfig().getCommonConfig().getDefaultCDNTimeoutTime();
        boolean zEnableCdnUrlExpiredExperiment = C01VX.LIZ().getConfig().getSimPlayerExperiment().enableCdnUrlExpiredExperiment();
        long jCdnUrlExpiredOffset = C01VX.LIZ().getConfig().getSimPlayerExperiment().cdnUrlExpiredOffset();
        if (Config.getInstance().forceHttps()) {
            for (int i = 0; i < strArr.length; i++) {
                String strReplaceFirst = strArr[i];
                if (strReplaceFirst != null && strReplaceFirst.startsWith("http") && !strReplaceFirst.startsWith("https")) {
                    strReplaceFirst = strReplaceFirst.replaceFirst("http", "https");
                }
                strArr[i] = strReplaceFirst;
            }
        }
        ArrayList arrayList = new ArrayList();
        InterfaceC20056613Sv interfaceC20056613SvLIZ = C01VX.LIZ();
        for (int i2 = 0; i2 < strArr.length; i2++) {
            String str = strArr[i2];
            if (str != null) {
                if ((str.contains("aweme/v1/play") || strArr[i2].contains("aweme/v2/play")) && interfaceC20056613SvLIZ.getConfig().getCommonConfig().getCommonParamsProcessor() != null) {
                    if (zBooleanValue) {
                        C13O8 commonParamsProcessor = interfaceC20056613SvLIZ.getConfig().getCommonConfig().getCommonParamsProcessor();
                        String str2 = strArr[i2];
                        C20048013Pn c20048013Pn = (C20048013Pn) commonParamsProcessor;
                        synchronized (c20048013Pn) {
                            if (str2 == null) {
                                strLIZ = null;
                            } else {
                                strLIZ = C20048013Pn.LIZJ.get(str2);
                            }
                        }
                        if (strLIZ == null) {
                            strLIZ = c20048013Pn.LIZ(str2);
                        }
                        arrayList.add(strLIZ);
                    } else {
                        arrayList.add(strArr[i2]);
                    }
                } else if (j2 > 0 && zEnableCdnUrlExpiredExperiment) {
                    if (System.currentTimeMillis() / 1000 < j2 + jCdnUrlExpiredOffset) {
                        arrayList.add(C13O9.LIZ(strArr[i2], metaInfo));
                    }
                } else if (SystemClock.elapsedRealtime() - j < defaultCDNTimeoutTime) {
                    arrayList.add(C13O9.LIZ(strArr[i2], metaInfo));
                }
            }
        }
        if (arrayList.size() == 0 && PlayerSettingCenter.isFixCDNFilterAllUrl().booleanValue()) {
            for (String str3 : strArr) {
                if (str3 != null) {
                    arrayList.add(C13O9.LIZ(str3, metaInfo));
                }
            }
        }
        SimRadar.keyScan("Selector", "processUrlParamsStatic", "from.size() = " + strArr.length, "to.size() = " + arrayList.size());
        return arrayList;
    }

    @Override // X.InterfaceC20047513Pi
    public final C20042513Nk LIZ(int i, SimVideoUrlModel simVideoUrlModel, boolean z, boolean z2, boolean z3) {
        int iIsBytevc1;
        boolean z4;
        SimUrlModel playAddr;
        C13NO c13noLIZIZ;
        TraceDumpManager.LIZ();
        MetaInfo metaInfoFrom = null;
        if (simVideoUrlModel.isColdBoot()) {
            C13O5.LIZ.getClass();
            C13NA c13na = C13N9.LIZIZ;
            C13NA c13na2 = C13NB.LIZ;
            C13NA c13na3 = C13N9.LIZIZ;
            if (!Intrinsics.areEqual(c13na2, c13na3) && (c13noLIZIZ = C13N9.LIZIZ(simVideoUrlModel, c13na3)) != null) {
                simVideoUrlModel.setHitBitrate(c13noLIZIZ);
                C20042513Nk c20042513Nk = new C20042513Nk();
                c20042513Nk.LIZLLL = c13noLIZIZ;
                c20042513Nk.LIZJ = c13noLIZIZ.getUrlKey();
                c20042513Nk.LJ = c13noLIZIZ.getChecksum();
                List<String> listUrlList = c13noLIZIZ.urlList();
                Intrinsics.checkNotNullExpressionValue(listUrlList, "urlList(...)");
                c20042513Nk.LIZ = (String[]) listUrlList.toArray(new String[0]);
                c20042513Nk.LIZIZ = c13noLIZIZ.isBytevc1();
                c20042513Nk.LJIILIIL = c13noLIZIZ.getQualityType();
                c20042513Nk.LJIILL = simVideoUrlModel.getaK();
                SessionManager.LJJIIZ.LJJI(c20042513Nk.LIZJ, c20042513Nk.LJ);
                return c20042513Nk;
            }
        }
        C20042513Nk c20042513Nk2 = new C20042513Nk();
        c20042513Nk2.LIZJ = simVideoUrlModel.getUrlKey();
        c20042513Nk2.LJ = simVideoUrlModel.getFileCheckSum();
        String[] strArr = new String[0];
        if (simVideoUrlModel.getUrlList() != null) {
            strArr = new String[simVideoUrlModel.getUrlList().size()];
            simVideoUrlModel.getUrlList().toArray(strArr);
        }
        if (PlayerSettingCenter.getUseDefaultCodecTypeWhenSelect()) {
            iIsBytevc1 = simVideoUrlModel.getCodecType();
        } else {
            iIsBytevc1 = 0;
        }
        C13O4 bitrateManager = C01VX.LIZ().getBitrateManager();
        if (Config.getInstance().isDynamicBitrateEnable() && bitrateManager != null && !z) {
            C13O1 c13o1LIZJ = bitrateManager.LIZJ(simVideoUrlModel, z2, i);
            if (c13o1LIZJ != null) {
                List<String> listUrlList2 = c13o1LIZJ.urlList();
                if (listUrlList2 != null && !listUrlList2.isEmpty()) {
                    strArr = (String[]) listUrlList2.toArray(new String[0]);
                    c20042513Nk2.LIZJ = c13o1LIZJ.getUrlKey();
                    c20042513Nk2.LIZLLL = c13o1LIZJ;
                    c20042513Nk2.LJ = c13o1LIZJ.getChecksum();
                    iIsBytevc1 = c13o1LIZJ.isBytevc1();
                }
                if (c13o1LIZJ.a != null) {
                    c20042513Nk2.LJFF = c13o1LIZJ.g;
                    c20042513Nk2.LJI = c13o1LIZJ.h;
                    c20042513Nk2.LJII = c13o1LIZJ.j;
                    c20042513Nk2.LJIIIIZZ = c13o1LIZJ.n;
                    c20042513Nk2.LJIIIZ = c13o1LIZJ.o;
                    c20042513Nk2.LJIIJ = c13o1LIZJ.p;
                }
                c20042513Nk2.LJIIJJI = c13o1LIZJ.f4088t;
                c20042513Nk2.LJIIL = c13o1LIZJ.q;
                c20042513Nk2.LJIILIIL = c13o1LIZJ.A;
                c20042513Nk2.LJIILJJIL = c13o1LIZJ.z;
                c20042513Nk2.LJIILL = c13o1LIZJ.B;
                if (PlayerSettingCenter.getEnableAkByBitRateOpt()) {
                    C13NO c13no = c13o1LIZJ.a;
                    if ((c13no instanceof SimBitRate) && (playAddr = ((SimBitRate) c13no).getPlayAddr()) != null && !TextUtils.isEmpty(playAddr.getaK()) && !playAddr.getaK().equals(c13o1LIZJ.B)) {
                        c20042513Nk2.LJIILL = playAddr.getaK();
                    }
                }
                this.LIZJ.onSelected(c13o1LIZJ.getUrlKey(), simVideoUrlModel);
            }
        } else {
            Session sessionLIZJ = SessionManager.LJJIIZ.LIZJ(simVideoUrlModel.getUri());
            if (sessionLIZJ != null) {
                sessionLIZJ.preSuperResolution = 5;
            }
        }
        if (!z3) {
            if (i == 1 && (simVideoUrlModel.isColdBoot() || C13YK.LIZ(simVideoUrlModel.getSourceId()))) {
                metaInfoFrom = MetaInfo.from(simVideoUrlModel.getMeta());
            }
            String[] strArr2 = (String[]) ((ArrayList) LJIIIZ(strArr, simVideoUrlModel.getCreateTime(), simVideoUrlModel.getCdnUrlExpired(), metaInfoFrom)).toArray(new String[0]);
            c20042513Nk2.LIZ = strArr2;
            if (strArr.length > 0 && strArr2.length == 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            c20042513Nk2.LJIILLIIL = z4;
            c20042513Nk2.LIZIZ = iIsBytevc1;
        }
        if (C01VX.LIZ().getConfig().getCommonConfig().getForceSuperResolutionListener().LIZIZ(simVideoUrlModel)) {
            c20042513Nk2.LJFF = false;
            Session sessionLIZJ2 = SessionManager.LJJIIZ.LIZJ(simVideoUrlModel.getUri());
            if (sessionLIZJ2 != null) {
                sessionLIZJ2.preSuperResolution = 17;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selectUrl : sourceId = ");
        sb.append(simVideoUrlModel.getSourceId());
        sb.append(",result = ");
        sb.append(c20042513Nk2);
        C20101313eC.LIZ("VideoUrlProcessor", StringBuilderCache.release(sb));
        SessionManager.LJJIIZ.LJJI(c20042513Nk2.LIZJ, c20042513Nk2.LJ);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("source_id:");
        sb2.append(simVideoUrlModel.getSourceId());
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("url_key:");
        sb3.append(c20042513Nk2.LIZJ);
        SimRadar.keyScan("Selector", "selectUrl", StringBuilderCache.release(sb2), StringBuilderCache.release(sb3));
        TraceDumpManager.LIZ();
        return c20042513Nk2;
    }
}
