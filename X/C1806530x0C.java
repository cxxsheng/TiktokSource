package X;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.app.miniapp.bdpservice.IClipManager;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.se.share.ApiShareBaseCtrl;
import com.bytedance.bdp.app.miniapp.se.share.ShareRequester;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.base.thread.HandlerThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.appbase.service.protocol.share.constant.ShareAppMsgError;
import com.bytedance.bdp.appbase.service.protocol.share.constant.ShareErr;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareBaseInfo;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.business.media.cut.AbsClipManager;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.option.share.ShareInfoModel;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.AFLambdaS448S0000000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0x0C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1806530x0C {
    public final InterfaceC1806650x0O LIZ;
    public final BdpShareCallback LIZIZ;
    public final C1807180x1F LIZJ;
    public AbsClipManager.ClipTask LIZLLL;
    public BdpHandler LJ;
    public C1806430x02 LJFF;
    public final AtomicBoolean LJI = new AtomicBoolean(false);

    public static boolean LJ() {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_video_clip_strategy");
        if (settingJson == null || settingJson.optInt("enable", 1) == 1) {
            return true;
        }
        return false;
    }

    public static boolean LJFF(ShareInfoModel shareInfoModel) {
        if (shareInfoModel == null || TextUtils.isEmpty(shareInfoModel.innerChannel) || !shareInfoModel.innerChannel.equals(UGCMonitor.TYPE_VIDEO)) {
            return false;
        }
        if (!TextUtils.equals(shareInfoModel.from, "menu") && !TextUtils.equals(shareInfoModel.from, "button")) {
            return false;
        }
        return true;
    }

    public final void LJI(ShareAppMsgError shareAppMsgError) {
        C1807180x1F c1807180x1F = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shareFailType:");
        sb.append(shareAppMsgError);
        c1807180x1F.LIZ("fail", StringBuilderCache.release(sb));
        ((C1806640x0N) this.LIZ).LIZ.LIZJ(shareAppMsgError);
    }

    public final void LJII(final ShareInfoModel shareInfoModel, C1806510x0A c1806510x0A) {
        boolean z;
        C1807180x1F c1807180x1F = this.LIZJ;
        c1807180x1F.getClass();
        BdpThreadUtil.runOnUIThread(new RunnableC1807220x1J(c1807180x1F));
        final C1806640x0N c1806640x0N = (C1806640x0N) this.LIZ;
        C1806670x0Q c1806670x0Q = c1806640x0N.LIZ;
        c1806670x0Q.LJIJI = c1806510x0A;
        c1806670x0Q.LIZJ = true;
        BdpShareBaseInfo.ShareExtraInfo shareExtraInfo = shareInfoModel.shareExtra;
        if (shareExtraInfo instanceof ShareInfoModel.ShareExtraInfoModel) {
            ShareInfoModel.ShareExtraInfoModel shareExtraInfoModel = (ShareInfoModel.ShareExtraInfoModel) shareExtraInfo;
            if (!TextUtils.equals(shareInfoModel.innerChannel, UGCMonitor.TYPE_VIDEO) && !TextUtils.equals(shareInfoModel.innerChannel, "anchor")) {
                z = false;
            } else {
                z = true;
            }
            if (!z ? !(!TextUtils.equals(shareInfoModel.innerChannel, "live_anchor") || shareExtraInfoModel.getBcAuthType() == 2) : shareExtraInfoModel.getBcAuthType() != 1) {
                JSONObject jSONObject = SettingsDAO.getJSONObject(c1806670x0Q.LIZ.getApplicationContext(), Settings.BDP_BC_AUTH_CONFIG);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("bc_limit_appid_list");
                int iOptInt = jSONObject.optInt("bc_limit_force_path", 1);
                if (jSONArrayOptJSONArray != null) {
                    String appId = c1806670x0Q.LIZ.getAppInfo().getAppId();
                    int i = 0;
                    while (true) {
                        if (i >= jSONArrayOptJSONArray.length()) {
                            break;
                        }
                        if (TextUtils.equals(jSONArrayOptJSONArray.optString(i), appId)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("current app = ");
                            sb.append(appId);
                            sb.append("in bc limit app list, do bc limit");
                            BdpLogger.i("apiShareMessageDirectly", StringBuilderCache.release(sb));
                            if (iOptInt == 1) {
                                AppConfig appConfigCache = ((AbsPkgSource) c1806670x0Q.LIZ.getService(AbsPkgSource.class)).getAppConfigCache();
                                if (appConfigCache != null) {
                                    String entryPath = appConfigCache.getEntryPath();
                                    shareInfoModel.path = entryPath;
                                    shareInfoModel.query = "";
                                    shareInfoModel.queryString = entryPath;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("not have bc auth, force path to entry path = ");
                                    sb2.append(entryPath);
                                    BdpLogger.i("apiShareMessageDirectly", StringBuilderCache.release(sb2));
                                }
                            } else if (iOptInt == 2) {
                                String curPage = ((MiniAppStatusService) c1806670x0Q.LIZ.getService(MiniAppStatusService.class)).getCurPage();
                                shareInfoModel.path = curPage;
                                shareInfoModel.query = "";
                                shareInfoModel.queryString = curPage;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("not have bc auth, force path to current page path = ");
                                sb3.append(curPage);
                                BdpLogger.i("apiShareMessageDirectly", StringBuilderCache.release(sb3));
                            }
                        } else {
                            i++;
                        }
                    }
                }
            }
        }
        BdpPool.postMain(new Runnable() { // from class: X.0x0K
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                c1806640x0N.LIZ.LJI(shareInfoModel, false);
            }
        });
    }

    public final void LIZ(InterfaceC1806470x06 interfaceC1806470x06, int i, String str) {
        if (this.LJI.compareAndSet(false, true)) {
            AbsClipManager.ClipTask clipTask = this.LIZLLL;
            if (clipTask != null) {
                clipTask.cancelClip();
                BdpLogger.i("ShareInfoConverter", "mClipTask.cancelClip() failType:", Integer.valueOf(i));
            }
            ((C1806420x01) interfaceC1806470x06).LIZ(i, null, str);
        }
    }

    public final void LIZJ(BdpAppContext bdpAppContext, ShareInfoModel shareInfoModel, String str) throws JSONException {
        String str2;
        int i;
        String string;
        ShareInfoModel shareInfoModel2;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ShareInfoConverter", "convertShareInfo shareInfoModel:", shareInfoModel, "sharePosition:", str);
        }
        if (shareInfoModel.isVideoShare && shareInfoModel.getExtra().hasCutTemplateId() && shareInfoModel.getExtra().hasStickerId()) {
            LJI(ShareAppMsgError.STICKER_ID_AND_CUT_TEMPLATE_ID_BOTH_EXIST);
            return;
        }
        if (TextUtils.equals(shareInfoModel.innerChannel, UGCMonitor.TYPE_VIDEO) && shareInfoModel.isExtraContainVideoPath()) {
            str2 = UGCMonitor.TYPE_SHORT_VIDEO;
        } else {
            str2 = shareInfoModel.innerChannel;
        }
        ShareInfoModel.ShareExtraInfoModel extra = shareInfoModel.getExtra();
        InnerEventHelper.mpPublishClick(bdpAppContext, str, str2, extra.getAliasId(), extra.getCutTemplateId(), extra.hasDefaultBgm(), extra.getAnchorType());
        if (!TextUtils.isEmpty(shareInfoModel.imageUrl)) {
            ShareRequester shareRequester = new ShareRequester(bdpAppContext);
            String imgUrl = shareInfoModel.imageUrl;
            Intrinsics.checkNotNullParameter(imgUrl, "imgUrl");
            shareInfoModel.imageUrl = (String) shareRequester.LJIILLIIL(0, imgUrl, false).map(AFLambdaS448S0000000_35.get$arr$(2)).getOrNull(5L, TimeUnit.SECONDS);
        }
        extra.setPaiDouyinPermAlignExp(C490050J3o.LIZ(shareInfoModel.from, shareInfoModel.getAppInfo().getAppId()));
        NetResult<ShareInfoModel> orNull = new ShareRequester(bdpAppContext).LJIILJJIL(shareInfoModel, ImSdkSlowDbOpCostLimitSettings.DEFAULT).getOrNull(ImSdkSlowDbOpCostLimitSettings.DEFAULT, TimeUnit.MILLISECONDS);
        boolean zLJFF = LJFF(shareInfoModel);
        boolean[] zArr = {false};
        if (orNull != null) {
            i = orNull.errInfo.errCode;
        } else {
            i = 0;
        }
        ApiShareBaseCtrl.ServerErrorNo byValue = ApiShareBaseCtrl.ServerErrorNo.getByValue(i);
        if (TextUtils.equals(shareInfoModel.innerChannel, "live_anchor")) {
            if (byValue == ApiShareBaseCtrl.ServerErrorNo.USER_HAS_NO_PERMISSION) {
                LIZLLL(shareInfoModel, bdpAppContext, false, zArr, "live", orNull, str, str2);
                return;
            }
        } else if (shareInfoModel.isVideoShare || TextUtils.equals(shareInfoModel.innerChannel, "anchor")) {
            if (shareInfoModel.from.equals("mission_select") && byValue == ApiShareBaseCtrl.ServerErrorNo.USER_HAS_NO_PERMISSION) {
                String unmountReason = shareInfoModel.getExtra().getUnmountReason();
                Activity currentActivity = bdpAppContext.getCurrentActivity();
                if (unmountReason != null && !unmountReason.isEmpty() && currentActivity != null) {
                    BdpHostBaseUIService bdpHostBaseUIService = (BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class);
                    BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
                    builder.setTitle("添加失败");
                    builder.setContent(unmountReason);
                    builder.setConfirmText("确认");
                    bdpHostBaseUIService.showModal(currentActivity, builder.build(), new BdpShowModalCallback() { // from class: X.0x0L
                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                        public final void onCancelClick() {
                        }

                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                        public final void onConfirmClick() {
                        }

                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                        public final void onConfirmClickWithContent(String str3) {
                        }

                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                        public final /* synthetic */ void onShow() {
                            BdpShowModalCallback.CC.$default$onShow(this);
                        }
                    });
                }
                LJI(ShareAppMsgError.USER_HAS_NO_PERMISSION);
                return;
            }
            Activity currentActivity2 = bdpAppContext.getCurrentActivity();
            int i2 = C1806570x0G.LIZ[byValue.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 == 5 && (LJFF(shareInfoModel) || TextUtils.equals(shareInfoModel.from, "screenshot"))) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("share channel ");
                                sb.append(shareInfoModel.innerChannel);
                                sb.append(" has been blocked");
                                BdpLogger.e("ShareInfoConverter", StringBuilderCache.release(sb));
                                ShareInfoModel.ShareExtraInfoModel extra2 = shareInfoModel.getExtra();
                                if (TextUtils.equals(extra2.getAnchorType(), "app")) {
                                    BdpLogger.i("ShareInfoConverter", "anchorType:app, not video permission");
                                    extra2.setDismissMicroAppAnchor();
                                    String str3 = shareInfoModel.innerChannel;
                                    C484580Isf.LIZ(bdpAppContext, str3, shareInfoModel.from, ShareErr.NO_CHANNEL_PERMISSION, str3);
                                }
                                zArr[0] = true;
                            }
                        } else {
                            BdpLogger.e("ShareInfoConverter", "video share path verify fail");
                            if (currentActivity2 != null && orNull != null) {
                                if (!TextUtils.equals(shareInfoModel.from, "anchor")) {
                                    string = "";
                                } else {
                                    string = UIUtils.getString(currentActivity2, R.string.__res_0x7f115a4b);
                                }
                                ToastManager.getGlobalInstance().showToast(currentActivity2, string, 1000L);
                            }
                            if (!zLJFF) {
                                LJI(ShareAppMsgError.VIDEO_SHARE_PATH_VERIFY_FAIL);
                                return;
                            } else {
                                zArr[0] = true;
                                C484580Isf.LIZ(bdpAppContext, shareInfoModel.innerChannel, shareInfoModel.from, ShareErr.SHARE_PAGE_VERIFY_FAIL, "");
                            }
                        }
                    } else {
                        BdpLogger.e("ShareInfoConverter", "video share path verify fail");
                        if (currentActivity2 != null && orNull != null) {
                            ToastManager.getGlobalInstance().showToast(currentActivity2, orNull.errInfo.msg, 1000L);
                        }
                        if (!zLJFF) {
                            LJI(ShareAppMsgError.VIDEO_SHARE_PATH_VERIFY_FAIL);
                            return;
                        } else {
                            zArr[0] = true;
                            C484580Isf.LIZ(bdpAppContext, shareInfoModel.innerChannel, shareInfoModel.from, ShareErr.SHARE_PAGE_VERIFY_FAIL, "");
                        }
                    }
                } else {
                    LIZLLL(shareInfoModel, bdpAppContext, zLJFF, zArr, UGCMonitor.TYPE_VIDEO, orNull, str, str2);
                    return;
                }
            } else {
                BdpLogger.e("ShareInfoConverter", "get userInfo failed");
                if (!zLJFF) {
                    LJI(ShareAppMsgError.GET_USERINFO_FAILED);
                    return;
                } else {
                    zArr[0] = true;
                    C484580Isf.LIZ(bdpAppContext, shareInfoModel.innerChannel, shareInfoModel.from, ShareErr.FETCH_USERINFO_FAIL, "");
                }
            }
        }
        if (orNull != null && (shareInfoModel2 = orNull.data) != null) {
            shareInfoModel2.from = shareInfoModel.from;
        }
        LIZIZ(orNull, extra, bdpAppContext, str, str2, zLJFF, zArr);
    }

    public C1806530x0C(C1806640x0N c1806640x0N, BdpShareCallback bdpShareCallback, C1807180x1F c1807180x1F, C1807110x18 c1807110x18) {
        this.LIZ = c1806640x0N;
        this.LIZIZ = bdpShareCallback;
        this.LIZJ = c1807180x1F;
        c1807180x1F.LIZLLL = c1807110x18;
    }

    /* JADX WARN: Type inference failed for: r4v16, types: [X.0x02] */
    public final void LIZIZ(NetResult<ShareInfoModel> netResult, ShareInfoModel.ShareExtraInfoModel shareExtraInfoModel, BdpAppContext bdpAppContext, String str, String str2, boolean z, boolean[] zArr) throws JSONException {
        AbsClipManager absClipManager;
        boolean z2;
        boolean showMicroAppMountEntrance;
        boolean z3;
        if (netResult == null) {
            BdpLogger.e("ShareInfoConverter", "get shareInfo return null");
            this.LIZJ.LIZ("fail", "get shareInfo return null");
            ((C1806640x0N) this.LIZ).LIZ.LIZLLL("get shareInfo return null");
            return;
        }
        ShareInfoModel shareInfoModel = netResult.data;
        if (shareInfoModel == null) {
            ErrorInfo errorInfo = netResult.errInfo;
            String strBuildNativeErrorMsg = errorInfo.msg;
            if (errorInfo.errCode == DefLocalErrorCode.netError.code) {
                strBuildNativeErrorMsg = errorInfo.netMsg;
            }
            Throwable th = errorInfo.tr;
            if (th != null) {
                BdpRequestHelper bdpRequestHelper = BdpRequestHelper.INSTANCE;
                int iBuildNativeErrorCode = bdpRequestHelper.buildNativeErrorCode(th);
                if (iBuildNativeErrorCode == -1) {
                    strBuildNativeErrorMsg = "net error";
                } else {
                    strBuildNativeErrorMsg = bdpRequestHelper.buildNativeErrorMsg(iBuildNativeErrorCode);
                }
            }
            this.LIZJ.LIZ("fail", strBuildNativeErrorMsg);
            ((C1806640x0N) this.LIZ).LIZ.LJFF(errorInfo);
            BdpLogger.e("ShareInfoConverter", "get shareInfo fail, server error");
            return;
        }
        if (LJFF(shareInfoModel)) {
            int i = netResult.errInfo.errCode;
            ShareInfoModel shareInfoModel2 = netResult.data;
            ApiShareBaseCtrl.ServerErrorNo byValue = ApiShareBaseCtrl.ServerErrorNo.getByValue(i);
            boolean zLIZ = C490050J3o.LIZ(shareInfoModel2.from, shareInfoModel2.getAppInfo().getAppId());
            String str3 = shareInfoModel2.from;
            if ("poi".equals(shareExtraInfoModel.getAnchorType())) {
                showMicroAppMountEntrance = shareExtraInfoModel.getShowMicroAppMountEntrance();
            } else if (byValue != ApiShareBaseCtrl.ServerErrorNo.USER_HAS_NO_PERMISSION && byValue != ApiShareBaseCtrl.ServerErrorNo.SHARE_CHANNEL_BLOCKED) {
                showMicroAppMountEntrance = true;
            } else {
                showMicroAppMountEntrance = false;
            }
            if (("poi".equals(shareExtraInfoModel.getAnchorType()) || 1 == shareExtraInfoModel.getAppType()) && zLIZ && !showMicroAppMountEntrance && !shareExtraInfoModel.getMatchAnchorSelection()) {
                z3 = true;
            } else {
                z3 = false;
            }
            shareExtraInfoModel.setHideMicroAppAnchorEntrance(z3);
            if (!showMicroAppMountEntrance && !shareExtraInfoModel.getMatchAnchorSelection()) {
                String appId = bdpAppContext.getAppInfo().getAppId();
                Event.Builder builder = Event.builder("mp_shoot_dy_no_permit_result", bdpAppContext, null, null);
                builder.lazyParamsBuilder(new C482670Ipa(appId, str3));
                builder.flush();
            }
            if (!zLIZ || (!"poi".equals(shareExtraInfoModel.getAnchorType()) && shareExtraInfoModel.getAppType() != 1)) {
                shareExtraInfoModel.setPaiDouyinPermAlignExp(false);
            } else {
                shareExtraInfoModel.setPaiDouyinPermAlignExp(true);
            }
        }
        boolean zHasCutTemplateId = shareExtraInfoModel.hasCutTemplateId();
        ShareInfoModel shareInfoModel3 = netResult.data;
        C1806510x0A c1806510x0A = new C1806510x0A();
        if (shareExtraInfoModel.getMatchAnchorSelection() && shareExtraInfoModel.getAllSelfSelection() == 0) {
            zArr[0] = true;
        }
        if ((z || ShareInfoModel.ShareExtraInfoModel.UnmountType.NOT_MOUNT_SELF.toString().equals(shareExtraInfoModel.getUnmountType())) && zArr[0]) {
            BdpLogger.i("ShareInfoConverter", "get shareInfo hasAnchorError == true, remove anchor");
            shareInfoModel3.getExtra().setDismissMicroAppAnchor();
        }
        InnerEventHelper.mpPublishAudit(bdpAppContext, str, str2, shareExtraInfoModel.getAliasId(), shareExtraInfoModel.getCutTemplateId(), shareExtraInfoModel.hasDefaultBgm(), shareExtraInfoModel.getAnchorType());
        if (TextUtils.equals(shareExtraInfoModel.getAnchorType(), "poi") && !shareExtraInfoModel.validPoiInfo()) {
            shareExtraInfoModel.removePoiInfo();
            shareExtraInfoModel.removeSpuId();
            shareExtraInfoModel.setDismissMicroAppAnchor();
            BdpLogger.i("ShareInfoConverter", "poi_info is empty,so dismiss anchor, continue share");
        }
        String cutTemplateId = shareInfoModel3.getExtra().getCutTemplateId();
        if (cutTemplateId != null) {
            BdpLogger.i("ShareInfoConverter", "shareWith cutTemplateId:", cutTemplateId);
            IClipManager clipManager = ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).getClipManager();
            if (clipManager instanceof AbsClipManager) {
                absClipManager = (AbsClipManager) clipManager;
            } else {
                absClipManager = null;
            }
            String videoPath = shareInfoModel3.getExtra().getVideoPath();
            if (absClipManager != null && absClipManager.isClipAbilityEnable()) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zLJ = LJ();
            if (z2 && zLJ && shareInfoModel3.isVideoShare) {
                BdpLogger.i("ShareInfoConverter", "enableClip videoPath:", videoPath);
                if (videoPath == null) {
                    c1806510x0A.LIZ = 0;
                    c1806510x0A.LIZIZ = "success";
                    BdpLogger.i("ShareInfoConverter", "not silent clip");
                } else {
                    c1806510x0A.LIZ = 1;
                    final C1806420x01 c1806420x01 = new C1806420x01(this, bdpAppContext, System.currentTimeMillis(), shareInfoModel3, c1806510x0A, str, str2, cutTemplateId);
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("ShareInfoConverter", "registerAutoCancelClipLegal");
                    }
                    BdpHandler bdpHandler = new BdpHandler(HandlerThreadUtil.getBackgroundHandlerThread().getLooper());
                    QmiHandler.setName2(bdpHandler, "ShareInfoConverter_registerAutoCancelClipLegal_mListenClipOverLimitTimeHandler");
                    this.LJ = bdpHandler;
                    this.LJ.postDelayed(new Runnable(c1806420x01) { // from class: X.0x03
                        public CallbackRunnable _d_p;
                        public final InterfaceC1806470x06 a;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.b.LIZ(this.a, 4, "clipOverTime");
                        }

                        {
                            this.a = c1806420x01;
                        }
                    }, SettingsDAO.getInt(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), 30, Settings.BDP_BUSINESS, Settings.BdpBusiness.SHARE, Settings.Share.cut_video_max_duration) * 1000);
                    this.LJFF = new ForeBackgroundService.DefaultForeBackgroundListener(c1806420x01) { // from class: X.0x02
                        public final InterfaceC1806470x06 LIZ;

                        @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.DefaultForeBackgroundListener, com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
                        public final void onBackground() {
                            this.LIZIZ.LIZ(this.LIZ, 5, "in background");
                        }

                        {
                            this.LIZ = c1806420x01;
                        }
                    };
                    ((ForeBackgroundService) bdpAppContext.getService(ForeBackgroundService.class)).registerForeBackgroundListener(this.LJFF);
                    BdpShareCallback bdpShareCallback = this.LIZIZ;
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(videoPath);
                    this.LIZLLL = absClipManager.silentClip(bdpAppContext.getCurrentActivity(), cutTemplateId, arrayList, shareInfoModel3, new AbsClipManager.ClipCallback() { // from class: X.0x07
                        @Override // com.tt.miniapp.business.media.cut.AbsClipManager.ClipCallback
                        public final void onSuccess(AbsClipManager.ClipResult clipResult) {
                            BdpLogger.i("ShareInfoConverter", "executeClipTask onSuccess");
                            if (this.LIZIZ.LJI.compareAndSet(false, true)) {
                                ((C1806420x01) c1806420x01).LIZ(0, clipResult.getGenerateVideoPath(), "clipSuccess");
                            }
                        }

                        @Override // com.tt.miniapp.business.media.cut.AbsClipManager.ClipCallback
                        public final void onFail(int i2, String str4) {
                            BdpLogger.i("ShareInfoConverter", "executeClipTask onFail");
                            if (this.LIZIZ.LJI.compareAndSet(false, true)) {
                                ((C1806420x01) c1806420x01).LIZ(i2, null, str4);
                            }
                        }
                    }, bdpShareCallback);
                    BdpLogger.i("ShareInfoConverter", "startExecuteClipTask videoPath:", videoPath, "cutTemplateId:", cutTemplateId);
                    return;
                }
            } else {
                shareInfoModel3.getExtra().removeCutTemplateId();
                BdpLogger.i("ShareInfoConverter", "disableClip videoPath:", videoPath, "isClipAbilityEnable:", Boolean.valueOf(z2), "isClipSettingEnable:", Boolean.valueOf(zLJ), "isVideoShare", Boolean.valueOf(shareInfoModel3.isVideoShare));
            }
        } else if (zHasCutTemplateId && shareInfoModel3.getExtra().isAbortWhenCutTemplateUnavailable()) {
            LJI(ShareAppMsgError.CUT_TEMPLATE_ID_UNAVAILABLE);
            return;
        }
        if (shareInfoModel3.isVideoShare && shareInfoModel3.getExtra().hasStickerId()) {
            String stickerId = shareInfoModel3.getExtra().getStickerId();
            BdpLogger.i("ShareInfoConverter", "shareVideo with stickerId:", stickerId);
            if (TextUtils.isEmpty(stickerId)) {
                shareInfoModel3.getExtra().removeStickerId();
                if (shareInfoModel3.getExtra().isAbortWhenStickIdUnavailable()) {
                    LJI(ShareAppMsgError.STICKER_ID_UNAVAILABLE);
                    return;
                }
            }
        }
        LJII(shareInfoModel3, c1806510x0A);
    }

    public final void LIZLLL(ShareInfoModel shareInfoModel, final BdpAppContext bdpAppContext, final boolean z, final boolean[] zArr, String str, final NetResult<ShareInfoModel> netResult, final String str2, final String str3) throws JSONException {
        BdpLogger.e("ShareInfoConverter", "user has no permission");
        final ShareInfoModel.ShareExtraInfoModel extra = shareInfoModel.getExtra();
        Activity currentActivity = bdpAppContext.getCurrentActivity();
        if (!ShareInfoModel.ShareExtraInfoModel.UnmountType.NOT_MOUNT_SELF.toString().equals(extra.getUnmountType()) && !ShareInfoModel.ShareExtraInfoModel.UnmountType.USER_NO_PERMISSION.toString().equals(extra.getUnmountType())) {
            BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
            builder.setParams(null);
            builder.setTitle(ResUtils.getString(R.string.__res_0x7f115abe));
            builder.setContent(extra.getUnmountReason());
            builder.showCancel(false);
            builder.setCancelText(null);
            builder.setCancelColor(null);
            builder.setConfirmText(ResUtils.getString(R.string.bdpapp_m_micro_apk_confirm));
            builder.setConfirmColor(String.valueOf(-65536));
            BdpModalConfig bdpModalConfigBuild = builder.build();
            SchemaInfo schemaInfo = SchemaInfo.parse(shareInfoModel.shareAppInfo.schema);
            String tagInfo = extra.getTagInfo();
            String str4 = shareInfoModel.shareAppInfo.appId;
            Event.Builder builder2 = Event.builder("mp_bind_failure_push_show", bdpAppContext, schemaInfo, null);
            builder2.lazyParamsBuilder(new C481680Inz(str4, tagInfo, str));
            builder2.flush();
            if (z) {
                zArr[0] = true;
                C484580Isf.LIZ(bdpAppContext, shareInfoModel.innerChannel, shareInfoModel.from, ShareErr.USER_NO_PERMISSION, "");
            }
            if (currentActivity != null) {
                ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).showModal(currentActivity, bdpModalConfigBuild, new BdpShowModalCallback() { // from class: X.0x0I
                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final void onCancelClick() {
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final /* synthetic */ void onConfirmClickWithContent(String str5) {
                        BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str5);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final /* synthetic */ void onShow() {
                        BdpShowModalCallback.CC.$default$onShow(this);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final void onConfirmClick() throws JSONException {
                        this.LJII.LJI(ShareAppMsgError.USER_HAS_NO_PERMISSION);
                        boolean z2 = z;
                        if (z2) {
                            this.LJII.LIZIZ(netResult, extra, bdpAppContext, str2, str3, z2, zArr);
                        }
                    }
                });
                return;
            } else {
                LJI(ShareAppMsgError.USER_HAS_NO_PERMISSION);
                return;
            }
        }
        zArr[0] = true;
        LJI(ShareAppMsgError.USER_HAS_NO_PERMISSION);
        LIZIZ(netResult, extra, bdpAppContext, str2, str3, z, zArr);
    }
}
