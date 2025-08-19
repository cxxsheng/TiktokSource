package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mAu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1390330mAu {
    public final ViewGroup LIZ;
    public final InterfaceC1390550mBG LIZIZ;
    public View LIZJ;
    public View LIZLLL;
    public View LJ;
    public TextView LJFF;
    public StyleTabLayout LJI;

    public final void LIZ() {
        View view = this.LIZJ;
        if (view == null) {
            return;
        }
        View view2 = null;
        view.setVisibility(0);
        View view3 = this.LIZLLL;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childBar");
        } else {
            view2 = view3;
        }
        view2.setVisibility(8);
    }

    public C1390330mAu(ViewGroup parentView, C1390380mAz beautyTitleBarAction) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(beautyTitleBarAction, "beautyTitleBarAction");
        this.LIZ = parentView;
        this.LIZIZ = beautyTitleBarAction;
    }
}
