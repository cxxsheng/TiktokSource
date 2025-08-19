package X;

import android.view.View;
import com.bytedance.android.livesdk.interactivity.medialink.ui.window.UILayout;
import com.bytedance.android.livesdk.interactivity.medialink.ui.window.WindowLayoutType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17J6, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17J6 implements InterfaceC21050817Jf {
    public final View LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final Function1<Integer, Boolean> LJFF;
    public final Function1<UILayout, Boolean> LJI;
    public final Function1<WindowLayoutType, Boolean> LJII;
    public final Function1<? super Boolean, Unit> LJIIIIZZ;
    public C21049617It LJIIIZ;
    public boolean LJIIJ;

    @Override // X.InterfaceC21050817Jf
    public final boolean LIZIZ() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC21050817Jf
    public final boolean LJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC21050817Jf
    public final boolean LJFF() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC21050817Jf
    public final boolean LJI() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC21050817Jf
    public final boolean LJII() {
        return this.LJ;
    }

    @Override // X.InterfaceC21050817Jf
    public final void LIZJ(boolean z) {
        this.LJIIIIZZ.invoke(Boolean.valueOf(z));
    }

    public final void LJIIIZ(boolean z) {
        this.LJIIJ = z;
        C21049617It c21049617It = this.LJIIIZ;
        if (c21049617It != null) {
            c21049617It.LIZ(this);
        }
    }

    @Override // X.InterfaceC21050817Jf
    public final boolean LIZ(UILayout uiLayout) {
        Intrinsics.checkNotNullParameter(uiLayout, "uiLayout");
        return this.LJI.invoke(uiLayout).booleanValue();
    }

    @Override // X.InterfaceC21050817Jf
    public final boolean LIZLLL(int i) {
        return this.LJFF.invoke(Integer.valueOf(i)).booleanValue();
    }

    @Override // X.InterfaceC21050817Jf
    public final boolean LJIIIIZZ(WindowLayoutType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return this.LJII.invoke(type).booleanValue();
    }

    public C17J6(View view, boolean z, boolean z2, Function1 validInWindowCount, Function1 validWhenUILayout, Function1 validWhenWindowLayoutType, int i) {
        boolean z3;
        AFLambdaS397S0000000_39 onShowSet;
        z = (i & 4) != 0 ? false : z;
        z2 = (i & 8) != 0 ? false : z2;
        if ((i & 16) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        validInWindowCount = (i & 32) != 0 ? AFLambdaS353S0000000_1.get$arr$(14) : validInWindowCount;
        validWhenUILayout = (i & 64) != 0 ? AFLambdaS402S0000000_43.get$arr$(173) : validWhenUILayout;
        validWhenWindowLayoutType = (i & 128) != 0 ? AFLambdaS402S0000000_43.get$arr$(174) : validWhenWindowLayoutType;
        if ((i & 256) != 0) {
            onShowSet = AFLambdaS397S0000000_39.get$arr$(159);
        } else {
            onShowSet = null;
        }
        Intrinsics.checkNotNullParameter(validInWindowCount, "validInWindowCount");
        Intrinsics.checkNotNullParameter(validWhenUILayout, "validWhenUILayout");
        Intrinsics.checkNotNullParameter(validWhenWindowLayoutType, "validWhenWindowLayoutType");
        Intrinsics.checkNotNullParameter(onShowSet, "onShowSet");
        this.LIZ = view;
        this.LIZIZ = false;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = validInWindowCount;
        this.LJI = validWhenUILayout;
        this.LJII = validWhenWindowLayoutType;
        this.LJIIIIZZ = onShowSet;
    }
}
