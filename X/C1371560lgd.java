package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0lgd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1371560lgd extends AbstractC714320RtL {
    public int LJIILIIL;
    public String LJIIL = "";
    public C1371280lgB LJIILJJIL = new C1371280lgB();
    public final C1371570lge LJIILL = C1371570lge.LIZIZ;

    @Override // X.AbstractC1371610lgi
    public final AbstractC1371620lgj LIZ() {
        return this.LJIILL;
    }

    @Override // X.AbstractC714320RtL
    public final C1371280lgB LJ() {
        return this.LJIILJJIL;
    }

    @Override // X.AbstractC714320RtL
    public final String LIZLLL() {
        String str = this.LJIIL;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.AbstractC1371610lgi
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NleTextLayer(text=");
        sb.append(this.LJIIL);
        sb.append(", fontSize=");
        sb.append(this.LJIILIIL);
        sb.append(") ");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }
}
