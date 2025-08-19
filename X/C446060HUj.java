package X;

import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0HUj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446060HUj {
    public final LruCache<String, Float> LIZ = new LruCache<>(50);

    public final Float LIZIZ(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return this.LIZ.get(LIZ(filePath));
    }

    public static String LIZ(String str) {
        String strSubstring = str.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "/", 0, false, 6, (Object) null) + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (strSubstring.length() == 0) {
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1898770zOy.LIZ(str, true).length());
        sb.append(strSubstring);
        return StringBuilderCache.release(sb);
    }
}
