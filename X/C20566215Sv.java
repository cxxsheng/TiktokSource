package X;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Sv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20566215Sv extends RecyclerView.ViewHolder {
    public final TextView a;
    public final ECDraweeView b;
    public final ECDraweeView c;
    public final ConstraintLayout d;
    public final View e;
    public TextView f;
    public TextView g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20566215Sv(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.eeh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d___res_0x7f0a2073);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.c = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.h3l);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d_c_res_0x7f0a204e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0z6_res_0x7f0aaf96);
    }

    public final void j2(InterfaceC20565515So mViewModel) {
        Intrinsics.checkNotNullParameter(mViewModel, "mViewModel");
        if (mViewModel.LJJIZ() == 0) {
            TextView textView = this.f;
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060880));
                h2(600, textView);
            }
            TextView textView2 = this.g;
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060857));
                h2(400, textView2);
                return;
            }
            return;
        }
        TextView textView3 = this.f;
        if (textView3 != null) {
            textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060857));
            h2(400, textView3);
        }
        TextView textView4 = this.g;
        if (textView4 == null) {
            return;
        }
        textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060880));
        h2(600, textView4);
    }

    public final void h2(int i, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.getPaint().setStrokeWidth((Math.max(400, i) - 400) / 150);
        textView.getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
    }

    public final void i2(int i, InterfaceC20565515So mViewModel) {
        Intrinsics.checkNotNullParameter(mViewModel, "mViewModel");
        boolean z = true;
        if (i == 0) {
            C15UM c15um = C15UM.LIZ;
            Integer numValueOf = Integer.valueOf(mViewModel.LJJIZ());
            Context context = this.itemView.getContext();
            boolean zLJJIJIL = mViewModel.LJJIJIL();
            c15um.getClass();
            C15UM.LIZLLL(context, numValueOf, "click_comment_sort", zLJJIJIL);
            mViewModel.LJIILLIIL(0);
        } else {
            C15UM c15um2 = C15UM.LIZ;
            Integer numValueOf2 = Integer.valueOf(mViewModel.LJJIZ());
            Context context2 = this.itemView.getContext();
            boolean zLJJIJIL2 = mViewModel.LJJIJIL();
            c15um2.getClass();
            C15UM.LIZLLL(context2, numValueOf2, "click_comment_sort", zLJJIJIL2);
            mViewModel.LJIILLIIL(1);
        }
        C15UM c15um3 = C15UM.LIZ;
        Integer numValueOf3 = Integer.valueOf(mViewModel.LJJIZ());
        Context context3 = this.itemView.getContext();
        boolean zLJJIJIL3 = mViewModel.LJJIJIL();
        c15um3.getClass();
        C15UM.LIZLLL(context3, numValueOf3, "show_comment_sort", zLJJIJIL3);
        j2(mViewModel);
        if (mViewModel.LJJIZ() == 0) {
            Context context4 = this.itemView.getContext();
            ResourceHelper.Companion companion = ResourceHelper.Companion;
            Context context5 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            UIUtils.displayToast(context4, companion.getString(context5, R.string.__res_0x7f11191e, new Object[0]));
        } else {
            Context context6 = this.itemView.getContext();
            ResourceHelper.Companion companion2 = ResourceHelper.Companion;
            Context context7 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
            UIUtils.displayToast(context6, companion2.getString(context7, R.string.__res_0x7f11191f, new Object[0]));
        }
        StatTagItem statTagItem = new StatTagItem(-1L, -1L, "", "", -2L, true, "", 0L);
        StatTagItem statTagItem2 = new StatTagItem(-1L, -1L, "", "", -2L, true, "", 0L);
        CommentRefreshFrom commentRefreshFrom = CommentRefreshFrom.RE_SORT;
        if (i != 1) {
            z = false;
        }
        commentRefreshFrom.monitorInteractionStart(null, z);
        mViewModel.LJJIIZI(statTagItem, statTagItem2, false, commentRefreshFrom, null);
    }
}
