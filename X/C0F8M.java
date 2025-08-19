package X;

import androidx.compose.ui.unit.LayoutDirection;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0F8M, reason: invalid class name */
/* loaded from: classes54.dex */
public abstract class C0F8M implements InterfaceC388400F4p {
    public final C0F8Y LIZ;
    public final C0F8Y LIZIZ;
    public final C0F8Y LIZJ;
    public final C0F8Y LIZLLL;

    @Override // X.InterfaceC388400F4p
    public final AbstractC388390F4o LIZ(long j, LayoutDirection layoutDirection, InterfaceC371120Ea3 interfaceC371120Ea3) {
        float f;
        float f2;
        float fLIZ = this.LIZ.LIZ(interfaceC371120Ea3, j);
        float fLIZ2 = this.LIZIZ.LIZ(interfaceC371120Ea3, j);
        float fLIZ3 = this.LIZJ.LIZ(interfaceC371120Ea3, j);
        float fLIZ4 = this.LIZLLL.LIZ(interfaceC371120Ea3, j);
        float fLIZJ = C387000Ezf.LIZJ(j);
        float f3 = fLIZ + fLIZ4;
        if (f3 > fLIZJ) {
            float f4 = fLIZJ / f3;
            fLIZ *= f4;
            fLIZ4 *= f4;
        }
        float f5 = fLIZ2 + fLIZ3;
        if (f5 > fLIZJ) {
            float f6 = fLIZJ / f5;
            fLIZ2 *= f6;
            fLIZ3 *= f6;
        }
        if (fLIZ >= 0.0f && fLIZ2 >= 0.0f && fLIZ3 >= 0.0f && fLIZ4 >= 0.0f) {
            if (fLIZ + fLIZ2 + fLIZ3 + fLIZ4 == 0.0f) {
                return new C388240F3z(C372190Ebm.LIZ(C0EYM.LIZIZ, j));
            }
            C370530EXw c370530EXwLIZ = C372190Ebm.LIZ(C0EYM.LIZIZ, j);
            LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
            if (layoutDirection == layoutDirection2) {
                f = fLIZ;
            } else {
                f = fLIZ2;
            }
            long jLIZ = C0F8H.LIZ(f, f);
            if (layoutDirection == layoutDirection2) {
                fLIZ = fLIZ2;
            }
            long jLIZ2 = C0F8H.LIZ(fLIZ, fLIZ);
            if (layoutDirection == layoutDirection2) {
                f2 = fLIZ3;
            } else {
                f2 = fLIZ4;
            }
            long jLIZ3 = C0F8H.LIZ(f2, f2);
            if (layoutDirection != layoutDirection2) {
                fLIZ4 = fLIZ3;
            }
            return new C0F8L(new C0F8J(c370530EXwLIZ.LIZ, c370530EXwLIZ.LIZIZ, c370530EXwLIZ.LIZJ, c370530EXwLIZ.LIZLLL, jLIZ, jLIZ2, jLIZ3, C0F8H.LIZ(fLIZ4, fLIZ4)));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Corner size in Px can't be negative(topStart = ");
        sb.append(fLIZ);
        sb.append(", topEnd = ");
        sb.append(fLIZ2);
        sb.append(", bottomEnd = ");
        sb.append(fLIZ3);
        sb.append(", bottomStart = ");
        sb.append(fLIZ4);
        sb.append(")!");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public C0F8M(C0F8Y c0f8y, C0F8Y c0f8y2, C0F8Y c0f8y3, C0F8Y c0f8y4) {
        this.LIZ = c0f8y;
        this.LIZIZ = c0f8y2;
        this.LIZJ = c0f8y3;
        this.LIZLLL = c0f8y4;
    }
}
