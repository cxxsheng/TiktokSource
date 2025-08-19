package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XO3, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XO3 {
    public final C10930049d LIZ;
    public final View LIZIZ;
    public final View LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XO3)) {
            return false;
        }
        C0XO3 c0xo3 = (C0XO3) obj;
        return Intrinsics.areEqual(this.LIZ, c0xo3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0xo3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0xo3.LIZJ);
    }

    public final int hashCode() {
        C10930049d c10930049d = this.LIZ;
        int iHashCode = (c10930049d == null ? 0 : c10930049d.hashCode()) * 31;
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

    public C0XO3(C10930049d c10930049d, View view, View view2) {
        this.LIZ = c10930049d;
        this.LIZIZ = view;
        this.LIZJ = view2;
    }
}
