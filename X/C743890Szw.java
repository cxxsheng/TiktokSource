package X;

import android.content.Context;
import android.graphics.RectF;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Szw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C743890Szw implements InterfaceC734820SlJ {
    public final InterfaceC730060Sdd a;
    public final C736370Sno b;
    public final boolean c;
    public final Function0<Boolean> d;
    public final Function0<Boolean> e;
    public final Function0<Boolean> f;
    public RectF g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public C734710Sl8 k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f2269m;
    public final Lazy n;

    @Override // X.InterfaceC734820SlJ
    public final void LJ(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJIIZILJ(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    public final RectF LIZ() {
        return (RectF) this.n.getValue();
    }

    public final Context LIZIZ() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Context) value;
    }

    @Override // X.InterfaceC734820SlJ
    public final void setCoordinateTransformer(C734710Sl8 c734710Sl8) {
        this.k = c734710Sl8;
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJI(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJIIIZ(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJIILJJIL(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJIIIIZZ(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
        LJII(item);
    }

    @Override // X.InterfaceC734820SlJ
    public final boolean LJIIJJI(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.LJJLI() == 29) {
            return true;
        }
        return false;
    }

    public final void LJII(BaseSticker baseSticker) {
        RectF rectFLIZ;
        boolean z;
        boolean z2;
        boolean zAreEqual;
        boolean z3;
        Function0<Boolean> function0 = this.e;
        boolean z4 = false;
        if (function0 != null && Intrinsics.areEqual(function0.invoke(), Boolean.TRUE)) {
            return;
        }
        if (C0S4R.LIZ()) {
            C734710Sl8 c734710Sl8 = this.k;
            if (c734710Sl8 != null) {
                rectFLIZ = c734710Sl8.LIZLLL(baseSticker);
            } else {
                rectFLIZ = new RectF();
            }
        } else {
            rectFLIZ = C726540SVd.LIZ(baseSticker.LJJJJJ());
        }
        this.g = rectFLIZ;
        if (!UIUtils.isRTL(LIZIZ()) ? this.g.right >= LIZ().right || Math.abs(this.g.right - LIZ().right) < 2.0f : this.g.left <= LIZ().left || Math.abs(this.g.left - LIZ().left) < 2.0f) {
            z = true;
        } else {
            z = false;
        }
        if (this.g.bottom < LIZ().bottom && Math.abs(this.g.bottom - LIZ().bottom) >= 2.0f) {
            z2 = false;
        } else {
            z2 = true;
        }
        Function0<Boolean> function02 = this.f;
        if (function02 != null) {
            zAreEqual = Intrinsics.areEqual(function02.invoke(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        boolean z5 = !zAreEqual;
        if (this.c) {
            InterfaceC730060Sdd interfaceC730060Sdd = this.a;
            if ((z || z2) && z5) {
                z3 = true;
            } else {
                z3 = false;
            }
            interfaceC730060Sdd.LIZIZ(z3);
            InterfaceC730060Sdd interfaceC730060Sdd2 = this.a;
            if ((z || z2) && z5) {
                z4 = true;
            }
            interfaceC730060Sdd2.LIZ(z4);
            return;
        }
        this.a.LIZIZ(z);
        this.a.LIZ(z2);
    }

    @Override // X.InterfaceC734820SlJ
    public final boolean LJIIL(BaseSticker item, float f, float f2) {
        Intrinsics.checkNotNullParameter(item, "item");
        return false;
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJFF(BaseSticker item, float f, float f2) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.a.LIZ(false);
        this.a.LIZIZ(false);
    }

    @Override // X.InterfaceC734820SlJ
    public final boolean LIZJ(BaseSticker item, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(item, "item");
        LJII(item);
        return false;
    }

    public C743890Szw(C728730SbU mFakeFeedView, C736370Sno c736370Sno, Function0 function0, Function0 function02, int i) {
        boolean z;
        c736370Sno = (i & 2) != 0 ? null : c736370Sno;
        if ((i & 4) != 0) {
            z = false;
        } else {
            z = true;
        }
        function0 = (i & 8) != 0 ? null : function0;
        function02 = (i & 16) != 0 ? null : function02;
        Intrinsics.checkNotNullParameter(mFakeFeedView, "mFakeFeedView");
        this.a = mFakeFeedView;
        this.b = c736370Sno;
        this.c = z;
        this.d = function0;
        this.e = function02;
        this.f = null;
        this.g = new RectF();
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 82));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 83));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 84));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 80));
        this.f2269m = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 85));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 81));
    }

    @Override // X.InterfaceC734820SlJ
    public final C734800SlH LJIJ(BaseSticker baseSticker, int i, float f, float f2, float f3, float f4, float f5) {
        C734830SlK.LIZ(this, baseSticker, i, f, f2, f3, f4);
        return null;
    }

    @Override // X.InterfaceC734820SlJ
    public final C734800SlH LIZLLL(BaseSticker item, int i, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        Intrinsics.checkNotNullParameter(item, "item");
        LJII(item);
        return null;
    }
}
