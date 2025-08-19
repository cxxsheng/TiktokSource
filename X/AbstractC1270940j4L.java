package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use {@see BaseDeeplinkRouter} instead. https://bytedance.feishu.cn/docs/doccnBXq8kMsw9yXgqB61uVv2ph")
/* renamed from: X.0j4L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1270940j4L {
    public String pushBodyStr;
    public String target = "unspecified";

    @Deprecated(message = "use {@see buildIntent(context: Context)} instead. Do NOT use Activity param.", replaceWith = @ReplaceWith(expression = "buildIntent(context, uri, host, path, fromTokenType, fromNotification)", imports = {}))
    public Intent buildIntent(Activity activity, Uri uri, String host, String path, String fromTokenType, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(fromTokenType, "fromTokenType");
        return null;
    }

    public Intent buildIntent(Context context, Uri uri, String host, String path, String fromTokenType, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(fromTokenType, "fromTokenType");
        return null;
    }

    public void handleFlavorDiff(int i, Uri uri, Intent intent, boolean z) {
    }

    public void handleUri(Activity activity, Uri uri, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    public void handleUri(Context context, Uri uri, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    public boolean isAsyncHandleUri() {
        return false;
    }

    public boolean match(String host, String path) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        return false;
    }

    public abstract String name();

    public final String getPushBodyStr() {
        return this.pushBodyStr;
    }

    public final String getTarget() {
        return this.target;
    }

    public final void setPushBodyStr(String str) {
        this.pushBodyStr = str;
    }

    public final void setTarget(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.target = str;
    }

    public String enterTo(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (TextUtils.isEmpty(uri.getHost())) {
            return "homepage_hot";
        }
        String host = uri.getHost();
        Intrinsics.checkNotNull(host);
        return host;
    }

    public boolean match(String scheme, String host, String path) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        return match(host, path);
    }

    public boolean match(Uri uri, String scheme, String host, String path) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        return match(scheme, host, path);
    }
}
