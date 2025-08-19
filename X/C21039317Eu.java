package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Eu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21039317Eu implements C17ES {
    public Function0<Unit> a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f4414m;
    public int n;
    public LiveMode o;
    public Function1<? super C21031017Bp, Unit> p;
    public C21031617Bv q;
    public C17CN r;
    public boolean b = true;
    public boolean h = true;

    @Override // X.C17ES
    public final void LJFF(Function1<? super C21031017Bp, Unit> function1) {
        throw null;
    }

    public final String toString() {
        return "RevenueLayoutContext(_requestLayout=" + this.a + ", _cacheInvalid=" + this.b + ", _isLiveTypeAudio=" + this.c + ", _isPcVrRoom=" + this.e + ", _isPad=" + this.f + ", _isFoldScreenFullType=" + this.g + ", _isPortrait=" + this.h + ", _isPreview=" + this.i + ", _containerWidth=" + this.j + ", _containerHeight=" + this.k + ", _tmpContainerHeight=" + this.l + ", _videoWidth=" + this.f4414m + ", _videoHeight=" + this.n + ", _streamType=" + this.o + ", _componentsOption=" + this.q + ", _statusBarOption=" + this.r + ')';
    }

    @Override // X.C17ES
    public final void LIZ(int i) {
        if (this.k == i) {
            return;
        }
        this.k = i;
        this.b = true;
    }

    @Override // X.C17ES
    public final void LIZIZ(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        this.b = true;
    }

    @Override // X.C17ES
    public final void LIZJ(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        this.b = true;
    }

    @Override // X.C17ES
    public final void LIZLLL(boolean z) {
        if (this.d == z) {
            return;
        }
        this.d = z;
        this.b = true;
    }

    @Override // X.C17ES
    public final void LJII(int i) {
        if (this.j == i) {
            return;
        }
        this.j = i;
        this.b = true;
    }

    @Override // X.C17ES
    public final void LJIIIIZZ(boolean z) {
        if (this.g == z) {
            return;
        }
        this.g = z;
        this.b = true;
    }

    @Override // X.C17ES
    public final void LJIIJ(int i) {
        if (this.f4414m == i) {
            return;
        }
        this.f4414m = i;
        this.b = true;
    }

    @Override // X.C17ES
    public final void LJIIJJI(boolean z) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        this.b = true;
    }

    @Override // X.C17ES
    public final void LJIILIIL(boolean z) {
        if (this.i == z) {
            return;
        }
        this.i = z;
        this.b = true;
    }

    @Override // X.C17ES
    public final void LJIILL(boolean z) {
        if (this.c == z) {
            return;
        }
        this.c = z;
        this.b = true;
    }

    @Override // X.C17ES
    public final void LJIILLIIL(LiveMode liveMode) {
        if (this.o == liveMode) {
            return;
        }
        this.o = liveMode;
        this.b = true;
    }

    @Override // X.C17ES
    public final void LJIIZILJ(int i) {
        if (this.n == i) {
            return;
        }
        this.n = i;
        this.b = true;
    }

    @Override // X.C17ES
    public final void LJIILJJIL(C17CN c17cn) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Integer numValueOf;
        C17CN c17cn2 = this.r;
        Integer numValueOf2 = null;
        if (c17cn2 != null) {
            boolValueOf = Boolean.valueOf(c17cn2.LIZ);
        } else {
            boolValueOf = null;
        }
        if (c17cn != null) {
            boolValueOf2 = Boolean.valueOf(c17cn.LIZ);
        } else {
            boolValueOf2 = null;
        }
        if (Intrinsics.areEqual(boolValueOf, boolValueOf2)) {
            if (c17cn2 != null) {
                numValueOf = Integer.valueOf(c17cn2.LIZIZ);
            } else {
                numValueOf = null;
            }
            if (c17cn != null) {
                numValueOf2 = Integer.valueOf(c17cn.LIZIZ);
            }
            if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                return;
            }
        }
        this.r = c17cn;
        this.b = true;
    }

    @Override // X.C17ES
    public final void LJIIIZ(C21031617Bv c21031617Bv) {
        C903360ZPf c903360ZPf;
        C903360ZPf c903360ZPf2;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Integer num;
        Integer num2;
        C21031317Bs c21031317Bs;
        C21031317Bs c21031317Bs2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Integer numValueOf;
        C21031617Bv c21031617Bv2 = this.q;
        Integer numValueOf2 = null;
        if (c21031617Bv2 != null) {
            c903360ZPf = c21031617Bv2.LIZ;
        } else {
            c903360ZPf = null;
        }
        if (c21031617Bv != null) {
            c903360ZPf2 = c21031617Bv.LIZ;
        } else {
            c903360ZPf2 = null;
        }
        if (c903360ZPf != null) {
            boolValueOf = Boolean.valueOf(c903360ZPf.LIZ);
        } else {
            boolValueOf = null;
        }
        if (c903360ZPf2 != null) {
            boolValueOf2 = Boolean.valueOf(c903360ZPf2.LIZ);
        } else {
            boolValueOf2 = null;
        }
        if (Intrinsics.areEqual(boolValueOf, boolValueOf2)) {
            if (c903360ZPf != null) {
                num = c903360ZPf.LIZIZ;
            } else {
                num = null;
            }
            if (c903360ZPf2 != null) {
                num2 = c903360ZPf2.LIZIZ;
            } else {
                num2 = null;
            }
            if (Intrinsics.areEqual(num, num2)) {
                if (c21031617Bv2 != null) {
                    c21031317Bs = c21031617Bv2.LIZIZ;
                } else {
                    c21031317Bs = null;
                }
                if (c21031617Bv != null) {
                    c21031317Bs2 = c21031617Bv.LIZIZ;
                } else {
                    c21031317Bs2 = null;
                }
                if (c21031317Bs != null) {
                    boolValueOf3 = Boolean.valueOf(c21031317Bs.LIZ);
                } else {
                    boolValueOf3 = null;
                }
                if (c21031317Bs2 != null) {
                    boolValueOf4 = Boolean.valueOf(c21031317Bs2.LIZ);
                } else {
                    boolValueOf4 = null;
                }
                if (Intrinsics.areEqual(boolValueOf3, boolValueOf4)) {
                    if (c21031317Bs != null) {
                        numValueOf = Integer.valueOf(c21031317Bs.LIZIZ);
                    } else {
                        numValueOf = null;
                    }
                    if (c21031317Bs2 != null) {
                        numValueOf2 = Integer.valueOf(c21031317Bs2.LIZIZ);
                    }
                    if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                        return;
                    }
                }
            }
        }
        this.q = c21031617Bv;
        this.b = true;
    }
}
