package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TZm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C753150TZm {
    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageGroupUploadTask ");
        sb.append(msg);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
    }
}
