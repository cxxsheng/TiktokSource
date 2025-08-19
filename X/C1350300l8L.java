package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l8L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1350300l8L extends BaseDetailBottomOperation {
    public ViewOnClickListenerC1079900e6D LJI;

    @Override // X.C0LUY
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d2f2a;
    }

    @Override // X.C0LUY
    public final String getTag() {
        return "SearchAppJumpEntranceOperation";
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
    public final AbstractC550300LbN LIZLLL() {
        View view = this.LIZIZ;
        if (view != null) {
            ViewOnClickListenerC1079900e6D viewOnClickListenerC1079900e6D = new ViewOnClickListenerC1079900e6D(view, this.LIZ);
            this.LJI = viewOnClickListenerC1079900e6D;
            return viewOnClickListenerC1079900e6D;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1350300l8L(InterfaceC550250LbI managerContext) {
        super(managerContext);
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
    }
}
