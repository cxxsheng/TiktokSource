package X;

import com.bytedance.ies.nleimage.jni.Resource;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lgB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1371280lgB {
    public int LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public float LJ;
    public int LJFF;
    public Resource LJI = new Resource();
    public Resource LJII = new Resource();
    public String LJIIIIZZ;
    public String LJIIIZ;

    public final C1371280lgB LIZ() {
        Resource resourceLIZ;
        C1371280lgB c1371280lgB = new C1371280lgB();
        c1371280lgB.LIZ = this.LIZ;
        c1371280lgB.LIZIZ = this.LIZIZ;
        c1371280lgB.LIZJ = this.LIZJ;
        c1371280lgB.LIZLLL = this.LIZLLL;
        c1371280lgB.LJ = this.LJ;
        c1371280lgB.LJFF = this.LJFF;
        Resource resource = this.LJI;
        Resource resourceLIZ2 = null;
        if (resource != null) {
            resourceLIZ = C1371790lh0.LIZ(resource);
        } else {
            resourceLIZ = null;
        }
        c1371280lgB.LJI = resourceLIZ;
        Resource resource2 = this.LJII;
        if (resource2 != null) {
            resourceLIZ2 = C1371790lh0.LIZ(resource2);
        }
        c1371280lgB.LJII = resourceLIZ2;
        c1371280lgB.LJIIIZ = this.LJIIIZ;
        c1371280lgB.LJIIIIZZ = this.LJIIIIZZ;
        return c1371280lgB;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fontName ");
        sb.append(this.LJIIIIZZ);
        sb.append("  fontID ");
        sb.append(this.LJIIIZ);
        sb.append("  fontResource ");
        sb.append(this.LJII);
        return StringBuilderCache.release(sb);
    }

    public static C1371280lgB LIZIZ(C1371280lgB style) {
        Resource resourceLIZ;
        Intrinsics.checkNotNullParameter(style, "style");
        C1371280lgB c1371280lgB = new C1371280lgB();
        c1371280lgB.LIZ = style.LIZ;
        c1371280lgB.LIZIZ = style.LIZIZ;
        c1371280lgB.LIZJ = style.LIZJ;
        c1371280lgB.LIZLLL = style.LIZLLL;
        c1371280lgB.LJ = style.LJ;
        c1371280lgB.LJFF = style.LJFF;
        Resource resource = style.LJI;
        Resource resourceLIZ2 = null;
        if (resource != null) {
            resourceLIZ = C1371790lh0.LIZ(resource);
        } else {
            resourceLIZ = null;
        }
        c1371280lgB.LJI = resourceLIZ;
        Resource resource2 = style.LJII;
        if (resource2 != null) {
            resourceLIZ2 = C1371790lh0.LIZ(resource2);
        }
        c1371280lgB.LJII = resourceLIZ2;
        c1371280lgB.LJIIIZ = style.LJIIIZ;
        c1371280lgB.LJIIIIZZ = style.LJIIIIZZ;
        return c1371280lgB;
    }
}
