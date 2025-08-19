package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lrq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1378510lrq implements InterfaceC1378110lrC {
    @Override // X.InterfaceC1378110lrC
    public final void e(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0RK7 c0rk7 = C0RK7.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CutSameAccess");
        sb.append(", ");
        sb.append(msg);
        C1G59.LJI(c0rk7, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1378110lrC
    public final void i(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0RK7 c0rk7 = C0RK7.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(", ");
        sb.append(msg);
        C1G59.LJIILIIL(c0rk7, StringBuilderCache.release(sb));
    }
}
