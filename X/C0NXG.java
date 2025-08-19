package X;

import android.graphics.Rect;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NXG, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NXG {
    public static final C0NXG LJFF = new C0NXG(-1, -2, new Rect());
    public static final int LJI = -1;
    public final int LIZ;
    public final int LIZIZ;
    public final Rect LIZJ;
    public int LIZLLL;
    public int LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShopContainerConfig(width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", margins=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        int i = this.LIZIZ;
        if (i > 0) {
            return i;
        }
        return this.LIZLLL;
    }

    public final int hashCode() {
        return (((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + this.LJ;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C0NXG.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.shopping.store.home.frame.container.ShopContainerConfig");
        C0NXG c0nxg = (C0NXG) obj;
        if (this.LIZ == c0nxg.LIZ && this.LIZIZ == c0nxg.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0nxg.LIZJ) && this.LIZLLL == c0nxg.LIZLLL && this.LJ == c0nxg.LJ) {
            return true;
        }
        return false;
    }

    public /* synthetic */ C0NXG(int i, int i2) {
        this(i, i2, new Rect());
    }

    public C0NXG(int i, int i2, Rect margins) {
        Intrinsics.checkNotNullParameter(margins, "margins");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = margins;
        int i3 = LJI;
        this.LIZLLL = i3;
        this.LJ = i3;
    }
}
