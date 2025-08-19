package X;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WP4, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WP4 extends BottomSheetBehavior.BottomSheetCallback {
    public final BottomSheetDialog LIZ;
    public Function2<? super View, ? super Integer, Unit> LIZIZ;
    public Function2<? super View, ? super Float, Unit> LIZJ;

    public C0WP4(BottomSheetDialog bottomSheetDialog) {
        this.LIZ = bottomSheetDialog;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
    public final void onSlide(View bottomSheet, float f) {
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        Function2<? super View, ? super Float, Unit> function2 = this.LIZJ;
        if (function2 != null) {
            function2.invoke(bottomSheet, Float.valueOf(f));
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
    public final void onStateChanged(View bottomSheet, int i) {
        BottomSheetDialog bottomSheetDialog;
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        Function2<? super View, ? super Integer, Unit> function2 = this.LIZIZ;
        if (function2 != null) {
            function2.invoke(bottomSheet, Integer.valueOf(i));
        }
        if ((i != 4 && i != 5) || (bottomSheetDialog = this.LIZ) == null) {
            return;
        }
        bottomSheetDialog.dismiss();
    }
}
