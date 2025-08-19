package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.helper.GrouponLynxEventTaskHelper;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bdS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C985190bdS {
    public static GrouponLynxEventTaskHelper LIZIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return GrouponLynxEventTaskHelper.LIZLLL.LIZ(pageType, true);
    }

    public static boolean LIZ(String str, String channel, String bundle) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(channel) && !TextUtils.isEmpty(bundle)) {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("channel");
            String queryParameter2 = uri.getQueryParameter("bundle");
            if (TextUtils.equals(queryParameter, channel) && TextUtils.equals(queryParameter2, bundle)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
