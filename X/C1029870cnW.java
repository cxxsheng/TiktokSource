package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.router.SmartRouter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cnW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1029870cnW {
    public static final String LIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        String string = uri.buildUpon().appendQueryParameter("do_not_redirect", ProfileManager.VERSION).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final void LIZIZ(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        SmartRouter.buildRoute(context, LIZ(uri)).open();
    }
}
