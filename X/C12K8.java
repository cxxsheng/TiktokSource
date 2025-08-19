package X;

import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.ui.toast.BdpExceptionPopupDetection;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.page.MiniAppPageService;
import com.bytedance.bdp.serviceapi.hostimpl.feedback.IBdpScreenshotFeedbackService;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONArray;

/* renamed from: X.12K8, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12K8 {
    public final BdpAppContext LIZ;
    public final BdpExceptionPopupDetection.ExceptionModelType LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12K8)) {
            return false;
        }
        C12K8 c12k8 = (C12K8) obj;
        return Intrinsics.areEqual(this.LIZ, c12k8.LIZ) && this.LIZIZ == c12k8.LIZIZ && Intrinsics.areEqual(this.LIZJ, c12k8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c12k8.LIZLLL);
    }

    public final int hashCode() {
        BdpAppContext bdpAppContext = this.LIZ;
        int iHashCode = (((bdpAppContext == null ? 0 : bdpAppContext.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExceptionPopupModal(context=");
        sb.append(this.LIZ);
        sb.append(", modelType=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", content=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ() {
        String str;
        IAppInfo appInfo;
        String appId;
        String appId2;
        Lazy lazy = BdpExceptionPopupDetection.LIZ;
        JSONArray jSONArray = (JSONArray) BdpExceptionPopupDetection.LIZ.getValue();
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String pattern = jSONArray.optString(i);
                Intrinsics.checkNotNullExpressionValue(pattern, "pattern");
                Regex regex = new Regex(pattern);
                String str2 = this.LIZJ;
                if ((str2 != null && str2.length() != 0 && regex.containsMatchIn(this.LIZJ)) || ((str = this.LIZLLL) != null && str.length() != 0 && regex.containsMatchIn(this.LIZLLL))) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("match ");
                    sb.append(pattern);
                    sb.append(", title = ");
                    sb.append(this.LIZJ);
                    sb.append(", content = ");
                    sb.append(this.LIZLLL);
                    BdpLogger.d("BdpExceptionPopup", StringBuilderCache.release(sb));
                    BdpAppContext bdpAppContext = this.LIZ;
                    String uniqueId = null;
                    if (bdpAppContext != null) {
                        appInfo = bdpAppContext.getAppInfo();
                    } else {
                        appInfo = null;
                    }
                    MiniAppPageService miniAppPageService = (MiniAppPageService) BdpManager.getInst().getService(MiniAppPageService.class);
                    if (appInfo != null) {
                        appId = appInfo.getAppId();
                    } else {
                        appId = null;
                    }
                    String strPageUrl = miniAppPageService.pageUrl(appId);
                    MiniAppPageService miniAppPageService2 = (MiniAppPageService) BdpManager.getInst().getService(MiniAppPageService.class);
                    if (appInfo != null) {
                        appId2 = appInfo.getAppId();
                    } else {
                        appId2 = null;
                    }
                    String strPagePath = miniAppPageService2.pagePath(appId2);
                    if (strPagePath != null) {
                        IBdpScreenshotFeedbackService iBdpScreenshotFeedbackService = (IBdpScreenshotFeedbackService) BdpManager.getInst().getService(IBdpScreenshotFeedbackService.class);
                        BdpAppContext bdpAppContext2 = this.LIZ;
                        if (bdpAppContext2 != null) {
                            uniqueId = bdpAppContext2.getUniqueId();
                        }
                        iBdpScreenshotFeedbackService.checkRuntimeException(uniqueId, new IBdpScreenshotFeedbackService.VoucherParams(strPagePath, 4, this.LIZJ, this.LIZLLL, null, null, null));
                    }
                    BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_exception_popup", appInfo);
                    String str3 = "";
                    if (strPagePath == null) {
                        strPagePath = "";
                    }
                    builder.kv("page_path", strPagePath);
                    if (strPageUrl == null) {
                        strPageUrl = "";
                    }
                    builder.kv("page_url", strPageUrl);
                    builder.kv("type", this.LIZIZ.getType());
                    String str4 = this.LIZJ;
                    if (str4 == null) {
                        str4 = "";
                    }
                    builder.kv(MiPushMessage.KEY_TITLE, str4);
                    String str5 = this.LIZLLL;
                    if (str5 != null) {
                        str3 = str5;
                    }
                    builder.kv(MiPushMessage.KEY_CONTENT, str3);
                    builder.kv("match_regex", pattern);
                    builder.build().flush();
                    return;
                }
            }
        }
    }

    public C12K8(BdpAppContext bdpAppContext, BdpExceptionPopupDetection.ExceptionModelType modelType, String str, String str2) {
        Intrinsics.checkNotNullParameter(modelType, "modelType");
        this.LIZ = bdpAppContext;
        this.LIZIZ = modelType;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
