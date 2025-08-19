package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.ss.android.ugc.aweme.deeplink.annotations.Owner;
import com.ss.android.ugc.aweme.deeplink.annotations.TestUrl;
import com.ss.android.ugc.aweme.deeplink.annotations.Title;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

@Owner("dongzesong")
@TestUrl("snssdk1128://playlet?playlet_id=7013352776243628045")
@Title("短剧内流")
/* renamed from: X.0j56, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1271410j56 extends AbstractC1270940j4L {
    @Override // X.AbstractC1270940j4L
    public final String name() {
        return "OpenPlayLetVideoCommand";
    }

    @Override // X.AbstractC1270940j4L
    public final boolean match(String host, String path) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        if (StringsKt__StringsJVMKt.equals("playlet", host, true) && !StringsKt__StringsJVMKt.startsWith(path, "/detail", true)) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1270940j4L
    public final void handleUri(Activity activity, Uri uri, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uri, "uri");
        handleUri((Context) activity, uri, z);
    }

    @Override // X.AbstractC1270940j4L
    public final void handleUri(Context context, Uri uri, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        PlayletServiceProvider.INSTANCE.activity().LIZ(context, uri, true);
        setTarget("playlet_video");
    }
}
