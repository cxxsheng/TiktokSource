package X;

import android.content.Context;
import android.os.Build;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.webkit.CookieManager;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.CookiesManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.constants.CommonConstants;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.player.ab.PlayerTypeAbConfig;
import com.ss.android.ugc.aweme.player.sdk.api.ISensitiveSceneTransmitter;
import com.ss.android.ugc.aweme.player.sdk.v3.PlaySessionConfig;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.video.experiment.PlayeAbReuseEngineExp;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.aweme.video.simplayer.legacy.ColdBootPlayerConfigForceHwDecodeExp;
import com.ss.android.ugc.aweme.video.simplayer.legacy.PlayerCookieLazyGetExp;
import com.ss.android.ugc.aweme.video.util.BothHWDecDeviceList;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

/* renamed from: X.13dy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20099913dy {
    public static C20124313hu LIZ;
    public static Boolean LIZIZ;
    public static boolean LIZJ;
    public static PlayerConfig LIZLLL;
    public static int LJ;

    /* JADX WARN: Removed duplicated region for block: B:242:0x08fc  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0946  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0953  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.playerkit.model.PlayerConfig LJIIIIZZ(com.ss.android.ugc.playerkit.model.PlayerConfig.Type r23, boolean r24, boolean r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20099913dy.LJIIIIZZ(com.ss.android.ugc.playerkit.model.PlayerConfig$Type, boolean, boolean):com.ss.android.ugc.playerkit.model.PlayerConfig");
    }

    public static C20063513Vm LJII() {
        return C20063513Vm.LJII();
    }

    public static ISensitiveSceneTransmitter LJIIIZ() {
        if (LIZ == null) {
            LIZ = new C20124313hu();
        }
        return LIZ;
    }

    public static void LJ() {
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin;
        if (ABManager.getInstance().getBooleanValue(true, "is_ttplayer_plugin_enabled", 31744, true) && (iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false)) != null && iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("com.ss.android.ugc.aweme.player_pluginv3")) {
            ISimPlayerService.CC.get().setUsePlugin(true);
            if (!C20101813eH.LIZ) {
                C687002fR.LIZ = true;
            }
            C20101813eH.LIZ = true;
            return;
        }
        ISimPlayerService.CC.get().setUsePlugin(false);
        C20101813eH.LIZ = false;
    }

    public static boolean LJFF() {
        boolean z;
        boolean z2;
        if (ABManager.getInstance().getIntValue(true, "player_use_codecpool", 31744, 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && z2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0036: MOVE (r6 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:17039414), block:B:15:0x0036 */
    public static String LJI(Context context) throws Throwable {
        InputStream inputStreamOpen;
        Closeable closeable;
        Closeable closeable2 = null;
        try {
            try {
                inputStreamOpen = context.getAssets().open("player/hwdec.json");
                try {
                    byte[] bArr = new byte[inputStreamOpen.available()];
                    inputStreamOpen.read(bArr);
                    String str = new String(bArr, "UTF-8");
                    IOUtils.close(inputStreamOpen);
                    return str;
                } catch (IOException e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.awe12", "gcon2", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    IOUtils.close(inputStreamOpen);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                closeable2 = closeable;
                IOUtils.close(closeable2);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            inputStreamOpen = null;
        } catch (Throwable th2) {
            th = th2;
            IOUtils.close(closeable2);
            throw th;
        }
    }

    public static void LJIIJ(PlayerConfig playerConfig) {
        if (!PlayerSettingCenter.INSTANCE.getENGINE_REUSE_DEVICE_SELF_ADAPTIVE()) {
            return;
        }
        PlayeAbReuseEngineExp.LIZ.getClass();
        if (((Boolean) PlayeAbReuseEngineExp.LIZIZ.getValue()).booleanValue()) {
            if ((RomUtils.isHuaWeiDevice() || RomUtils.isHonorDevice()) && Build.VERSION.SDK_INT >= 29) {
                playerConfig.LJJIIJZLJL = true;
                playerConfig.LJJIIZ = true;
            }
        }
    }

    public static void LIZ(PlaySessionConfig playSessionConfig) {
        boolean z;
        playSessionConfig.LIZLLL = ABManager.getInstance().getIntValue(true, "player_v3_pool_max_size", 31744, 5);
        playSessionConfig.LJ = ABManager.getInstance().getIntValue(true, "player_v3_pool_core_size", 31744, 3);
        boolean z2 = false;
        if (C20058113Tk.LJI() && ABManager.getInstance().getIntValue(true, "player_v3_session_reuse_enable", 31744, 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        playSessionConfig.LIZIZ = z;
        if (C20058113Tk.LJI() && ABManager.getInstance().getIntValue(true, "player_v3_prerender_session_reuse_enable", 31744, 0) == 1) {
            z2 = true;
        }
        playSessionConfig.LJI = z2;
        playSessionConfig.LJFF = ABManager.getInstance().getIntValue(true, "player_v3_session_pool_size", 31744, 1);
    }

    public static void LIZIZ(PlaySessionConfig playSessionConfig) {
        boolean z;
        boolean z2;
        playSessionConfig.LIZLLL = ABManager.getInstance().getIntValue(true, "player_v3_mtk_pool_max_size", 31744, 5);
        playSessionConfig.LJ = ABManager.getInstance().getIntValue(true, "player_v3_mtk_pool_core_size", 31744, 3);
        boolean z3 = false;
        if (C20058113Tk.LJI() && ABManager.getInstance().getIntValue(true, "player_v3_mtk_session_reuse_enable", 31744, 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        playSessionConfig.LIZIZ = z;
        playSessionConfig.LJFF = ABManager.getInstance().getIntValue(true, "player_v3_mtk_session_pool_size", 31744, 1);
        if (ABManager.getInstance().getIntValue(true, "player_v3_mtk_bytevc1_reuse_enable", 31744, 0) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        playSessionConfig.LJIIL = z2;
        if (C20058113Tk.LJI() && ABManager.getInstance().getIntValue(true, "player_v3_mtk_session_reuse_enable", 31744, 0) == 1) {
            z3 = true;
        }
        playSessionConfig.LJI = z3;
        playSessionConfig.LJIIJJI = true;
    }

    public static void LIZLLL(PlayerConfig playerConfig) {
        C20063713Vo c20063713Vo;
        if (((Boolean) PlayerCookieLazyGetExp.LIZ.getValue()).booleanValue()) {
            playerConfig.LJIIJJI = new InterfaceC20063813Vp() { // from class: X.13eG
            };
            return;
        }
        try {
            CookieManager cookieManager = CookieManager.getInstance();
            String str = CommonConstants.LIZ;
            String cookie = CookiesManagerEntry.getCookie(cookieManager, str, TokenCert.with("bpea-player_request_header_cookie"));
            Map<String, String> mapAddRequestHeader = TTTokenManager.addRequestHeader(str);
            c20063713Vo = new C20063713Vo();
            c20063713Vo.LIZ = cookie;
            c20063713Vo.LIZIZ = mapAddRequestHeader;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.sim1.awe12", "gtokcon", "java/lang/Throwable", ProfileManager.VERSION);
            c20063713Vo = null;
        }
        playerConfig.LJIIL = c20063713Vo;
    }

    public static void LIZJ(PlayerConfig playerConfig) throws Throwable {
        boolean z;
        BothHWDecDeviceList bothHWDecDeviceList;
        List<String> list;
        SparseIntArray sparseIntArray = new SparseIntArray();
        SparseArray sparseArray = new SparseArray();
        sparseIntArray.put(28, 1);
        sparseArray.put(29, Float.valueOf(0.25f));
        sparseArray.put(30, Float.valueOf(-18.0f));
        sparseArray.put(31, Float.valueOf(8.0f));
        sparseArray.put(32, Float.valueOf(0.007f));
        sparseIntArray.put(72, 1);
        sparseIntArray.put(57, 1);
        sparseIntArray.put(60, 1);
        sparseIntArray.put(61, CameraPositionSearchWaitTime.DEFAULT);
        sparseIntArray.put(85, 1);
        sparseIntArray.put(55, 1);
        sparseIntArray.put(65, 1);
        sparseIntArray.put(84, 1);
        sparseIntArray.put(24, 1);
        playerConfig.LJJIIJ = 1;
        playerConfig.LJJII = true;
        if (((Boolean) ColdBootPlayerConfigForceHwDecodeExp.LIZ.getValue()).booleanValue()) {
            sparseIntArray.put(17, 1);
            sparseIntArray.put(16, 1);
            playerConfig.LJJIJLIJ();
            playerConfig.LJJIL();
        } else {
            if (LIZIZ == null) {
                String strLJI = LJI(AppContextManager.INSTANCE.getApplicationContext());
                if (strLJI != null && (bothHWDecDeviceList = (BothHWDecDeviceList) GsonProtectorUtils.fromJson(new Gson(), strLJI, BothHWDecDeviceList.class)) != null && (list = bothHWDecDeviceList.deviceList) != null && list.contains(Build.MODEL.toLowerCase())) {
                    z = true;
                } else {
                    z = false;
                }
                LIZIZ = Boolean.valueOf(z);
            }
            if (LIZIZ.booleanValue()) {
                sparseIntArray.put(17, 1);
                sparseIntArray.put(16, 1);
                playerConfig.LJJIJLIJ();
                playerConfig.LJJIL();
            } else {
                PlayerTypeAbConfig playerTypeAbConfigLIZ = C20048913Pw.LIZ();
                if (playerTypeAbConfigLIZ != null) {
                    sparseIntArray.put(17, playerTypeAbConfigLIZ.LIZJ);
                    sparseIntArray.put(16, playerTypeAbConfigLIZ.LIZIZ);
                    if (playerTypeAbConfigLIZ.LIZJ == 1) {
                        playerConfig.LJJIJLIJ();
                    }
                    if (playerTypeAbConfigLIZ.LIZIZ == 1) {
                        playerConfig.LJJIL();
                    }
                }
            }
        }
        sparseIntArray.put(2, 1);
        sparseIntArray.put(41, 1);
        sparseIntArray.put(3, 1000);
        sparseIntArray.put(4, 5000);
        sparseIntArray.put(15, 1);
        playerConfig.LJJJJJ = true;
        playerConfig.LJJJJJL = false;
        playerConfig.LJJJJLI = 30000;
        playerConfig.LJJJJL = 6;
        PlayerConfig.BufferConfig bufferConfig = new PlayerConfig.BufferConfig();
        bufferConfig.mNetBlockDurationInitial = LivePhotoEditExperiments.DEFAULT;
        bufferConfig.mNetBlockDurationMax = 5000;
        bufferConfig.mNetBlockIncFactor = 9.0f;
        bufferConfig.mInteractionBlockDurationPreloaded = 400;
        bufferConfig.mInteractionBlockDurationNonPreloaded = 800;
        playerConfig.LJJJJIZL = bufferConfig;
        C20100713e6 c20100713e6 = new C20100713e6();
        c20100713e6.LIZIZ = 1048576;
        c20100713e6.LIZJ = 409600;
        c20100713e6.LIZLLL = 1;
        c20100713e6.LJ = 1;
        c20100713e6.LJFF = 2;
        c20100713e6.LJI = 0;
        c20100713e6.LJIIIIZZ = 1;
        c20100713e6.LJIIIZ = 2;
        c20100713e6.LJIIJ = 5000;
        c20100713e6.LJIIJJI = 10000;
        c20100713e6.LJIIL = 0;
        c20100713e6.LJIILL = 0;
        c20100713e6.LJIILJJIL = 0;
        c20100713e6.LJIILIIL = 0;
        playerConfig.LJII = c20100713e6;
        sparseIntArray.put(33, 15);
        sparseIntArray.put(56, 15);
        playerConfig.LJJI = 1;
        playerConfig.LJIILLIIL = true;
        playerConfig.LJIILIIL = true;
        playerConfig.LJIILJJIL = 1;
        playerConfig.LJJIFFI = 512000;
        LIZLLL(playerConfig);
        playerConfig.LJIJJ = C20063513Vm.LJII();
        playerConfig.LJIJJLI = LIZ;
        playerConfig.LJFF = sparseIntArray;
        playerConfig.LJI = sparseArray;
    }
}
