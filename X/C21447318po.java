package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18po, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21447318po {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public boolean LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public final boolean LJIILIIL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CompileParam(rawVideoPath='");
        sb.append(this.LIZ);
        sb.append("', videoWidth=");
        sb.append(this.LIZIZ);
        sb.append(", videoHeight=");
        sb.append(this.LIZJ);
        sb.append(", maxCheckPicWidth=");
        sb.append(this.LIZLLL);
        sb.append(", maxCheckPicHeight=");
        sb.append(this.LJ);
        sb.append(", needCompress=");
        sb.append(this.LJI);
        sb.append(", maxBps=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21447318po(String rawVideoPath, int i, int i2, int i3, int i4, boolean z, boolean z2, int i5, int i6, int i7, int i8, int i9, boolean z3) {
        Intrinsics.checkNotNullParameter(rawVideoPath, "rawVideoPath");
        this.LIZ = rawVideoPath;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = z;
        this.LJI = z2;
        this.LJII = false;
        this.LJIIIIZZ = i5;
        this.LJIIIZ = i6;
        this.LJIIJ = i7;
        this.LJIIJJI = i8;
        this.LJIIL = i9;
        this.LJIILIIL = z3;
    }
}
