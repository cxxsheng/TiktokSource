package X;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.FoldableViewComponent;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.widget.DynamicLabelTextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d2k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039310d2k extends AbstractC1037950d0Y {
    public DynamicLabelTextView LJII;

    /* JADX WARN: Removed duplicated region for block: B:57:0x0095  */
    @Override // X.AbstractC1040350d4Q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(X.InterfaceC961310b0w r13) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1039310d2k.LJIILL(X.0b0w):void");
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        this.LJII = (DynamicLabelTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.irh);
        FoldableViewComponent foldableViewComponent = (FoldableViewComponent) LJIIIIZZ(FoldableViewComponent.class);
        if (foldableViewComponent != null) {
            foldableViewComponent.LJJ(this.LJII);
        }
        DynamicLabelTextView dynamicLabelTextView = this.LJII;
        if (dynamicLabelTextView != null) {
            dynamicLabelTextView.setCornerRadius(Constants.LIZLLL);
        }
        CommentColorMode commentColorModeLIZ = C1038390d1G.LIZ(this);
        if (commentColorModeLIZ == null) {
            commentColorModeLIZ = CommentColorMode.MODE_LIGHT;
        }
        DynamicLabelTextView dynamicLabelTextView2 = this.LJII;
        if (dynamicLabelTextView2 != null) {
            Context context = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            dynamicLabelTextView2.setFillColor(CommentColorUtil.LIZ(context, R.color.__res_0x7f060136, commentColorModeLIZ));
        }
        DynamicLabelTextView dynamicLabelTextView3 = this.LJII;
        if (dynamicLabelTextView3 != null) {
            Context context2 = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            dynamicLabelTextView3.setTextColor(CommentColorUtil.LIZ(context2, R.color.__res_0x7f060180, commentColorModeLIZ));
        }
    }
}
