package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QG8, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QG8 {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final float LJI;
    public final String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public final String LJIIJ;
    public final Integer LJIIJJI;

    public final int hashCode() {
        return (((((((((((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + Float.floatToIntBits(this.LJ)) * 31) + Float.floatToIntBits(this.LJFF)) * 31) + Float.floatToIntBits(this.LJI);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{x:");
        sb.append(this.LIZ);
        sb.append(",y:");
        sb.append(this.LIZIZ);
        sb.append(",z:");
        sb.append(this.LIZJ);
        sb.append(",width:");
        sb.append(this.LIZLLL);
        sb.append(",height:");
        sb.append(this.LJ);
        sb.append(",nW:");
        sb.append(this.LJFF);
        sb.append(",nH:");
        sb.append(this.LJI);
        sb.append(",uid:");
        sb.append(this.LJIIIIZZ);
        sb.append("},url:");
        sb.append(this.LJIIIZ);
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C0QG8.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.animation.universalwidget.model.HeadWordRenderInfo");
        C0QG8 c0qg8 = (C0QG8) obj;
        if (this.LIZ == c0qg8.LIZ && this.LIZIZ == c0qg8.LIZIZ && this.LIZJ == c0qg8.LIZJ && this.LIZLLL == c0qg8.LIZLLL && this.LJ == c0qg8.LJ && this.LJFF == c0qg8.LJFF && this.LJI == c0qg8.LJI) {
            return true;
        }
        return false;
    }

    public C0QG8(float f, float f2, float f3, float f4, float f5, float f6, String linkType, String str, Integer num) {
        Intrinsics.checkNotNullParameter(linkType, "linkType");
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = 0.001f;
        this.LIZLLL = f3;
        this.LJ = f4;
        this.LJFF = f5;
        this.LJI = f6;
        this.LJII = linkType;
        this.LJIIIIZZ = "";
        this.LJIIIZ = "";
        this.LJIIJ = str;
        this.LJIIJJI = num;
    }
}
