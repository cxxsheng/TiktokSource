package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Mt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21060017Mt implements InterfaceC21060117Mu {
    public final InterfaceC21060117Mu LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;

    @Override // X.InterfaceC21060117Mu
    public final int getBottom() {
        return getTop() + this.LJ;
    }

    @Override // X.InterfaceC21060117Mu
    public final int getRight() {
        return getLeft() + this.LIZLLL;
    }

    @Override // X.InterfaceC21060117Mu
    public final InterfaceC21060117Mu getRoot() {
        return this.LIZ.getRoot();
    }

    @Override // X.InterfaceC21060117Mu
    public final int getLeft() {
        return this.LIZ.getLeft() + this.LIZIZ;
    }

    @Override // X.InterfaceC21060117Mu
    public final int getTop() {
        return this.LIZ.getTop() + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RectRegion(x=");
        sb.append(this.LIZIZ);
        sb.append(", y=");
        sb.append(this.LIZJ);
        sb.append(", width=");
        sb.append(this.LIZLLL);
        sb.append(", height=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21060017Mt(InterfaceC21060117Mu parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.LIZ = parent;
    }
}
