package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PHb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C646440PHb {
    @JvmStatic
    public static final void LIZ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[GIFT_LIST]");
        sb.append(tag);
        String strRelease = StringBuilderCache.release(sb);
        if (str == null) {
            str = "";
        }
        C21223317um.LIZJ(4, strRelease, str, null);
    }
}
