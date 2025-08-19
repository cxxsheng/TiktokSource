package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.ViewPagerSyncFrameStateOptExpWhitelist;
import java.lang.reflect.Field;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CS8, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CS8 implements C1CSD {
    public static Object r;
    public static Field s;
    public final C1CS6 a;
    public final ViewGroup b;
    public final boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public int[] h;
    public View[] i;
    public int j;
    public final Rect k;
    public final Rect l;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedHashSet<View> f4637m;
    public boolean n;
    public boolean o;
    public final C1CS9 p;
    public final int q;

    @Override // X.C1CSD
    public final /* synthetic */ boolean LJIIJJI(View view) {
        return true;
    }

    @Override // X.C1CSD
    public final <T> T LJIILIIL() {
        return (T) r;
    }

    @Override // X.C1CSD
    public final void LIZ() {
        if (!this.c) {
            return;
        }
        if (this.g) {
            this.g = false;
        }
        this.n = false;
    }

    @Override // X.C1CSD
    public final void LIZLLL() {
        if (this.c && this.e) {
            this.e = false;
        }
    }

    @Override // X.C1CSD
    public final void LJII() {
        if (!this.c) {
            return;
        }
        this.f = true;
        this.o = true;
    }

    @Override // X.C1CSD
    public final void LJIIL() {
        if (!this.c) {
            return;
        }
        this.g = true;
    }

    @Override // X.C1CSD
    public final void LIZIZ() {
        if (!this.c) {
            return;
        }
        C1CS9 c1cs9 = this.p;
        c1cs9.getClass();
        c1cs9.LIZ = System.currentTimeMillis();
    }

    @Override // X.C1CSD
    public final void LJI() {
        if (this.c && !this.e) {
            if (!LJIIIIZZ()) {
                this.e = false;
            } else {
                this.e = true;
                LJII();
            }
        }
    }

    @Override // X.C1CSD
    public final void LJIIJ() {
        if (!this.c) {
            return;
        }
        C1CS9 c1cs9 = this.p;
        c1cs9.getClass();
        c1cs9.LIZIZ = System.currentTimeMillis() - c1cs9.LIZ;
    }

    public final void LJIILJJIL() throws IllegalAccessException, IllegalArgumentException {
        int i = this.j;
        for (int i2 = 0; i2 < i; i2++) {
            View view = this.i[i2];
            if (view != null) {
                if (view.getVisibility() == 4) {
                    LJIIIZ(0, view);
                }
                this.i[i2] = null;
            }
        }
    }

    public final boolean LJIIIIZZ() {
        if ((this.b.getClipChildren() || this.b.getClipToPadding()) && Math.abs(this.b.getTranslationX()) < 1.0E-12f && Math.abs(this.b.getTranslationY()) < 1.0E-12f) {
            float f = 1;
            if (Math.abs(this.b.getScaleX() - f) < 1.0E-12f && Math.abs(this.b.getScaleY() - f) < 1.0E-12f) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C1CSD
    public final void LIZJ() throws IllegalAccessException, IllegalArgumentException {
        boolean z;
        View viewLIZ;
        int i;
        View view;
        if (!this.c) {
            return;
        }
        this.n = true;
        C1CS9 c1cs9 = this.p;
        if (c1cs9.LIZIZ < c1cs9.LIZLLL) {
            c1cs9.LIZJ++;
        } else {
            c1cs9.LIZJ = 0;
        }
        c1cs9.LIZIZ = 0L;
        int i2 = c1cs9.LIZJ;
        boolean z2 = this.o;
        if ((z2 && i2 < this.q) || this.g) {
            if (this.d) {
                this.d = false;
                if (C21314118Mm.LIZLLL) {
                    LJIILJJIL();
                    return;
                }
                return;
            }
            return;
        }
        if (z2) {
            this.o = false;
        }
        if (!this.f && this.e && this.j != this.a.getChildCount()) {
            this.f = true;
        }
        if (this.f) {
            this.f = false;
            if (!LJIIIIZZ()) {
                this.e = false;
            } else {
                int childCount = this.a.getChildCount();
                int[] iArr = this.h;
                if (childCount > iArr.length) {
                    int[] iArr2 = new int[childCount];
                    View[] viewArr = new View[childCount];
                    System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                    View[] viewArr2 = this.i;
                    System.arraycopy(viewArr2, 0, viewArr, 0, viewArr2.length);
                    this.h = iArr2;
                    this.i = viewArr;
                }
                if (this.e) {
                    this.k.setEmpty();
                    Rect rect = this.k;
                    ViewGroup viewGroup = this.b;
                    rect.left = viewGroup.getScrollX();
                    rect.right = viewGroup.getScrollX() + viewGroup.getWidth();
                    rect.top = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(viewGroup);
                    rect.bottom = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(viewGroup) + viewGroup.getHeight();
                    Rect rect2 = this.l;
                    this.j = childCount;
                    this.f4637m.clear();
                    boolean z3 = false;
                    for (int i3 = 0; i3 < childCount; i3++) {
                        View viewLIZ2 = this.a.LIZ(i3);
                        if (viewLIZ2 != null) {
                            if (viewLIZ2.getVisibility() == 8) {
                                this.f4637m.add(viewLIZ2);
                                i = 0;
                            } else {
                                rect2.left = viewLIZ2.getLeft() + ((int) viewLIZ2.getTranslationX());
                                rect2.right = viewLIZ2.getRight() + ((int) viewLIZ2.getTranslationX());
                                rect2.top = viewLIZ2.getTop() + ((int) viewLIZ2.getTranslationY());
                                rect2.bottom = viewLIZ2.getBottom() + ((int) viewLIZ2.getTranslationY());
                                if (rect2.intersect(rect)) {
                                    this.f4637m.add(viewLIZ2);
                                    i = 2;
                                } else {
                                    i = 1;
                                }
                            }
                        } else {
                            i = 0;
                        }
                        if (this.h[i3] != i || ((view = this.i[i3]) != null && !Intrinsics.areEqual(view, viewLIZ2))) {
                            this.h[i3] = i;
                            z3 = true;
                        }
                    }
                    if (z3) {
                        if (C21314118Mm.LIZLLL) {
                            LJIILJJIL();
                        }
                        z = true;
                    }
                }
            }
            z = false;
        } else {
            z = false;
        }
        boolean z4 = this.e;
        if (z4 != this.d) {
            this.d = z4;
        } else if (!z) {
            return;
        }
        if (!C21314118Mm.LIZLLL) {
            return;
        }
        if (this.d) {
            int i4 = this.j;
            for (int i5 = 0; i5 < i4; i5++) {
                if (this.h[i5] == 1 && (viewLIZ = this.a.LIZ(i5)) != null && viewLIZ.getVisibility() == 0 && LJIIIZ(4, viewLIZ)) {
                    this.i[i5] = viewLIZ;
                }
            }
            return;
        }
        LJIILJJIL();
    }

    @Override // X.C1CSD
    public final void LJFF(boolean z) {
        if (!z) {
            LJI();
        }
        LJII();
    }

    @Override // X.C1CSD
    public final boolean LJ(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (!this.n || !this.d || r == null || this.f4637m.contains(child)) {
            return true;
        }
        return false;
    }

    public static boolean LJIIIZ(int i, View view) throws IllegalAccessException, IllegalArgumentException {
        if (view.getVisibility() == i) {
            return false;
        }
        Field field = s;
        if (!C21314118Mm.LJ) {
            view.setVisibility(i);
            return true;
        }
        if (field != null) {
            try {
                Object obj = field.get(view);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                field.set(view, Integer.valueOf(i | (((Integer) obj).intValue() & (-13))));
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie21.vie32", "sevis1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public C1CS8(C1CS6 viewPagerProxy, ViewGroup viewGroup) {
        boolean z;
        Intrinsics.checkNotNullParameter(viewPagerProxy, "viewPagerProxy");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.a = viewPagerProxy;
        this.b = viewGroup;
        if (C21314118Mm.LIZIZ && ((Set) ViewPagerSyncFrameStateOptExpWhitelist.LIZLLL.getValue()).contains(viewGroup.getClass().getSimpleName())) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        this.f = true;
        this.g = true;
        this.h = new int[]{2};
        this.i = new View[2];
        this.j = viewPagerProxy.getChildCount();
        this.k = new Rect();
        this.l = new Rect();
        this.f4637m = new LinkedHashSet<>();
        this.o = true;
        int i = C21314118Mm.LIZ;
        int i2 = (i >> 4) & 255;
        this.p = new C1CS9(i2 != 0 ? i2 : 1);
        int i3 = (i >> 12) & 255;
        this.q = i3 == 0 ? 10 : i3;
    }
}
