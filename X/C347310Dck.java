package X;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Dck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347310Dck {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Uri uri) {
        Boolean boolValueOf;
        String host;
        String queryParameter;
        if (uri != null && (queryParameter = uri.getQueryParameter("url")) != null) {
            boolValueOf = Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) queryParameter, (CharSequence) "ecommerce_buynow_yata/html/index.html", false, 2, (Object) null));
        } else {
            boolValueOf = null;
        }
        if (C337620D5h.LJIIIIZZ(boolValueOf)) {
            return "yata_h5";
        }
        if (uri != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        if (!Intrinsics.areEqual(host, "buy_now")) {
            return null;
        }
        return "yata_android";
    }
}
