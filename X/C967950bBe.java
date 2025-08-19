package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967950bBe extends AbstractC1058070dX0 {
    public final View LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C967950bBe) && Intrinsics.areEqual(this.LIZ, ((C967950bBe) obj).LIZ);
    }

    public final int hashCode() {
        View view = this.LIZ;
        if (view == null) {
            return 0;
        }
        return view.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnCreateView(view=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C967950bBe(View view) {
        this.LIZ = view;
    }
}
