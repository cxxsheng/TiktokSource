package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.merge.CommentListMergeManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.ui.CommentBottomAreaLayout;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0czZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1037340czZ extends UIModule<C1035300cwH, C1038350d1C<C1035300cwH>> {
    public CommentBottomAreaLayout e;
    public TextView f;
    public Comment g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1037340czZ(C1038350d1C<C1035300cwH> viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
    }

    @Override // X.InterfaceC1038770d1s
    public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
        int i;
        String strLJJIIJ;
        C1035300cwH s = (C1035300cwH) interfaceC374110Ees;
        Intrinsics.checkNotNullParameter(s, "s");
        Comment comment = s.LIZ;
        this.g = comment;
        if (CommentListMergeManager.LIZLLL(comment)) {
            i = 8;
        } else {
            i = 0;
        }
        TextView textView = this.f;
        if (textView != null) {
            Comment comment2 = this.g;
            if (i == 8) {
                strLJJIIJ = "";
            } else {
                strLJJIIJ = LJJIIJ(comment2, true);
            }
            textView.setText(strLJJIIJ);
        }
        TextView textView2 = this.f;
        if (textView2 != null) {
            textView2.setVisibility(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        this.e = (CommentBottomAreaLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.d_t_res_0x7f0a1fe7);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.d_z_res_0x7f0a2065);
        ALambdaS855S0100000_24 aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(this, 373);
        ALambdaS855S0100000_24 aLambdaS855S0100000_242 = new ALambdaS855S0100000_24(this, 374);
        CommentBottomAreaLayout commentBottomAreaLayout = this.e;
        if (commentBottomAreaLayout != null) {
            commentBottomAreaLayout.LIZ("IP", this.f, null, aLambdaS855S0100000_24, aLambdaS855S0100000_242);
        }
        TextView textView = this.f;
        if (textView != null) {
            textView.setTextSize(1, C1038510d1S.LIZIZ(13.0f, 1.15f));
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060192));
        }
    }

    public final String LJJIIJ(Comment comment, boolean z) {
        String string;
        String str;
        if (comment != null) {
            string = comment.getIpLabel();
        } else {
            string = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        if (z) {
            str = " · ";
        } else {
            str = "";
        }
        sb.append(str);
        if (string == null || string.length() == 0) {
            string = LJJ().getString(R.string.__res_0x7f1109b9);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        sb.append(string);
        return StringBuilderCache.release(sb);
    }
}
