package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.RelationLabelHelper;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DWf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2261341DWf extends AbstractC2261431DWo {
    public DmtTextView LIZJ;
    public C1693150u3K LIZLLL;

    @Override // X.C1DY5
    public final boolean isVisible() {
        return ViewUtils.LJI(this.LIZJ);
    }

    @Override // X.C1DY5
    public final String LJJLIIIIJ() {
        DmtTextView dmtTextView;
        CharSequence text;
        if (!isVisible() || (dmtTextView = this.LIZJ) == null || (text = dmtTextView.getText()) == null) {
            return null;
        }
        return text.toString();
    }

    @Override // X.AbstractC2261431DWo, X.C1DY5
    public final void LIZ(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2js_res_0x7f0ab994);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZLLL = new C1693150u3K((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }

    public final void LIZLLL(RelationDynamicLabel relationDynamicLabel) {
        DmtTextView dmtTextView;
        if (relationDynamicLabel == null) {
            return;
        }
        if (RelationLabelHelper.LJFF(relationDynamicLabel) || RelationLabelHelper.LJI(relationDynamicLabel)) {
            Intrinsics.checkNotNull(relationDynamicLabel);
            if (!TextUtils.isEmpty(relationDynamicLabel.getTabText()) && AnonymousClass0139.LIZ) {
                if (this.LIZJ == null) {
                    C1693150u3K c1693150u3K = this.LIZLLL;
                    if (c1693150u3K != null) {
                        dmtTextView = (DmtTextView) c1693150u3K.LIZ(R.id._2jn_res_0x7f0ab98f);
                    } else {
                        dmtTextView = null;
                    }
                    this.LIZJ = dmtTextView;
                }
                DmtTextView dmtTextView2 = this.LIZJ;
                if (dmtTextView2 != null) {
                    dmtTextView2.setVisibility(0);
                }
                DmtTextView dmtTextView3 = this.LIZJ;
                if (dmtTextView3 != null) {
                    dmtTextView3.setText(relationDynamicLabel.getTabText());
                }
                if (RelationLabelHelper.LJI(relationDynamicLabel)) {
                    DmtTextView dmtTextView4 = this.LIZJ;
                    if (dmtTextView4 != null) {
                        Context context = this.LIZ;
                        Intrinsics.checkNotNull(context);
                        dmtTextView4.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060035));
                    }
                    DmtTextView dmtTextView5 = this.LIZJ;
                    if (dmtTextView5 != null) {
                        dmtTextView5.setTextColor(-1);
                    }
                }
                if (!TextUtils.isEmpty(relationDynamicLabel.getLabelInfoBackgroundColor())) {
                    Context context2 = this.LIZ;
                    Intrinsics.checkNotNull(context2);
                    GradientDrawable gradientDrawableLIZ = C344070DUc.LIZ(context2, relationDynamicLabel.getLabelInfoBackgroundColor());
                    if (gradientDrawableLIZ == null) {
                        DmtTextView dmtTextView6 = this.LIZJ;
                        if (dmtTextView6 != null) {
                            Context context3 = this.LIZ;
                            Intrinsics.checkNotNull(context3);
                            dmtTextView6.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context3, R.color.__res_0x7f060035));
                        }
                    } else {
                        DmtTextView dmtTextView7 = this.LIZJ;
                        if (dmtTextView7 != null) {
                            dmtTextView7.setBackground(gradientDrawableLIZ);
                        }
                    }
                }
                if (!TextUtils.isEmpty(relationDynamicLabel.getLabelInfoColor())) {
                    AhaUtil.Companion.getClass();
                    int iLIZJ = C829940WaL.LIZJ(-1, relationDynamicLabel.getLabelInfoColor());
                    DmtTextView dmtTextView8 = this.LIZJ;
                    if (dmtTextView8 != null) {
                        dmtTextView8.setTextColor(iLIZJ);
                    }
                }
            }
        }
    }

    @Override // X.C1DY5
    public final boolean LJJLIIIJ(Aweme aweme, boolean z) {
        int i;
        C1DXT c1dxtLIZ;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ViewUtils.LJIILIIL(this.LIZJ, 8);
        if (!z) {
            C1DYI c1dyi = this.LIZIZ;
            if (c1dyi != null && (c1dxtLIZ = C1DXD.LIZ(c1dyi)) != null && c1dxtLIZ.LJIIIZ) {
                i = 1000;
            } else {
                i = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
            }
            LIZLLL(C21621719cq.LJFF(i, aweme));
        }
        LIZJ(12, this.LIZJ);
        return isVisible();
    }

    @Override // X.C1DY5
    public final boolean LJJLIIIJILLIZJL(boolean z, boolean z2, Aweme aweme, int i, C1DXQ awemeViewHolder) {
        int i2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(awemeViewHolder, "awemeViewHolder");
        ViewUtils.LJIILIIL(this.LIZJ, 8);
        if (i == 0 && !z) {
            if (z2) {
                i2 = 1000;
            } else {
                i2 = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
            }
            LIZLLL(C21621719cq.LJFF(i2, aweme));
        }
        LIZJ(12, this.LIZJ);
        return isVisible();
    }
}
