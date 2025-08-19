package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bfq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C986670bfq extends C09CB {
    public final C985670beE d;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        return R.layout.__res_0x7f0d268f;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        return c2Model instanceof C985630beA;
    }

    public C986670bfq(C985670beE sizeConfig) {
        Intrinsics.checkNotNullParameter(sizeConfig, "sizeConfig");
        this.d = sizeConfig;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
        View view;
        if (c2ItemViewHolder != null && (view = c2ItemViewHolder.itemView) != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMarginStart(-ExtKt.LJ(this.d.LJFF));
                marginLayoutParams.setMarginEnd(-ExtKt.LJ(this.d.LJI));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }
}
