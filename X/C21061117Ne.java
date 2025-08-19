package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.17Ne, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21061117Ne implements InterfaceC21060117Mu {
    public int LIZ;
    public int LIZIZ;

    @Override // X.InterfaceC21060117Mu
    public final int getLeft() {
        return 0;
    }

    @Override // X.InterfaceC21060117Mu
    public final InterfaceC21060117Mu getRoot() {
        return this;
    }

    @Override // X.InterfaceC21060117Mu
    public final int getTop() {
        return 0;
    }

    @Override // X.InterfaceC21060117Mu
    public final int getBottom() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC21060117Mu
    public final int getRight() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RootRegion(width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
