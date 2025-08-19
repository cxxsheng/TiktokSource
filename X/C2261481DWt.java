package X;

import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewStub;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRiskModel;
import com.ss.android.ugc.aweme.profile.PostLayoutType;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1DWt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2261481DWt extends AbstractC19264310Ic {
    public DmtTextView LJII;
    public Drawable LJIIIIZZ;
    public C1693150u3K LJIIIZ;

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        DmtTextView dmtTextView;
        boolean z;
        AwemeRiskModel awemeRiskModel;
        C19264210Ib state = (C19264210Ib) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        Aweme aweme = state.LIZ;
        if (aweme != null) {
            ViewUtils.LJIILIIL(this.LJII, 8);
            Boolean boolValueOf = null;
            if (aweme.getAwemeRiskModel() != null && (awemeRiskModel = aweme.getAwemeRiskModel()) != null && awemeRiskModel.getWarnLevel() == 1) {
                if (this.LJII == null) {
                    C1693150u3K c1693150u3K = this.LJIIIZ;
                    Intrinsics.checkNotNull(c1693150u3K);
                    this.LJII = (DmtTextView) c1693150u3K.LIZ(R.id.u3l);
                }
                DmtTextView dmtTextView2 = this.LJII;
                if (dmtTextView2 != null) {
                    dmtTextView2.setVisibility(0);
                }
                if (this.LJIIIIZZ == null) {
                    this.LJIIIIZZ = ContextCompat.getDrawable(LJIIIZ(), R.drawable.__res_0x7f08506c);
                    int iDip2Px = (int) UIUtils.dip2Px(LJIIIZ(), 16.0f);
                    Drawable drawable = this.LJIIIIZZ;
                    Intrinsics.checkNotNull(drawable);
                    drawable.setBounds(0, 0, iDip2Px, iDip2Px);
                }
                DmtTextView dmtTextView3 = this.LJII;
                if (dmtTextView3 != null) {
                    dmtTextView3.setCompoundDrawables(this.LJIIIIZZ, null, null, null);
                }
                DmtTextView dmtTextView4 = this.LJII;
                if (dmtTextView4 != null) {
                    dmtTextView4.setCompoundDrawablePadding(4);
                }
                DmtTextView dmtTextView5 = this.LJII;
                if (dmtTextView5 != null) {
                    AwemeRiskModel awemeRiskModel2 = aweme.getAwemeRiskModel();
                    Intrinsics.checkNotNull(awemeRiskModel2);
                    dmtTextView5.setText(awemeRiskModel2.getPostContent());
                }
            }
            C1DXT c1dxtLIZ = C1DXD.LIZ(this);
            if (c1dxtLIZ != null) {
                PostLayoutType postLayoutType = c1dxtLIZ.LJIIJ;
                if (postLayoutType != PostLayoutType.waterfall && postLayoutType != PostLayoutType.single) {
                    z = false;
                } else {
                    z = true;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (C098S.LIZIZ(boolValueOf) && (dmtTextView = this.LJII) != null) {
                dmtTextView.setTextSize(0, TypedValue.applyDimension(2, 11.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u3m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIIIZ = new C1693150u3K((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }
}
