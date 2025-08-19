package X;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.se.share.ShareRequester;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.chain.SuspendEvent;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.NetResultHelper;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.DefServerErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.appbase.service.protocol.share.ShareService;
import com.bytedance.bdp.appbase.service.protocol.share.constant.ShareAppMsgError;
import com.bytedance.bdp.appbase.service.protocol.share.constant.ShareErr;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareBaseInfo;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.signature.SignatureContextService;
import com.tt.miniapphost.util.JsonBuilder;
import com.tt.miniapphost.util.TimeMeter;
import com.tt.option.share.ShareInfoModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0x0S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1806690x0S implements BdpShareCallback {
    public final BdpAppContext LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;
    public boolean LJ = true;
    public boolean LJFF;
    public boolean LJI;
    public ShareService.ShareInterceptor LJII;
    public final C1807180x1F LJIIIIZZ;
    public AtomicBoolean LJIIIZ;
    public AtomicBoolean LJIIJ;
    public AtomicBoolean LJIIJJI;
    public AtomicBoolean LJIIL;
    public InterfaceC1807150x1C LJIILIIL;
    public ShareInfoModel LJIILJJIL;
    public final ShareRequester LJIILL;
    public final ExtendDataFetchListener<SandboxJsonObject, ShareAppMsgError> LJIILLIIL;
    public final C1806920x0p LJIIZILJ;

    public boolean LJI() {
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback
    public final void onProcess(BdpShareCallback.ProcessResult processResult) {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback
    public void onProcessEvent(String str, String str2) {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback
    public final void onPublishResponseFinish(boolean z, String str, boolean z2, String str2, String str3) {
    }

    public final void LJIILL() {
        final String string = ResUtils.getString(R.string.__res_0x7f115abc);
        BdpPool.runOnMain(new Runnable() { // from class: X.0wkd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                if (this.b.LIZ.getCurrentActivity() == null) {
                    return;
                }
                JsonBuilder jsonBuilder = new JsonBuilder();
                jsonBuilder.put(MiPushMessage.KEY_TITLE, string);
                jsonBuilder.put("duration", 1500);
                jsonBuilder.build();
                ((BasicUiService) this.b.LIZ.getService(BasicUiService.class)).showToast(string, 1000L);
            }
        });
    }

    public final void LJ() {
        this.LJIILLIIL.onCompleted(ExtendDataFetchResult.Companion.createOK(new SandboxJsonObject()));
    }

    public final String LJIIIZ() {
        if (TextUtils.isEmpty(this.LJIILJJIL.shareType)) {
            return "";
        }
        return this.LJIILJJIL.shareType;
    }

    public final boolean LJIIL() {
        ShareInfoModel shareInfoModel = this.LJIILJJIL;
        if (shareInfoModel == null || TextUtils.isEmpty(shareInfoModel.innerChannel)) {
            return false;
        }
        return this.LJIILJJIL.innerChannel.equals("token");
    }

    public final void LIZIZ() {
        ExtendDataFetchListener<SandboxJsonObject, ShareAppMsgError> extendDataFetchListener = this.LJIILLIIL;
        ExtendDataFetchResult.Companion companion = ExtendDataFetchResult.Companion;
        ResultType resultType = ResultType.ERROR_USER_CANCEL;
        extendDataFetchListener.onCompleted(companion.createSpecifyCommonError(resultType, resultType.getDesc()));
        ShareService.ShareInterceptor shareInterceptor = this.LJII;
        if (shareInterceptor != null) {
            shareInterceptor.LIZ(false, new JSONObject(), "cancel", null);
        }
    }

    public final void LJIILIIL() {
        if (this.LJIIL == null) {
            this.LJIIL = new AtomicBoolean(true);
        }
        InnerEventHelper.mpShareWindow(this.LIZ, LJIIJ(null), "inside", LJIIIIZZ(), this.LJIILJJIL.shareType, "cancel", System.currentTimeMillis(), null);
        LIZIZ();
        LJIILL();
    }

    public final String LJIIIIZZ() {
        String valueFromQuery = this.LJIILJJIL.getValueFromQuery("content_type");
        if (TextUtils.isEmpty(valueFromQuery)) {
            if (TextUtils.equals(this.LJIILJJIL.innerChannel, UGCMonitor.TYPE_ARTICLE)) {
                valueFromQuery = "mp_article";
            } else if (TextUtils.equals(this.LJIILJJIL.innerChannel, UGCMonitor.TYPE_VIDEO)) {
                if (this.LJIILJJIL.isExtraContainVideoPath()) {
                    valueFromQuery = "screen_record";
                } else {
                    valueFromQuery = UGCMonitor.TYPE_SHORT_VIDEO;
                }
            } else {
                valueFromQuery = "mp";
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryString= ");
        sb.append(this.LJIILJJIL.queryString);
        sb.append(" query= ");
        sb.append(this.LJIILJJIL.query);
        sb.append(" contentType=");
        sb.append(valueFromQuery);
        BdpLogger.i("ApiShareBaseCtrl", StringBuilderCache.release(sb));
        return valueFromQuery;
    }

    public final void LJIILLIIL() {
        this.LJIIIZ = new AtomicBoolean(false);
        if (TextUtils.isEmpty(this.LJIILJJIL.imageUrl) || !((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).solidifyImageWhenImageShare()) {
            return;
        }
        this.LJIIIZ.set(true);
        ShareRequester shareRequester = this.LJIILL;
        ShareInfoModel shareInfoModel = this.LJIILJJIL;
        boolean z = shareInfoModel.withScreenShotImg;
        shareRequester.getClass();
        String str = shareInfoModel.imageUrl;
        Intrinsics.checkNotNullExpressionValue(str, "shareInfoModel.imageUrl");
        shareRequester.LJIILLIIL(3, str, z).map(new ALambdaS948S0100000_11(shareInfoModel, 188)).map(new ICnCall<NetResult<ShareInfoModel>, Object>() { // from class: X.0x0e
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(NetResult<ShareInfoModel> netResult, Flow flow) {
                NetResult<ShareInfoModel> netResult2 = netResult;
                AtomicBoolean atomicBoolean = this.LIZ.LJIIIZ;
                if (atomicBoolean != null) {
                    atomicBoolean.set(false);
                }
                ShareInfoModel shareInfoModel2 = netResult2.data;
                if (shareInfoModel2 != null) {
                    this.LIZ.LJIILJJIL.imageUrl = shareInfoModel2.imageUrl;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("upload_image success, result url = ");
                    sb.append(this.LIZ.LJIILJJIL.imageUrl);
                    BdpLogger.i("ApiShareBaseCtrl", StringBuilderCache.release(sb));
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("upload image fail, errMsg = ");
                    sb2.append(netResult2.errInfo.msg);
                    BdpLogger.i("ApiShareBaseCtrl", StringBuilderCache.release(sb2));
                    AbstractC1806690x0S abstractC1806690x0S = this.LIZ;
                    BdpAppContext bdpAppContext = abstractC1806690x0S.LIZ;
                    ShareInfoModel shareInfoModel3 = abstractC1806690x0S.LJIILJJIL;
                    C484580Isf.LIZ(bdpAppContext, shareInfoModel3.innerChannel, shareInfoModel3.from, ShareErr.UPLOAD_IMAGE_FAIL, netResult2.errInfo.msg);
                }
                InterfaceC1807150x1C interfaceC1807150x1C = this.LIZ.LJIILIIL;
                if (interfaceC1807150x1C != null) {
                    interfaceC1807150x1C.LIZ();
                    this.LIZ.LJIILIIL = null;
                }
                return null;
            }
        }).start(null);
    }

    public static boolean LJIIJJI(ShareInfoModel shareInfoModel) {
        if (shareInfoModel != null) {
            if (TextUtils.equals(shareInfoModel.from, "share_to_story") || TextUtils.equals(shareInfoModel.innerChannel, "share_to_story") || TextUtils.equals(shareInfoModel.shareType, "share_to_story")) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback
    public void onCancel(String str) {
        BdpAppContext bdpAppContext = this.LIZ;
        ShareInfoModel shareInfoModel = this.LJIILJJIL;
        InnerEventHelper.mpShareObserver(bdpAppContext, shareInfoModel.innerChannel, shareInfoModel.from, "back_host", shareInfoModel.getExtra().getAliasId(), "cancel", false);
    }

    public final void LIZJ(ShareAppMsgError shareAppMsgError) {
        this.LJIILLIIL.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail(shareAppMsgError));
        ShareService.ShareInterceptor shareInterceptor = this.LJII;
        if (shareInterceptor != null) {
            shareInterceptor.LIZ(false, new JSONObject(), String.valueOf(shareAppMsgError.getValue()), shareAppMsgError);
        }
    }

    public final void LIZLLL(String str) {
        if (TextUtils.equals(str, "use cut template fail")) {
            this.LJIILLIIL.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail(ShareAppMsgError.USE_CUT_TEMPLATE_FAIL));
            ShareService.ShareInterceptor shareInterceptor = this.LJII;
            if (shareInterceptor != null) {
                shareInterceptor.LIZ(false, new JSONObject(), str, null);
                return;
            }
            return;
        }
        this.LJIILLIIL.onCompleted(ExtendDataFetchResult.Companion.createInternalError(str));
        ShareService.ShareInterceptor shareInterceptor2 = this.LJII;
        if (shareInterceptor2 != null) {
            shareInterceptor2.LIZ(false, new JSONObject(), str, null);
        }
    }

    public final void LJFF(ErrorInfo errorInfo) {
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
            shareInterceptor.LIZ(false, jSONObject, message, null);
        }
    }

    public final String LJIIJ(String str) {
        if (LJIIL()) {
            return "token";
        }
        String strOptString = "link";
        if (!TextUtils.isEmpty(str)) {
            try {
                strOptString = new JSONObject(str).optString("share_method", "link");
                return strOptString;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.sha.bas43", "gmpshmet", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.i("ApiShareBaseCtrl", "share callback lack field:share_method");
            }
        }
        return strOptString;
    }

    public final void LJIILJJIL(final boolean z) {
        long jCurrentMillis = 6000 - (TimeMeter.currentMillis() - this.LIZLLL);
        if (jCurrentMillis < PageSessionHandleDelay.DEFAULT) {
            jCurrentMillis = PageSessionHandleDelay.DEFAULT;
        }
        Chain<N> map = this.LJIILL.LJIILL(this.LJIILJJIL, jCurrentMillis).map((ICnCall<NetResult<ShareInfoModel>, N>) new ICnCall<NetResult<ShareInfoModel>, ShareInfoModel>() { // from class: X.0x0U
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final ShareInfoModel call(NetResult<ShareInfoModel> netResult, Flow flow) {
                ShareErr shareErr;
                NetResult<ShareInfoModel> netResult2 = netResult;
                AtomicBoolean atomicBoolean = this.LIZ.LJIIJJI;
                if (atomicBoolean != null) {
                    atomicBoolean.set(true);
                }
                if (netResult2.data != null) {
                    this.LIZ.LJIIIIZZ.LIZ("success", null);
                    this.LIZ.LJIILJJIL = netResult2.data;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("request share_message success, imageUrl = ");
                    sb.append(this.LIZ.LJIILJJIL.imageUrl);
                    BdpLogger.i("ApiShareBaseCtrl", StringBuilderCache.release(sb));
                    return netResult2.data;
                }
                ErrorInfo errorInfo = netResult2.errInfo;
                String strBuildNativeErrorMsg = errorInfo.msg;
                if (errorInfo.errCode == DefServerErrorCode.permissionErr.code) {
                    this.LIZ.LIZJ(ShareAppMsgError.PERMISSION_DENIED);
                    shareErr = ShareErr.SHARE_APP_PERMISSION_DENIED;
                } else {
                    this.LIZ.LJFF(errorInfo);
                    shareErr = ShareErr.SHARE_REQUEST_ERROR;
                    ErrorInfo errorInfo2 = netResult2.errInfo;
                    if (errorInfo2.errCode == DefLocalErrorCode.netError.code) {
                        strBuildNativeErrorMsg = errorInfo2.netMsg;
                    }
                    Throwable th = errorInfo2.tr;
                    if (th != null) {
                        BdpRequestHelper bdpRequestHelper = BdpRequestHelper.INSTANCE;
                        int iBuildNativeErrorCode = bdpRequestHelper.buildNativeErrorCode(th);
                        switch (iBuildNativeErrorCode) {
                            case -108:
                            case -107:
                            case -106:
                            case -103:
                            case -102:
                            case -101:
                                strBuildNativeErrorMsg = bdpRequestHelper.buildNativeErrorMsg(iBuildNativeErrorCode);
                                shareErr = ShareErr.SHARE_REQUEST_USER_ERROR;
                                break;
                        }
                    }
                }
                if (netResult2.errInfo.tr != null) {
                    C1807180x1F c1807180x1F = this.LIZ.LJIIIIZZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("get share info exception: ");
                    sb2.append(netResult2.errInfo.tr);
                    c1807180x1F.LIZ("fail", StringBuilderCache.release(sb2));
                } else {
                    this.LIZ.LJIIIIZZ.LIZ("fail", strBuildNativeErrorMsg);
                }
                this.LIZ.LJIILL();
                AbstractC1806690x0S abstractC1806690x0S = this.LIZ;
                abstractC1806690x0S.LIZIZ = false;
                abstractC1806690x0S.LIZJ = false;
                abstractC1806690x0S.LJIIIZ = null;
                abstractC1806690x0S.LJIIJJI = null;
                abstractC1806690x0S.LJIIJ = null;
                abstractC1806690x0S.LJIIL = null;
                abstractC1806690x0S.LJIILIIL = null;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("request share info fail, error: ");
                sb3.append(strBuildNativeErrorMsg);
                BdpLogger.i("ApiShareBaseCtrl", StringBuilderCache.release(sb3));
                AbstractC1806690x0S abstractC1806690x0S2 = this.LIZ;
                BdpAppContext bdpAppContext = abstractC1806690x0S2.LIZ;
                ShareInfoModel shareInfoModel = abstractC1806690x0S2.LJIILJJIL;
                String str = shareInfoModel.innerChannel;
                String str2 = shareInfoModel.from;
                String str3 = shareInfoModel.functionFrom;
                String strLJIIJ = abstractC1806690x0S2.LJIIJ("");
                String strLJIIIIZZ = this.LIZ.LJIIIIZZ();
                String strLJIIIZ = this.LIZ.LJIIIZ();
                AbstractC1806690x0S abstractC1806690x0S3 = this.LIZ;
                String str4 = abstractC1806690x0S3.LJIILJJIL.shareAppInfo.appId;
                C484580Isf.LIZJ(bdpAppContext, str, str2, str3, "fail", strLJIIJ, strLJIIIIZZ, strLJIIIZ, shareErr, strBuildNativeErrorMsg, false, str4, abstractC1806690x0S3.LIZ.getAppInfo().getAppId().equals(str4), 0);
                return null;
            }
        });
        map.runOnMain();
        map.map((ICnCall<N, N>) new ICnCall<ShareInfoModel, Object>() { // from class: X.0x0f
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(ShareInfoModel shareInfoModel, Flow flow) throws JSONException {
                ShareInfoModel shareInfoModel2 = shareInfoModel;
                if (shareInfoModel2 != null) {
                    ShareInfoModel shareInfoModel3 = this.LIZIZ.LJIILJJIL;
                    if (shareInfoModel3.imShareType == 1 && !AbstractC1806690x0S.LJIIJJI(shareInfoModel3)) {
                        final AbstractC1806690x0S abstractC1806690x0S = this.LIZIZ;
                        final boolean z2 = z;
                        abstractC1806690x0S.getClass();
                        BdpLogger.i("ApiShareBaseCtrl", "deal with im card share");
                        Chain<Object> chainCreate = Chain.create();
                        chainCreate.runOnIO();
                        Chain<N> map2 = chainCreate.map((ICnCall<Object, N>) new ICnCall<Object, Object>() { // from class: X.0x0c
                            @Override // com.bytedance.bdp.appbase.chain.ICnCall
                            public final Object call(Object obj, Flow flow2) throws SuspendEvent {
                                BdpShareBaseInfo.ShareExtraInfo shareExtraInfo = abstractC1806690x0S.LJIILJJIL.shareExtra;
                                if (shareExtraInfo != null) {
                                    Object data = shareExtraInfo.getData("need_screenshot");
                                    if ((data instanceof Boolean) && ((Boolean) data).booleanValue()) {
                                        BdpLogger.i("ApiShareBaseCtrl", "im new share, need screen shot, upload");
                                        AbstractC1806690x0S abstractC1806690x0S2 = abstractC1806690x0S;
                                        abstractC1806690x0S2.LJIILJJIL.withScreenShotImg = true;
                                        C484490IsW c484490IsW = C484490IsW.LIZ;
                                        BdpAppContext appContext = abstractC1806690x0S2.LIZ;
                                        c484490IsW.getClass();
                                        Intrinsics.checkNotNullParameter(appContext, "appContext");
                                        File fileLIZIZ = C484490IsW.LIZIZ(appContext, false, 480.0f);
                                        if (fileLIZIZ != null && fileLIZIZ.exists()) {
                                            final PuppetValue puppetValueSuspendChain = flow2.suspendChain();
                                            abstractC1806690x0S.LJIILJJIL.imageUrl = fileLIZIZ.getAbsolutePath();
                                            abstractC1806690x0S.LJIILLIIL();
                                            AbstractC1806690x0S abstractC1806690x0S3 = abstractC1806690x0S;
                                            abstractC1806690x0S3.LJIILIIL = new InterfaceC1807150x1C() { // from class: X.0x13
                                                @Override // X.InterfaceC1807150x1C
                                                public final void LIZ() {
                                                    BdpLogger.i("ApiShareBaseCtrl", "upload screen shot image end, request im share content");
                                                    puppetValueSuspendChain.resume(null);
                                                }
                                            };
                                            BdpPool.postMain(6000L, new RunnableC1806930x0q(abstractC1806690x0S3));
                                            puppetValueSuspendChain.suspend();
                                            return null;
                                        }
                                        return null;
                                    }
                                    return null;
                                }
                                return null;
                            }
                        });
                        map2.runOnMain();
                        map2.map((ICnCall<N, N>) new ICnCall<Object, Object>() { // from class: X.0x0j
                            @Override // com.bytedance.bdp.appbase.chain.ICnCall
                            public final Object call(Object obj, Flow flow2) {
                                BdpLogger.i("ApiShareBaseCtrl", "request share content");
                                final AbstractC1806690x0S abstractC1806690x0S2 = abstractC1806690x0S;
                                final ShareInfoModel shareInfoModel4 = abstractC1806690x0S2.LJIILJJIL;
                                final boolean z3 = z2;
                                Chain<NetResult<ShareInfoModel>> chainLJIILIIL = abstractC1806690x0S2.LJIILL.LJIILIIL(shareInfoModel4);
                                chainLJIILIIL.runOnMain();
                                chainLJIILIIL.map((ICnCall<NetResult<ShareInfoModel>, N>) new ICnCall<NetResult<ShareInfoModel>, Object>() { // from class: X.0x0a
                                    @Override // com.bytedance.bdp.appbase.chain.ICnCall
                                    public final Object call(NetResult<ShareInfoModel> netResult, Flow flow3) throws JSONException {
                                        String str;
                                        NetResult<ShareInfoModel> netResult2 = netResult;
                                        if (netResult2 != null && netResult2.data != null) {
                                            abstractC1806690x0S2.LJIIIIZZ.LIZ("success", null);
                                            abstractC1806690x0S2.LJIILJJIL = netResult2.data;
                                            BdpLogger.i("ApiShareBaseCtrl", "request share content success, do share ");
                                            abstractC1806690x0S2.LJII(shareInfoModel4, z3);
                                            return null;
                                        }
                                        C1807180x1F c1807180x1F = abstractC1806690x0S2.LJIIIIZZ;
                                        if (netResult2 == null) {
                                            str = "share failed";
                                        } else {
                                            str = netResult2.errInfo.msg;
                                        }
                                        c1807180x1F.LIZ("fail", str);
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("requestShareContent error happened, result = ");
                                        sb.append(netResult2);
                                        BdpLogger.i("ApiShareBaseCtrl", StringBuilderCache.release(sb));
                                        BdpAppContext bdpAppContext = abstractC1806690x0S2.LIZ;
                                        ShareInfoModel shareInfoModel5 = shareInfoModel4;
                                        C484580Isf.LIZ(bdpAppContext, shareInfoModel5.innerChannel, shareInfoModel5.from, ShareErr.SHARE_REQUEST_ERROR, "shareContent");
                                        if (netResult2 != null) {
                                            abstractC1806690x0S2.LJFF(netResult2.errInfo);
                                            return null;
                                        }
                                        abstractC1806690x0S2.LIZLLL("request share content fail");
                                        return null;
                                    }
                                }).start();
                                return null;
                            }
                        }).start();
                        return null;
                    }
                    this.LIZIZ.LJII(shareInfoModel2, z);
                    return null;
                }
                return null;
            }
        }).start(null);
    }

    public final void LJIIZILJ(JSONObject jSONObject) throws JSONException {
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
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.sha.bas43", "tra2defbgmres", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("ApiShareBaseCtrl", "transformDefaultBgmResult", e);
            }
        }
        jSONObject.remove("shareWithShareBgmStatusCode");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback
    public void onFail(String str, JSONArray jSONArray) {
        BdpAppContext bdpAppContext = this.LIZ;
        ShareInfoModel shareInfoModel = this.LJIILJJIL;
        InnerEventHelper.mpShareObserver(bdpAppContext, shareInfoModel.innerChannel, shareInfoModel.from, "back_host", shareInfoModel.getExtra().getAliasId(), "fail", false);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback
    public void onSuccess(String str, JSONArray jSONArray) {
        BdpAppContext bdpAppContext = this.LIZ;
        ShareInfoModel shareInfoModel = this.LJIILJJIL;
        InnerEventHelper.mpShareObserver(bdpAppContext, shareInfoModel.innerChannel, shareInfoModel.from, "back_host", shareInfoModel.getExtra().getAliasId(), "success", false);
    }

    public void LIZ(Activity activity, ShareInfoModel shareInfoModel) {
        BdpAppContext bdpAppContext = this.LIZ;
        ShareInfoModel shareInfoModel2 = this.LJIILJJIL;
        InnerEventHelper.mpShareObserver(bdpAppContext, shareInfoModel2.innerChannel, shareInfoModel2.from, "call_host", shareInfoModel2.getExtra().getAliasId(), null, true);
        ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).share(activity, shareInfoModel, this, null);
        ((ForeBackgroundService) this.LIZ.getService(ForeBackgroundService.class)).pauseBackgroundOverLimitTimeStrategy();
        if (this.LIZIZ) {
            InnerEventHelper.mpShareToPlatform(this.LIZ, LJIIJ(null), "inside", LJIIIIZZ(), LJIIIZ());
        }
        this.LIZ.removeLifeObserver(this.LJIIZILJ);
    }

    public final void LJII(ShareInfoModel shareInfoModel, boolean z) throws JSONException {
        BdpShareBaseInfo.ShareAppInfo shareAppInfo;
        String str;
        String signature;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("do share, channel = ");
        sb.append(this.LJIILJJIL.innerChannel);
        sb.append(" shareType = ");
        sb.append(this.LJIILJJIL.shareType);
        BdpLogger.i("ApiShareBaseCtrl", StringBuilderCache.release(sb));
        AtomicBoolean atomicBoolean = this.LJIIL;
        if (atomicBoolean != null && atomicBoolean.get()) {
            return;
        }
        if (shareInfoModel != null && (shareAppInfo = shareInfoModel.shareAppInfo) != null && (str = shareAppInfo.schema) != null && !str.isEmpty()) {
            SchemaInfo.Builder builder = new SchemaInfo.Builder(str);
            if (((SignatureContextService) this.LIZ.getService(SignatureContextService.class)).isEnabled() && (signature = ((SignatureContextService) this.LIZ.getService(SignatureContextService.class)).getSignature()) != null && !signature.isEmpty()) {
                builder.bdpLogField("xxig", signature);
            }
            SchemaInfo schemaInfoBuild = builder.build();
            if (schemaInfoBuild != null) {
                shareInfoModel.shareAppInfo.schema = schemaInfoBuild.toSchema();
            }
        }
        ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).registerShareCallback(this);
        JSONObject json = shareInfoModel.toJson();
        ShareService.ShareInterceptor shareInterceptor = this.LJII;
        if (shareInterceptor != null) {
            shareInterceptor.LIZ(true, json, "success", null);
            ((ShareService) this.LIZ.getService(ShareService.class)).clearShareInterceptor();
            this.LJII = null;
            return;
        }
        if (!this.LJ && !this.LJI && !LJI()) {
            this.LJIILJJIL = shareInfoModel;
            this.LJFF = true;
            return;
        }
        this.LJI = false;
        if (!this.LIZJ && !z) {
            LJ();
        }
        Activity currentActivity = this.LIZ.getCurrentActivity();
        if (currentActivity != null) {
            shareInfoModel.shareDirect = Boolean.FALSE;
            LIZ(currentActivity, shareInfoModel);
        }
    }

    public AbstractC1806690x0S(BdpAppContext bdpAppContext, ShareInfoModel shareInfoModel, C493440JGp c493440JGp) {
        C1806920x0p c1806920x0p = new C1806920x0p(this);
        this.LJIIZILJ = c1806920x0p;
        this.LIZ = bdpAppContext;
        this.LJIILJJIL = shareInfoModel;
        this.LJIILL = new ShareRequester(bdpAppContext);
        this.LJIILLIIL = c493440JGp;
        bdpAppContext.addLifeObserver(c1806920x0p);
        C1807180x1F c1807180x1F = new C1807180x1F(bdpAppContext.getCurrentActivity());
        this.LJIIIIZZ = c1807180x1F;
        c1807180x1F.LIZLLL = new InterfaceC1807230x1K() { // from class: X.0x19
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
        };
        this.LJII = ((ShareService) bdpAppContext.getService(ShareService.class)).getShareInterceptor();
    }
}
