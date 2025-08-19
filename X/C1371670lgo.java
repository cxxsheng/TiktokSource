package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0lgo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1371670lgo extends AbstractC1371610lgi {
    public String LJII;
    public boolean LJIIIIZZ;

    @Override // X.AbstractC1371610lgi
    public final AbstractC1371620lgj LIZ() {
        return C1371660lgn.LIZIZ;
    }

    @Override // X.AbstractC1371610lgi
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NleImageLayer(imagePath=");
        sb.append(this.LJII);
        sb.append(", isMain=");
        sb.append(this.LJIIIIZZ);
        sb.append(") ");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }
}
