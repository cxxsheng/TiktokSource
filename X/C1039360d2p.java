package X;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.experiment.CommentListUISpaceOptReplyLeftAreaExperiment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d2p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039360d2p extends AbstractC1037950d0Y {
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public View LJIIIZ;
    public ValueAnimator LJIIJ;

    public C1039360d2p() {
        this(false, false);
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        boolean zLJIJJLI;
        ValueAnimator valueAnimator;
        C1037960d0Z state = (C1037960d0Z) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        LJJ(state);
        CommentItemViewState commentItemViewState = state.LIZ;
        if (commentItemViewState != null) {
            zLJIJJLI = commentItemViewState.LJIJJLI();
        } else {
            zLJIJJLI = false;
        }
        LJJI(zLJIJJLI);
        ValueAnimator valueAnimator2 = this.LJIIJ;
        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.LJIIJ) != null) {
            valueAnimator.cancel();
        }
    }

    public final void LJJI(boolean z) {
        int i;
        if (z) {
            if (C1038390d1G.LJ(this)) {
                i = R.color.__res_0x7f060040;
            } else if (C1038390d1G.LIZLLL(this)) {
                i = R.color.__res_0x7f060091;
            } else {
                i = R.color.BGInputReverse;
            }
        } else {
            i = R.color.SDQuaternary;
        }
        View view = this.LJIIIZ;
        if (view != null) {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIIL().getContext(), i));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(X.C1037960d0Z r14) {
        /*
            Method dump skipped, instructions count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1039360d2p.LJJ(X.0d0Z):void");
    }

    public C1039360d2p(boolean z, boolean z2) {
        this.LJII = z;
        this.LJIIIIZZ = z2;
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        int paddingStart;
        int paddingTop;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ey4);
        this.LJIIIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (this.LJII && ((Boolean) CommentListUISpaceOptReplyLeftAreaExperiment.LIZ.getValue()).booleanValue()) {
                paddingStart = UnitUtils.dp2px(60);
            } else {
                paddingStart = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingStart();
            }
            if (this.LJIIIIZZ) {
                paddingTop = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingTop() + UnitUtils.dp2px(2);
            } else {
                paddingTop = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingTop();
            }
            if (this.LJII || this.LJIIIIZZ) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(paddingStart, paddingTop, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingEnd(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingBottom());
            }
        }
    }
}
