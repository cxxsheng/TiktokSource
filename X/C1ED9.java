package X;

import android.view.View;
import com.bytedance.dux.panel.BottomSheetBehavior;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ED9, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ED9 implements C1EDG {
    public final int LIZ;
    public boolean LIZIZ;

    public C1ED9(int i) {
        this.LIZ = i;
    }

    @Override // X.C1EDG
    public final void LIZ(final BottomSheetBehavior<?> bottomSheetBehavior) {
        bottomSheetBehavior.LJFF(new C1EDE(this, bottomSheetBehavior) { // from class: X.1EDA
            public final C1ED9 a;
            public final BottomSheetBehavior<?> b;

            @Override // X.C1EDE
            public final void LIZJ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            {
                Intrinsics.checkNotNullParameter(this, "stateDelegate");
                this.a = this;
                this.b = bottomSheetBehavior;
            }

            @Override // X.C1EDE
            public final void LIZLLL(View bottomSheet, int i) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i == 3) {
                    this.a.LIZIZ = true;
                    BottomSheetBehavior<?> bottomSheetBehavior2 = this.b;
                    if (bottomSheetBehavior2 != null) {
                        bottomSheetBehavior2.A.remove(this);
                    }
                }
            }
        });
    }

    @Override // X.C1EDG
    public final Integer LIZIZ(BottomSheetBehavior bottomSheetBehavior, View releasedChild, float f) {
        Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
        if (!this.LIZIZ || bottomSheetBehavior == null) {
            return null;
        }
        int i = bottomSheetBehavior.i;
        if (f <= 800.0f && releasedChild.getTop() - i < this.LIZ / 4) {
            return 3;
        }
        return 5;
    }
}
