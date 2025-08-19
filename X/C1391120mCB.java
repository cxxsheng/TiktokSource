package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mCB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1391120mCB {
    public final ViewGroup LIZ;
    public final C1391150mCE LIZIZ;
    public final InterfaceC1391350mCY LIZJ;
    public View LIZLLL;
    public View LJ;
    public View LJFF;
    public View LJI;
    public TextView LJII;
    public StyleTabLayout LJIIIIZZ;

    public final void LIZIZ() {
        int i;
        if (this.LIZLLL == null) {
            return;
        }
        View view = this.LJFF;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resetAllView");
            view = null;
        }
        if (this.LIZIZ.LIZIZ.LJ) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        View view3 = this.LIZLLL;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topBar");
            view3 = null;
        }
        view3.setVisibility(0);
        View view4 = this.LJ;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childBar");
        } else {
            view2 = view4;
        }
        view2.setVisibility(8);
    }

    public final void LIZ(boolean z) {
        View view = null;
        if (z) {
            View view2 = this.LJFF;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resetAllView");
                view2 = null;
            }
            view2.setAlpha(1.0f);
            View view3 = this.LJFF;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resetAllView");
                view3 = null;
            }
            View view4 = this.LJFF;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resetAllView");
                view4 = null;
            }
            view3.setContentDescription(view4.getContext().getResources().getString(R.string.__res_0x7f11078b));
            View view5 = this.LJFF;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resetAllView");
            } else {
                view = view5;
            }
            view.setTag(Boolean.TRUE);
            return;
        }
        View view6 = this.LJFF;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resetAllView");
            view6 = null;
        }
        view6.setAlpha(0.5f);
        View view7 = this.LJFF;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resetAllView");
            view7 = null;
        }
        View view8 = this.LJFF;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resetAllView");
            view8 = null;
        }
        view7.setContentDescription(view8.getContext().getResources().getString(R.string.__res_0x7f11078c));
        View view9 = this.LJFF;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resetAllView");
        } else {
            view = view9;
        }
        view.setTag(Boolean.FALSE);
    }

    public C1391120mCB(ViewGroup parentView, C1391150mCE viewConfig, C1391360mCZ tabViewAction) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
        Intrinsics.checkNotNullParameter(tabViewAction, "tabViewAction");
        this.LIZ = parentView;
        this.LIZIZ = viewConfig;
        this.LIZJ = tabViewAction;
    }
}
