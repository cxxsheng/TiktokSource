package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xfQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1832090xfQ {
    public final C10931049e LIZ;
    public final View LIZIZ;
    public final View LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1832090xfQ)) {
            return false;
        }
        C1832090xfQ c1832090xfQ = (C1832090xfQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1832090xfQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1832090xfQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1832090xfQ.LIZJ);
    }

    public final int hashCode() {
        C10931049e c10931049e = this.LIZ;
        int iHashCode = (c10931049e == null ? 0 : c10931049e.hashCode()) * 31;
        View view = this.LIZIZ;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        View view2 = this.LIZJ;
        return iHashCode2 + (view2 != null ? view2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveAnimViews(circleView=");
        sb.append(this.LIZ);
        sb.append(", tagView=");
        sb.append(this.LIZIZ);
        sb.append(", avatarView=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1832090xfQ(C10931049e c10931049e, View view, View view2) {
        this.LIZ = c10931049e;
        this.LIZIZ = view;
        this.LIZJ = view2;
    }
}
