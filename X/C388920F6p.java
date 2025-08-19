package X;

import androidx.compose.foundation.layout.LayoutOrientation;
import androidx.compose.foundation.layout.SizeMode;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F6p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388920F6p {
    public final LayoutOrientation LIZ;
    public final InterfaceC387450F0y LIZIZ;
    public final InterfaceC387460F0z LIZJ;
    public final float LIZLLL;
    public final SizeMode LJ;
    public final C0F7C LJFF;
    public final List<C0F3U> LJI;
    public final C0FCX[] LJII;
    public final C0F6Q[] LJIIIIZZ;

    public final void LIZIZ(C0F45 c0f45, C0F7D c0f7d, int i, LayoutDirection layoutDirection) {
        C0F6Q c0f6q;
        C0F7C c0f7c;
        int i2;
        LayoutDirection layoutDirection2;
        int i3 = c0f7d.LIZLLL;
        for (int i4 = c0f7d.LIZJ; i4 < i3; i4++) {
            C0FCX c0fcx = this.LJII[i4];
            Intrinsics.checkNotNull(c0fcx);
            int[] iArr = c0f7d.LJ;
            Object objLJJJ = this.LJI.get(i4).LJJJ();
            if (objLJJJ instanceof C0F6Q) {
                c0f6q = (C0F6Q) objLJJJ;
            } else {
                c0f6q = null;
            }
            int i5 = c0f7d.LIZ;
            if (c0f6q == null || (c0f7c = c0f6q.LIZJ) == null) {
                c0f7c = this.LJFF;
            }
            LayoutOrientation layoutOrientation = this.LIZ;
            LayoutOrientation layoutOrientation2 = LayoutOrientation.Horizontal;
            if (layoutOrientation == layoutOrientation2) {
                i2 = c0fcx.b;
            } else {
                i2 = c0fcx.a;
            }
            int i6 = i5 - i2;
            if (layoutOrientation == layoutOrientation2) {
                layoutDirection2 = LayoutDirection.Ltr;
            } else {
                layoutDirection2 = layoutDirection;
            }
            int iLIZ = c0f7c.LIZ(i6, layoutDirection2) + i;
            if (this.LIZ == layoutOrientation2) {
                int i7 = iArr[i4 - c0f7d.LIZJ];
                c0f45.getClass();
                C0F45.LIZJ(c0fcx, i7, iLIZ, 0.0f);
            } else {
                int i8 = iArr[i4 - c0f7d.LIZJ];
                c0f45.getClass();
                C0F45.LIZJ(c0fcx, iLIZ, i8, 0.0f);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0195, code lost:
    
        if (r14.LIZIZ != false) goto L67;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0F7D LIZ(X.InterfaceC387420F0v r47, long r48, int r50, int r51) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 873
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C388920F6p.LIZ(X.0F0v, long, int, int):X.0F7D");
    }

    public C388920F6p(LayoutOrientation layoutOrientation, InterfaceC387450F0y interfaceC387450F0y, InterfaceC387460F0z interfaceC387460F0z, float f, SizeMode sizeMode, C0F7C c0f7c, List list, C0FCX[] c0fcxArr) {
        this.LIZ = layoutOrientation;
        this.LIZIZ = interfaceC387450F0y;
        this.LIZJ = interfaceC387460F0z;
        this.LIZLLL = f;
        this.LJ = sizeMode;
        this.LJFF = c0f7c;
        this.LJI = list;
        this.LJII = c0fcxArr;
        int size = list.size();
        C0F6Q[] c0f6qArr = new C0F6Q[size];
        for (int i = 0; i < size; i++) {
            c0f6qArr[i] = C0F6P.LIZ(this.LJI.get(i));
        }
        this.LJIIIIZZ = c0f6qArr;
    }
}
