package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ayL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959700ayL {
    public static String LIZ(String author, String title) {
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(title, "title");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(author);
        sb.append((char) 65306);
        sb.append(title);
        return StringBuilderCache.release(sb);
    }
}
