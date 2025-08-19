package X;

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.share.BdpShareCallback;
import com.byted.mgl.merge.service.api.share.BdpShareDialogCallback;
import com.byted.mgl.merge.service.api.share.BdpShareService;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.NetResultHelper;
import com.bytedance.bdp.appbase.netapi.base.DefServerErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.BdpMediaUtil;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionResult;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.appbase.service.protocol.share.ShareService;
import com.bytedance.minigame.merge.appbase.service.protocol.share.constant.ShareAppMsgError;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.minigame.merge.miniapp.GameRecordVideoService;
import com.minigame.merge.miniapp.base.path.MglPathUtil;
import com.minigame.merge.miniapp.debug.PerformanceService;
import com.minigame.merge.miniapp.experiment.MiniGameHLGConfig;
import com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import com.minigame.merge.miniapp.share.ShareConfirmDialog;
import com.minigame.merge.miniapphost.game.IGameModuleManagerService;
import com.minigame.merge.option.share.ShareInfoModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.util.TimeMeter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wz3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1805820wz3 implements BdpShareCallback {
    public static String LJIJJ = "inside";
    public static final TransmitHandler LJIJJLI;
    public final BdpAppContext LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;
    public boolean LJ = true;
    public boolean LJFF;
    public boolean LJI;
    public ShareService.ShareInterceptor LJII;
    public final C1805760wyx LJIIIIZZ;
    public AtomicBoolean LJIIIZ;
    public AtomicBoolean LJIIJ;
    public AtomicBoolean LJIIJJI;
    public AtomicBoolean LJIIL;
    public InterfaceC1806200wzf LJIILIIL;
    public ShareInfoModel LJIILJJIL;
    public final ShareRequester LJIILL;
    public final ExtendDataFetchListener<SandboxJsonObject, ShareAppMsgError> LJIILLIIL;
    public C1806270wzm LJIIZILJ;
    public final C1805880wz9 LJIJ;
    public Boolean LJIJI;

    @Override // com.byted.mgl.merge.service.api.share.BdpShareCallback
    public abstract void onSuccess(String str, JSONArray jSONArray);

    public final void LJIJJ() {
        final String strLJIIJJI = C496360JRv.LJIIJJI(R.string.__res_0x7f115abc);
        BdpPool.runOnMain(new Runnable() { // from class: X.0wnA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                if (this.b.LIZ.getCurrentActivity() == null) {
                    return;
                }
                C477550IhK c477550IhK = new C477550IhK();
                ((ArrayMap) c477550IhK.LIZIZ).put(MiPushMessage.KEY_TITLE, strLJIIJJI);
                ((ArrayMap) c477550IhK.LIZIZ).put("duration", 1500);
                c477550IhK.LIZ();
                ((BasicUiService) this.b.LIZ.getService(BasicUiService.class)).showToast(strLJIIJJI, 1000L);
            }
        });
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ApiShareBaseCtrl_<clinit>_MAIN_HANDLER");
        LJIJJLI = transmitHandler;
    }

    public final String LJIIJ() {
        if (TextUtils.isEmpty(this.LJIILJJIL.shareType)) {
            return "";
        }
        return this.LJIILJJIL.shareType;
    }

    public final boolean LJIILIIL() {
        ShareInfoModel shareInfoModel = this.LJIILJJIL;
        if (shareInfoModel == null || TextUtils.isEmpty(shareInfoModel.innerChannel)) {
            return false;
        }
        return this.LJIILJJIL.innerChannel.equals("token");
    }

    public final boolean LJIILJJIL() {
        ShareInfoModel shareInfoModel = this.LJIILJJIL;
        if (shareInfoModel == null || TextUtils.isEmpty(shareInfoModel.innerChannel)) {
            return false;
        }
        return this.LJIILJJIL.innerChannel.equals(UGCMonitor.TYPE_VIDEO);
    }

    public final void LIZIZ() {
        ExtendDataFetchListener<SandboxJsonObject, ShareAppMsgError> extendDataFetchListener = this.LJIILLIIL;
        ExtendDataFetchResult.Companion companion = ExtendDataFetchResult.Companion;
        ResultType resultType = ResultType.ERROR_USER_CANCEL;
        extendDataFetchListener.onCompleted(companion.createSpecifyCommonError(resultType, resultType.getDesc()));
        ShareService.ShareInterceptor shareInterceptor = this.LJII;
        if (shareInterceptor != null) {
            shareInterceptor.onIntercept(false, new JSONObject(), "cancel");
        }
    }

    public final void LJIILL() {
        if (this.LJIIL == null) {
            this.LJIIL = new AtomicBoolean(true);
        }
        C482310Ip0.LJJJIL(this.LIZ, LJIIJJI(null), LJIJJ, LJIIIZ(), this.LJIILJJIL.shareType, System.currentTimeMillis());
        LIZIZ();
        LJIJJ();
    }

    public final void LJIILLIIL() {
        long jCurrentMillis = 6000 - (TimeMeter.currentMillis() - this.LIZLLL);
        if (jCurrentMillis < PageSessionHandleDelay.DEFAULT) {
            jCurrentMillis = PageSessionHandleDelay.DEFAULT;
        }
        Chain<N> map = this.LJIILL.LJIIJ(this.LJIILJJIL, jCurrentMillis).map((ICnCall<NetResult<ShareInfoModel>, N>) new ICnCall<NetResult<ShareInfoModel>, ShareInfoModel>() { // from class: X.0wz6
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final ShareInfoModel call(NetResult<ShareInfoModel> netResult, Flow flow) {
                NetResult<ShareInfoModel> netResult2 = netResult;
                AtomicBoolean atomicBoolean = this.LIZ.LJIIJJI;
                if (atomicBoolean != null) {
                    atomicBoolean.set(true);
                }
                if (netResult2.data != null) {
                    C1805760wyx c1805760wyx = this.LIZ.LJIIIIZZ;
                    if (c1805760wyx != null) {
                        c1805760wyx.LIZ("success", null);
                    }
                    AbstractC1805820wz3 abstractC1805820wz3 = this.LIZ;
                    ShareInfoModel shareInfoModel = netResult2.data;
                    abstractC1805820wz3.LJIILJJIL = shareInfoModel;
                    return shareInfoModel;
                }
                ErrorInfo errorInfo = netResult2.errInfo;
                String strRelease = errorInfo.msg;
                if (errorInfo.tr != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get share info exception: ");
                    sb.append(netResult2.errInfo.tr.toString());
                    strRelease = StringBuilderCache.release(sb);
                }
                C1805760wyx c1805760wyx2 = this.LIZ.LJIIIIZZ;
                if (c1805760wyx2 != null) {
                    c1805760wyx2.LIZ("fail", strRelease);
                }
                ErrorInfo errorInfo2 = netResult2.errInfo;
                if (errorInfo2.errCode == DefServerErrorCode.permissionErr.code) {
                    this.LIZ.LIZJ(ShareAppMsgError.PERMISSION_DENIED);
                } else {
                    this.LIZ.LJI(errorInfo2);
                }
                this.LIZ.LJIJJ();
                AbstractC1805820wz3 abstractC1805820wz32 = this.LIZ;
                abstractC1805820wz32.LIZIZ = false;
                abstractC1805820wz32.LIZJ = false;
                abstractC1805820wz32.LJIIIZ = null;
                abstractC1805820wz32.LJIIJJI = null;
                abstractC1805820wz32.LJIIJ = null;
                abstractC1805820wz32.LJIIL = null;
                abstractC1805820wz32.LJIILIIL = null;
                return null;
            }
        });
        map.runOnMain();
        map.map((ICnCall<N, N>) new ICnCall<ShareInfoModel, Object>() { // from class: X.0wzU
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(ShareInfoModel shareInfoModel, Flow flow) throws JSONException {
                ShareInfoModel shareInfoModel2 = shareInfoModel;
                if (shareInfoModel2 != null) {
                    this.LIZ.LJIIIIZZ(shareInfoModel2);
                    return null;
                }
                return null;
            }
        }).start();
    }

    public final void LJ() {
        JSONObject jSONObject = new JSONObject();
        if (LJIIL()) {
            try {
                jSONObject.put("is_silent_share", true);
                ((BasicUiService) this.LIZ.getService(BasicUiService.class)).showToast("已分享至当前群聊", 0L);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.ms.api4", "callbackOk", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        this.LJIILLIIL.onCompleted(ExtendDataFetchResult.Companion.createOK(new SandboxJsonObject(jSONObject)));
    }

    public final boolean LJIIL() {
        SchemaInfo schemeInfo;
        if (this.LJIILJJIL == null || LJIJJ.equals("top") || !TextUtils.isEmpty(this.LJIILJJIL.innerChannel) || (schemeInfo = this.LIZ.getAppInfo().getSchemeInfo()) == null || !TextUtils.equals(schemeInfo.getLaunchFrom(), "chat") || ((!TextUtils.equals(schemeInfo.getLocation(), "group_recently") && !TextUtils.equals(schemeInfo.getLocation(), "group_recommend")) || TextUtils.isEmpty(schemeInfo.getCustomField("conversation_id", "")))) {
            return false;
        }
        return Boolean.TRUE.equals(this.LJIILJJIL.getExtra().getData("useTeamInvitationStyle"));
    }

    public final String LJIIIZ() {
        if (this.LJIILJJIL.getCardType() != null && !this.LJIILJJIL.getCardType().isEmpty()) {
            return this.LJIILJJIL.getCardType();
        }
        if (TextUtils.isEmpty(this.LJIILJJIL.innerChannel)) {
            if ("weixin".equals(this.LJIILJJIL.shareType) || "qq".equals(this.LJIILJJIL.shareType) || "qzone".equals(this.LJIILJJIL.shareType) || "weixin_moments".equals(this.LJIILJJIL.shareType)) {
                return "mp";
            }
            if (!TextUtils.isEmpty(this.LJIILJJIL.getExtra().LIZLLL())) {
                return "pic";
            }
            if (Boolean.TRUE.equals(this.LJIILJJIL.getExtra().getData("use_team_invitation_style"))) {
                return "microgame_message_card_im_applet_dynamic";
            }
            return "microgame_msg_link";
        }
        if (TextUtils.equals(this.LJIILJJIL.innerChannel, UGCMonitor.TYPE_ARTICLE)) {
            return "mp_article";
        }
        if (TextUtils.equals(this.LJIILJJIL.innerChannel, UGCMonitor.TYPE_VIDEO)) {
            if (this.LJIILJJIL.isExtraContainVideoPath()) {
                return "screen_record";
            }
            return UGCMonitor.TYPE_SHORT_VIDEO;
        }
        if (!this.LJIILJJIL.isExtraContainPictures()) {
            return "mp";
        }
        return UGCMonitor.TYPE_ARTICLE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [X.0wzH, com.byted.mgl.merge.service.api.share.BdpShareDialogCallback] */
    public final void LJIIZILJ() throws JSONException {
        boolean z;
        final C1805830wz4 c1805830wz4 = (C1805830wz4) this;
        int i = 1;
        if (C491400J8t.LIZJ(c1805830wz4.LIZ, c1805830wz4.LJIILJJIL.innerChannel)) {
            c1805830wz4.LIZJ(ShareAppMsgError.SHARE_CHANNEL_BLOCK);
            return;
        }
        if (C493410JGm.LIZ(c1805830wz4.LJIILJJIL)) {
            long jCurrentTimeMillis = System.currentTimeMillis() - C493410JGm.LIZ;
            AppBrandLogger.i("apiShareMessageDirectly", "auto share forbidden!!!");
            c1805830wz4.LIZJ(ShareAppMsgError.CANNOT_AUTO_SHARE);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("interval", jCurrentTimeMillis);
                IAppInfo appInfo = c1805830wz4.LIZ.getAppInfo();
                if (appInfo != null) {
                    jSONObject.put("appId", appInfo.getAppId());
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.ms.api15", "for7autsh", "org/json/JSONException", ProfileManager.VERSION);
                AppBrandLogger.eWithThrowable("apiShareMessageDirectly", "", e);
            }
            C486640Ivz.LIZJ(c1805830wz4.LIZ, null, null, "mp_forbid_auto_share", 0, jSONObject);
            return;
        }
        if (c1805830wz4.LJII != null) {
            c1805830wz4.LJJI();
            return;
        }
        if (c1805830wz4.LJIIL()) {
            c1805830wz4.LJJI();
            return;
        }
        if (c1805830wz4.LJIILJJIL()) {
            String strLJFF = c1805830wz4.LJIILJJIL.getExtra().LJFF();
            if (strLJFF != null && !TextUtils.isEmpty(strLJFF)) {
                PathService pathService = (PathService) c1805830wz4.LIZ.getService(PathService.class);
                final String realPath = pathService.toRealPath(strLJFF);
                if (!((AuthorizationService) c1805830wz4.LIZ.getService(AuthorizationService.class)).getAuthorizeManager().isGranted(MiniGamePermissions.SCREEN_RECORD, true) && (strLJFF.endsWith("shareVideo.mp4") || strLJFF.endsWith("merged.mp4"))) {
                    InterfaceC1793130wea gameRecordManager = ((IGameModuleManagerService) c1805830wz4.LIZ.getService(IGameModuleManagerService.class)).getGameRecordManager();
                    if (gameRecordManager != null) {
                        gameRecordManager.deleteVideo(realPath);
                    }
                    c1805830wz4.LIZJ(ShareAppMsgError.NO_PERMISSION_SHARE_RECORD_SCREEN);
                    return;
                }
                String schemePath = pathService.toSchemePath(realPath);
                if (!PathUtil.isLocalTTFileSchemePath(schemePath) && !MglPathUtil.LIZLLL(c1805830wz4.LIZ.getApplicationContext(), realPath)) {
                    realPath = ((PkgSources) c1805830wz4.LIZ.getService(PkgSources.class)).syncExtractFile(schemePath);
                    if (TextUtils.isEmpty(realPath)) {
                        realPath = schemePath;
                    }
                }
                File file = new File(realPath);
                if (!file.exists()) {
                    c1805830wz4.LIZJ(ShareAppMsgError.FILE_NOT_EXIST);
                    return;
                }
                if (!pathService.isReadable(file)) {
                    c1805830wz4.LIZJ(ShareAppMsgError.FILE_NOT_READABLE);
                    return;
                }
                InterfaceC1793660wfR preEditManager = ((IGameModuleManagerService) c1805830wz4.LIZ.getService(IGameModuleManagerService.class)).getPreEditManager();
                if (preEditManager == null) {
                    z = false;
                } else {
                    preEditManager.getPreEditResult(realPath, new InterfaceC1793610wfM() { // from class: X.0wyt
                        @Override // X.InterfaceC1793610wfM
                        public final void onResult(String str) throws JSONException {
                            C1805830wz4 c1805830wz42;
                            ShareInfoModel shareInfoModel;
                            if (TextUtils.isEmpty(str)) {
                                if (realPath.endsWith("preEditedShareVideo.mp4")) {
                                    str = ((GameRecordVideoService) c1805830wz4.LIZ.getService(GameRecordVideoService.class)).getVideoFilePath();
                                } else {
                                    str = realPath;
                                }
                            }
                            if (!TextUtils.equals(realPath, str) && (shareInfoModel = (c1805830wz42 = c1805830wz4).LJIILJJIL) != null) {
                                shareInfoModel.getExtra().updateData("videoPath", ((PathService) c1805830wz42.LIZ.getService(PathService.class)).toSchemePath(str));
                            }
                            c1805830wz4.getClass();
                            if (BdpMediaUtil.getMediaDuration(str) < 3000) {
                                c1805830wz4.LIZJ(ShareAppMsgError.VIDEO_FILE_TOO_SHORT);
                            } else {
                                c1805830wz4.LJJI();
                            }
                        }
                    });
                    z = true;
                }
                PerformanceService performanceService = (PerformanceService) c1805830wz4.LIZ.getService(PerformanceService.class);
                performanceService.setShareVideoCount(performanceService.getShareVideoCount() + 1);
                if (z) {
                    return;
                }
            }
            c1805830wz4.LJJI();
            return;
        }
        ShareInfoModel shareInfoModel = c1805830wz4.LJIILJJIL;
        if (shareInfoModel != null && !TextUtils.isEmpty(shareInfoModel.innerChannel) && c1805830wz4.LJIILJJIL.innerChannel.equals("picture")) {
            ArrayList<String> arrayListLIZJ = c1805830wz4.LJIILJJIL.getExtra().LIZJ();
            JSONArray jSONArray = new JSONArray();
            if (arrayListLIZJ != null && !arrayListLIZJ.isEmpty()) {
                PathService pathService2 = (PathService) c1805830wz4.LIZ.getService(PathService.class);
                int i2 = 0;
                while (i2 < arrayListLIZJ.size()) {
                    if (TextUtils.isEmpty(arrayListLIZJ.get(i2))) {
                        Object[] objArr = new Object[i];
                        objArr[0] = "picture path is null";
                        BdpLogger.e("apiShareMessageDirectly", objArr);
                    } else {
                        String realPath2 = pathService2.toRealPath(arrayListLIZJ.get(i2));
                        String schemePath2 = pathService2.toSchemePath(realPath2);
                        if (!PathUtil.isLocalTTFileSchemePath(schemePath2) && !MglPathUtil.LIZLLL(c1805830wz4.LIZ.getApplicationContext(), realPath2)) {
                            try {
                                if (!realPath2.startsWith(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(c1805830wz4.LIZ.getApplicationContext()).getCanonicalPath())) {
                                    File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(c1805830wz4.LIZ.getApplicationContext());
                                    Objects.requireNonNull(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir);
                                    if (!realPath2.startsWith(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getCanonicalPath())) {
                                        realPath2 = ((PkgSources) c1805830wz4.LIZ.getService(PkgSources.class)).syncExtractFile(schemePath2);
                                    }
                                }
                            } catch (IOException e2) {
                                CatcherTrace.reportThrowable(e2, "c.mi.me.m.ms.api15", "dealWithPicShare", "java/io/IOException", ProfileManager.VERSION);
                                throw new RuntimeException(e2);
                            }
                        }
                        if (TextUtils.isEmpty(realPath2)) {
                            BdpLogger.e("apiShareMessageDirectly", "real picture path is null");
                        } else {
                            File file2 = new File(realPath2);
                            if (!file2.exists()) {
                                BdpLogger.e("apiShareMessageDirectly", "dealWithPicPath error,file not exists!!");
                            } else if (!pathService2.isReadable(file2)) {
                                BdpLogger.e("apiShareMessageDirectly", "dealWithPicPath error,file not readable!!");
                            } else {
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(realPath2, options);
                                if (options.outWidth != -1) {
                                    jSONArray.put(realPath2);
                                } else {
                                    BdpLogger.e("apiShareMessageDirectly", "detailWithPicPath error,file is not image!!");
                                }
                            }
                        }
                    }
                    i2++;
                    i = 1;
                }
            }
            if (jSONArray.length() == 0) {
                c1805830wz4.LIZJ(ShareAppMsgError.FILE_NOT_EXIST);
                return;
            } else {
                c1805830wz4.LJIILJJIL.getExtra().updateData("picturePath", jSONArray);
                c1805830wz4.LJJI();
                return;
            }
        }
        ShareInfoModel shareInfoModel2 = c1805830wz4.LJIILJJIL;
        if (shareInfoModel2 != null && !TextUtils.isEmpty(shareInfoModel2.innerChannel) && c1805830wz4.LJIILJJIL.innerChannel.equals(UGCMonitor.TYPE_ARTICLE)) {
            c1805830wz4.LJJI();
            return;
        }
        ShareInfoModel shareInfoModel3 = c1805830wz4.LJIILJJIL;
        if (shareInfoModel3 != null && !TextUtils.isEmpty(shareInfoModel3.innerChannel) && c1805830wz4.LJIILJJIL.innerChannel.equals("pi_share")) {
            c1805830wz4.LJJI();
            return;
        }
        this.LIZIZ = true;
        BdpAppContext bdpAppContext = this.LIZ;
        String str = LJIJJ;
        String strLJIIIZ = LJIIIZ();
        int i3 = C482310Ip0.LIZIZ;
        C0J9U.LJFF(new RunnableC482470IpG(bdpAppContext, str, strLJIIIZ, null), ThreadPools.backGround(), true);
        this.LJIIIZ = new AtomicBoolean(false);
        boolean zLIZ = ((SuffixMetaServiceInterface) this.LIZ.getService(SuffixMetaServiceInterface.class)).get().LIZ(this.LJIILJJIL);
        if (!TextUtils.isEmpty(this.LJIILJJIL.imageUrl) || zLIZ) {
            this.LJIIIZ.set(true);
            final long jCurrentMillis = TimeMeter.currentMillis();
            this.LJIILL.LJIIJJI(this.LJIILJJIL, zLIZ).map(new ICnCall<NetResult<ShareInfoModel>, Object>() { // from class: X.0wz8
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final Object call(NetResult<ShareInfoModel> netResult, Flow flow) {
                    NetResult<ShareInfoModel> netResult2 = netResult;
                    AtomicBoolean atomicBoolean = c1805830wz4.LJIIIZ;
                    if (atomicBoolean != null) {
                        atomicBoolean.set(false);
                    }
                    ShareInfoModel shareInfoModel4 = netResult2.data;
                    if (shareInfoModel4 != null) {
                        AbstractC1805820wz3 abstractC1805820wz3 = c1805830wz4;
                        abstractC1805820wz3.LJIILJJIL.imageUrl = shareInfoModel4.imageUrl;
                        C482310Ip0.LJJJI(abstractC1805820wz3.LIZ, AbstractC1805820wz3.LJIJJ, jCurrentMillis, "success", null, abstractC1805820wz3.LJIILIIL());
                    } else {
                        AbstractC1805820wz3 abstractC1805820wz32 = c1805830wz4;
                        C482310Ip0.LJJJI(abstractC1805820wz32.LIZ, AbstractC1805820wz3.LJIJJ, jCurrentMillis, "fail", netResult2.errInfo.msg, abstractC1805820wz32.LJIILIIL());
                    }
                    InterfaceC1806200wzf interfaceC1806200wzf = c1805830wz4.LJIILIIL;
                    if (interfaceC1806200wzf != null) {
                        interfaceC1806200wzf.LIZ();
                        c1805830wz4.LJIILIIL = null;
                    }
                    return null;
                }
            }).start(null);
        }
        String strLIZLLL = this.LJIILJJIL.getExtra().LIZLLL();
        String str2 = this.LJIILJJIL.innerChannel;
        if ((str2 == null || str2.isEmpty()) && strLIZLLL != null && !strLIZLLL.isEmpty()) {
            if (((JSONObject) MiniGameHLGConfig.LIZ.getValue()).optBoolean("enable_im_share_image", true)) {
                PathService pathService3 = (PathService) this.LIZ.getService(PathService.class);
                String realPath3 = pathService3.toRealPath(strLIZLLL);
                String schemePath3 = pathService3.toSchemePath(realPath3);
                if (!PathUtil.isLocalTTFileSchemePath(schemePath3) && !MglPathUtil.LIZLLL(this.LIZ.getApplicationContext(), realPath3)) {
                    realPath3 = ((PkgSources) this.LIZ.getService(PkgSources.class)).syncExtractFile(schemePath3);
                }
                if (realPath3 != null && !TextUtils.isEmpty(realPath3)) {
                    File file3 = new File(realPath3);
                    if (!file3.exists()) {
                        BdpLogger.e("ApiShareBaseCtrl", "dealWithPicPath error,file not exists!!");
                        this.LJIILJJIL.getExtra().LJIIJ();
                    } else if (!pathService3.isReadable(file3)) {
                        BdpLogger.e("ApiShareBaseCtrl", "dealWithPicPath error,file not readable!!");
                        this.LJIILJJIL.getExtra().LJIIJ();
                    } else {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(realPath3, options2);
                        if (options2.outWidth != -1) {
                            this.LJIILJJIL.getExtra().updateData("shareImagePath", realPath3);
                            BdpPermissionService bdpPermissionService = (BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
                            int i4 = Build.VERSION.SDK_INT;
                            if (i4 >= 33 && BdpBaseApp.getApplication().getApplicationInfo().targetSdkVersion >= 33) {
                                if (i4 >= 34) {
                                    linkedHashSet.add("android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
                                }
                                linkedHashSet.add("android.permission.READ_MEDIA_IMAGES");
                            } else {
                                linkedHashSet.add("android.permission.READ_EXTERNAL_STORAGE");
                            }
                            if (!bdpPermissionService.hasAllPermissions(this.LIZ.getApplicationContext(), (String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]))) {
                                BdpLogger.i("ApiShareBaseCtrl", "im分享图片，请求用户本地文件授权");
                                if (this.LIZ.getCurrentActivity() != null) {
                                    bdpPermissionService.requestPermissions(this.LIZ.getCurrentActivity(), linkedHashSet, new PermissionRequestAction() { // from class: X.0wzG
                                        @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
                                        public final void onGranted() {
                                            BdpLogger.i("ApiShareBaseCtrl", "im分享图片，用户同意授权");
                                        }

                                        @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
                                        public final void onDenied(List<BdpPermissionResult> list) {
                                            BdpLogger.i("ApiShareBaseCtrl", "im分享图片，用户拒绝授权，改为分享小卡");
                                            c1805830wz4.LJIILJJIL.getExtra().LJIIJ();
                                        }
                                    }, "bpea-micro_game_share_image_message");
                                }
                            }
                        } else {
                            BdpLogger.e("ApiShareBaseCtrl", "detailWithPicPath error,file is not image!!");
                            this.LJIILJJIL.getExtra().LJIIJ();
                        }
                    }
                } else {
                    BdpLogger.e("ApiShareBaseCtrl", "real picture path is null");
                    this.LJIILJJIL.getExtra().LJIIJ();
                }
            } else {
                LIZJ(ShareAppMsgError.SHARE_IMG_NOT_SUPPORT);
                return;
            }
        }
        if (this.LIZ.getCurrentActivity() != null) {
            Activity currentActivity = this.LIZ.getCurrentActivity();
            ?? r6 = new BdpShareDialogCallback() { // from class: X.0wzH
                @Override // com.byted.mgl.merge.service.api.share.BdpShareDialogCallback
                public final void onCancel() {
                    c1805830wz4.LIZIZ();
                }

                @Override // com.byted.mgl.merge.service.api.share.BdpShareDialogCallback
                public final void onSuccess(String str3) {
                    BdpLogger.i("ApiShareBaseCtrl", "share success from BdpShareDialogCallback");
                    c1805830wz4.onSuccess(str3, null);
                }

                @Override // com.byted.mgl.merge.service.api.share.BdpShareDialogCallback
                public final void onItemClick(String str3, boolean z2) throws JSONException {
                    if (str3.equals("chat_mergeIM")) {
                        c1805830wz4.LJI = true;
                    }
                    c1805830wz4.LJIJI(str3, z2, true);
                }
            };
            if (LJIILIIL() && ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).isSupportPictureToken()) {
                final C1806030wzO c1806030wzO = new C1806030wzO(c1805830wz4, currentActivity, r6);
                this.LJIIJ = new AtomicBoolean(false);
                BdpPool.postMain(1000L, new Runnable() { // from class: X.0wzJ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1805760wyx c1805760wyx;
                        AtomicBoolean atomicBoolean = c1805830wz4.LJIIJ;
                        if (atomicBoolean != null && !atomicBoolean.get() && (c1805760wyx = c1805830wz4.LJIIIIZZ) != null) {
                            BdpThreadUtil.runOnUIThread(new RunnableC1805770wyy(c1805760wyx));
                        }
                    }
                });
                AtomicBoolean atomicBoolean = this.LJIIIZ;
                if (atomicBoolean != null && atomicBoolean.get()) {
                    this.LJIILIIL = new InterfaceC1806200wzf() { // from class: X.0wzB
                        @Override // X.InterfaceC1806200wzf
                        public final void LIZ() {
                            AbstractC1805820wz3 abstractC1805820wz3 = c1805830wz4;
                            abstractC1805820wz3.LJIILL.LJIIIZ(abstractC1805820wz3.LJIILJJIL).map(new C1805860wz7(abstractC1805820wz3, c1806030wzO)).start(null);
                        }
                    };
                    BdpPool.postMain(6000L, new RunnableC1806000wzL(this));
                    return;
                } else {
                    this.LJIILL.LJIIIZ(this.LJIILJJIL).map(new C1805860wz7(this, c1806030wzO)).start(null);
                    return;
                }
            }
            ShareInfoModel shareInfoModel4 = this.LJIILJJIL;
            if ((shareInfoModel4 == null || TextUtils.isEmpty(shareInfoModel4.innerChannel) || !shareInfoModel4.innerChannel.equals("invite")) && !TextUtils.equals(LJIJJ, "quick_share_more")) {
                if (TextUtils.equals(LJIJJ, "quick_share")) {
                    LJIJI("im", true, false);
                    return;
                }
                this.LJIIJJI = new AtomicBoolean(false);
                try {
                    String strOptString = new JSONObject(this.LJIILJJIL.getAppInfo().getBdpLog()).optString("conversation_id", "");
                    if (!strOptString.isEmpty()) {
                        this.LJIILJJIL.getExtra().updateData("origin_conversation_id", strOptString);
                    }
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.mi.me.m.ms.api4", "scomshdi", "java/lang/Exception", ProfileManager.VERSION);
                }
                ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).openShareDialog(currentActivity, this.LJIILJJIL, r6, false);
                return;
            }
            this.LJIIJJI = new AtomicBoolean(false);
            LJIJI("chat_share_direct", true, false);
        }
    }

    public final void LIZJ(ShareAppMsgError shareAppMsgError) {
        this.LJIILLIIL.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail(shareAppMsgError));
        ShareService.ShareInterceptor shareInterceptor = this.LJII;
        if (shareInterceptor != null) {
            shareInterceptor.onIntercept(false, new JSONObject(), String.valueOf(shareAppMsgError.getValue()));
        }
    }

    public final void LIZLLL(String str) {
        if (TextUtils.equals(str, "use cut template fail")) {
            this.LJIILLIIL.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail(ShareAppMsgError.USE_CUT_TEMPLATE_FAIL));
            ShareService.ShareInterceptor shareInterceptor = this.LJII;
            if (shareInterceptor != null) {
                shareInterceptor.onIntercept(false, new JSONObject(), str);
                return;
            }
            return;
        }
        this.LJIILLIIL.onCompleted(ExtendDataFetchResult.Companion.createInternalError(str));
        ShareService.ShareInterceptor shareInterceptor2 = this.LJII;
        if (shareInterceptor2 != null) {
            shareInterceptor2.onIntercept(false, new JSONObject(), str);
        }
    }

    public final void LJFF(JSONObject jSONObject) throws JSONException {
        if (LJIIL()) {
            try {
                jSONObject.put("is_silent_share", true);
                ((BasicUiService) this.LIZ.getService(BasicUiService.class)).showToast("已分享至当前群聊", 0L);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.ms.api4", "callbackOk", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        this.LJIILLIIL.onCompleted(ExtendDataFetchResult.Companion.createOK(new SandboxJsonObject(jSONObject)));
    }

    public final void LJI(ErrorInfo errorInfo) {
        String message;
        this.LJIILLIIL.onCompleted(NetResultHelper.convertExtendDataServerError(errorInfo));
        ShareService.ShareInterceptor shareInterceptor = this.LJII;
        if (shareInterceptor != null) {
            JSONObject jSONObject = new JSONObject();
            Throwable th = errorInfo.tr;
            if (th == null) {
                message = errorInfo.msg;
            } else {
                message = th.getMessage();
            }
            shareInterceptor.onIntercept(false, jSONObject, message);
        }
    }

    public final String LJIIJJI(String str) {
        if (LJIILIIL()) {
            return "token";
        }
        String strOptString = "link";
        if (!TextUtils.isEmpty(str)) {
            try {
                strOptString = new JSONObject(str).optString("share_method", "link");
                return strOptString;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.ms.api4", "gmpshmet", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.i("ApiShareBaseCtrl", "share callback lack field:share_method");
            }
        }
        return strOptString;
    }

    public final void LJIJ(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            LJIJJLI(jSONObject);
            if (TextUtils.isEmpty(this.LJIILJJIL.getExtra().LIZIZ)) {
                jSONObject.remove("shareWithStickId");
            }
            LJFF(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ms.api4", "sensta1wshtic", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.e("ApiShareBaseCtrl", "sendStateWithShareTicket", e);
            LJ();
        }
    }

    public static void LJIJJLI(JSONObject jSONObject) throws JSONException {
        String str;
        jSONObject.remove("shareWithBgmId");
        switch (jSONObject.optInt("shareWithShareBgmStatusCode", -1)) {
            case 500000:
                str = "success";
                break;
            case 500001:
            case 500004:
                str = "fail to fetch bgm";
                break;
            case 500002:
                str = "bgm not pgc music";
                break;
            case 500003:
                str = "fail to download bgm";
                break;
            case 500005:
                str = "fail to parse url link";
                break;
            case 500006:
                str = "user interrupt music download";
                break;
            default:
                str = null;
                break;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObject.put("shareWithShareBgmStatus", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.ms.api4", "tra2defbgmres", "org/json/JSONException", ProfileManager.VERSION);
                AppBrandLogger.e("ApiShareBaseCtrl", "transformDefaultBgmResult", e);
            }
        }
        jSONObject.remove("shareWithShareBgmStatusCode");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0077 A[PHI: r1
      0x0077: PHI (r1v2 java.lang.String) = (r1v1 java.lang.String), (r1v10 java.lang.String) binds: [B:20:0x006b, B:22:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(com.minigame.merge.option.share.ShareInfoModel r9) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1805820wz3.LJIIIIZZ(com.minigame.merge.option.share.ShareInfoModel):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(Activity activity, ShareInfoModel shareInfoModel) {
        AbstractC1805820wz3 abstractC1805820wz3;
        boolean zEquals = false;
        if (shareInfoModel != null && !TextUtils.isEmpty(shareInfoModel.innerChannel)) {
            zEquals = shareInfoModel.innerChannel.equals("invite");
        }
        if (zEquals) {
            String str = (String) shareInfoModel.getExtra().getData("launch_from");
            if (this.LJIIZILJ == null) {
                this.LJIIZILJ = new C1806270wzm(this, this.LIZ);
            }
            C1806270wzm c1806270wzm = this.LJIIZILJ;
            c1806270wzm.LIZJ = str;
            BdpAppContext bdpAppContext = this.LIZ;
            int i = C482310Ip0.LIZIZ;
            C473260IaP c473260IaP = new C473260IaP("mp_share_page_show", bdpAppContext, null, null);
            c473260IaP.LIZ.kv("function_from", str);
            c473260IaP.LIZ();
            abstractC1805820wz3 = c1806270wzm;
        } else {
            abstractC1805820wz3 = this;
        }
        if (activity != null) {
            ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).share(activity, shareInfoModel, abstractC1805820wz3);
            ((MiniAppStatusService) this.LIZ.getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZ();
        }
        if (this.LIZIZ) {
            final BdpAppContext bdpAppContext2 = this.LIZ;
            final String strLJIIJJI = LJIIJJI(null);
            final String str2 = LJIJJ;
            final String strLJIIIZ = LJIIIZ();
            final String strLJIIJ = LJIIJ();
            int i2 = C482310Ip0.LIZIZ;
            C0J9U.LJFF(new Runnable() { // from class: X.0IpA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_share_to_platform", bdpAppContext2, null, null);
                    c473260IaPLIZ.LIZ.kv("share_method", strLJIIJJI);
                    c473260IaPLIZ.LIZ.kv("position", str2);
                    c473260IaPLIZ.LIZ.kv("content_type", strLJIIIZ);
                    c473260IaPLIZ.LIZ.kv("platform", strLJIIJ);
                    c473260IaPLIZ.LIZ();
                }
            }, ThreadPools.backGround(), true);
        }
        this.LIZ.removeLifeObserver(this.LJIJ);
    }

    public final void LJII(final Activity activity, final ShareInfoModel shareInfoModel) {
        int iOptInt;
        boolean z;
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            LJIJJLI.post(new Runnable() { // from class: X.0wzX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.c.LJII(activity, shareInfoModel);
                }
            });
            return;
        }
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ("bdp_record_screen_share_experiment");
        if (jSONObjectLIZIZ != null) {
            jSONObjectLIZIZ.optInt("type", 2);
        }
        JSONObject jSONObjectLIZIZ2 = C472780IZd.LIZIZ("bdp_record_screen_share_experiment");
        if (jSONObjectLIZIZ2 != null) {
            iOptInt = jSONObjectLIZIZ2.optInt("type", 2);
        } else {
            iOptInt = 2;
        }
        boolean z2 = false;
        if (iOptInt == 1) {
            z = true;
        } else {
            z = false;
        }
        JSONObject jSONObjectLIZIZ3 = C472780IZd.LIZIZ("bdp_record_screen_share_experiment");
        if (jSONObjectLIZIZ3 == null || jSONObjectLIZIZ3.optInt("type", 2) == 2) {
            z2 = true;
        }
        if (z) {
            Boolean bool = Boolean.TRUE;
            shareInfoModel.shareDirect = bool;
            this.LJIJI = bool;
            LIZ(activity, shareInfoModel);
            return;
        }
        if (z2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ShareConfirmDialog(activity, new C1798580wnN(this, activity, shareInfoModel)));
            BdpAppContext bdpAppContext = this.LIZ;
            String str = LJIJJ;
            int i = C482310Ip0.LIZIZ;
            C473260IaP c473260IaP = new C473260IaP("mp_publish_popup_show", bdpAppContext, null, null);
            c473260IaP.LIZ.kv("content_type", "screen_record");
            c473260IaP.LIZ.kv("position", str);
            C482310Ip0.LJ(bdpAppContext, c473260IaP);
            c473260IaP.LIZ();
            return;
        }
        LIZ(activity, shareInfoModel);
    }

    public AbstractC1805820wz3(BdpAppContext bdpAppContext, ShareInfoModel shareInfoModel, ExtendDataFetchListener extendDataFetchListener) {
        final C1805830wz4 c1805830wz4 = (C1805830wz4) this;
        C1805880wz9 c1805880wz9 = new C1805880wz9(c1805830wz4);
        this.LJIJ = c1805880wz9;
        this.LJIJI = Boolean.FALSE;
        this.LIZ = bdpAppContext;
        this.LJIILJJIL = shareInfoModel;
        this.LJIILL = new ShareRequester(bdpAppContext);
        this.LJIILLIIL = extendDataFetchListener;
        bdpAppContext.addLifeObserver(c1805880wz9);
        if (bdpAppContext.getCurrentActivity() != null) {
            C1805760wyx c1805760wyx = new C1805760wyx(bdpAppContext.getCurrentActivity());
            this.LJIIIIZZ = c1805760wyx;
            c1805760wyx.LIZLLL = new InterfaceC1805810wz2() { // from class: X.0wzZ
                @Override // X.InterfaceC1805810wz2
                public final void LIZ(String str, String str2) {
                }

                @Override // X.InterfaceC1805810wz2
                public final void onShow(DialogInterface dialogInterface) {
                }

                @Override // X.InterfaceC1805810wz2
                public final void onCancel(DialogInterface dialogInterface) {
                    c1805830wz4.LJIILL();
                }
            };
        }
        this.LJII = ((ShareService) bdpAppContext.getService(ShareService.class)).getShareInterceptor();
    }

    public final void LJIJI(String str, boolean z, boolean z2) throws JSONException {
        long j;
        AtomicBoolean atomicBoolean;
        if (TextUtils.equals(str, this.LJIILJJIL.shareType) && this.LIZJ == z && (atomicBoolean = this.LJIIJJI) != null && atomicBoolean.get()) {
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0wzY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    AbstractC1805820wz3 abstractC1805820wz3 = this.a;
                    abstractC1805820wz3.LJIIIIZZ(abstractC1805820wz3.LJIILJJIL);
                }
            });
            return;
        }
        this.LIZLLL = TimeMeter.currentMillis();
        this.LJIILJJIL.shareType = str;
        this.LIZJ = z;
        C1805760wyx c1805760wyx = this.LJIIIIZZ;
        if (c1805760wyx != null) {
            BdpAppContext bdpAppContext = this.LIZ;
            String strLJIIJJI = LJIIJJI(null);
            String strLJIIIZ = LJIIIZ();
            String str2 = LJIJJ;
            long j2 = this.LIZLLL;
            LJIILIIL();
            c1805760wyx.LJFF = strLJIIJJI;
            c1805760wyx.LJI = str;
            c1805760wyx.LJ = strLJIIIZ;
            c1805760wyx.LJII = str2;
            c1805760wyx.LJIIIIZZ = j2;
            c1805760wyx.LJIIIZ = bdpAppContext;
        }
        if (z2) {
            j = 1000;
        } else {
            j = 0;
        }
        BdpPool.postMain(j, new Runnable() { // from class: X.0wzM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1805760wyx c1805760wyx2;
                AtomicBoolean atomicBoolean2 = this.a.LJIIJJI;
                if (atomicBoolean2 != null && !atomicBoolean2.get() && (c1805760wyx2 = this.a.LJIIIIZZ) != null) {
                    BdpThreadUtil.runOnUIThread(new RunnableC1805770wyy(c1805760wyx2));
                }
            }
        });
        AtomicBoolean atomicBoolean2 = this.LJIIIZ;
        if (atomicBoolean2 != null && atomicBoolean2.get()) {
            this.LJIILIIL = new InterfaceC1806200wzf() { // from class: X.0wzI
                @Override // X.InterfaceC1806200wzf
                public final void LIZ() throws JSONException {
                    AbstractC1805820wz3 abstractC1805820wz3 = this.LIZ;
                    abstractC1805820wz3.getClass();
                    if (TextUtils.equals(AbstractC1805820wz3.LJIJJ, "quick_share") || TextUtils.equals(AbstractC1805820wz3.LJIJJ, "quick_share_more")) {
                        abstractC1805820wz3.LJIILJJIL.addQueryParams("is_mp_more_selected_friendlist", 1);
                    }
                    this.LIZ.LJIILLIIL();
                }
            };
            BdpPool.postMain(6000L, new RunnableC1806000wzL(this));
        } else {
            if (TextUtils.equals(LJIJJ, "quick_share") || TextUtils.equals(LJIJJ, "quick_share_more")) {
                this.LJIILJJIL.addQueryParams("is_mp_more_selected_friendlist", 1);
            }
            LJIILLIIL();
        }
    }
}
