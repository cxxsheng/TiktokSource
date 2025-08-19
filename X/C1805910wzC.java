package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.share.BdpShareCallback;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.thread.HandlerThreadUtil;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.appbase.service.protocol.share.constant.ShareAppMsgError;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester;
import com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.minigame.merge.option.share.ShareInfoModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wzC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1805910wzC {
    public final InterfaceC1806100wzV LIZ;
    public final BdpShareCallback LIZIZ;
    public final C1805760wyx LIZJ;
    public InterfaceC1806180wzd LIZLLL;
    public BdpHandler LJ;
    public C1806080wzT LJFF;
    public final AtomicBoolean LJI = new AtomicBoolean(false);

    public static boolean LJ() {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_video_clip_strategy");
        if (settingJson == null || settingJson.optInt("enable", 1) == 1) {
            return true;
        }
        return false;
    }

    public final void LJFF(ShareAppMsgError shareAppMsgError) {
        C1805760wyx c1805760wyx = this.LIZJ;
        if (c1805760wyx != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shareFailType:");
            sb.append(shareAppMsgError);
            c1805760wyx.LIZ("fail", StringBuilderCache.release(sb));
        }
        this.LIZ.LIZ(shareAppMsgError);
    }

    public static String LIZLLL(ShareInfoModel shareInfoModel) {
        if (TextUtils.equals(shareInfoModel.innerChannel, UGCMonitor.TYPE_VIDEO) && shareInfoModel.isExtraContainVideoPath()) {
            String strLJFF = shareInfoModel.getExtra().LJFF();
            if (!strLJFF.endsWith("shareVideo.mp4") && !strLJFF.endsWith("merged.mp4")) {
                return UGCMonitor.TYPE_VIDEO;
            }
            return "screen_record";
        }
        if (TextUtils.equals(shareInfoModel.innerChannel, "picture")) {
            return UGCMonitor.TYPE_ARTICLE;
        }
        return shareInfoModel.innerChannel;
    }

    public final void LIZ(InterfaceC1806210wzg interfaceC1806210wzg, int i, String str) {
        if (this.LJI.compareAndSet(false, true)) {
            InterfaceC1806180wzd interfaceC1806180wzd = this.LIZLLL;
            if (interfaceC1806180wzd != null) {
                interfaceC1806180wzd.cancelClip();
                AppBrandLogger.i("ShareInfoConverter", "mClipTask.cancelClip() failType:", Integer.valueOf(i));
            }
            ((C1805920wzD) interfaceC1806210wzg).LIZ(i, null, str);
        }
    }

    public final void LIZIZ(final BdpAppContext bdpAppContext, final ShareInfoModel shareInfoModel, final String str) {
        C1805760wyx c1805760wyx;
        C1805840wz5 c1805840wz5 = (C1805840wz5) shareInfoModel.shareExtra;
        if ((c1805840wz5.LIZIZ() == null || TextUtils.isEmpty(c1805840wz5.LJFF()) || !LJ()) && (c1805760wyx = this.LIZJ) != null) {
            BdpThreadUtil.runOnUIThread(new RunnableC1805770wyy(c1805760wyx));
        }
        C1803860wvt c1803860wvt = new C1803860wvt(new Runnable() { // from class: X.0wzE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    this.d.LIZJ(bdpAppContext, shareInfoModel, str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.mi.me.m.sha.ShareInfoConverter$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    AppBrandLogger.e("ShareInfoConverter", "convertShareInfo", th);
                    C1805910wzC c1805910wzC = this.d;
                    String message = th.getMessage();
                    C1805760wyx c1805760wyx2 = c1805910wzC.LIZJ;
                    if (c1805760wyx2 != null) {
                        c1805760wyx2.LIZ("fail", message);
                    }
                    c1805910wzC.LIZ.onInternalError(message);
                }
            }
        });
        c1803860wvt.LIZ = ThreadPools.longIO();
        c1803860wvt.LIZ(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v64, types: [X.0wzT] */
    public final void LIZJ(final BdpAppContext bdpAppContext, ShareInfoModel shareInfoModel, final String str) throws JSONException {
        boolean z;
        ShareInfoModel shareInfoModel2;
        int i;
        boolean z2;
        boolean zOptBoolean;
        C1806160wzb c1806160wzb = new C1806160wzb();
        AppBrandLogger.d("ShareInfoConverter", "convertShareInfo shareInfoModel:", shareInfoModel, "sharePosition:", str);
        if (shareInfoModel.isVideoShare && shareInfoModel.getExtra().LIZIZ() != null && shareInfoModel.getExtra().LJ() != null) {
            LJFF(ShareAppMsgError.STICKER_ID_AND_CUT_TEMPLATE_ID_BOTH_EXIST);
            return;
        }
        HostAppInfoUtil.getHostApplication();
        final String strLIZLLL = LIZLLL(shareInfoModel);
        C1805840wz5 extra = shareInfoModel.getExtra();
        final String strLIZ = extra.LIZ();
        final String strLIZIZ = extra.LIZIZ();
        final int iLJI = extra.LJI();
        int i2 = C482310Ip0.LIZIZ;
        C0J9U.LJFF(new Runnable() { // from class: X.0IpL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_publish_click", bdpAppContext, null, null);
                c473260IaPLIZ.LIZ.kv("position", str);
                c473260IaPLIZ.LIZ.kv("content_type", strLIZLLL);
                c473260IaPLIZ.LIZ.kv("alias_id", strLIZ);
                c473260IaPLIZ.LIZ.kv("filter_id", strLIZIZ);
                c473260IaPLIZ.LIZ.kv("auto_music", Integer.valueOf(iLJI));
                C482310Ip0.LJ(bdpAppContext, c473260IaPLIZ);
                c473260IaPLIZ.LIZ();
            }
        }, ThreadPools.backGround(), true);
        boolean zLIZ = ((SuffixMetaServiceInterface) bdpAppContext.getService(SuffixMetaServiceInterface.class)).get().LIZ(shareInfoModel);
        String str2 = null;
        if (!TextUtils.isEmpty(shareInfoModel.imageUrl) || zLIZ) {
            ShareRequester shareRequester = new ShareRequester(bdpAppContext);
            String str3 = shareInfoModel.imageUrl;
            if (str3 == null) {
                str3 = "";
            }
            NetResult netResult = (NetResult) shareRequester.LJIIL(0, str3, zLIZ).getOrNull(5L, TimeUnit.SECONDS);
            if (netResult != null) {
                str2 = (String) netResult.data;
            }
            shareInfoModel.imageUrl = str2;
        }
        if (extra.LIZIZ() != null) {
            z = true;
        } else {
            z = false;
        }
        NetResult<ShareInfoModel> orNull = new ShareRequester(bdpAppContext).LJIIJ(shareInfoModel, ImSdkSlowDbOpCostLimitSettings.DEFAULT).getOrNull(ImSdkSlowDbOpCostLimitSettings.DEFAULT, TimeUnit.MILLISECONDS);
        if (orNull != null && (shareInfoModel2 = orNull.data) != null) {
            C1805840wz5 extra2 = shareInfoModel2.getExtra();
            if (shareInfoModel2.isVideoShare && extra2.LJFF() != null) {
                SchemaInfo schemeInfo = shareInfoModel2.getAppInfo().getSchemeInfo();
                if (schemeInfo != null && schemeInfo.getBdpLog() != null) {
                    String strOptString = schemeInfo.getBdpLog().optString("activity_task_token", "");
                    if (!strOptString.isEmpty()) {
                        extra2.updateData("activity_task_token", strOptString);
                    }
                    extra2.updateData("launch_from", schemeInfo.getLaunchFrom());
                    extra2.updateData("location", schemeInfo.getLocation());
                }
                JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL(GameSettings.MG_HLG_CONFIG.toString());
                if (jSONObjectLIZLLL != null) {
                    zOptBoolean = jSONObjectLIZLLL.optBoolean("enable_red_packet", false);
                } else {
                    zOptBoolean = false;
                }
                if (zOptBoolean) {
                    extra2.updateData("show_rp_component_switch", Boolean.TRUE);
                    extra2.updateData("red_packet_business_type", "micro_game");
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("mp_id", shareInfoModel2.getAppInfo().getAppId());
                    jSONObject.put("mp_name", shareInfoModel2.getAppInfo().getAppName());
                    jSONObject.put("_param_for_special", "micro_game");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.sha.sha65", "uex", "org/json/JSONException", ProfileManager.VERSION);
                }
                extra2.updateData("track_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("mp_id", shareInfoModel2.getAppInfo().getAppId());
                    jSONObject2.put("mp_name", shareInfoModel2.getAppInfo().getAppName());
                    jSONObject2.put("_param_for_special", "micro_game");
                    jSONObject2.put("launch_from", shareInfoModel2.getAppInfo().getLaunchFrom());
                    jSONObject2.put("location", shareInfoModel2.getAppInfo().getLocation());
                    jSONObject2.put(Scene.SCENE_SERVICE, shareInfoModel2.getAppInfo().getScene());
                    jSONObject2.put("bdp_log", shareInfoModel2.getAppInfo().getBdpLog());
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.mi.me.m.sha.sha65", "uex", "org/json/JSONException", ProfileManager.VERSION);
                }
                extra2.updateData("spring_mob_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            }
            final String strLIZ2 = extra2.LIZ();
            final String strLIZIZ2 = extra2.LIZIZ();
            final int iLJI2 = extra2.LJI();
            C0J9U.LJFF(new Runnable() { // from class: X.0IpN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_publish_audit", bdpAppContext, null, null);
                    c473260IaPLIZ.LIZ.kv("position", str);
                    c473260IaPLIZ.LIZ.kv("content_type", strLIZLLL);
                    c473260IaPLIZ.LIZ.kv("alias_id", strLIZ2);
                    c473260IaPLIZ.LIZ.kv("filter_id", strLIZIZ2);
                    c473260IaPLIZ.LIZ.kv("auto_music", Integer.valueOf(iLJI2));
                    c473260IaPLIZ.LIZ();
                }
            }, ThreadPools.backGround(), true);
            String strLIZIZ3 = shareInfoModel2.getExtra().LIZIZ();
            if (strLIZIZ3 != null) {
                AppBrandLogger.i("ShareInfoConverter", "shareWith cutTemplateId:", strLIZIZ3);
                AbstractC1806040wzP clipManager = ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).getClipManager();
                String strLJFF = shareInfoModel2.getExtra().LJFF();
                if (clipManager != null) {
                    clipManager.LIZ();
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zLJ = LJ();
                if (z2 && zLJ && shareInfoModel2.isVideoShare) {
                    AppBrandLogger.i("ShareInfoConverter", "enableClip videoPath:", strLJFF);
                    if (strLJFF == null) {
                        c1806160wzb.LIZ = 0;
                        c1806160wzb.LIZIZ = "success";
                        i = 2;
                        AppBrandLogger.i("ShareInfoConverter", "not silent clip");
                    } else {
                        c1806160wzb.LIZ = 1;
                        final C1805920wzD c1805920wzD = new C1805920wzD(this, bdpAppContext, System.currentTimeMillis(), shareInfoModel2, c1806160wzb, str, strLIZLLL, strLIZIZ3);
                        AppBrandLogger.d("ShareInfoConverter", "registerAutoCancelClipLegal");
                        BdpHandler bdpHandler = new BdpHandler(HandlerThreadUtil.getBackgroundHandlerThread().getLooper());
                        QmiHandler.setName2(bdpHandler, "ShareInfoConverter_registerAutoCancelClipLegal_mListenClipOverLimitTimeHandler");
                        BdpHandler bdpHandler2 = bdpHandler;
                        this.LJ = bdpHandler2;
                        bdpHandler2.postDelayed(new Runnable(c1805920wzD) { // from class: X.0wzW
                            public CallbackRunnable _d_p;
                            public final InterfaceC1806210wzg a;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.b.LIZ(this.a, 4, "clipOverTime");
                            }

                            {
                                this.a = c1805920wzD;
                            }
                        }, 30000L);
                        this.LJFF = new C1783740wPR(c1805920wzD) { // from class: X.0wzT
                            public final InterfaceC1806210wzg LIZ;

                            @Override // X.C1783740wPR, X.InterfaceC486690Iw4
                            public final void onBackground() {
                                this.LIZIZ.LIZ(this.LIZ, 5, "in background");
                            }

                            {
                                this.LIZ = c1805920wzD;
                            }
                        };
                        ((MiniAppStatusService) bdpAppContext.getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZIZ(this.LJFF);
                        BdpShareCallback bdpShareCallback = this.LIZIZ;
                        ArrayList arrayList = new ArrayList(1);
                        arrayList.add(strLJFF);
                        this.LIZLLL = clipManager.LIZIZ(bdpAppContext.getCurrentActivity(), strLIZIZ3, arrayList, shareInfoModel2, new C1806050wzQ(this, c1805920wzD), bdpShareCallback);
                        AppBrandLogger.i("ShareInfoConverter", "startExecuteClipTask videoPath:", strLJFF, "cutTemplateId:", strLIZIZ3);
                        return;
                    }
                } else {
                    i = 2;
                    shareInfoModel2.getExtra().LJIIIZ();
                    AppBrandLogger.i("ShareInfoConverter", "disableClip videoPath:", strLJFF, "isClipAbilityEnable:", Boolean.valueOf(z2), "isClipSettingEnable:", Boolean.valueOf(zLJ), "isVideoShare", Boolean.valueOf(shareInfoModel2.isVideoShare));
                }
            } else {
                i = 2;
                if (z && shareInfoModel2.getExtra().LJII()) {
                    LJFF(ShareAppMsgError.CUT_TEMPLATE_ID_UNAVAILABLE);
                    return;
                }
            }
            if (shareInfoModel2.isVideoShare && shareInfoModel2.getExtra().LJ() != null) {
                String strLJ = shareInfoModel2.getExtra().LJ();
                Object[] objArr = new Object[i];
                objArr[0] = "shareVideo with stickerId:";
                objArr[1] = strLJ;
                AppBrandLogger.i("ShareInfoConverter", objArr);
                if (TextUtils.isEmpty(strLJ)) {
                    shareInfoModel2.getExtra().LJIIJJI();
                    if (shareInfoModel2.getExtra().LJIIIIZZ()) {
                        LJFF(ShareAppMsgError.STICKER_ID_UNAVAILABLE);
                        return;
                    }
                }
            }
            if (shareInfoModel2.isPictureShare) {
                shareInfoModel2.innerChannel = "picture";
            }
            C1805760wyx c1805760wyx = this.LIZJ;
            if (c1805760wyx != null) {
                BdpThreadUtil.runOnUIThread(new RunnableC1805800wz1(c1805760wyx));
            }
            this.LIZ.LIZIZ(shareInfoModel2, c1806160wzb);
            return;
        }
        AppBrandLogger.e("ShareInfoConverter", "get shareInfo return null");
        C1805760wyx c1805760wyx2 = this.LIZJ;
        if (c1805760wyx2 != null) {
            c1805760wyx2.LIZ("fail", "get shareInfo return null");
        }
        this.LIZ.onInternalError("get shareInfo return null");
    }

    public C1805910wzC(InterfaceC1806100wzV interfaceC1806100wzV, BdpShareCallback bdpShareCallback, C1805760wyx c1805760wyx, InterfaceC1805810wz2 interfaceC1805810wz2) {
        this.LIZ = interfaceC1806100wzV;
        this.LIZIZ = bdpShareCallback;
        this.LIZJ = c1805760wyx;
        if (c1805760wyx != null) {
            c1805760wyx.LIZLLL = interfaceC1805810wz2;
        }
    }
}
