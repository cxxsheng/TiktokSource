package X;

import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.apm.logging.Logger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0hn2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1221770hn2 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (Intrinsics.areEqual(enterFrom, "order_center_video")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("product_flow_page_");
            sb.append(enterFrom);
            sb.append("_order_homepage");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("product_flow_page_");
        sb2.append(enterFrom);
        return StringBuilderCache.release(sb2);
    }

    public static void LIZIZ(C343690DSq data, C1221780hn3 contextData, Context context, boolean z, boolean z2, String searchEntranceStyle) {
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(contextData, "contextData");
        Intrinsics.checkNotNullParameter(searchEntranceStyle, "searchEntranceStyle");
        String str2 = data.LIZ;
        String str3 = data.LIZIZ;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("suggest_word", str2);
            jSONObject.put("suggest_word_id", str3);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.fra.hea5.SearchUtils", "opsea", "org/json/JSONException", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        Uri.Builder builderAppendQueryParameter = Uri.parse("aweme://search").buildUpon().appendQueryParameter("enter_from", contextData.LIZ).appendQueryParameter("enter_group_id", contextData.LJI).appendQueryParameter("group_id", contextData.LJII).appendQueryParameter("search_style", "commodity_center").appendQueryParameter("previous_page", contextData.LIZLLL).appendQueryParameter("transitionType", ProfileManager.VERSION).appendQueryParameter("search_channel", "ecom_order_center");
        if (z2) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("is_search_button", str).appendQueryParameter("author_id", contextData.LIZIZ).appendQueryParameter("enter_from_second", contextData.LJ).appendQueryParameter("middleInfoExtra", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString).appendQueryParameter("need_prefetch", ProfileManager.VERSION).appendQueryParameter("type", "goods").appendQueryParameter("search_entrance_style", searchEntranceStyle).appendQueryParameter("needBack2Origin", ProfileManager.VERSION).appendQueryParameter("is_direct_jump", ProfileManager.VERSION).appendQueryParameter("enter_method", contextData.LJFF).appendQueryParameter("ecom_scene_id", contextData.LIZJ);
        if (z) {
            builderAppendQueryParameter2.appendQueryParameter("keyword", str2);
            builderAppendQueryParameter2.appendQueryParameter("displayKeywordID", str3);
        } else {
            builderAppendQueryParameter2.appendQueryParameter("search_hint_word", str2);
            builderAppendQueryParameter2.appendQueryParameter("search_hint_word_id", str3);
        }
        String str4 = contextData.LJIIIIZZ;
        if (str4 != null) {
            builderAppendQueryParameter2.appendQueryParameter("source_btm_token", str4);
        }
        String string = builderAppendQueryParameter2.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        ECRouterService.INSTANCE.openSchema(PluginHelper.getActivity(context), string);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("url: ");
        sb.append(string);
        Logger.i("zwb-test", StringBuilderCache.release(sb));
    }
}
