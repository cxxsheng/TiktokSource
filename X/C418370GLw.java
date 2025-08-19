package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GLw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C418370GLw {
    public static final C418370GLw LIZLLL = new C418370GLw(null, 0, -90, 3);
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C418370GLw() {
        int i = 0;
        this(null, i, i, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C418370GLw)) {
            return false;
        }
        C418370GLw c418370GLw = (C418370GLw) obj;
        return Intrinsics.areEqual(this.LIZ, c418370GLw.LIZ) && this.LIZIZ == c418370GLw.LIZIZ && this.LIZJ == c418370GLw.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AICreationLoadImageResult(imagePath=");
        sb.append(this.LIZ);
        sb.append(", imageFrom=");
        sb.append(this.LIZIZ);
        sb.append(", errorCode=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C418370GLw(String str, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }

    public /* synthetic */ C418370GLw(String str, int i, int i2, int i3) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2);
    }
}
