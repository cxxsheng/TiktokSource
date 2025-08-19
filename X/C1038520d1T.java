package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.merge.CommentListMergeManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.ui.CommentBottomAreaLayout;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d1T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1038520d1T extends AbstractC1040350d4Q<C1038530d1U> {
    public CommentBottomAreaLayout LJI;
    public TextView LJII;
    public Comment LJIIIIZZ;

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        String str;
        TextView textView;
        TextView textView2;
        C1038530d1U state = (C1038530d1U) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        C1038530d1U c1038530d1U = (C1038530d1U) this.LIZLLL;
        if (c1038530d1U != null) {
            str = c1038530d1U.LIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, state.LIZ) && (textView2 = this.LJII) != null) {
            textView2.setText(state.LIZ);
        }
        C1038530d1U c1038530d1U2 = (C1038530d1U) this.LIZLLL;
        if ((c1038530d1U2 != null && c1038530d1U2.LIZIZ == state.LIZIZ) || (textView = this.LJII) == null) {
            return;
        }
        textView.setVisibility(state.LIZIZ);
    }

    public final String LJJ(Comment comment, boolean z) {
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
            string = LJIIIZ().getString(R.string.__res_0x7f1109b9);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        sb.append(string);
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        int i;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        this.LJI = (CommentBottomAreaLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d_t_res_0x7f0a1fe7);
        this.LJII = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d_z_res_0x7f0a2065);
        ALambdaS855S0100000_24 aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(this, 219);
        ALambdaS855S0100000_24 aLambdaS855S0100000_242 = new ALambdaS855S0100000_24(this, 220);
        CommentBottomAreaLayout commentBottomAreaLayout = this.LJI;
        if (commentBottomAreaLayout != null) {
            commentBottomAreaLayout.LIZ("IP", this.LJII, null, aLambdaS855S0100000_24, aLambdaS855S0100000_242);
        }
        TextView textView = this.LJII;
        if (textView != null) {
            textView.setTextSize(1, C1038510d1S.LIZIZ(13.0f, 1.15f));
            Context context = LJIIL().getContext();
            if (C1038390d1G.LJ(this)) {
                i = R.color.__res_0x7f060187;
            } else if (C1038390d1G.LIZLLL(this)) {
                i = R.color.__res_0x7f060098;
            } else {
                i = R.color.__res_0x7f060192;
            }
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final InterfaceC961310b0w LJIJJ(Object obj, Object obj2) {
        Comment comment;
        int i;
        String strLJJ;
        String ipLabel;
        CommentItemViewState commentItemViewState;
        String strLJJIIJ = null;
        if ((obj instanceof CommentItemViewState) && (commentItemViewState = (CommentItemViewState) obj) != null) {
            comment = commentItemViewState.getComment();
        } else {
            comment = null;
        }
        this.LJIIIIZZ = comment;
        if (CommentListMergeManager.LIZLLL(comment)) {
            i = 8;
        } else {
            i = 0;
        }
        Comment comment2 = this.LJIIIIZZ;
        if (i == 8) {
            strLJJ = "";
        } else {
            strLJJ = LJJ(comment2, true);
        }
        Comment comment3 = this.LJIIIIZZ;
        if (comment3 != null) {
            ipLabel = comment3.getIpLabel();
        } else {
            ipLabel = null;
        }
        if (!TextUtils.isEmpty(ipLabel)) {
            VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ != null) {
                strLJJIIJ = vHSharedDataComponentLIZIZ.LJJIIJ();
            }
            if (!Intrinsics.areEqual("homepage_familiar", strLJJIIJ)) {
                return new C1038530d1U(strLJJ, i);
            }
        }
        return new C1038530d1U("", 8);
    }
}
