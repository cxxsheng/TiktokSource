package X;

import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.util.PostTabHolderHelper;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10IX, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10IX extends AbstractC19264310Ic {
    public DmtTextView LJII;
    public DmtTextView LJIIIIZZ;
    public DmtTextView LJIIIZ;
    public LinearLayout LJIIJ;
    public String LJIIJJI;
    public String LJIIL;

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        String string;
        int iIntValue;
        CharSequence text;
        C19264210Ib state = (C19264210Ib) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        Aweme aweme = state.LIZ;
        if (aweme != null) {
            LinearLayout linearLayout = this.LJIIJ;
            if (linearLayout != null) {
                ViewExtensionsKt.makeGone(linearLayout);
            }
            DmtTextView dmtTextView = this.LJIIIIZZ;
            if (dmtTextView != null) {
                ViewExtensionsKt.makeGone(dmtTextView);
            }
            DmtTextView dmtTextView2 = this.LJII;
            if (dmtTextView2 != null) {
                ViewExtensionsKt.LJIIIIZZ(dmtTextView2);
            }
            DmtTextView dmtTextView3 = this.LJII;
            if (dmtTextView3 != null) {
                dmtTextView3.setPadding(dmtTextView3.getPaddingLeft(), dmtTextView3.getPaddingTop(), dmtTextView3.getPaddingRight(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            Lazy lazy = PostTabHolderHelper.LIZ;
            PostTabHolderHelper.LJIILL(aweme, this.LJII);
            DmtTextView dmtTextView4 = this.LJII;
            if (dmtTextView4 == null || (text = dmtTextView4.getText()) == null || (string = text.toString()) == null) {
                string = "";
            }
            this.LJIIJJI = string;
            this.LJIIL = C207520162h.LJFF(aweme.getCreateTime() * 1000);
            Integer num = aweme.duration;
            if (num != null && (iIntValue = num.intValue()) > 0 && this.LJIIIZ != null && !aweme.isStory()) {
                DmtTextView dmtTextView5 = this.LJIIIZ;
                Intrinsics.checkNotNull(dmtTextView5);
                dmtTextView5.setText(C0QY6.LIZ(iIntValue));
                DmtTextView dmtTextView6 = this.LJIIIZ;
                if (dmtTextView6 != null) {
                    ViewExtensionsKt.LJIIIIZZ(dmtTextView6);
                    return;
                }
                return;
            }
            DmtTextView dmtTextView7 = this.LJIIIZ;
            if (dmtTextView7 == null) {
                return;
            }
            ViewExtensionsKt.makeGone(dmtTextView7);
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        this.LJIIIIZZ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._12h_res_0x7f0ab63c);
        this.LJIIIZ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3jp_res_0x7f0abfe1);
        this.LJII = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_desc);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.onm);
        this.LJIIJ = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b9a);
        DmtTextView dmtTextView = this.LJII;
        if (dmtTextView != null) {
            dmtTextView.setMaxLines(2);
        }
        DmtTextView dmtTextView2 = this.LJII;
        if (dmtTextView2 != null) {
            dmtTextView2.setTextSize(14);
        }
    }
}
