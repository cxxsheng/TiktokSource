package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L6l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C541760L6l {
    public static void LIZ(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[syncEverphotoAuthVersion] failed, errmsg: ");
        sb.append(e.getMessage());
        C501180JeL.LIZIZ(StringBuilderCache.release(sb));
    }
}
