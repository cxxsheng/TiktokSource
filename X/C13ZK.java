package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.PrepareConfig;
import com.ss.android.ugc.aweme.video.config.IPlayerExperiment;
import com.ss.android.ugc.aweme.video.config.SimPlayerConfigCenter;
import com.ss.android.ugc.playerkit.PlayerKitUtils;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.Config;
import com.ss.android.ugc.playerkit.model.DashPlayInfo;
import com.ss.android.ugc.playerkit.model.MetaInfo;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.model.SimPlayOption;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IALog;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13ZK, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13ZK {
    public static boolean LIZ = true;

    public static IPlayerExperiment LIZ() {
        return SimPlayerConfigCenter.instance().LIZ();
    }

    public static int LJFF() {
        if (!SimPlayerConfigCenter.instance().playerConfig().isPluginApplied() && !C20059413Tx.LIZ().isEnabled()) {
            return 0;
        }
        return 1;
    }

    public static int LJI(InterfaceC20078013aR interfaceC20078013aR) {
        if (interfaceC20078013aR != null && !TextUtils.isEmpty(interfaceC20078013aR.getMeta()) && !TextUtils.isEmpty("exp_sf")) {
            try {
                String strOptString = MetaInfo.from(interfaceC20078013aR.getMeta()).getJson().optString("exp_sf", GeckoXAdapter.INVALID_BUCKET_ID);
                if (!TextUtils.isEmpty(strOptString)) {
                    return Integer.parseInt(strOptString);
                }
                return -1;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.sim10", "gint3fmet1", "java/lang/Exception", ProfileManager.VERSION);
                return -1;
            }
        }
        return -1;
    }

    public static int LJII(SimVideo simVideo) {
        if (simVideo != null && !TextUtils.isEmpty(simVideo.getMeta()) && !TextUtils.isEmpty("exp_sf")) {
            try {
                String strOptString = MetaInfo.from(simVideo.getMeta()).getJson().optString("exp_sf", GeckoXAdapter.INVALID_BUCKET_ID);
                if (!TextUtils.isEmpty(strOptString)) {
                    return Integer.parseInt(strOptString);
                }
                return -1;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.sim10", "gint3fmet1", "java/lang/Exception", ProfileManager.VERSION);
                return -1;
            }
        }
        return -1;
    }

    public static SimVideoUrlModel LJIIIIZZ(C13ZS c13zs) {
        boolean z;
        InterfaceC20078013aR playVideo = c13zs.LIZ.getPlayVideo();
        if (playVideo != null && c13zs.LIZIZ.LJJII) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
            if (playerSettingCenter.getCOLD_BOOT_VIDEO_URL_SELECT_ENABLE()) {
                if (playerSettingCenter.getCOLD_BOOT_VIDEO_FORCE_H264()) {
                    if (!playVideo.LIZLLL()) {
                        c13zs.LIZLLL = null;
                        c13zs.LJII.setBitRate(null);
                    }
                    c13zs.LJII.setSourceId(c13zs.LIZJ().getSourceId());
                    SimVideoUrlModel simVideoUrlModel = c13zs.LJII;
                    LJIIL(c13zs, simVideoUrlModel);
                    if (simVideoUrlModel != null) {
                        return simVideoUrlModel;
                    }
                } else {
                    SimVideoUrlModel videoPlayAddr = SimPlayerConfigCenter.instance().playerConfig().getVideoPlayAddr(c13zs, PlayerConfig.Type.TT);
                    if (videoPlayAddr != null) {
                        LJIIL(c13zs, videoPlayAddr);
                        return videoPlayAddr;
                    }
                }
            }
        }
        InterfaceC20078013aR playVideo2 = c13zs.LIZ.getPlayVideo();
        if (C20062613Vd.LIZIZ() && playVideo2 != null && c13zs.LJII != null && c13zs.LIZJ() != null) {
            if (!playVideo2.LIZLLL()) {
                c13zs.LIZLLL = null;
                c13zs.LJII.setBitRate(null);
            }
            c13zs.LJII.setSourceId(c13zs.LIZJ().getSourceId());
            SimVideoUrlModel simVideoUrlModel2 = c13zs.LJII;
            LJIIL(c13zs, simVideoUrlModel2);
            return simVideoUrlModel2;
        }
        if (LIZ().Bytevc1PlayAddrPolicyUnifyExperiment()) {
            SimVideoUrlModel videoPlayAddr2 = SimPlayerConfigCenter.instance().playerConfig().getVideoPlayAddr(c13zs, PlayerConfig.Type.TT);
            if (videoPlayAddr2 != null) {
                LJIIL(c13zs, videoPlayAddr2);
                return videoPlayAddr2;
            }
        } else if (playVideo2 != null) {
            if (PlayerKitUtils.LIZIZ(c13zs.LIZLLL())) {
                SimVideoUrlModel simVideoUrlModelLIZLLL = c13zs.LIZLLL();
                LJIIL(c13zs, simVideoUrlModelLIZLLL);
                return simVideoUrlModelLIZLLL;
            }
            SimVideoUrlModel simVideoUrlModelLJ = c13zs.LJ();
            LJIIL(c13zs, simVideoUrlModelLJ);
            return simVideoUrlModelLJ;
        }
        return null;
    }

    public static SimVideoUrlModel LJIIIZ(SimVideo simVideo) {
        boolean z;
        if (simVideo != null && simVideo.isColdBoot()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
            if (playerSettingCenter.getCOLD_BOOT_VIDEO_URL_SELECT_ENABLE()) {
                if (playerSettingCenter.getCOLD_BOOT_VIDEO_FORCE_H264()) {
                    if (!simVideo.hasDashBitrate()) {
                        simVideo.setBitRate(null);
                        simVideo.getH264PlayAddr().setBitRate(null);
                    }
                    simVideo.getH264PlayAddr().setSourceId(simVideo.getPlayAddr().getSourceId());
                    SimVideoUrlModel h264PlayAddr = simVideo.getH264PlayAddr();
                    LJIILIIL(simVideo, h264PlayAddr);
                    if (h264PlayAddr != null) {
                        return h264PlayAddr;
                    }
                } else {
                    SimVideoUrlModel simVideoUrlModelLIZ = C20062613Vd.LIZ(simVideo, PlayerConfig.Type.TT);
                    if (simVideoUrlModelLIZ != null) {
                        LJIILIIL(simVideo, simVideoUrlModelLIZ);
                        return simVideoUrlModelLIZ;
                    }
                }
            }
        }
        if (C20062613Vd.LIZIZ() && simVideo != null && simVideo.getH264PlayAddr() != null && simVideo.getPlayAddr() != null) {
            if (!simVideo.hasDashBitrate()) {
                simVideo.setBitRate(null);
                simVideo.getH264PlayAddr().setBitRate(null);
            }
            simVideo.getH264PlayAddr().setSourceId(simVideo.getPlayAddr().getSourceId());
            SimVideoUrlModel h264PlayAddr2 = simVideo.getH264PlayAddr();
            LJIILIIL(simVideo, h264PlayAddr2);
            return h264PlayAddr2;
        }
        if (LIZ().Bytevc1PlayAddrPolicyUnifyExperiment()) {
            SimVideoUrlModel simVideoUrlModelLIZ2 = C20062613Vd.LIZ(simVideo, PlayerConfig.Type.TT);
            if (simVideoUrlModelLIZ2 != null) {
                LJIILIIL(simVideo, simVideoUrlModelLIZ2);
                return simVideoUrlModelLIZ2;
            }
        } else if (simVideo != null) {
            if (PlayerKitUtils.LIZIZ(simVideo.getPlayAddrBytevc1())) {
                SimVideoUrlModel playAddrBytevc1 = simVideo.getPlayAddrBytevc1();
                LJIILIIL(simVideo, playAddrBytevc1);
                return playAddrBytevc1;
            }
            SimVideoUrlModel playAddrH264 = simVideo.getPlayAddrH264();
            LJIILIIL(simVideo, playAddrH264);
            return playAddrH264;
        }
        return null;
    }

    public static void LJIIL(C13ZS c13zs, SimVideoUrlModel simVideoUrlModel) {
        if (simVideoUrlModel != null && c13zs != null) {
            simVideoUrlModel.setColdBoot(c13zs.LIZIZ.LJJII);
            simVideoUrlModel.setMeta(c13zs.LIZ.getPlayVideo().getMeta());
        }
    }

    public static void LJIILIIL(SimVideo simVideo, SimVideoUrlModel simVideoUrlModel) {
        if (simVideoUrlModel != null && simVideo != null) {
            simVideoUrlModel.setColdBoot(simVideo.isColdBoot());
            simVideoUrlModel.setMeta(simVideo.getMeta());
        }
    }

    public static boolean LJIILL(C13ZO c13zo, boolean z) {
        boolean z2;
        SimVideo simVideo = c13zo.LIZLLL;
        if (simVideo == null) {
            return false;
        }
        PrepareConfig prepareConfig = c13zo.LJIIJ;
        boolean zIsAsyncInit = LIZ().isAsyncInit();
        PrepareData prepareData = c13zo.LIZJ;
        prepareData.LIZLLL = LJIIJ(simVideo.getPlayAddr(), false, false, c13zo.LJIILLIIL, z);
        prepareData.LJ = null;
        prepareData.LJFF = C20059413Tx.LIZ;
        prepareData.LJI = simVideo.getSourceId();
        prepareData.LJIIIIZZ = prepareConfig;
        prepareData.LJIIIZ = false;
        prepareData.LJIIJ = 0;
        prepareData.LJIILJJIL = Config.getInstance().getRenderType();
        prepareData.LJIL = null;
        prepareData.LJJ = simVideo.getVideoId();
        prepareData.LJJIII = true;
        prepareData.LJJIIJ = c13zo.LJIIIIZZ;
        prepareData.LJJIIZ = zIsAsyncInit;
        prepareData.LJIILL = LIZ().get265DecodeType();
        prepareData.LJIJJLI = LIZ().frameWait();
        prepareData.LJIILLIIL = LJFF();
        prepareData.LLII = LIZ().isDirectUrlCheckInfoEnable();
        prepareData.LJJIJIIJIL = z;
        if (TextUtils.isEmpty(prepareData.LJJJLL) && !TextUtils.isEmpty(prepareConfig.getSubTag())) {
            prepareData.LJJJLL = prepareConfig.getSubTag();
        }
        DashPlayInfo dashPlayInfo = new DashPlayInfo();
        dashPlayInfo.LJ = simVideo.getVideoId();
        dashPlayInfo.LJJIFFI = simVideo.getVidPlayVersion();
        dashPlayInfo.LJFF = simVideo.getVideoIdAuth();
        dashPlayInfo.LJI = simVideo.getVideoIdPToken();
        dashPlayInfo.LIZLLL = simVideo.getVideoIdApiHost();
        dashPlayInfo.LJIILL = C20059413Tx.LIZIZ().defaultHost();
        dashPlayInfo.LJII = String.valueOf(C20059413Tx.LIZIZ().getAppID());
        dashPlayInfo.LJIIIZ = IResolution.SuperHigh;
        SessionManager.LJJIIZ.LJJIFFI(simVideo.getSourceId(), simVideo.getVideoId());
        IResolution iResolution = c13zo.LJFF;
        if (iResolution != null) {
            dashPlayInfo.LJIIIZ = iResolution;
        }
        if (simVideo.enableIntertrustDrm()) {
            dashPlayInfo.LJIIL = LIZ().enableIntertrust();
            dashPlayInfo.LJIILIIL = LIZ().enableIntertrustDemotion();
        }
        prepareData.LJJJJLL = dashPlayInfo;
        if (LIZ().PlayeAbVIDDashHijackRetryEnableExp() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        prepareData.LJJIJL = z2;
        prepareData.LJJJZ = SimPlayerConfigCenter.instance().playerConfig().getAverageSpeedInKBps();
        if (TextUtils.isEmpty(prepareData.LJJJLIIL) && !TextUtils.isEmpty(prepareConfig.getTag())) {
            prepareData.LJJJLIIL = prepareConfig.getTag();
        }
        if (LIZ) {
            LIZ = false;
            if (TextUtils.isEmpty(prepareData.LJJJLIIL)) {
                prepareData.LJJJLIIL = "nor";
            }
        }
        prepareData.LJJLIIIJL = simVideo.getDuration();
        prepareData.LJJLIIIJLJLI = simVideo.isSilentPlay();
        prepareData.LJJLIIIJLLLLLLLZ = Float.valueOf(LIZ().getVolLoudUnity());
        prepareData.LJLIIL = LIZ().enableBufferTimeControl();
        prepareData.LJLIL = LIZ().cacheDuration(simVideo.getDuration());
        prepareData.LJLJL = SimPlayerConfigCenter.instance().playerConfig().disableSleepResume(prepareData.LJI);
        prepareData.LJJIZ = simVideo.isColdBoot();
        prepareData.LJLJJLL = SimPlayerConfigCenter.instance().playerConfig().enableFileIoOpt(prepareData.LJI);
        prepareData.LJLJLJ = LIZ().resumeFileIoBlockDurationThreshold();
        prepareData.LJLJLLL = LIZ().memCacheVideoDurationThreshold();
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.13Pf] */
    public static C20047213Pf LJIIJ(final SimVideoUrlModel simVideoUrlModel, final boolean z, final boolean z2, final boolean z3, final boolean z4) {
        return new InterfaceC20093213ct(simVideoUrlModel, z, z2, z3, z4) { // from class: X.13Pf
            public final /* synthetic */ boolean LIZ;
            public final /* synthetic */ SimVideoUrlModel LIZIZ;
            public final /* synthetic */ boolean LIZJ;
            public final /* synthetic */ boolean LIZLLL = true;

            @Override // X.InterfaceC20093213ct
            public final C13O3 LIZIZ(C13O3 c13o3) {
                return SimPlayerConfigCenter.instance().playerConfig().createVideoUrlProcessor().LJFF(c13o3);
            }

            @Override // X.InterfaceC20093213ct
            public final C13O3 LIZ(Object obj, boolean z5) {
                if (!this.LIZ) {
                    C13ZK.LIZ().PreloadProcessDataExperiment();
                }
                C13OA c13oa = new C13OA();
                c13oa.LIZ = this.LIZIZ;
                c13oa.LIZIZ = this.LIZ;
                c13oa.LIZJ = this.LIZJ;
                c13oa.LJIIIIZZ = this.LIZLLL;
                c13oa.LJ = z5;
                c13oa.LJFF = obj;
                c13oa.LJII = 1;
                return SimPlayerConfigCenter.instance().playerConfig().createVideoUrlProcessor().LJI(c13oa);
            }
        };
    }

    public static boolean LJIILJJIL(C13ZO c13zo, SimVideoUrlModel simVideoUrlModel, boolean z, boolean z2, boolean z3) throws JSONException {
        String sourceId;
        if (simVideoUrlModel != null && !PlayerSettingCenter.getOpenStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createNormalPrepareData bit_rate_audio ");
            sb.append(simVideoUrlModel.getAudioBitrate());
            sb.append(" meta ");
            sb.append(simVideoUrlModel.getMeta());
            sb.append(" aid ");
            sb.append(simVideoUrlModel.getSourceId());
            PlayerLog.LIZIZ("SimPlayerHelper", StringBuilderCache.release(sb));
        }
        IALog iALogLIZ = C20059413Tx.LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("createNormalPrepareData aid:");
        if (simVideoUrlModel != null) {
            sourceId = simVideoUrlModel.getSourceId();
        } else {
            sourceId = "null";
        }
        sb2.append(sourceId);
        iALogLIZ.e("SimPlayerHelper", StringBuilderCache.release(sb2));
        boolean zIsAsyncInit = LIZ().isAsyncInit();
        boolean z4 = false;
        if (simVideoUrlModel == null) {
            return false;
        }
        simVideoUrlModel.startTimestamp = c13zo.LIZJ.LJJIIZI;
        if (c13zo.LJJIJLIJ() != null) {
            simVideoUrlModel.setScCategory(c13zo.LJJIJLIJ().LJIIIZ ? 1 : 0);
        }
        PrepareData prepareData = c13zo.LIZJ;
        prepareData.LIZLLL = LJIIJ(simVideoUrlModel, z2, c13zo.LJII, c13zo.LJIILLIIL, z3);
        prepareData.LJJII = simVideoUrlModel.getBitRate();
        prepareData.LJ = new C20082913bE(simVideoUrlModel);
        prepareData.LJFF = C20059413Tx.LIZ;
        prepareData.LJJIIZI = c13zo.LIZJ.LJJIIZI;
        prepareData.LJI = simVideoUrlModel.getSourceId();
        prepareData.LJIIIIZZ = c13zo.LJIIJ;
        prepareData.LJIIIZ = simVideoUrlModel.isVr();
        prepareData.LJIIJ = simVideoUrlModel.getCodecType();
        prepareData.LJIILJJIL = Config.getInstance().getRenderType();
        prepareData.LJIL = new C20046913Pc(simVideoUrlModel);
        prepareData.LJJ = simVideoUrlModel.getUri();
        prepareData.LJJIII = true;
        prepareData.LJJIIJ = !z;
        prepareData.LJJIIZ = zIsAsyncInit;
        prepareData.LJIILL = LIZ().get265DecodeType();
        prepareData.LJIJJLI = LIZ().frameWait();
        prepareData.LJIILLIIL = LJFF();
        prepareData.LLII = LIZ().isDirectUrlCheckInfoEnable();
        prepareData.LJJIJIIJIL = z3;
        prepareData.LJIJJLI = LIZ().frameWait();
        String bitRatedRatioUri = simVideoUrlModel.getBitRatedRatioUri();
        prepareData.LJJI = bitRatedRatioUri;
        SessionManager.LJJIIZ.LJJI(bitRatedRatioUri, simVideoUrlModel.getFileCheckSum());
        prepareData.LJIILLIIL = LJFF();
        prepareData.LLII = LIZ().isDirectUrlCheckInfoEnable();
        PrepareConfig prepareConfig = c13zo.LJIIJ;
        if (TextUtils.isEmpty(prepareData.LJJJLIIL) && !TextUtils.isEmpty(prepareConfig.getTag())) {
            prepareData.LJJJLIIL = prepareConfig.getTag();
        }
        if (LIZ) {
            LIZ = false;
            if (TextUtils.isEmpty(prepareData.LJJJLIIL)) {
                prepareData.LJJJLIIL = "nor";
            }
        }
        if (TextUtils.isEmpty(prepareData.LJJJLL) && !TextUtils.isEmpty(prepareConfig.getSubTag())) {
            prepareData.LJJJLL = prepareConfig.getSubTag();
        }
        if (!TextUtils.isEmpty(prepareData.LJJJLL)) {
            simVideoUrlModel.setSubTag(prepareData.LJJJLL);
        }
        prepareData.LJJJZ = SimPlayerConfigCenter.instance().playerConfig().getAverageSpeedInKBps();
        prepareData.LJJIJIIJIL = z3;
        if (c13zo.LJIIJJI) {
            if (SimPlayerConfigCenter.instance().playerConfig().isHttpsVideoUrlModel(simVideoUrlModel)) {
                prepareData.LJJIJIL = true;
            } else {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("aid", simVideoUrlModel.getSourceId());
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.sim10", "wranorpre2d", "org/json/JSONException", ProfileManager.VERSION);
                }
                C20059413Tx.LJII().monitorCommonLog("need_set_token_exception", jSONObject);
            }
        }
        if (LIZ().PlayeAbFixPrepareSeqTmpEnableExp() == 1) {
            z4 = true;
        }
        prepareData.LJJJJJ = z4;
        prepareData.LJJLI = simVideoUrlModel.getaK();
        prepareData.LJJLIIIIJ = simVideoUrlModel.getDecryptionKey();
        prepareData.LJJLIIIJL = (int) simVideoUrlModel.getDuration();
        prepareData.LJJLIIJ = LJII(c13zo.LIZLLL);
        prepareData.LJJLIIIJLLLLLLLZ = Float.valueOf(LIZ().getVolLoudUnity());
        prepareData.LJLIIL = LIZ().enableBufferTimeControl();
        prepareData.LJLIL = LIZ().cacheDuration((int) simVideoUrlModel.getDuration());
        prepareData.LJLJL = SimPlayerConfigCenter.instance().playerConfig().disableSleepResume(prepareData.LJI);
        prepareData.LJJIZ = simVideoUrlModel.isColdBoot();
        prepareData.LJJJJIZL = simVideoUrlModel.getCdnUrlExpired();
        prepareData.LJLJJLL = SimPlayerConfigCenter.instance().playerConfig().enableFileIoOpt(prepareData.LJI);
        prepareData.LJLJLJ = LIZ().resumeFileIoBlockDurationThreshold();
        prepareData.LJLJLLL = LIZ().memCacheVideoDurationThreshold();
        prepareData.LJJJJL = simVideoUrlModel.isUseMdlAndVideoCache();
        return true;
    }

    public static C20047413Ph LJIIJJI(SimVideoUrlModel simVideoUrlModel, C13R3 c13r3, boolean z, boolean z2, boolean z3, ManualResolution manualResolution) {
        return new C20047413Ph(simVideoUrlModel, c13r3, z, z2, z3, manualResolution);
    }

    public static PrepareData LIZLLL(SimVideo simVideo, boolean z, PrepareConfig prepareConfig, int i, String str, boolean z2, IResolution iResolution, boolean z3, boolean z4) {
        PrepareData prepareData = new PrepareData(LJIIJ(simVideo.getPlayAddr(), false, false, z4, z3), null, C20059413Tx.LIZ, simVideo.getSourceId(), z, prepareConfig, false, 0, Config.getInstance().getRenderType(), null, simVideo.getVideoId(), z2, LIZ().isAsyncInit(), LIZ().get265DecodeType());
        prepareData.LJIJJLI = LIZ().frameWait();
        prepareData.LJJIIZI = i;
        prepareData.LJIILLIIL = LJFF();
        prepareData.LLII = LIZ().isDirectUrlCheckInfoEnable();
        prepareData.LJJIJIIJIL = z3;
        if (!TextUtils.isEmpty(str)) {
            prepareData.LJJJLL = str;
        }
        if (TextUtils.isEmpty(prepareData.LJJJLL) && !TextUtils.isEmpty(prepareConfig.getSubTag())) {
            prepareData.LJJJLL = prepareConfig.getSubTag();
        }
        DashPlayInfo dashPlayInfo = new DashPlayInfo();
        dashPlayInfo.LJ = simVideo.getVideoId();
        dashPlayInfo.LJJIFFI = simVideo.getVidPlayVersion();
        dashPlayInfo.LJFF = simVideo.getVideoIdAuth();
        dashPlayInfo.LJI = simVideo.getVideoIdPToken();
        dashPlayInfo.LIZLLL = simVideo.getVideoIdApiHost();
        dashPlayInfo.LJIILL = C20059413Tx.LIZIZ().defaultHost();
        dashPlayInfo.LJII = String.valueOf(C20059413Tx.LIZIZ().getAppID());
        dashPlayInfo.LJIIIZ = IResolution.SuperHigh;
        SessionManager.LJJIIZ.LJJIFFI(simVideo.getSourceId(), simVideo.getVideoId());
        if (iResolution != null) {
            dashPlayInfo.LJIIIZ = iResolution;
        }
        if (simVideo.enableIntertrustDrm()) {
            dashPlayInfo.LJIIL = LIZ().enableIntertrust();
            dashPlayInfo.LJIILIIL = LIZ().enableIntertrustDemotion();
        }
        prepareData.LJJJJLL = dashPlayInfo;
        boolean z5 = true;
        if (LIZ().PlayeAbVIDDashHijackRetryEnableExp() != 1) {
            z5 = false;
        }
        prepareData.LJJIJL = z5;
        prepareData.LJJJZ = SimPlayerConfigCenter.instance().playerConfig().getAverageSpeedInKBps();
        if (TextUtils.isEmpty(prepareData.LJJJLIIL) && !TextUtils.isEmpty(prepareConfig.getTag())) {
            prepareData.LJJJLIIL = prepareConfig.getTag();
        }
        if (LIZ) {
            LIZ = false;
            if (TextUtils.isEmpty(prepareData.LJJJLIIL)) {
                prepareData.LJJJLIIL = "nor";
            }
        }
        prepareData.LJJLIIIJL = simVideo.getDuration();
        prepareData.LJJLIIIJLJLI = simVideo.isSilentPlay();
        prepareData.LJJLIIIJLLLLLLLZ = Float.valueOf(LIZ().getVolLoudUnity());
        prepareData.LJLIIL = LIZ().enableBufferTimeControl();
        prepareData.LJLIL = LIZ().cacheDuration(simVideo.getDuration());
        prepareData.LJLJL = SimPlayerConfigCenter.instance().playerConfig().disableSleepResume(prepareData.LJI);
        prepareData.LJJIZ = simVideo.isColdBoot();
        prepareData.LJLJJLL = SimPlayerConfigCenter.instance().playerConfig().enableFileIoOpt(prepareData.LJI);
        prepareData.LJLJLJ = LIZ().resumeFileIoBlockDurationThreshold();
        prepareData.LJLJLLL = LIZ().memCacheVideoDurationThreshold();
        return prepareData;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.playerkit.model.PrepareData LJ(X.C13ZS r25, boolean r26, com.ss.android.ugc.aweme.video.PrepareConfig r27, int r28, java.lang.String r29, boolean r30, com.ss.android.ugc.aweme.player.sdk.model.IResolution r31, boolean r32, boolean r33) {
        /*
            Method dump skipped, instructions count: 759
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13ZK.LJ(X.13ZS, boolean, com.ss.android.ugc.aweme.video.PrepareConfig, int, java.lang.String, boolean, com.ss.android.ugc.aweme.player.sdk.model.IResolution, boolean, boolean):com.ss.android.ugc.playerkit.model.PrepareData");
    }

    public static PrepareData LIZIZ(SimVideoUrlModel simVideoUrlModel, boolean z, boolean z2, boolean z3, boolean z4, int i, String str, String str2, boolean z5, boolean z6, PrepareConfig prepareConfig, C13ZS c13zs) throws JSONException {
        String sourceId;
        boolean z7;
        boolean z8;
        boolean z9;
        C20090913cW c20090913cW;
        SimPlayOption simPlayOption;
        if (simVideoUrlModel != null && !PlayerSettingCenter.getOpenStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createNormalPrepareData bit_rate_audio ");
            sb.append(simVideoUrlModel.getAudioBitrate());
            sb.append(" meta ");
            sb.append(simVideoUrlModel.getMeta());
            sb.append(" aid ");
            sb.append(simVideoUrlModel.getSourceId());
            PlayerLog.LIZIZ("SimPlayerHelper", StringBuilderCache.release(sb));
        }
        IALog iALogLIZ = C20059413Tx.LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("createNormalPrepareData aid:");
        if (simVideoUrlModel != null) {
            sourceId = simVideoUrlModel.getSourceId();
        } else {
            sourceId = "null";
        }
        sb2.append(sourceId);
        iALogLIZ.e("SimPlayerHelper", StringBuilderCache.release(sb2));
        boolean zIsAsyncInit = LIZ().isAsyncInit();
        if (simVideoUrlModel == null) {
            return null;
        }
        simVideoUrlModel.startTimestamp = i;
        if (c13zs != null && (simPlayOption = c13zs.LIZIZ.LJJI) != null) {
            simVideoUrlModel.setScCategory(simPlayOption.LJIIIZ ? 1 : 0);
        }
        if (c13zs != null && c13zs.LIZIZ.LJJIJIL) {
            z7 = true;
        } else {
            z7 = false;
        }
        PrepareData prepareData = new PrepareData(LJIIJ(simVideoUrlModel, false, z5, z7, z6), new C20082913bE(simVideoUrlModel), C20059413Tx.LIZ, simVideoUrlModel.getSourceId(), z, prepareConfig, simVideoUrlModel.isVr(), simVideoUrlModel.getCodecType(), Config.getInstance().getRenderType(), new C20046913Pc(simVideoUrlModel), simVideoUrlModel.getUri(), !z2, zIsAsyncInit, LIZ().get265DecodeType());
        prepareData.LJJII = simVideoUrlModel.getBitRate();
        prepareData.LJIJJLI = LIZ().frameWait();
        prepareData.LJJI = simVideoUrlModel.getBitRatedRatioUri();
        if (c13zs != null) {
            c13zs.LIZIZ.getClass();
        }
        SessionManager.LJJIIZ.LJJI(prepareData.LJJI, simVideoUrlModel.getFileCheckSum());
        prepareData.LJIILLIIL = LJFF();
        prepareData.LLII = LIZ().isDirectUrlCheckInfoEnable();
        if (!TextUtils.isEmpty(str)) {
            prepareData.LJJJLIIL = str;
        }
        if (TextUtils.isEmpty(prepareData.LJJJLIIL) && !TextUtils.isEmpty(prepareConfig.getTag())) {
            prepareData.LJJJLIIL = prepareConfig.getTag();
        }
        if (LIZ) {
            LIZ = false;
            if (TextUtils.isEmpty(prepareData.LJJJLIIL)) {
                if (z3) {
                    prepareData.LJJJLIIL = "pre";
                } else {
                    prepareData.LJJJLIIL = "nor";
                }
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            prepareData.LJJJLL = str2;
        }
        if (TextUtils.isEmpty(prepareData.LJJJLL) && !TextUtils.isEmpty(prepareConfig.getSubTag())) {
            prepareData.LJJJLL = prepareConfig.getSubTag();
        }
        if (!TextUtils.isEmpty(prepareData.LJJJLL)) {
            simVideoUrlModel.setSubTag(prepareData.LJJJLL);
        }
        prepareData.LJJJZ = SimPlayerConfigCenter.instance().playerConfig().getAverageSpeedInKBps();
        prepareData.LJJIJIIJIL = z6;
        if (z4) {
            if (SimPlayerConfigCenter.instance().playerConfig().isHttpsVideoUrlModel(simVideoUrlModel)) {
                z8 = true;
                prepareData.LJJIJIL = true;
            } else {
                z8 = true;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("aid", simVideoUrlModel.getSourceId());
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.sim10", "cbusnorpre2d", "org/json/JSONException", ProfileManager.VERSION);
                }
                C20059413Tx.LJII().monitorCommonLog("need_set_token_exception", jSONObject);
            }
        } else {
            z8 = true;
        }
        prepareData.LJJJI = false;
        prepareData.LJJIIZI = i;
        if (LIZ().PlayeAbFixPrepareSeqTmpEnableExp() == z8) {
            z9 = true;
        } else {
            z9 = false;
        }
        prepareData.LJJJJJ = z9;
        prepareData.LJJJJJL = false;
        prepareData.LJJLI = simVideoUrlModel.getaK();
        prepareData.LJJLIIIIJ = simVideoUrlModel.getDecryptionKey();
        if (c13zs != null && (c20090913cW = c13zs.LIZIZ.LJJIIJ) != null) {
            prepareData.LJJLIIIJILLIZJL = z8;
            prepareData.LJJLIIIJJI = c20090913cW.LIZ;
            prepareData.LJJLIIIJJIZ = c20090913cW.LIZIZ;
        }
        prepareData.LJJLIIIJL = (int) simVideoUrlModel.getDuration();
        if (c13zs != null) {
            prepareData.LJJLIIJ = LJI(c13zs.LIZ.getPlayVideo());
            c13zs.LIZIZ.getClass();
            prepareData.LJLLLLLL = false;
            prepareData.LJLZ = c13zs.LIZIZ.LJJIJIIJIL;
            prepareData.LJZ = 0L;
            C13ZV c13zv = c13zs.LIZIZ;
            prepareData.LJJJIL = c13zv.LJIIIZ;
            prepareData.LJJJJ = c13zv.LJIIJ;
            prepareData.LJJJJI = c13zv.LJJIJL;
            if (!TextUtils.isEmpty(null)) {
                c13zs.LIZIZ.getClass();
                prepareData.LJJLIIIIJ = null;
            }
        }
        prepareData.LJJLIIIJLLLLLLLZ = Float.valueOf(LIZ().getVolLoudUnity());
        prepareData.LJLIIL = LIZ().enableBufferTimeControl();
        prepareData.LJLIL = LIZ().cacheDuration((int) simVideoUrlModel.getDuration());
        prepareData.LJLJL = SimPlayerConfigCenter.instance().playerConfig().disableSleepResume(prepareData.LJI);
        prepareData.LJJIZ = simVideoUrlModel.isColdBoot();
        prepareData.LJJJJIZL = simVideoUrlModel.getCdnUrlExpired();
        prepareData.LJLJJLL = SimPlayerConfigCenter.instance().playerConfig().enableFileIoOpt(prepareData.LJI);
        prepareData.LJLJLJ = LIZ().resumeFileIoBlockDurationThreshold();
        prepareData.LJLJLLL = LIZ().memCacheVideoDurationThreshold();
        prepareData.LJJJJL = simVideoUrlModel.isUseMdlAndVideoCache();
        return prepareData;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0256  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.playerkit.model.PrepareData LIZJ(com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r23, boolean r24, boolean r25, boolean r26, boolean r27, boolean r28, int r29, boolean r30, java.lang.String r31, java.lang.String r32, boolean r33, boolean r34, boolean r35, com.ss.android.ugc.aweme.video.PrepareConfig r36, com.ss.android.ugc.aweme.video.PlayRequest r37) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 650
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13ZK.LIZJ(com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel, boolean, boolean, boolean, boolean, boolean, int, boolean, java.lang.String, java.lang.String, boolean, boolean, boolean, com.ss.android.ugc.aweme.video.PrepareConfig, com.ss.android.ugc.aweme.video.PlayRequest):com.ss.android.ugc.playerkit.model.PrepareData");
    }
}
