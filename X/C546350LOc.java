package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LOc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C546350LOc {
    public final View LIZ;
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C546350LOc)) {
            return false;
        }
        C546350LOc c546350LOc = (C546350LOc) obj;
        return Intrinsics.areEqual(this.LIZ, c546350LOc.LIZ) && this.LIZIZ == c546350LOc.LIZIZ;
    }

    public final int hashCode() {
        View view = this.LIZ;
        return ((view == null ? 0 : view.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetailViewResult(view=");
        sb.append(this.LIZ);
        sb.append(", fromCache=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C546350LOc(View view, boolean z) {
        this.LIZ = view;
        this.LIZIZ = z;
    }
}
