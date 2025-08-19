package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.SparseIntArray;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.aweme.player.sdk.impl.util.EngineDaspParamHelper;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.DashPlayInfo;
import com.ss.android.ugc.playerkit.model.EffectInfo;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.model.meta.VideoTagInfo;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.radar.trace.TraceDumpManager;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.utils.Error;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.13Wk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20065913Wk extends C20049813Qf {
    public static boolean E = true;
    public String A;
    public String B;
    public final C0IMW C;
    public boolean D;
    public final C20067213Wx c;
    public final EngineDaspParamHelper d;
    public int e;
    public boolean f;
    public boolean g;
    public Bundle h;
    public DashPlayInfo i;
    public final C20068313Xi j;
    public long k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f4089m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f4090t;
    public int u;
    public boolean v;
    public int w;
    public int x;
    public boolean y;
    public int z;

    /* JADX WARN: Removed duplicated region for block: B:147:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0555  */
    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(java.util.Map<java.lang.String, java.lang.Object> r23) {
        /*
            Method dump skipped, instructions count: 2889
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20065913Wk.LJJ(java.util.Map):void");
    }

    public final void LJIIL() {
        C13XJ player = this.b.getPlayer();
        if (player != null && LJIJJ(19, 2) == 1) {
            Bundle bundle = new Bundle();
            bundle.putInt("action", 19);
            bundle.putInt("int_value", 0);
            bundle.putInt("effect_type", 2);
            player.setEffect(bundle);
            this.q = 2;
        }
    }

    @Override // X.C20049813Qf, X.C13X4
    public final Map<String, String> LJIIJ() {
        LJJIFFI();
        if (!PlayerSettingCenter.getOpenStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OnVideoPlayQuality key ");
            sb.append(this.A);
            sb.append(" key2 ");
            sb.append(this.B);
            sb.append(" effectFlag ");
            sb.append(this.k);
            PlayerLog.LIZIZ("EngineEffectHelper", StringBuilderCache.release(sb));
        }
        HashMap map = new HashMap();
        map.put("effect_flag", String.valueOf(this.k));
        map.put("aes_disable_code", String.valueOf(this.e));
        return map;
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJIILIIL() {
        if (PlayerSettingCenter.getForceCloseEffect()) {
            return;
        }
        C13XJ player = this.b.getPlayer();
        SparseIntArray options = this.b.getOptions();
        PlayerConfig playerConfigLJJJJL = this.b.LJJJJL();
        if (player != null && options != null && playerConfigLJJJJL != null && playerConfigLJJJJL.getContext() != null) {
            boolean z = true;
            if (this.s != 1) {
                boolean zLJIJ = LJIJ(null);
                if (options.get(62, 1) != 1) {
                    z = false;
                }
                if (zLJIJ && !PlayerSettingCenter.INSTANCE.getDelayInitSr()) {
                    LJJI(z);
                    LJIILL();
                }
            }
        }
    }

    public final void LJIILL() {
        C13XJ player = this.b.getPlayer();
        if (player == null) {
            return;
        }
        if (!PlayerSettingCenter.INSTANCE.getSR_TEXTURE_DYNAMIC_CONTROL()) {
            player.openTextureSR(true, false);
            this.f4089m = 2;
            SimRadar.keyScan(this.b, "EngineEffectHelper: disableTextureSR disable SR_TEXTURE_DYNAMIC_CONTROL", new Object[0]);
            return;
        }
        int i = this.c.i;
        if (i == 0) {
            SimRadar.keyScan(this.b, "EngineEffectHelper: disableTextureSR engine state init", new Object[0]);
        } else {
            if (i == -1) {
                SimRadar.keyScan(this.b, "EngineEffectHelper: disableTextureSR engine state unknown", new Object[0]);
                return;
            }
            player.openTextureSR(true, false);
            this.f4089m = 2;
            SimRadar.keyScan(this.b, "EngineEffectHelper: disableTextureSR engine reuse", new Object[0]);
        }
    }

    public final void LJJIFFI() {
        this.k = this.l + (this.f4089m * 10) + (this.n * 100) + (this.o * 1000) + (this.p * ImSdkSlowDbOpCostLimitSettings.DEFAULT) + (this.q * 100000) + (this.r * 1000000) + (this.s * 10000000) + (this.f4090t * 100000000) + (this.u * 1000000000);
    }

    @Override // X.C20049813Qf, X.C13X4
    public final Map<String, String> LJIL() {
        LJJIFFI();
        if (!PlayerSettingCenter.getOpenStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OnVideoPlayEnd key ");
            sb.append(this.A);
            sb.append(" key2 ");
            sb.append(this.B);
            sb.append(" effectFlag ");
            sb.append(this.k);
            PlayerLog.LIZIZ("EngineEffectHelper", StringBuilderCache.release(sb));
        }
        HashMap map = new HashMap();
        map.put("effect_flag", String.valueOf(this.k));
        map.put("sr_strength", String.valueOf(this.z));
        map.put("aes_disable_code", String.valueOf(this.e));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LJIJJ(19, 28));
        sb2.append("");
        map.put("is_aes_success", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(LJIJJ(126, 28));
        sb3.append("");
        map.put("aes_fail_code", StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(LJIJJ(19, 30));
        sb4.append("");
        map.put("is_bright_balance_success", StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(LJIJJ(126, 30));
        sb5.append("");
        map.put("bright_balance_fail_code", StringBuilderCache.release(sb5));
        return map;
    }

    @Override // X.C20049813Qf, X.InterfaceC20049713Qe
    public final boolean LIZLLL(PlayerCommand playerCommand) {
        if (playerCommand == C20066013Wl.e) {
            return true;
        }
        return false;
    }

    @Override // X.C20049813Qf, X.InterfaceC20049713Qe
    public final <T> T execCommand(PlayerCommand<T> playerCommand) {
        if (playerCommand == C20066013Wl.e) {
            boolean z = true;
            if (this.s != 1) {
                z = false;
            }
            return (T) Boolean.valueOf(z);
        }
        return null;
    }

    public static boolean LJI(VideoTagInfo videoTagInfo) {
        if (!PlayerSettingCenter.getAesBoostConfig().getEnableVideoTag()) {
            return false;
        }
        if (videoTagInfo == null) {
            return PlayerSettingCenter.getAesBoostConfig().getEnableVideoTagInvalid();
        }
        String strVideoTagV2Level1 = videoTagInfo.VideoTagV2Level1();
        if (strVideoTagV2Level1.isEmpty()) {
            return PlayerSettingCenter.getAesBoostConfig().getEnableVideoTagInvalid();
        }
        List<String> enableVideoTagList = PlayerSettingCenter.getAesBoostConfig().getEnableVideoTagList();
        if (C13QW.LIZ(enableVideoTagList) || !enableVideoTagList.contains(strVideoTagV2Level1)) {
            return false;
        }
        return true;
    }

    public final boolean LJIJJLI(Map<String, Object> map) {
        if (LJIJ(map)) {
            PrepareData prepareData = (PrepareData) C20049913Qg.LIZ("header_prepare_data", map);
            if (prepareData != null && prepareData.LIZJ() != null && prepareData.LIZJ().LJJI != null && prepareData.LIZJ().LJJI.LIZIZ) {
                return true;
            }
            if (map.get("is_open_super_resolution") != null && (map.get("is_open_super_resolution") instanceof Boolean)) {
                return ((Boolean) map.get("is_open_super_resolution")).booleanValue();
            }
            return false;
        }
        return false;
    }

    public final void LJIILLIIL(EffectInfo effectInfo) {
        List<Bitmap> list;
        C13XJ player = this.b.getPlayer();
        if (player != null && effectInfo != null && (list = effectInfo.LIZLLL) != null) {
            List<Float> list2 = effectInfo.LIZJ;
            Bundle bundle = new Bundle();
            bundle.putInt("action", 21);
            int i = 2;
            bundle.putInt("effect_type", 2);
            if (list.size() > 1) {
                HashMap map = new HashMap();
                for (int i2 = 0; i2 < list.size(); i2++) {
                    map.put(Integer.valueOf(i2), list.get(i2));
                }
                bundle.putSerializable("lut_bitmap_multi", map);
            } else {
                bundle.putParcelable("lut_bitmap", list.get(0));
            }
            if (list2 != null && !list2.isEmpty()) {
                if (list2.size() > 1) {
                    HashMap map2 = new HashMap();
                    for (int i3 = 0; i3 < list2.size(); i3++) {
                        map2.put(Integer.valueOf(i3), list2.get(i3));
                    }
                    bundle.putSerializable("strength_multi", map2);
                } else {
                    bundle.putFloat("strength", list2.get(0).floatValue());
                }
            }
            bundle.putInt("use_effect", effectInfo.LJ ? 1 : 0);
            player.setEffect(bundle);
            if (effectInfo.LJ) {
                i = 1;
            }
            this.q = i;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x015d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIJ(java.util.Map<java.lang.String, java.lang.Object> r13) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20065913Wk.LJIJ(java.util.Map):boolean");
    }

    public final void LJJI(boolean z) {
        Context context;
        boolean z2;
        TraceDumpManager.LIZ();
        C13XJ player = this.b.getPlayer();
        SparseIntArray options = this.b.getOptions();
        PlayerConfig playerConfigLJJJJL = this.b.LJJJJL();
        if (player == null || options == null || playerConfigLJJJJL == null || (context = playerConfigLJJJJL.getContext()) == null || this.s == 1) {
            return;
        }
        player.asyncInitSR(z);
        if (options.get(66) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        player.dynamicControlSR(z2);
        player.setSrMaxTexureSize(playerConfigLJJJJL.LJJIJIIJI, playerConfigLJJJJL.LJJIJIIJIL);
        player.ignoreSRResolutionLimit(playerConfigLJJJJL.LJJIL);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getPath());
        sb.append("/player/");
        String strRelease = StringBuilderCache.release(sb);
        File file = new File(strRelease);
        if (!file.exists()) {
            file.mkdirs();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getPath());
        sb2.append("/playerCache/");
        String strRelease2 = StringBuilderCache.release(sb2);
        File file2 = new File(strRelease2);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getPath());
        sb3.append("/playerDspSo/");
        String strRelease3 = StringBuilderCache.release(sb3);
        File file3 = new File(strRelease3);
        if (!file3.exists()) {
            file3.mkdirs();
        }
        PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
        if (playerSettingCenter.getConfigBmfWithBundle()) {
            Bundle bundle = new Bundle();
            bundle.putInt("effect_type", 5);
            bundle.putInt("action", 21);
            bundle.putInt("srAlgType", this.w);
            bundle.putInt("sr_backend", playerSettingCenter.getBmfSrBackend());
            bundle.putInt("scale_type", playerSettingCenter.getBmfSrScaleType());
            bundle.putInt("pool_size", playerSettingCenter.getBmfSrPoolSize());
            bundle.putString("kernelBinPath", strRelease);
            bundle.putString("oclModleName", "oclModuleName");
            bundle.putString("dspModleName", "dspModuleName");
            bundle.putString("programCacheDir", strRelease2);
            bundle.putString("lib_path", strRelease3);
            bundle.putInt("use_bmf_component", playerSettingCenter.getEnableBmfInApp());
            bundle.putInt("bmf_direct_invoke", PlayerSettingCenter.getEnableBmfDirectInvoke());
            if (PlayerSettingCenter.isDisableReinitEffectWhenTextureTargetChanged()) {
                bundle.putInt("disable_reinit_effect_when_textarget_change", 1);
            }
            Bundle bundle2 = new Bundle();
            if (this.y) {
                if (this.z <= 0) {
                    if (PlayerSettingCenter.getPlayerKitDefaultMultiSharpLevel() != -100) {
                        this.z = PlayerSettingCenter.getPlayerKitDefaultMultiSharpLevel();
                    } else {
                        this.z = TextureRenderKeys.SHARP_LEVEL_DEFAULT;
                    }
                }
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("bmf_init_allow_fallback", PlayerSettingCenter.getSrSharpenAllowFallback());
                bundle3.putInt("bmf_sr_init_sharp_levels", TextureRenderKeys.SHARP_LEVEL_DEFAULT | TextureRenderKeys.SHARP_LEVEL_MEDIUM | TextureRenderKeys.SHARP_LEVEL_WEAK | TextureRenderKeys.SHARP_LEVEL_STRONG);
                if (!PlayerSettingCenter.getPlayerKitSrSpModelName().isEmpty()) {
                    bundle3.putString("bmf_sr_init_model_name", PlayerSettingCenter.getPlayerKitSrSpModelName());
                }
                bundle3.putString("dm_init_host", PlayerSettingCenter.getSrSharpenDownloadModelConfigHost());
                bundle3.putString("dm_init_accesskey", PlayerSettingCenter.getSrSharpenDownloadModelConfigAccessKey());
                bundle3.putInt("bmf_sr_init_model_source", PlayerSettingCenter.getSrSharpenDownloadModelConfigSource());
                bundle.putBundle("init_config_bundle", bundle3);
                if (PlayerSettingCenter.getEnableBmfMultiSharpenSrRandom()) {
                    int iCurrentTimeMillis = (int) (System.currentTimeMillis() % 4);
                    if (iCurrentTimeMillis != 1) {
                        if (iCurrentTimeMillis != 2) {
                            if (iCurrentTimeMillis != 3) {
                                this.z = TextureRenderKeys.SHARP_LEVEL_MEDIUM;
                            } else {
                                this.z = TextureRenderKeys.SHARP_LEVEL_WEAK;
                            }
                        } else {
                            this.z = TextureRenderKeys.SHARP_LEVEL_STRONG;
                        }
                    } else {
                        this.z = TextureRenderKeys.SHARP_LEVEL_DEFAULT;
                    }
                }
                bundle2.putInt("sharp_level", this.z);
                bundle.putBundle("pro_config_bun", bundle2);
            }
            if (PlayerSettingCenter.getEnableSuperResolutionWhiteMarginControl()) {
                bundle2.putInt("sharp_level_enable_overshoot_reduction", 1);
                bundle2.putFloat("sharp_level_overshoot_threshold", PlayerSettingCenter.getSuperResolutionWhiteMarginControlThreshold());
                bundle2.putFloat("sharp_level_overshoot_coeff", PlayerSettingCenter.getSuperResolutionWhiteMarginControlCoeff());
                bundle2.putInt("sharp_level_disable_mvp_cvt", PlayerSettingCenter.getSuperResolutionDisableMVPCVT() ? 1 : 0);
                bundle.putBundle("pro_config_bun", bundle2);
            }
            player.setEffect(bundle);
        } else {
            player.setSRInitConfig(this.w, strRelease, "strOclModuleName", "strDspModuleName", playerSettingCenter.getBmfSrBackend(), playerSettingCenter.getBmfSrScaleType(), playerSettingCenter.getBmfSrPoolSize());
        }
        if (playerSettingCenter.getOPEN_SR_OPT_FOR_MALI()) {
            Bundle bundle4 = new Bundle();
            bundle4.putBoolean("srIsMaliSync", false);
            player.setLensParams(bundle4);
        }
        this.v = true;
        TraceDumpManager.LIZ();
    }

    public final int LJIJJ(int i, int i2) {
        VideoSurface textureSurface;
        C13XJ player = this.b.getPlayer();
        if (player != null && (textureSurface = player.getTextureSurface()) != null) {
            return textureSurface.getIntOption(i, i2);
        }
        return 0;
    }

    public final void LJII(boolean z, Bundle bundle) {
        C13XJ player;
        if (PlayerSettingCenter.getForceCloseEffect() || !PlayerSettingCenter.INSTANCE.getOPEN_CROP_SR() || (player = this.b.getPlayer()) == null || this.s == 1) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putInt("action", 21);
        bundle2.putInt("effect_type", 11);
        if (z && bundle != null && bundle.containsKey("width") && bundle.containsKey("height") && bundle.containsKey("x") && bundle.containsKey("y")) {
            bundle2.putFloat("width", bundle.getFloat("width"));
            bundle2.putFloat("height", bundle.getFloat("height"));
            bundle2.putFloat("x", bundle.getFloat("x"));
            bundle2.putFloat("y", bundle.getFloat("y"));
            bundle2.putInt("use_effect", 1);
            bundle2.putInt("int_value", 1);
            player.setIntOption(199, 1);
            this.f = true;
            player.setEffect(bundle2);
            this.o = 1;
            return;
        }
        if (!this.f) {
            return;
        }
        bundle2.putInt("int_value", 0);
        player.setEffect(bundle2);
        this.o = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float LJFF(java.util.Map r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20065913Wk.LJFF(java.util.Map, boolean):float");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(android.os.Bundle r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20065913Wk.LJIIJJI(android.os.Bundle, boolean):void");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.13Xi] */
    public C20065913Wk(InterfaceC20049613Qd interfaceC20049613Qd, C20067213Wx c20067213Wx, EngineDaspParamHelper engineDaspParamHelper) {
        super(interfaceC20049613Qd);
        this.j = new VideoEngineCallback() { // from class: X.13Xi
            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ String getEncryptedLocalTime() {
                return VideoEngineCallback.CC.$default$getEncryptedLocalTime(this);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onABRPredictBitrate(int i, int i2) {
                VideoEngineCallback.CC.$default$onABRPredictBitrate(this, i, i2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onAVBadInterlaced(Map map) {
                VideoEngineCallback.CC.$default$onAVBadInterlaced(this, map);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onBufferEnd(int i) {
                VideoEngineCallback.CC.$default$onBufferEnd(this, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onBufferStart(int i, int i2, int i3) {
                VideoEngineCallback.CC.$default$onBufferStart(this, i, i2, i3);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onBufferingUpdate(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onCompletion(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onCompletion(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onCurrentPlaybackTimeUpdate(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onCurrentPlaybackTimeUpdate(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onError(Error error) {
                VideoEngineCallback.CC.$default$onError(this, error);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFirstFrameAfterSurfaceChanged(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onFirstFrameAfterSurfaceChanged(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFrameAboutToBeRendered(TTVideoEngine tTVideoEngine, int i, long j, long j2, Map map) {
                VideoEngineCallback.CC.$default$onFrameAboutToBeRendered(this, tTVideoEngine, i, j, j2, map);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFrameDraw(int i, Map map) {
                VideoEngineCallback.CC.$default$onFrameDraw(this, i, map);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onLoadStateChanged(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onPlaybackStateChanged(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onPrepare(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onPrepare(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onPrepared(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onPrepared(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onReadyForDisplay(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onReadyForDisplay(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onRefreshSurface(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onRenderStart(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onRenderStart(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onSARChanged(int i, int i2) {
                VideoEngineCallback.CC.$default$onSARChanged(this, i, i2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
                return VideoEngineCallback.CC.$default$onSetSurface(this, tTVideoEngine, videoSurface, surface);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onStreamChanged(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoEngineAutoReleased(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onVideoEngineAutoReleased(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
                VideoEngineCallback.CC.$default$onVideoSizeChanged(this, tTVideoEngine, i, i2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoStatusException(int i) {
                VideoEngineCallback.CC.$default$onVideoStatusException(this, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoStreamBitrateChanged(Resolution resolution, int i) {
                VideoEngineCallback.CC.$default$onVideoStreamBitrateChanged(this, resolution, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoURLRouteFailed(Error error, String str) {
                VideoEngineCallback.CC.$default$onVideoURLRouteFailed(this, error, str);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onInfoIdChanged(int i) {
                C13R3 c13r3;
                C13XJ player;
                VideoRef videoRef;
                List<VideoInfo> videoInfoList;
                C20065913Wk c20065913Wk = this.a;
                DashPlayInfo dashPlayInfo = c20065913Wk.i;
                if (dashPlayInfo != null && (c13r3 = dashPlayInfo.LIZIZ) != null && c13r3.LIZ != null && (player = c20065913Wk.b.getPlayer()) != null && PlayerSettingCenter.getDashAbrClose1080Sr() && c20065913Wk.v) {
                    VideoModel videoModel = c20065913Wk.i.LIZIZ.LIZ;
                    if ((videoModel instanceof VideoModel) && SessionManager.LJJIIZ.LJJIIJZLJL == ManualResolution.Manual_Auto && (videoRef = videoModel.getVideoRef()) != null && (videoInfoList = videoRef.getVideoInfoList()) != null) {
                        for (VideoInfo videoInfo : videoInfoList) {
                            if (videoInfo != null && videoInfo.mInfoId == i) {
                                if (videoInfo.getMediatype() == VideoRef.TYPE_VIDEO) {
                                    if (videoInfo.mVHeight >= 1080 && videoInfo.mVWidth >= 1080) {
                                        player.openTextureSR(true, false);
                                        return;
                                    } else {
                                        player.openTextureSR(true, true);
                                        return;
                                    }
                                }
                                return;
                            }
                        }
                    }
                }
            }
        };
        this.k = 0L;
        this.l = 0;
        this.f4089m = 0;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.f4090t = 0;
        this.u = 0;
        this.w = 1;
        this.x = -1;
        this.y = false;
        this.z = -1;
        this.C = new C0IMW();
        this.D = false;
        this.c = c20067213Wx;
        this.d = engineDaspParamHelper;
    }
}
