package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vD0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737590vD0 {
    public View LIZ;
    public View LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1737590vD0)) {
            return false;
        }
        C1737590vD0 c1737590vD0 = (C1737590vD0) obj;
        return Intrinsics.areEqual(this.LIZ, c1737590vD0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1737590vD0.LIZIZ);
    }

    public final int hashCode() {
        View view = this.LIZ;
        int iHashCode = (view == null ? 0 : view.hashCode()) * 31;
        View view2 = this.LIZIZ;
        return iHashCode + (view2 != null ? view2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnimationView(startView=");
        sb.append(this.LIZ);
        sb.append(", endView=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1737590vD0() {
        this(null, null);
    }

    public C1737590vD0(View view, View view2) {
        this.LIZ = view;
        this.LIZIZ = view2;
    }
}
