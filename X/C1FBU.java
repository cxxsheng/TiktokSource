package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FBU, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FBU extends C1FBT {
    /* JADX WARN: Illegal instructions before constructor call */
    public C1FBU(String showingPopView) {
        Intrinsics.checkNotNullParameter(showingPopView, "showingPopView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pop_view_showing=");
        sb.append(showingPopView);
        super(StringBuilderCache.release(sb));
    }
}
