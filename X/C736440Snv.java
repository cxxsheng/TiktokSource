package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Snv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736440Snv {
    public static final C736440Snv LJ;
    public final String LIZ;
    public final String LIZIZ;
    public final C736500So1 LIZJ;
    public final C736500So1 LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C736440Snv)) {
            return false;
        }
        C736440Snv c736440Snv = (C736440Snv) obj;
        return Intrinsics.areEqual(this.LIZ, c736440Snv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c736440Snv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c736440Snv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c736440Snv.LIZLLL);
    }

    public final int hashCode() {
        return (((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    static {
        C736500So1 c736500So1 = C736500So1.LJI;
        LJ = new C736440Snv("default", "empty", c736500So1, c736500So1);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[StickerSizeInfo]from: ");
        sb.append(this.LIZ);
        sb.append(" | style: ");
        sb.append(this.LIZIZ);
        sb.append(" |\nstickerDisplayViewSize: ");
        sb.append(this.LIZJ);
        sb.append(" |\nstickerTouchViewSize: ");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public C736440Snv(String from, String style, C736500So1 stickerDisplayViewSize, C736500So1 stickerTouchViewSize) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(stickerDisplayViewSize, "stickerDisplayViewSize");
        Intrinsics.checkNotNullParameter(stickerTouchViewSize, "stickerTouchViewSize");
        this.LIZ = from;
        this.LIZIZ = style;
        this.LIZJ = stickerDisplayViewSize;
        this.LIZLLL = stickerTouchViewSize;
    }
}
