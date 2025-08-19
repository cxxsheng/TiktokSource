package X;

import android.util.LruCache;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0bLi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C974190bLi {
    public final LruCache<String, ArrayList<Float>> LIZ = new LruCache<>(50);

    public static String LIZ(String str) {
        String strSubstring = str.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "/", 0, false, 6, (Object) null) + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (strSubstring.length() == 0) {
            return str;
        }
        return strSubstring;
    }
}
