package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TbH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C754080TbH {
    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0RK6 c0rk6 = C0RK6.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScanSrcImageUploadTask ");
        sb.append(msg);
        C1G59.LJI(c0rk6, StringBuilderCache.release(sb));
    }
}
