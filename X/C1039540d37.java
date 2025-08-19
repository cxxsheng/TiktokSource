package X;

import android.view.View;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d37, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039540d37 extends AbstractC1040350d4Q<C961300b0v> {
    public Guideline LJI;

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        C961300b0v state = (C961300b0v) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        Guideline guideline = this.LJI;
        if (guideline != null) {
            guideline.setGuidelineEnd(state.LIZ);
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final InterfaceC961310b0w LJIJJ(Object obj, Object obj2) {
        return new C961300b0v(UnitUtils.dp2px(16));
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        this.LJI = (Guideline) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kf4);
    }
}
