package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.KolVideoDoubleListActivity;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.model.KolVideoParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0dmQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1067630dmQ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Aweme originAweme, Aweme newAweme) {
        Intrinsics.checkNotNullParameter(originAweme, "originAweme");
        Intrinsics.checkNotNullParameter(newAweme, "newAweme");
        originAweme.setUserDigg(newAweme.getUserDigg());
        AwemeStatistics statistics = newAweme.getStatistics();
        if (statistics != null) {
            long diggCount = statistics.getDiggCount();
            AwemeStatistics statistics2 = originAweme.getStatistics();
            if (statistics2 != null) {
                statistics2.setDiggCount(diggCount);
            }
        }
    }

    public static KolVideoParams LIZ(KolVideoParams kolVideoParams, Integer num) throws JSONException {
        JSONObject jSONObjectLJ;
        JSONObject jSONObjectLJ2;
        JSONObject jSONObjectPut;
        Intrinsics.checkNotNullParameter(kolVideoParams, "kolVideoParams");
        if (!C1027390cjW.LIZ(kolVideoParams.getTracker()) || num == null || (jSONObjectLJ = C1027390cjW.LJ(kolVideoParams.getTracker())) == null) {
            return kolVideoParams;
        }
        String strOptString = jSONObjectLJ.optString("entrance_info");
        if (strOptString != null && (jSONObjectLJ2 = C1027390cjW.LJ(strOptString)) != null && (jSONObjectPut = jSONObjectLJ2.put("is_pioneer_test_video", num.toString())) != null) {
            jSONObjectLJ.put("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut));
        }
        return kolVideoParams.copy(kolVideoParams.enterFrom, kolVideoParams.productId, kolVideoParams.clickVideoId, kolVideoParams.videoClickArea, kolVideoParams.totalVideoCount, kolVideoParams.isShopBind, kolVideoParams.detailVideoId, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ));
    }

    public static void LIZJ(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        String queryParameter = uri.getQueryParameter("enter_from");
        String str = "";
        if (queryParameter == null) {
            queryParameter = "";
        }
        String queryParameter2 = uri.getQueryParameter("product_id");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        String queryParameter3 = uri.getQueryParameter("click_video_id");
        if (queryParameter3 == null) {
            queryParameter3 = "";
        }
        boolean z = Boolean.parseBoolean(uri.getQueryParameter("is_shop_bind"));
        String queryParameter4 = uri.getQueryParameter("detail_video_id");
        if (queryParameter4 == null) {
            queryParameter4 = "";
        }
        String queryParameter5 = uri.getQueryParameter("click_video_area");
        if (queryParameter5 == null) {
            queryParameter5 = "";
        }
        String queryParameter6 = uri.getQueryParameter("tracker");
        if (queryParameter6 != null) {
            str = queryParameter6;
        }
        KolVideoParams kolVideoParams = new KolVideoParams(queryParameter, queryParameter2, queryParameter3, queryParameter5, 0L, z, queryParameter4, str);
        Intent intent = new Intent(context, (Class<?>) KolVideoDoubleListActivity.class);
        intent.putExtra("kol_param", kolVideoParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
