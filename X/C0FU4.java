package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FU4, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FU4 implements Comparable<C0FU4> {
    public int a;
    public int b;
    public int c;
    public int d;
    public final C0FU4[] e = new C0FU4[8];
    public boolean f;
    public C0FU4 g;
    public final /* synthetic */ C0FU5 h;

    public C0FU4(C0FU5 c0fu5) {
        this.h = c0fu5;
    }

    @Override // java.lang.Comparable
    public final int compareTo(C0FU4 c0fu4) {
        C0FU4 other = c0fu4;
        Intrinsics.checkNotNullParameter(other, "other");
        return this.d - other.d;
    }

    public final Boolean LIZIZ(int i, int i2, int i3, int i4) {
        C0FU5 c0fu5 = this.h;
        int i5 = c0fu5.LIZJ;
        if (i4 == i5) {
            this.a += i;
            this.b += i2;
            this.c += i3;
            this.d++;
            return Boolean.TRUE;
        }
        if (this.f) {
            this.a += i;
            this.b += i2;
            this.c += i3;
            this.d++;
            return Boolean.FALSE;
        }
        int i6 = 7 - i4;
        int i7 = 1 << i6;
        int i8 = ((i7 & i3) >> i6) | (((i & i7) >> i6) << 2) | (((i2 & i7) >> i6) << 1);
        C0FU4[] c0fu4Arr = this.e;
        if (c0fu4Arr[i8] == null) {
            C0FU4 c0fu4 = new C0FU4(c0fu5);
            c0fu4Arr[i8] = c0fu4;
            int i9 = i4 + 1;
            if (i9 == i5) {
                c0fu4.f = true;
                c0fu5.LIZLLL++;
            } else {
                C0FU4[] c0fu4Arr2 = c0fu5.LJ;
                c0fu4.g = c0fu4Arr2[i9];
                c0fu4Arr2[i9] = c0fu4;
            }
        }
        C0FU4 c0fu42 = c0fu4Arr[i8];
        if (c0fu42 != null) {
            return c0fu42.LIZIZ(i, i2, i3, i4 + 1);
        }
        return null;
    }
}
