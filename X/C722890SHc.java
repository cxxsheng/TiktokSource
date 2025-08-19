package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SHc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C722890SHc {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C722890SHc)) {
            return false;
        }
        C722890SHc c722890SHc = (C722890SHc) obj;
        return Intrinsics.areEqual(this.LIZ, c722890SHc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c722890SHc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c722890SHc.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerResourceParam(stickerIcon=");
        sb.append(this.LIZ);
        sb.append(", stickerPath=");
        sb.append(this.LIZIZ);
        sb.append(", stickerId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C722890SHc(String stickerIcon, String stickerPath, String str) {
        Intrinsics.checkNotNullParameter(stickerIcon, "stickerIcon");
        Intrinsics.checkNotNullParameter(stickerPath, "stickerPath");
        this.LIZ = stickerIcon;
        this.LIZIZ = stickerPath;
        this.LIZJ = str;
    }
}
