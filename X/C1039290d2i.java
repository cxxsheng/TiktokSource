package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.FoldableViewComponent;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentPublishImageCmtExperiment;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d2i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039290d2i extends AbstractC1037950d0Y {
    public TextView LJII;

    @Override // X.AbstractC1040350d4Q
    public final void LJIJJLI() {
        LJJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ() {
        /*
            Method dump skipped, instructions count: 613
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1039290d2i.LJJ():void");
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w state) {
        Intrinsics.checkNotNullParameter(state, "state");
        LJJ();
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        TextView textView;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        if (CommentPublishImageCmtExperiment.LIZJ()) {
            this.LJII = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u5h);
        }
        FoldableViewComponent foldableViewComponent = (FoldableViewComponent) LJIIIIZZ(FoldableViewComponent.class);
        if (foldableViewComponent != null) {
            foldableViewComponent.LJJ(this.LJII);
        }
        CommentColorMode commentColorModeLIZ = C1038390d1G.LIZ(this);
        if (commentColorModeLIZ != null && (textView = this.LJII) != null) {
            textView.setTextColor(CommentColorUtil.LIZ(LJIIIZ(), R.color.__res_0x7f060198, commentColorModeLIZ));
        }
    }
}
