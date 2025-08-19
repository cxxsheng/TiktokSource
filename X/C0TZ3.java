package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TZ3, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TZ3 {
    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniSaveLocalAfterPublishTask | ");
        sb.append(msg);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
    }
}
