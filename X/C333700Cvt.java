package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cvt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C333700Cvt {
    public final AnchorV4VM LIZ;
    public final Fragment LIZIZ;
    public final C331800Csp LIZJ;
    public final BottomSheetBehavior<View> LIZLLL;
    public final View LJ;
    public final View LJFF;
    public final InterfaceC327280ClX LJI;
    public final Function1<Boolean, Unit> LJII;

    public final void LIZ(float f) {
        if (f > 0.0f) {
            f = 0.0f;
        }
        C331800Csp c331800Csp = this.LIZJ;
        if (c331800Csp.LIZIZ != f) {
            c331800Csp.LIZIZ = f;
            View view = this.LJFF;
            if (view != null) {
                view.setTranslationY((-c331800Csp.LIZLLL) * f);
            }
        }
    }

    public C333700Cvt(AnchorV4VM anchorV4VM, AnchorV4Fragment fragment, C331800Csp sharedUIVariables, BottomSheetBehavior bottomSheetBehavior, View view, View view2, AnchorV4Fragment anchorV4Fragment, Function1 function1) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(sharedUIVariables, "sharedUIVariables");
        this.LIZ = anchorV4VM;
        this.LIZIZ = fragment;
        this.LIZJ = sharedUIVariables;
        this.LIZLLL = bottomSheetBehavior;
        this.LJ = view;
        this.LJFF = view2;
        this.LJI = anchorV4Fragment;
        this.LJII = function1;
    }
}
