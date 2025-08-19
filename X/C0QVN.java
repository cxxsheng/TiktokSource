package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.invite.multiselect.BaseViewHolder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0QVN, reason: invalid class name */
/* loaded from: classes9.dex */
public abstract class C0QVN extends BaseViewHolder {
    @Override // com.ss.android.ugc.aweme.invite.multiselect.BaseViewHolder
    public final void h2(C20605015dF c20605015dF) {
    }

    public abstract String k2();

    public abstract int l2();

    @Override // com.ss.android.ugc.aweme.invite.multiselect.BaseViewHolder
    public final void j2() {
        ViewGroup viewGroup;
        View view = this.itemView;
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            DmtTextView dmtTextView = new DmtTextView(viewGroup.getContext());
            dmtTextView.setText(k2());
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
            dmtTextView.setTextSize(1, 13.0f);
            dmtTextView.setBackgroundColor(-1);
            dmtTextView.setPadding((int) UIUtils.dip2Px(dmtTextView.getContext(), 16.0f), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, l2(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, (int) UIUtils.dip2Px(dmtTextView.getContext(), 5.0f));
            viewGroup.addView(dmtTextView);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0QVN(Context ctx) {
        super(new FrameLayout(ctx));
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }
}
