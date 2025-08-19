package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.se.video.model.VideoAppInfo;
import com.bytedance.bdp.app.miniapp.se.video.mount.model.VideoMountInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0x2Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1807990x2Y extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        String appId;
        AppbrandSinglePage currentPage;
        String pageUrl;
        SchemaInfo schemeInfo;
        JSONObject jsonObjectCustomField;
        C1808000x2Z c1808000x2Z = new C1808000x2Z(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c1808000x2Z.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
            return;
        }
        C1807820x2H c1807820x2H = (C1807820x2H) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        String str = "";
        if (!Intrinsics.areEqual(c1808000x2Z.LIZIZ, "mission_select") || (schemeInfo = c1807820x2H.LIZ.getAppInfo().getSchemeInfo()) == null || (jsonObjectCustomField = schemeInfo.getJsonObjectCustomField("mission_source_info")) == null || (appId = jsonObjectCustomField.optString(Constants.APP_ID, "")) == null) {
            appId = "";
        }
        if (TextUtils.isEmpty(appId) && (appId = c1807820x2H.LIZ.getAppInfo().getAppId()) == null) {
            appId = "";
        }
        String appName = c1807820x2H.LIZ.getAppInfo().getAppName();
        String icon = c1807820x2H.LIZ.getAppInfo().getIcon();
        String launchFrom = c1807820x2H.LIZ.getAppInfo().getLaunchFrom();
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) c1807820x2H.LIZ.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null && (pageUrl = currentPage.getPageUrl()) != null) {
            str = pageUrl;
        }
        VideoAppInfo videoAppInfo = new VideoAppInfo(appId, appName, icon, launchFrom, str, c1807820x2H.LIZ.getAppInfo().getToken());
        String from = c1808000x2Z.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(from, "from");
        JSONObject jSONObject = c1808000x2Z.LIZJ;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        VideoMountInfo videoMountInfo = new VideoMountInfo(videoAppInfo, from, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleApi, params: ");
        sb.append(videoMountInfo);
        BdpLogger.i("miniapp_video_process_VideoMountApiHandler", StringBuilderCache.release(sb));
        c1807820x2H.LIZIZ.LJFF(videoMountInfo);
    }

    public AbstractC1807990x2Y(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
