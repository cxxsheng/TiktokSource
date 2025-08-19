package X;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.se.share.ApiShareBaseCtrl;
import com.bytedance.bdp.app.miniapp.se.share.ShareRequester;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.appbase.service.protocol.share.constant.ShareAppMsgError;
import com.bytedance.bdp.appbase.service.protocol.share.constant.ShareErr;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.BdpMediaUtil;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.frontendapiinterface.ApiCallResultHelper;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.suffixmeta.SuffixMetaUtil;
import com.tt.option.share.ShareInfoModel;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0x0Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1806670x0Q extends ApiShareBaseCtrl {
    public C1806510x0A LJIJI;
    public final ShareRequester LJIJJ;

    public final boolean LJIJJ() {
        if (LJIIL()) {
            if (TextUtils.equals(this.LJIILJJIL.from, "menu") || TextUtils.equals(this.LJIILJJIL.from, "button")) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0x18] */
    public final void LJJ() {
        final C1806530x0C c1806530x0C = new C1806530x0C(new C1806640x0N(this), this, this.LJIIIIZZ, new InterfaceC1807230x1K() { // from class: X.0x18
            @Override // X.InterfaceC1807230x1K
            public final void onHide() {
            }

            @Override // X.InterfaceC1807230x1K
            public final void onShow() {
            }

            @Override // X.InterfaceC1807230x1K
            public final void onCancel() {
                this.LIZ.LJIILIIL();
            }
        });
        final BdpAppContext bdpAppContext = this.LIZ;
        final ShareInfoModel shareInfoModel = this.LJIILJJIL;
        final String str = ApiShareBaseCtrl.LJIJ;
        ShareInfoModel.ShareExtraInfoModel shareExtraInfoModel = (ShareInfoModel.ShareExtraInfoModel) shareInfoModel.shareExtra;
        if (!shareExtraInfoModel.hasCutTemplateId() || TextUtils.isEmpty(shareExtraInfoModel.getVideoPath()) || !C1806530x0C.LJ()) {
            c1806530x0C.LIZJ.LIZIZ();
        }
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0x0D
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    c1806530x0C.LIZJ(bdpAppContext, shareInfoModel, str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.sha.ShareInfoConverter$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    BdpLogger.e("ShareInfoConverter", "convertShareInfo", th);
                    C1806530x0C c1806530x0C2 = c1806530x0C;
                    String message = th.getMessage();
                    c1806530x0C2.LIZJ.LIZ("fail", message);
                    ((C1806640x0N) c1806530x0C2.LIZ).LIZ.LIZLLL(message);
                }
            }
        });
    }

    public final boolean LJIJI() throws JSONException {
        boolean z;
        if (TextUtils.equals(this.LJIILJJIL.from, "screenshot") && TextUtils.equals(this.LJIILJJIL.innerChannel, "qrcode")) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            BdpLogger.i("apiShareMessageDirectly", "deal with screenshot qrcode share");
            this.LIZIZ = true;
            LJJ();
            return true;
        }
        if (TextUtils.equals(this.LJIILJJIL.from, "screenshot") && TextUtils.equals(this.LJIILJJIL.innerChannel, UGCMonitor.TYPE_VIDEO)) {
            BdpLogger.i("apiShareMessageDirectly", "deal with screenshot video publish");
            if (!LJIL(true)) {
                return true;
            }
            LJJ();
            return true;
        }
        if (LJIJJ()) {
            BdpLogger.i("apiShareMessageDirectly", "deal with paidouyin");
            if (!LJIL(true)) {
                return true;
            }
            LJJ();
            return true;
        }
        if (LJIIL() && TextUtils.equals(this.LJIILJJIL.from, "mission_publish")) {
            BdpLogger.i("apiShareMessageDirectly", "deal with mission video");
            if (!LJIL(true)) {
                return true;
            }
            LJJ();
            return true;
        }
        if (TextUtils.equals(this.LJIILJJIL.from, "anchor") && TextUtils.equals(this.LJIILJJIL.from, "mission_select")) {
            BdpLogger.i("apiShareMessageDirectly", "deal with mission anchor");
            LJJ();
            return true;
        }
        if (!TextUtils.equals(this.LJIILJJIL.from, "anchor") && !TextUtils.equals(this.LJIILJJIL.innerChannel, "anchor")) {
            if (!TextUtils.equals(this.LJIILJJIL.from, "live_anchor") && !TextUtils.equals(this.LJIILJJIL.innerChannel, "live_anchor")) {
                if (!TextUtils.equals(this.LJIILJJIL.from, "live_share") && !TextUtils.equals(this.LJIILJJIL.innerChannel, "live_share")) {
                    if (LJIIL()) {
                        if (LJIL(false)) {
                            String videoPath = this.LJIILJJIL.getExtra().getVideoPath();
                            if (videoPath != null && !TextUtils.isEmpty(videoPath)) {
                                PathService pathService = (PathService) this.LIZ.getService(PathService.class);
                                String realPath = pathService.toRealPath(videoPath);
                                String schemePath = pathService.toSchemePath(realPath);
                                if (!PathUtil.isLocalTTFileSchemePath(schemePath)) {
                                    realPath = ((AbsPkgSource) this.LIZ.getService(AbsPkgSource.class)).syncExtractFile(schemePath);
                                }
                                if (realPath == null) {
                                    LIZJ(ShareAppMsgError.FILE_NOT_EXIST);
                                } else {
                                    File file = new File(realPath);
                                    if (!file.exists()) {
                                        LIZJ(ShareAppMsgError.FILE_NOT_EXIST);
                                        return true;
                                    }
                                    if (!pathService.isReadable(file)) {
                                        LIZJ(ShareAppMsgError.FILE_INVALID);
                                        return true;
                                    }
                                    if (BdpMediaUtil.getMediaDuration(realPath) < 3000) {
                                        LIZJ(ShareAppMsgError.VIDEO_DURATION_TOO_SHORT);
                                        return true;
                                    }
                                }
                            }
                            LJJ();
                            return true;
                        }
                        return true;
                    }
                    if (SuffixMetaUtil.isBlockShareChannel(this.LIZ, this.LJIILJJIL.innerChannel)) {
                        LIZJ(ShareAppMsgError.SHARE_CHANNEL_BLOCK);
                        return true;
                    }
                    ShareInfoModel shareInfoModel = this.LJIILJJIL;
                    if (shareInfoModel != null && !TextUtils.isEmpty(shareInfoModel.innerChannel) && this.LJIILJJIL.innerChannel.equals(UGCMonitor.TYPE_ARTICLE)) {
                        BdpLogger.i("apiShareMessageDirectly", "deal with article share");
                        LJJ();
                        return true;
                    }
                    if (TextUtils.equals(this.LJIILJJIL.from, "quick_share")) {
                        ShareInfoModel shareInfoModel2 = this.LJIILJJIL;
                        shareInfoModel2.shareType = "im";
                        shareInfoModel2.shareExtra.updateBdpAnyParam("is_mp_more_selected_friendlist", 1);
                        BdpLogger.i("apiShareMessageDirectly", "deal with contact list share");
                        LJIILJJIL(true);
                        return true;
                    }
                    if (TextUtils.equals(this.LJIILJJIL.from, "quick_share_more")) {
                        this.LJIILJJIL.shareExtra.updateBdpAnyParam("is_mp_more_selected_friendlist", 1);
                        BdpLogger.i("apiShareMessageDirectly", "deal with contact list more share");
                        LJIILJJIL(true);
                        return true;
                    }
                    if (TextUtils.equals(this.LJIILJJIL.from, "rewardVideo")) {
                        this.LJIILJJIL.shareExtra.updateBdpAnyParam("is_from_ad_share", ProfileManager.VERSION);
                        BdpLogger.i("apiShareMessageDirectly", "deal with reward video share");
                        LJIILJJIL(true);
                        return true;
                    }
                    if (!TextUtils.equals(this.LJIILJJIL.from, "share_to_story") && !TextUtils.equals(this.LJIILJJIL.innerChannel, "share_to_story") && !TextUtils.equals(this.LJIILJJIL.shareType, "share_to_story")) {
                        return false;
                    }
                    BdpLogger.i("apiShareMessageDirectly", "deal with DailyPresent");
                    LJJ();
                    return true;
                }
                BdpLogger.i("apiShareMessageDirectly", "deal with live share");
                LJJ();
                return true;
            }
            BdpLogger.i("apiShareMessageDirectly", "deal with live anchor");
            LJJ();
            return true;
        }
        BdpLogger.i("apiShareMessageDirectly", "deal with publish anchor");
        if (SuffixMetaUtil.isBlockShareChannel(this.LIZ, this.LJIILJJIL.innerChannel)) {
            LIZJ(ShareAppMsgError.SHARE_CHANNEL_BLOCK);
            return true;
        }
        ShareInfoModel.ShareExtraInfoModel extra = this.LJIILJJIL.getExtra();
        extra.removeSpuId();
        extra.removePoiInfo();
        extra.setAnchorType("app");
        LJJ();
        return true;
    }

    @Override // com.bytedance.bdp.app.miniapp.se.share.ApiShareBaseCtrl, com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback
    public final void onProcess(BdpShareCallback.ProcessResult processResult) {
        C1806510x0A c1806510x0A;
        if (processResult == BdpShareCallback.ProcessResult.CUT_TEMPLATE_PROCESS_FAIL && (c1806510x0A = this.LJIJI) != null) {
            c1806510x0A.LIZIZ = "fail";
        }
    }

    public static String LJIJ(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return new JSONObject(str).optString("anchorAppId", null);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.sha.api15", "getCurrentAnchorAppId", "org/json/JSONException", ProfileManager.VERSION);
                return "";
            }
        }
        return "";
    }

    @Override // com.bytedance.bdp.app.miniapp.se.share.ApiShareBaseCtrl, com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback
    public final void onCancel(String str) {
        super.onCancel(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShareCancel, ");
        sb.append(str);
        int i = 0;
        BdpLogger.i("apiShareMessageDirectly", StringBuilderCache.release(sb));
        String strLJIJ = LJIJ(str);
        try {
            i = JSONObjectProtectorUtils.getInt(new JSONObject(str), "is_friendlist_shown");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.sha.api15", "ocan1", "java/lang/Throwable", ProfileManager.VERSION);
            Object[] objArr = new Object[2];
            objArr[i] = "onShareCancel, ";
            objArr[1] = th;
            BdpLogger.w("apiShareMessageDirectly", objArr);
        }
        BdpAppContext bdpAppContext = this.LIZ;
        ShareInfoModel shareInfoModel = this.LJIILJJIL;
        C484580Isf.LIZJ(bdpAppContext, shareInfoModel.innerChannel, shareInfoModel.from, shareInfoModel.functionFrom, "cancel", LJIIJ(str), LJIIIIZZ(), LJIIIZ(), ShareErr.SHARE_CANCEL, "", this.LJIILJJIL.isNeedAnchorAttach(), strLJIJ, this.LIZ.getAppInfo().getAppId().equals(strLJIJ), i);
        if (!this.LIZIZ) {
            LJIJJLI("cancel", "{}");
        }
        LIZIZ();
        String str2 = this.LJIILJJIL.shareToken;
        if (str2 != null) {
            this.LJIJJ.LJIIJJI(str2);
        }
        ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).registerShareCallback(null);
    }

    public final boolean LJIL(boolean z) throws JSONException {
        ShareInfoModel.ShareExtraInfoModel extra = this.LJIILJJIL.getExtra();
        String spuId = extra.getSpuId();
        String anchorType = extra.getAnchorType();
        if (TextUtils.isEmpty(anchorType)) {
            if (TextUtils.isEmpty(spuId) && !extra.hasPoiInfo().booleanValue()) {
                anchorType = "app";
            } else {
                anchorType = "poi";
            }
            extra.setAnchorType(anchorType);
        } else if (!TextUtils.equals("app", anchorType) && !TextUtils.equals("poi", anchorType)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("anchorType:");
            sb.append(anchorType);
            sb.append(", not support");
            BdpLogger.i("apiShareMessageDirectly", StringBuilderCache.release(sb));
            if (!z) {
                LIZJ(ShareAppMsgError.UN_SUPPORT_ANCHOR_TYPE);
                return false;
            }
            extra.setDismissMicroAppAnchor();
            extra.removeSpuId();
            extra.removePoiInfo();
            return true;
        }
        if (TextUtils.equals(anchorType, "app")) {
            if (!z && SuffixMetaUtil.isBlockShareChannel(this.LIZ, UGCMonitor.TYPE_VIDEO)) {
                BdpLogger.i("apiShareMessageDirectly", "anchorType:app, not video permission");
                LIZJ(ShareAppMsgError.SHARE_CHANNEL_BLOCK);
                return false;
            }
            extra.removeSpuId();
            extra.removePoiInfo();
        } else if (TextUtils.equals(anchorType, "poi")) {
            extra.setDismissMicroAppAnchor();
            if (!TextUtils.isEmpty(spuId) && extra.hasPoiInfo().booleanValue()) {
                BdpLogger.i("apiShareMessageDirectly", "anchorType:poi, spu_id or poi_info is superfluous");
                LIZJ(ShareAppMsgError.POI_INFO_SUPERFLUOUS);
                return false;
            }
            if (extra.hasPoiInfo().booleanValue()) {
                if (!extra.validPoiInfo()) {
                    BdpLogger.i("apiShareMessageDirectly", "anchorType:poi, poi_id and poi_name are required");
                    LIZJ(ShareAppMsgError.POI_INFO_LOST);
                    return false;
                }
            } else if (TextUtils.isEmpty(spuId)) {
                BdpLogger.i("apiShareMessageDirectly", "anchorType:poi, spu_id is required");
                if (!z) {
                    LIZJ(ShareAppMsgError.POI_SPU_ID_REQUIRED);
                    return false;
                }
            } else {
                if (SuffixMetaUtil.isBlockShareChannel(this.LIZ, "poi")) {
                    BdpLogger.i("apiShareMessageDirectly", "anchorType:poi, not poi permission");
                    if (!z) {
                        LIZJ(ShareAppMsgError.POI_AUTH_DENY);
                        return false;
                    }
                    extra.removeSpuId();
                    extra.removePoiInfo();
                    BdpAppContext bdpAppContext = this.LIZ;
                    ShareInfoModel shareInfoModel = this.LJIILJJIL;
                    String str = shareInfoModel.innerChannel;
                    C484580Isf.LIZ(bdpAppContext, str, shareInfoModel.from, ShareErr.NO_CHANNEL_PERMISSION, str);
                    return true;
                }
                BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
                if (bdpAwemeService != null && !bdpAwemeService.hasPOILocationPermission(this.LIZ.getApplicationContext())) {
                    extra.removeSpuId();
                    extra.removePoiInfo();
                    BdpLogger.i("apiShareMessageDirectly", "anchorType:poi, not location permission, remove spu_id and anchor dismiss, continue share");
                    return true;
                }
            }
        }
        return true;
    }

    @Override // com.bytedance.bdp.app.miniapp.se.share.ApiShareBaseCtrl
    public final void LIZ(Activity activity, ShareInfoModel shareInfoModel) {
        super.LIZ(activity, shareInfoModel);
        if (TextUtils.equals(this.LJIILJJIL.from, "rewardVideo")) {
            InnerEventHelper.mpSharePageShow(this.LIZ);
        }
    }

    public final void LJIJJLI(String str, String str2) {
        Integer num;
        String str3;
        JSONObject jSONObject;
        String aliasId;
        String cutTemplateId;
        C1806510x0A c1806510x0A = this.LJIJI;
        String anchorType = null;
        if (c1806510x0A != null) {
            num = c1806510x0A.LIZ;
            str3 = c1806510x0A.LIZIZ;
        } else {
            num = null;
            str3 = null;
        }
        int iHasDefaultBgm = 0;
        try {
            jSONObject = new JSONObject(str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.sha.api15", "opubfin1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("apiShareMessageDirectly", e);
            jSONObject = new JSONObject();
        }
        BdpAppContext bdpAppContext = this.LIZ;
        String str4 = ApiShareBaseCtrl.LJIJ;
        String strLJIIIIZZ = LJIIIIZZ();
        ShareInfoModel shareInfoModel = this.LJIILJJIL;
        if (shareInfoModel != null && LJIIL()) {
            aliasId = shareInfoModel.getExtra().getAliasId();
        } else {
            aliasId = null;
        }
        ShareInfoModel shareInfoModel2 = this.LJIILJJIL;
        if (shareInfoModel2 != null && LJIIL()) {
            cutTemplateId = shareInfoModel2.getExtra().getCutTemplateId();
        } else {
            cutTemplateId = null;
        }
        ShareInfoModel shareInfoModel3 = this.LJIILJJIL;
        if (shareInfoModel3 != null) {
            iHasDefaultBgm = shareInfoModel3.getExtra().hasDefaultBgm();
        }
        String strOptString = jSONObject.optString("shareWithBgmId");
        ShareInfoModel shareInfoModel4 = this.LJIILJJIL;
        if (shareInfoModel4 != null) {
            anchorType = shareInfoModel4.getExtra().getAnchorType();
        }
        InnerEventHelper.mpPublishDone(bdpAppContext, str4, strLJIIIIZZ, aliasId, cutTemplateId, str, num, str3, iHasDefaultBgm, strOptString, "", LiveAudienceAvatarConfig.DEFAULT, anchorType, jSONObject.optString("groupId"));
    }

    @Override // com.bytedance.bdp.app.miniapp.se.share.ApiShareBaseCtrl, com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback
    public final void onFail(String str, JSONArray jSONArray) {
        String strGenerateUnknownErrorExtraInfo = str;
        super.onFail(strGenerateUnknownErrorExtraInfo, jSONArray);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShareFail, ");
        sb.append(strGenerateUnknownErrorExtraInfo);
        BdpLogger.i("apiShareMessageDirectly", StringBuilderCache.release(sb));
        String strLJIJ = LJIJ(strGenerateUnknownErrorExtraInfo);
        BdpAppContext bdpAppContext = this.LIZ;
        ShareInfoModel shareInfoModel = this.LJIILJJIL;
        C484580Isf.LIZJ(bdpAppContext, shareInfoModel.innerChannel, shareInfoModel.from, shareInfoModel.functionFrom, "fail", LJIIJ(strGenerateUnknownErrorExtraInfo), LJIIIIZZ(), LJIIIZ(), ShareErr.SHARE_FAIL, strGenerateUnknownErrorExtraInfo, this.LJIILJJIL.isNeedAnchorAttach(), strLJIJ, this.LIZ.getAppInfo().getAppId().equals(strLJIJ), 0);
        if (TextUtils.isEmpty(strGenerateUnknownErrorExtraInfo)) {
            strGenerateUnknownErrorExtraInfo = ApiCallResultHelper.generateUnknownErrorExtraInfo("onFail");
        }
        LIZLLL(strGenerateUnknownErrorExtraInfo);
        if (!this.LIZIZ) {
            LJIJJLI("fail", "");
        }
        String str2 = this.LJIILJJIL.shareToken;
        if (str2 != null) {
            this.LJIJJ.LJIIJJI(str2);
        }
        ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).registerShareCallback(null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
    @Override // com.bytedance.bdp.app.miniapp.se.share.ApiShareBaseCtrl, com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onProcessEvent(java.lang.String r11, java.lang.String r12) {
        /*
            r10 = this;
            super.onProcessEvent(r11, r12)
            r8 = 1
            java.lang.Object[] r2 = new java.lang.Object[r8]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onProcessEvent, event = "
            r1.append(r0)
            r1.append(r11)
            java.lang.String r0 = " extra= "
            r1.append(r0)
            r1.append(r12)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r7 = 0
            r2[r7] = r0
            java.lang.String r9 = "apiShareMessageDirectly"
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r9, r2)
            r11.getClass()
            int r0 = r11.hashCode()
            switch(r0) {
                case 318992321: goto L49;
                case 319319420: goto L31;
                case 1294303977: goto L3b;
                default: goto L30;
            }
        L30:
            return
        L31:
            java.lang.String r0 = "screenshot_qrcode_share_dialog_show"
            boolean r0 = r11.equals(r0)
            if (r0 == 0) goto L30
            r0 = 1
            goto L44
        L3b:
            java.lang.String r0 = "screenshot_qrcode_share_dialog_click"
            boolean r0 = r11.equals(r0)
            if (r0 == 0) goto L30
            r0 = 2
        L44:
            r6 = 0
            switch(r0) {
                case 0: goto L52;
                case 1: goto L58;
                case 2: goto L69;
                default: goto L48;
            }
        L48:
            return
        L49:
            java.lang.String r0 = "screenshot_qrcode_share_dialog_hide"
            boolean r0 = r11.equals(r0)
            if (r0 != 0) goto L52
            return
        L52:
            com.tt.miniapp.share.ScreenShotShareManager r0 = com.tt.miniapp.share.ScreenShotShareManager.INSTANCE
            r0.setSharing(r7)
            return
        L58:
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r10.LIZ
            java.lang.String r0 = "mp_screenshot_share_page_show"
            com.tt.miniapp.event.Event$Builder r0 = com.tt.miniapp.event.Event.builder(r0, r1, r6, r6)
            r0.flush()
            com.tt.miniapp.share.ScreenShotShareManager r0 = com.tt.miniapp.share.ScreenShotShareManager.INSTANCE
            r0.setSharing(r8)
            return
        L69:
            java.lang.String r5 = ""
            boolean r0 = android.text.TextUtils.isEmpty(r12)     // Catch: org.json.JSONException -> L89
            if (r0 != 0) goto L9c
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L89
            r1.<init>(r12)     // Catch: org.json.JSONException -> L89
            java.lang.String r0 = "click_area"
            java.lang.String r5 = r1.optString(r0)     // Catch: org.json.JSONException -> L89
            java.lang.String r0 = "cancel"
            boolean r0 = android.text.TextUtils.equals(r5, r0)     // Catch: org.json.JSONException -> L89
            if (r0 != 0) goto L9c
            com.tt.option.share.ShareInfoModel r0 = r10.LJIILJJIL     // Catch: org.json.JSONException -> L89
            r0.shareType = r5     // Catch: org.json.JSONException -> L89
            goto L9c
        L89:
            r4 = move-exception
            java.lang.String r3 = "c.b.bd.ap.m.se.sha.api15"
            java.lang.String r2 = "opre"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object[] r0 = new java.lang.Object[r8]
            r0[r7] = r4
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r9, r0)
        L9c:
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r10.LIZ
            java.lang.String r0 = "mp_screenshot_share_page_click"
            com.tt.miniapp.event.Event$Builder r1 = com.tt.miniapp.event.Event.builder(r0, r1, r6, r6)
            X.0wiq r0 = new X.0wiq
            r0.<init>(r5)
            r1.lazyParamsBuilder(r0)
            r1.flush()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1806670x0Q.onProcessEvent(java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01b5  */
    @Override // com.bytedance.bdp.app.miniapp.se.share.ApiShareBaseCtrl, com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSuccess(java.lang.String r40, org.json.JSONArray r41) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1806670x0Q.onSuccess(java.lang.String, org.json.JSONArray):void");
    }

    public C1806670x0Q(BdpAppContext bdpAppContext, ShareInfoModel shareInfoModel, C493440JGp c493440JGp) {
        super(bdpAppContext, shareInfoModel, c493440JGp);
        this.LJIJJ = new ShareRequester(bdpAppContext);
    }
}
