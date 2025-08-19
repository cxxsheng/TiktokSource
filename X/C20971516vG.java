package X;

import com.bytedance.android.live.revlink.impl.multianchor.model.WindowType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16vG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20971516vG {
    public final String LIZ;
    public String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20971516vG)) {
            return false;
        }
        C20971516vG c20971516vG = (C20971516vG) obj;
        return Intrinsics.areEqual(this.LIZ, c20971516vG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20971516vG.LIZIZ) && this.LIZJ == c20971516vG.LIZJ && this.LIZLLL == c20971516vG.LIZLLL && this.LJ == c20971516vG.LJ && this.LJFF == c20971516vG.LJFF && this.LJI == c20971516vG.LJI && this.LJII == c20971516vG.LJII && this.LJIIIIZZ == c20971516vG.LJIIIIZZ && this.LJIIIZ == c20971516vG.LJIIIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((((((((((((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiWindowStatus(linkerID=");
        sb.append(this.LIZ);
        sb.append(", uid=");
        sb.append(this.LIZIZ);
        sb.append(", x=");
        sb.append(this.LIZJ);
        sb.append(", y=");
        sb.append(this.LIZLLL);
        sb.append(", width=");
        sb.append(this.LJ);
        sb.append(", height=");
        sb.append(this.LJFF);
        sb.append(", isLocal=");
        sb.append(this.LJI);
        sb.append(", realWindow=");
        sb.append(this.LJII);
        sb.append(", windowType=");
        sb.append(this.LJIIIIZZ);
        sb.append(", position=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20971516vG(String str, String uid, int i, int i2, int i3, int i4, boolean z, boolean z2, int i5, int i6) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ = str;
        this.LIZIZ = uid;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = i4;
        this.LJI = z;
        this.LJII = z2;
        this.LJIIIIZZ = i5;
        this.LJIIIZ = i6;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C20971516vG(String str, String str2, int i, int i2, int i3, int i4, boolean z, boolean z2, int i5, int i6, int i7) {
        int i8;
        i5 = (i6 & 256) != 0 ? WindowType.Anchor.ordinal() : i5;
        if ((i6 & 512) != 0) {
            i8 = -1;
        } else {
            i8 = 0;
        }
        this(str, str2, i, i2, i3, i4, z, z2, i5, i8);
    }
}
