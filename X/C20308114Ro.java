package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Ro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20308114Ro {
    public List<C2363171HVw> LIZ;

    public C20308114Ro(C2363141HVt this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MPFValue(mpEntries=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
