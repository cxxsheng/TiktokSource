package X;

import android.os.Build;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.1AZ3, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AZ3 {
    public static EventMapBuilder LIZ(Aweme aweme, SharePackage sharePackage) {
        Bundle extras;
        String string;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("merchant_id", "1200006765");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        eventMapBuilderNewBuilder.appendParam("aid", String.valueOf(appContextManager.getAppId()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Android");
        sb.append(Build.VERSION.RELEASE);
        eventMapBuilderNewBuilder.appendParam("os_name", StringBuilderCache.release(sb));
        eventMapBuilderNewBuilder.appendParam("app_platform", "native");
        eventMapBuilderNewBuilder.appendParam("params_for_special", "tppp");
        eventMapBuilderNewBuilder.appendParam("tea_source", "selfvideo_page");
        eventMapBuilderNewBuilder.appendParam("redpacket_product_type", "视频红包");
        eventMapBuilderNewBuilder.appendParam(Constants.EXTRA_KEY_APP_VERSION, appContextManager.getVersionCode());
        String str = aweme.favourRpNo;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("envelope_order_no", str);
        String authorUid = aweme.getAuthorUid();
        if (authorUid == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("item_id", aid);
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
            str2 = string;
        }
        eventMapBuilderNewBuilder.appendParam("video_source", str2);
        return eventMapBuilderNewBuilder;
    }
}
