package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qcT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561180qcT {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final int LJI;
    public final int LJII;
    public final boolean LJIIIIZZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("channel = ");
        sb.append(this.LIZIZ);
        sb.append(", bundle = ");
        sb.append(this.LIZJ);
        sb.append(", cdnUrl = ");
        sb.append(this.LIZLLL);
        sb.append(", dynamic = ");
        sb.append(this.LJ);
        sb.append(", ak = ");
        sb.append(this.LJFF);
        sb.append(", ");
        sb.append("onlyForest = ");
        sb.append(this.LJI);
        sb.append(", useTTNet = ");
        sb.append(this.LJII);
        sb.append(", useForest = ");
        sb.append(this.LJIIIIZZ);
        return StringBuilderCache.release(sb);
    }

    public C1561180qcT(String lynxSchema, String str, String str2, String str3, String str4, int i, int i2, boolean z, int i3) {
        Intrinsics.checkNotNullParameter(lynxSchema, "lynxSchema");
        this.LIZ = lynxSchema;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = i;
        this.LJFF = str4;
        this.LJI = i2;
        this.LJII = i3;
        this.LJIIIIZZ = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1561180qcT(String str, String str2, String str3, String str4, String str5, int i, int i2, int i3, int i4) {
        int i5 = i3;
        int i6 = i2;
        String str6 = str4;
        String str7 = str3;
        String str8 = str2;
        int i7 = i;
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? null : str8, (i4 & 4) != 0 ? null : str7, (i4 & 8) != 0 ? null : str6, (i4 & 32) == 0 ? str5 : null, (i4 & 16) != 0 ? 0 : i7, (i4 & 64) != 0 ? 0 : i6, false, (i4 & 128) != 0 ? 0 : i5);
    }
}
