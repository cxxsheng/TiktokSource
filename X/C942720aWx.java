package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.feed.experiment.YummeWeeklyBillboardOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aWx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C942720aWx {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, Aweme aweme, String enterFrom, Map queryParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("sslocal").authority("item_slide").appendQueryParameter("enter_from", enterFrom).appendQueryParameter("refer", enterFrom).appendQueryParameter("url", "/douyin/select/daily/billboard/").appendQueryParameter("offset", "0").appendQueryParameter("item_id", aweme.getAid()).appendQueryParameter("item_list", aweme.getAid());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"enter_from\": \"");
        sb.append(enterFrom);
        sb.append("\"}");
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("feed_param_log_extra", StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(builderAppendQueryParameter2, "appendQueryParameter(...)");
        UtilityKotlinExtentionsKt.LIZ(builderAppendQueryParameter2, queryParams);
        SmartRouter.buildRoute(context, builderAppendQueryParameter2.build().toString()).open();
    }

    public static void LIZIZ(Context context, Aweme aweme, String enterFrom, int i, Map queryParams, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        if (z && ((Boolean) YummeWeeklyBillboardOpt.LIZJ.getValue()).booleanValue()) {
            Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("sslocal").authority("item_slide").appendQueryParameter("enter_from", enterFrom).appendQueryParameter("refer", enterFrom);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/douyin/select/weekly/billboard/?term");
            sb.append(i);
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("url", StringBuilderCache.release(sb)).appendQueryParameter("offset", "0").appendQueryParameter("item_id", aweme.getAid()).appendQueryParameter("item_list", aweme.getAid());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("{\"enter_from\": \"");
            sb2.append(enterFrom);
            sb2.append("\"}");
            Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("feed_param_log_extra", StringBuilderCache.release(sb2));
            Intrinsics.checkNotNullExpressionValue(builderAppendQueryParameter3, "appendQueryParameter(...)");
            UtilityKotlinExtentionsKt.LIZ(builderAppendQueryParameter3, queryParams);
            SmartRouter.buildRoute(context, builderAppendQueryParameter3.build().toString()).open();
            return;
        }
        if (((Boolean) YummeWeeklyBillboardOpt.LIZLLL.getValue()).booleanValue()) {
            str = "sslocal://polaris/lynxview/?surl=https%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2F10702%2Fgecko%2Fresource%2Fweekly_recommend%2Fpages%2Findex%2Ftemplate.js&enable_canvas=1&hide_nav_bar=1&trans_status_bar=1&hide_back_button=1&disable_share=1&should_full_screen=1&show_loading=1&group=weekly_recommend&use_xbridge3=1&use_bullet_container=1&hybrid_sdk_version=bullet&prefetch_business=lyra_lynx&enable_code_cache=1&enable_canvas_optimize=1&enable_perf_collection=1&enable_prefetch=1&enable_preload=1&thread_strategy=2&status_font_mode=dark&status_bar_bg_color=%23F3F3F4&container_bg_color=%23F3F3F4&loading_bg_color=%23F3F3F4&bdx_launch_mode=clear_top&bdx_tag=week_recommend&send_clear_top_event=1&enable_font_scale=1&";
        } else {
            str = "sslocal://polaris/lynxview/?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10701%2Fgecko%2Fresource%2Fweekly_recommend%2Fpages%2Findex%2Ftemplate.js&enable_canvas=1&hide_nav_bar=1&trans_status_bar=1&hide_back_button=1&disable_share=1&should_full_screen=1&show_loading=1&group=weekly_recommend&use_xbridge3=1&use_bullet_container=1&hybrid_sdk_version=bullet&prefetch_business=lyra_lynx&enable_code_cache=1&enable_canvas_optimize=1&enable_perf_collection=1&enable_prefetch=1&enable_preload=1&thread_strategy=2&status_font_mode=dark&status_bar_bg_color=%23F3F3F4&container_bg_color=%23F3F3F4&loading_bg_color=%23F3F3F4&bdx_launch_mode=clear_top&bdx_tag=week_recommend&send_clear_top_event=1&enable_font_scale=1&";
        }
        Uri.Builder builderAppendQueryParameter4 = Uri.parse(str).buildUpon().appendQueryParameter("enter_from", enterFrom).appendQueryParameter("refer", enterFrom).appendQueryParameter("share_from_term", String.valueOf(i)).appendQueryParameter("share_aweme_id", aweme.getAid());
        Intrinsics.checkNotNullExpressionValue(builderAppendQueryParameter4, "appendQueryParameter(...)");
        UtilityKotlinExtentionsKt.LIZ(builderAppendQueryParameter4, queryParams);
        SmartRouter.buildRoute(context, builderAppendQueryParameter4.build().toString()).open();
    }
}
