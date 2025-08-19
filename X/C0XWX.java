package X;

import android.app.Activity;
import android.net.Uri;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.search.AutoMixAuthorInfo;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XWX, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XWX {
    public static final String LIZ(long j) {
        long j2 = j * 1000;
        long jCurrentTimeMillis = System.currentTimeMillis() - j2;
        if (jCurrentTimeMillis < 0) {
            String str = String.format("%tc", Arrays.copyOf(new Object[]{Long.valueOf(j2)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        long j3 = (jCurrentTimeMillis / 86400000) + 1;
        if (1 <= j3 && j3 < 8) {
            String str2 = String.format("%d天内更新", Arrays.copyOf(new Object[]{Long.valueOf(j3)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        return "";
    }

    public static final void LIZIZ(Activity activity, MixStruct mixStruct) {
        if (activity != null && mixStruct != null) {
            String schemaUrl = null;
            if (C1699130uCy.LJIIL(mixStruct)) {
                schemaUrl = mixStruct.getPlayListSchema();
                if (!StringUtilsKt.isNonNullOrEmpty(schemaUrl) || schemaUrl == null) {
                    schemaUrl = "https://aweme.snssdk.com/magic/eco/runtime/release/62bc3c85d67ef5034abd682c?appType=douyin&title_color=000000&nav_bar_color=ffffff&status_bar_color=ffffff";
                }
            } else {
                AutoMixAuthorInfo autoMixAuthorInfo = mixStruct.autoMixAuthorInfo;
                if (autoMixAuthorInfo != null) {
                    schemaUrl = autoMixAuthorInfo.getSchemaUrl();
                }
                if (!StringUtilsKt.isNonNullOrEmpty(schemaUrl) || schemaUrl == null) {
                    schemaUrl = "https://aweme.snssdk.com/falcon/douyin/agreements/?aid=6804382464039979021&hide_nav_bar=1";
                }
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//webview");
            smartRouteBuildRoute.withParam(Uri.parse(schemaUrl));
            smartRouteBuildRoute.open();
        }
    }
}
