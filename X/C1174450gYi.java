package X;

import android.app.Activity;
import android.view.View;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.search.common.activity.ECSearchActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gYi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1174450gYi implements InterfaceC1182210glE {
    public final View LIZ;
    public final View LIZIZ;
    public boolean LIZJ;
    public View LIZLLL;

    @Override // X.InterfaceC1182210glE
    public final void LIZ() {
        gb(1.0f, "");
    }

    @Override // X.InterfaceC1182210glE
    public final void LIZJ(boolean z) {
        this.LIZJ = z;
    }

    @Override // X.InterfaceC1182210glE
    public final void LIZIZ(View ambientResultConatinerView) {
        Intrinsics.checkNotNullParameter(ambientResultConatinerView, "ambientResultConatinerView");
        this.LIZLLL = ambientResultConatinerView;
    }

    public C1174450gYi(View view, View view2) {
        this.LIZ = view;
        this.LIZIZ = view2;
    }

    @Override // X.InterfaceC1182210glE
    public final void gb(float f, String tabType) {
        View view;
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        View view2 = this.LIZ;
        if (view2 != null) {
            view2.setAlpha(f);
        }
        View view3 = this.LIZIZ;
        if (view3 != null) {
            view3.setAlpha(f);
        }
        if (!Intrinsics.areEqual(tabType, "ecom_on_sale") && (view = this.LIZLLL) != null) {
            view.setAlpha(f);
        }
        Activity activityLIZIZ = IMExtensionsKt.LIZIZ(UGFileUtilsKt.getContext());
        if (activityLIZIZ != null && (activityLIZIZ instanceof ECSearchActivity)) {
            if (f < 0.5d) {
                ImmersionBar immersionBarWith = ImmersionBar.with(activityLIZIZ);
                immersionBarWith.statusBarDarkFont(true);
                immersionBarWith.init();
            } else {
                ImmersionBar immersionBarWith2 = ImmersionBar.with(activityLIZIZ);
                immersionBarWith2.statusBarDarkFont(this.LIZJ);
                immersionBarWith2.init();
            }
        }
    }
}
