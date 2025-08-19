package X;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.watchlater.experiment.WatchLaterPageOptExperiment;
import com.ss.android.ugc.aweme.watchlater.extension.WatchLaterComponentExtension;
import com.ss.android.ugc.aweme.watchlater.extension.WatchLaterDataExtension;
import com.ss.android.ugc.aweme.watchlater.extension.WatchLaterMobExtension;
import com.ss.android.ugc.aweme.watchlater.extension.WatchLaterUIExtension;
import com.ss.android.ugc.aweme.watchlater.model.WatchLaterDetailFeedParams;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LzU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C565250LzU {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, List list, Bundle bundle) {
        Aweme aweme;
        Integer numIsFinish;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("ancestor_enter_method");
        int i = bundle.getInt("watch_later_play_item_position");
        WatchLaterDetailFeedParams watchLaterDetailFeedParams = new WatchLaterDetailFeedParams();
        watchLaterDetailFeedParams.setEventType("watch_later_play");
        watchLaterDetailFeedParams.setEnterFrom("watch_later_play");
        watchLaterDetailFeedParams.setEnterMethodValue(bundle.getString("enter_method"));
        watchLaterDetailFeedParams.setInitIndex(bundle.getInt("init_index"));
        String string2 = bundle.getString("aweme_id");
        String str = "";
        if (string2 == null) {
            string2 = "";
        }
        watchLaterDetailFeedParams.setAid(string2);
        watchLaterDetailFeedParams.setAncestorEnterMethod(string);
        watchLaterDetailFeedParams.setItemPosition(i);
        watchLaterDetailFeedParams.setPreviousPage(bundle.getString("previous_page"));
        watchLaterDetailFeedParams.setAutoShowDialog(bundle.getBoolean("auto_show_dialog", true));
        watchLaterDetailFeedParams.setFinish(Integer.valueOf(bundle.getInt("is_finish")));
        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
        detailFeedRouterBuildRoute.feedParam(watchLaterDetailFeedParams);
        detailFeedRouterBuildRoute.dataExtension(WatchLaterDataExtension.class, list);
        detailFeedRouterBuildRoute.uiExtension(WatchLaterUIExtension.class);
        detailFeedRouterBuildRoute.componentExtension(WatchLaterComponentExtension.class);
        detailFeedRouterBuildRoute.mobExtension(WatchLaterMobExtension.class);
        detailFeedRouterBuildRoute.withParam(bundle);
        detailFeedRouterBuildRoute.open();
        if (list != null && (!list.isEmpty()) && i < list.size()) {
            aweme = (Aweme) list.get(i);
        } else {
            aweme = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "watch_later_play");
        eventMapBuilderNewBuilder.appendParam("previous_page", bundle.getString("previous_page"));
        eventMapBuilderNewBuilder.appendParam("ancestor_enter_method", string);
        String string3 = bundle.getString("aweme_id");
        if (string3 == null) {
            string3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", string3);
        if (aweme != null && aweme.isCopyRightLongVideo()) {
            str = "long_video";
        }
        eventMapBuilderNewBuilder.appendParam("ce_content_type", str);
        if (WatchLaterPageOptExperiment.LIZIZ && (numIsFinish = watchLaterDetailFeedParams.isFinish()) != null) {
            eventMapBuilderNewBuilder.appendParam("is_finish", numIsFinish.intValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_watch_later_play", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.watchlater.utils.WatchLaterUtils", "com.ss.android.ugc.aweme.watchlater.utils.WatchLaterUtils", "openWatchLaterPlay", "(Landroid/content/Context;Ljava/util/List;Landroid/os/Bundle;)V", "0");
    }
}
