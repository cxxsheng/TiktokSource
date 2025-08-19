package X;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.video.BdpPublishVideoConfig;
import com.bytedance.bdp.app.miniapp.se.share.ShareRequester;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.cpapi.apt.api.miniappSe.handler.AbsUploadDouyinVideoDirectlyApiHandler;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.UploadDouyinVideoCallback;
import com.bytedance.bdp.serviceapi.hostimpl.video.BdpVideoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapp.component.nativeview.webview.WebviewSafeUtil;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.suffixmeta.SuffixMetaUtil;
import com.tt.miniapphost.AppbrandHostConstants;
import com.tt.option.share.ShareInfoModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0JMw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C495070JMw extends AbsUploadDouyinVideoDirectlyApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C495070JMw(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    public final void LIZIZ(Activity activity, AbsUploadDouyinVideoDirectlyApiHandler.ParamParser paramParser, final String str) {
        JSONObject jSONObject = paramParser.extra;
        if (jSONObject != null) {
            jSONObject.put("can_video_anchor", !SuffixMetaUtil.isBlockShareChannel(this.LIZ, UGCMonitor.TYPE_VIDEO));
            paramParser.extra.put("can_poi_anchor", !SuffixMetaUtil.isBlockShareChannel(this.LIZ, "poi"));
            JSONObject jSONObjectOptJSONObject = paramParser.extra.optJSONObject("anchor");
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optBoolean("show", false)) {
                String strDecode = Uri.decode(jSONObjectOptJSONObject.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH));
                String strOptString = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_TITLE, "");
                if (TextUtils.isEmpty(strOptString)) {
                    strOptString = this.LIZ.getAppInfo().getAppName();
                }
                if (strOptString == null) {
                    strOptString = this.LIZ.getAppInfo().getAppName();
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("channel", UGCMonitor.TYPE_VIDEO);
                jSONObject2.put(MiPushMessage.KEY_TITLE, Uri.decode(strOptString));
                jSONObject2.put("queryString", strDecode);
                ShareInfoModel shareInfoModel = new ShareInfoModel(this.LIZ, jSONObject2);
                BdpAppContext context = this.LIZ;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                NetResult<ShareInfoModel> orNull = new ShareRequester(context).LJIILJJIL(shareInfoModel, ImSdkSlowDbOpCostLimitSettings.DEFAULT).getOrNull(ImSdkSlowDbOpCostLimitSettings.DEFAULT, TimeUnit.MILLISECONDS);
                if (orNull != null && orNull.errInfo.errCode != 0) {
                    jSONObjectOptJSONObject.put("show", false);
                }
            }
        }
        ((BdpVideoService) BdpManager.getInst().getService(BdpVideoService.class)).uploadDouyinVideo(activity, this.LIZ.getAppInfo(), paramParser, new UploadDouyinVideoCallback() { // from class: X.0JMu
            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.UploadDouyinVideoCallback
            public final void onCancel(String str2) {
                InnerEventHelper.mpVideoPublishResult(this.LIZ, "cancel", str2);
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.UploadDouyinVideoCallback
            public final void onSuccess(String str2) {
                String appId;
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                SandboxJsonObject sandboxJsonObject = null;
                if (str != null) {
                    C495070JMw c495070JMw = this;
                    boolean zBooleanValue = false;
                    if (str2 != null) {
                        try {
                            JSONObject jSONObject3 = new JSONObject(str2);
                            if (jSONObject3.optBoolean("anchorAttach", false) && (appId = c495070JMw.LIZ.getAppInfo().getAppId()) != null) {
                                if (appId.equals(jSONObject3.optString("anchorAppId", null))) {
                                    zBooleanValue = true;
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.cp.ha.vi.UploadDouyinVideoDirectly$upload$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        zBooleanValue = Boolean.valueOf(zBooleanValue).booleanValue();
                    }
                    booleanRef.element = zBooleanValue;
                    if (!zBooleanValue) {
                        Lazy lazy = BdpPublishVideoConfig.LIZ;
                        booleanRef.element = ((Boolean) BdpPublishVideoConfig.LIZJ.getValue()).booleanValue();
                    }
                }
                C495070JMw c495070JMw2 = this;
                if (booleanRef.element) {
                    C495060JMv c495060JMv = new C495060JMv();
                    c495060JMv.LIZ.put("videoId", str);
                    sandboxJsonObject = c495060JMv.LIZ;
                }
                c495070JMw2.callbackOk(sandboxJsonObject);
                InnerEventHelper.mpVideoPublishResult(this.LIZ, str, "success", str2);
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.UploadDouyinVideoCallback
            public final void onFailure(int i, String str2) {
                if (i != 3001) {
                    if (i != 6001) {
                        if (i != 7001) {
                            this.callbackUnknownError("onBusinessError unknown biz error");
                            InnerEventHelper.mpVideoPublishResult(this.LIZ, "fail", str2);
                            return;
                        } else {
                            this.callbackHostNotLoginError();
                            InnerEventHelper.mpVideoPublishResult(this.LIZ, "fail", "not login");
                            return;
                        }
                    }
                    C495070JMw c495070JMw = this;
                    c495070JMw.callbackData(AbsApiHandler.Companion.buildParamInvalid(c495070JMw.getApiName(), "videoPath"));
                    InnerEventHelper.mpVideoPublishResult(this.LIZ, "fail", "videoPath is invalid");
                    return;
                }
                this.callbackFeatureNotSupport();
                InnerEventHelper.mpVideoPublishResult(this.LIZ, "fail", "feature is not supported in app");
            }
        });
    }

    public final String LIZ(String str, String str2, boolean z, boolean z2) {
        PathService pathService = (PathService) this.LIZ.getService(PathService.class);
        if (StringsKt__StringsJVMKt.startsWith$default(str2, "ttfile://", false, 2, null)) {
            if (!PathUtil.isLegalTTFilePath(str2)) {
                if (z) {
                    BdpAppContext bdpAppContext = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("filePath is not legal ttfile:");
                    sb.append(str2);
                    InnerEventHelper.mpVideoPublishResult(bdpAppContext, "fail", StringBuilderCache.release(sb));
                    callbackData(AbsApiHandler.Companion.buildParamInvalid(getApiName(), str));
                }
                return null;
            }
            String realPath = pathService.toRealPath(str2);
            File file = new File(realPath);
            if (!pathService.isReadable(realPath)) {
                if (z) {
                    BdpAppContext bdpAppContext2 = this.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("filePath is not readable:");
                    sb2.append(str2);
                    InnerEventHelper.mpVideoPublishResult(bdpAppContext2, "fail", StringBuilderCache.release(sb2));
                    callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("file not readable path:%s", str2), 21104, 1, "D").build());
                }
                return null;
            }
            if (!file.exists()) {
                if (z) {
                    BdpAppContext bdpAppContext3 = this.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("filePath is not exists:");
                    sb3.append(str2);
                    InnerEventHelper.mpVideoPublishResult(bdpAppContext3, "fail", StringBuilderCache.release(sb3));
                    callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("file not exist path:%s", str2), 21103, 2, "D").build());
                }
                return null;
            }
            return realPath;
        }
        if (z2) {
            if (!WebviewSafeUtil.INSTANCE.isHttpUrl(str2)) {
                if (z) {
                    BdpAppContext bdpAppContext4 = this.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("filePath is not legal http url:");
                    sb4.append(str2);
                    InnerEventHelper.mpVideoPublishResult(bdpAppContext4, "fail", StringBuilderCache.release(sb4));
                    callbackData(AbsApiHandler.Companion.buildParamInvalid(getApiName(), str));
                }
                return null;
            }
            return str2;
        }
        if (z) {
            BdpAppContext bdpAppContext5 = this.LIZ;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("filePath is not legal path:");
            sb5.append(str2);
            InnerEventHelper.mpVideoPublishResult(bdpAppContext5, "fail", StringBuilderCache.release(sb5));
            callbackData(AbsApiHandler.Companion.buildParamInvalid(getApiName(), str));
        }
        return null;
    }
}
