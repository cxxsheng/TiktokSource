package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.se.video.model.VideoAppInfo;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.VideoPublishInfo;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker.CustomSticker;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker.HashtagSticker;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker.MentionSticker;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker.TextSticker;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.titlemarker.HashtagTitleMarker;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.titlemarker.MentionTitleMarker;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0x2X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1807980x2X extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        String appId;
        String string;
        List list;
        List list2;
        List list3;
        List list4;
        List list5;
        List list6;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        AppbrandSinglePage currentPage;
        String pageUrl;
        SchemaInfo schemeInfo;
        JSONObject jsonObjectCustomField;
        C1807970x2W c1807970x2W = new C1807970x2W(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c1807970x2W.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
            return;
        }
        C1807800x2F c1807800x2F = (C1807800x2F) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        String str = "";
        if (!Intrinsics.areEqual(c1807970x2W.LIZIZ, "mission_publish") || (schemeInfo = c1807800x2F.LIZ.getAppInfo().getSchemeInfo()) == null || (jsonObjectCustomField = schemeInfo.getJsonObjectCustomField("mission_source_info")) == null || (appId = jsonObjectCustomField.optString(Constants.APP_ID, "")) == null) {
            appId = "";
        }
        if (TextUtils.isEmpty(appId) && (appId = c1807800x2F.LIZ.getAppInfo().getAppId()) == null) {
            appId = "";
        }
        String appName = c1807800x2F.LIZ.getAppInfo().getAppName();
        String icon = c1807800x2F.LIZ.getAppInfo().getIcon();
        String launchFrom = c1807800x2F.LIZ.getAppInfo().getLaunchFrom();
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) c1807800x2F.LIZ.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null && (pageUrl = currentPage.getPageUrl()) != null) {
            str = pageUrl;
        }
        VideoAppInfo videoAppInfo = new VideoAppInfo(appId, appName, icon, launchFrom, str, c1807800x2F.LIZ.getAppInfo().getToken());
        String from = c1807970x2W.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(from, "from");
        String str2 = c1807970x2W.LJIIIIZZ;
        String str3 = c1807970x2W.LIZJ;
        Gson gson = c1807800x2F.LIZIZ;
        JSONArray jSONArray = c1807970x2W.LIZLLL;
        if (jSONArray != null) {
            string = jSONArray.toString();
        } else {
            string = null;
        }
        List list7 = (List) GsonProtectorUtils.fromJson(gson, string, new TypeToken<List<? extends String>>() { // from class: X.01lM
        }.getType());
        JSONObject jSONObjectLIZ = C1807940x2T.LIZ();
        if (jSONObjectLIZ != null && jSONObjectLIZ.optInt("textsticker_open") == 1) {
            Gson gson2 = c1807800x2F.LIZIZ;
            JSONArray jSONArray2 = c1807970x2W.LJ;
            if (jSONArray2 != null) {
                string7 = jSONArray2.toString();
            } else {
                string7 = null;
            }
            list = (List) GsonProtectorUtils.fromJson(gson2, string7, new TypeToken<List<? extends TextSticker>>() { // from class: X.0x2a
            }.getType());
        } else {
            list = null;
        }
        JSONObject jSONObjectLIZ2 = C1807940x2T.LIZ();
        if (jSONObjectLIZ2 != null && jSONObjectLIZ2.optInt("hashtagsticker_open") == 1) {
            Gson gson3 = c1807800x2F.LIZIZ;
            JSONArray jSONArray3 = c1807970x2W.LJFF;
            if (jSONArray3 != null) {
                string6 = jSONArray3.toString();
            } else {
                string6 = null;
            }
            list2 = (List) GsonProtectorUtils.fromJson(gson3, string6, new TypeToken<List<? extends HashtagSticker>>() { // from class: X.0x2b
            }.getType());
        } else {
            list2 = null;
        }
        JSONObject jSONObjectLIZ3 = C1807940x2T.LIZ();
        if (jSONObjectLIZ3 != null && jSONObjectLIZ3.optInt("mentionsticker_open") == 1) {
            Gson gson4 = c1807800x2F.LIZIZ;
            JSONArray jSONArray4 = c1807970x2W.LJI;
            if (jSONArray4 != null) {
                string5 = jSONArray4.toString();
            } else {
                string5 = null;
            }
            list3 = (List) GsonProtectorUtils.fromJson(gson4, string5, new TypeToken<List<? extends MentionSticker>>() { // from class: X.0x2c
            }.getType());
        } else {
            list3 = null;
        }
        JSONObject jSONObjectLIZ4 = C1807940x2T.LIZ();
        if (jSONObjectLIZ4 != null && jSONObjectLIZ4.optInt("customsticker_open") == 1) {
            Gson gson5 = c1807800x2F.LIZIZ;
            JSONArray jSONArray5 = c1807970x2W.LJII;
            if (jSONArray5 != null) {
                string4 = jSONArray5.toString();
            } else {
                string4 = null;
            }
            list4 = (List) GsonProtectorUtils.fromJson(gson5, string4, new TypeToken<List<? extends CustomSticker>>() { // from class: X.0x2d
            }.getType());
        } else {
            list4 = null;
        }
        JSONObject jSONObjectLIZIZ = C1807940x2T.LIZIZ();
        if (jSONObjectLIZIZ != null && jSONObjectLIZIZ.optInt("mentionmarkers_open") == 1) {
            Gson gson6 = c1807800x2F.LIZIZ;
            JSONArray jSONArray6 = c1807970x2W.LJIIIZ;
            if (jSONArray6 != null) {
                string3 = jSONArray6.toString();
            } else {
                string3 = null;
            }
            list5 = (List) GsonProtectorUtils.fromJson(gson6, string3, new TypeToken<List<? extends MentionTitleMarker>>() { // from class: X.0x2e
            }.getType());
        } else {
            list5 = null;
        }
        JSONObject jSONObjectLIZIZ2 = C1807940x2T.LIZIZ();
        if (jSONObjectLIZIZ2 != null && jSONObjectLIZIZ2.optInt("hashtagmarkers_open") == 1) {
            Gson gson7 = c1807800x2F.LIZIZ;
            JSONArray jSONArray7 = c1807970x2W.LJIIJ;
            if (jSONArray7 != null) {
                string2 = jSONArray7.toString();
            } else {
                string2 = null;
            }
            list6 = (List) GsonProtectorUtils.fromJson(gson7, string2, new TypeToken<List<? extends HashtagTitleMarker>>() { // from class: X.0x2f
            }.getType());
        } else {
            list6 = null;
        }
        JSONObject jSONObject = c1807970x2W.LJIIJJI;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        VideoPublishInfo videoPublishInfo = new VideoPublishInfo(videoAppInfo, from, str2, str3, list7, 2147483646, list, list2, list3, list4, list5, list6, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleApi, params: ");
        sb.append(videoPublishInfo);
        BdpLogger.i("miniapp_video_process_VideoPublishApiHandler", StringBuilderCache.release(sb));
        c1807800x2F.LIZJ.LJFF(videoPublishInfo);
    }

    public AbstractC1807980x2X(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
