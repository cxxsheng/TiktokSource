package X;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0hjo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1219770hjo {
    public static final /* synthetic */ C1219770hjo LIZ = new C1219770hjo();

    public static String LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "view_cache_key", false, 2, (Object) null)) {
            return str;
        }
        String string = Uri.parse(str).buildUpon().appendQueryParameter("view_cache_key", "search_ai").toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
