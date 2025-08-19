package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T32, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0T32 {
    public final String LIZ;
    public final C0T34 LIZIZ;
    public final boolean LIZJ;

    public C0T32() {
        this((C0T33) null, false, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0T32)) {
            return false;
        }
        C0T32 c0t32 = (C0T32) obj;
        return Intrinsics.areEqual(this.LIZ, c0t32.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0t32.LIZIZ) && this.LIZJ == c0t32.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C0T34 c0t34 = this.LIZIZ;
        return ((iHashCode + (c0t34 == null ? 0 : c0t34.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerFontConfig(fontPanel=");
        sb.append(this.LIZ);
        sb.append(", textFontMonitor=");
        sb.append(this.LIZIZ);
        sb.append(", lazyLoadFont=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0T32(String fontPanel, C0T34 c0t34, boolean z) {
        Intrinsics.checkNotNullParameter(fontPanel, "fontPanel");
        this.LIZ = fontPanel;
        this.LIZIZ = c0t34;
        this.LIZJ = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0T32(C0T33 c0t33, boolean z, int i) {
        String str;
        if ((i & 1) != 0) {
            str = "textfont";
        } else {
            str = null;
        }
        this(str, (i & 2) != 0 ? null : c0t33, (i & 4) != 0 ? false : z);
    }
}
