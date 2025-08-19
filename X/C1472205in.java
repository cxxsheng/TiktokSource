package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05in, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1472205in {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, Challenge challenge) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        Uri uri = Uri.parse(challenge.getBaikeSchema());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uri.getQueryParameter("url"));
        sb.append("&status_bar_height=");
        sb.append(UnitUtils.px2dp(ScreenUtils.getStatusBarHeight()));
        sb.append("&enable_webview_select_search=");
        sb.append(C150200b3.LIZ);
        String strRelease = StringBuilderCache.release(sb);
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames != null && !queryParameterNames.isEmpty()) {
            for (String str : queryParameterNames) {
                if (Intrinsics.areEqual(str, "url")) {
                    builderClearQuery.appendQueryParameter(str, strRelease);
                } else {
                    builderClearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
                }
            }
        }
        SmartRouter.buildRoute(context, builderClearQuery.toString()).open();
    }
}
