package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T1B, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0T1B {
    public final String LIZ = "textfont";
    public final C0T1E LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0T1B)) {
            return false;
        }
        C0T1B c0t1b = (C0T1B) obj;
        return Intrinsics.areEqual(this.LIZ, c0t1b.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0t1b.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C0T1E c0t1e = this.LIZIZ;
        return iHashCode + (c0t1e == null ? 0 : c0t1e.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditTextStickerConfig(fontPanel=");
        sb.append(this.LIZ);
        sb.append(", textBubbleViewFactory=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0T1B(C0T1A c0t1a) {
        this.LIZIZ = c0t1a;
    }
}
