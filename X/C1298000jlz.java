package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jlz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1298000jlz extends AbstractC1298010jm0 {
    public final View LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ViewChange(view: ");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1298000jlz(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
    }
}
