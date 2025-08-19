package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Mw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21060317Mw implements InterfaceC21060117Mu {
    public final InterfaceC21060117Mu LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;

    @Override // X.InterfaceC21060117Mu
    public final InterfaceC21060117Mu getRoot() {
        return this.LIZ.getRoot();
    }

    @Override // X.InterfaceC21060117Mu
    public final int getBottom() {
        return this.LIZ.getBottom() - this.LJ;
    }

    @Override // X.InterfaceC21060117Mu
    public final int getLeft() {
        return this.LIZ.getLeft() + this.LIZIZ;
    }

    @Override // X.InterfaceC21060117Mu
    public final int getRight() {
        return this.LIZ.getRight() - this.LIZLLL;
    }

    @Override // X.InterfaceC21060117Mu
    public final int getTop() {
        return this.LIZ.getTop() + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MarginRegion(leftMargin=");
        sb.append(this.LIZIZ);
        sb.append(", topMargin=");
        sb.append(this.LIZJ);
        sb.append(", rightMargin=");
        sb.append(this.LIZLLL);
        sb.append(", bottomMargin=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21060317Mw(C21061117Ne parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.LIZ = parent;
    }
}
