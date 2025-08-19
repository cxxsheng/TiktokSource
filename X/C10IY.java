package X;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.util.PostTabHolderHelper;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10IY, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10IY extends AbstractC19264310Ic {
    public DmtTextView LJII;
    public DmtTextView LJIIIIZZ;
    public DmtTextView LJIIIZ;
    public LinearLayout LJIIJ;
    public LinearLayout LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;

    /* JADX WARN: Type inference failed for: r0v22, types: [T, kotlin.Unit] */
    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        Integer numValueOf;
        ViewGroup.LayoutParams layoutParams;
        String string;
        CharSequence text;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C19264210Ib state = (C19264210Ib) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        Aweme aweme = state.LIZ;
        if (aweme != null) {
            C1DXT c1dxtLIZ = C1DXD.LIZ(this);
            Boolean boolValueOf = null;
            if (c1dxtLIZ != null) {
                numValueOf = Integer.valueOf(c1dxtLIZ.LJIIJJI);
            } else {
                numValueOf = null;
            }
            if (numValueOf != null) {
                if (numValueOf.intValue() == 0) {
                    LinearLayout linearLayout = this.LJIIJJI;
                    if (linearLayout != null) {
                        ViewExtensionsKt.LJIIIIZZ(linearLayout);
                    }
                    DmtTextView dmtTextView = this.LJIIIIZZ;
                    if (dmtTextView != null) {
                        ViewExtensionsKt.LJIIIIZZ(dmtTextView);
                    }
                    DmtTextView dmtTextView2 = this.LJII;
                    if (dmtTextView2 != null) {
                        ViewExtensionsKt.LJIIIIZZ(dmtTextView2);
                    }
                    DmtTextView dmtTextView3 = this.LJII;
                    if (dmtTextView3 != null) {
                        dmtTextView3.setPadding(dmtTextView3.getPaddingLeft(), dmtTextView3.getPaddingTop(), dmtTextView3.getPaddingRight(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                } else if (numValueOf.intValue() == 1) {
                    LinearLayout linearLayout2 = this.LJIIJJI;
                    if (linearLayout2 != null) {
                        ViewExtensionsKt.makeGone(linearLayout2);
                    }
                    DmtTextView dmtTextView4 = this.LJIIIIZZ;
                    if (dmtTextView4 != null) {
                        ViewExtensionsKt.makeGone(dmtTextView4);
                    }
                    DmtTextView dmtTextView5 = this.LJII;
                    if (dmtTextView5 != null) {
                        ViewExtensionsKt.makeGone(dmtTextView5);
                    }
                } else if (numValueOf.intValue() == 2) {
                    LinearLayout linearLayout3 = this.LJIIJJI;
                    if (linearLayout3 != null) {
                        ViewExtensionsKt.makeGone(linearLayout3);
                    }
                    DmtTextView dmtTextView6 = this.LJIIIIZZ;
                    if (dmtTextView6 != null) {
                        ViewExtensionsKt.makeGone(dmtTextView6);
                    }
                    DmtTextView dmtTextView7 = this.LJII;
                    if (dmtTextView7 != null) {
                        ViewExtensionsKt.LJIIIIZZ(dmtTextView7);
                    }
                    DmtTextView dmtTextView8 = this.LJII;
                    if (dmtTextView8 != null) {
                        dmtTextView8.setPadding(dmtTextView8.getPaddingLeft(), dmtTextView8.getPaddingTop(), dmtTextView8.getPaddingRight(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                }
            }
            LinearLayout linearLayout4 = this.LJIIJ;
            if (linearLayout4 != null) {
                layoutParams = linearLayout4.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            C1DXT c1dxtLIZ2 = C1DXD.LIZ(this);
            if (c1dxtLIZ2 != null) {
                boolValueOf = Boolean.valueOf(c1dxtLIZ2.LJJIJIIJI(aweme));
            }
            if (C098S.LIZIZ(boolValueOf)) {
                DmtTextView dmtTextView9 = this.LJIIIIZZ;
                if (dmtTextView9 != null) {
                    ViewExtensionsKt.makeGone(dmtTextView9);
                }
                DmtTextView dmtTextView10 = this.LJII;
                if (dmtTextView10 != null && ViewExtensionsKt.isVisibile(dmtTextView10)) {
                    dmtTextView10.setPadding(dmtTextView10.getPaddingLeft(), dmtTextView10.getPaddingTop(), dmtTextView10.getPaddingRight(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                LinearLayout linearLayout5 = this.LJIIJJI;
                if (linearLayout5 != null) {
                    ViewExtensionsKt.makeGone(linearLayout5);
                }
            }
            DmtTextView dmtTextView11 = this.LJII;
            if (dmtTextView11 != null && ViewExtensionsKt.isVisibile(dmtTextView11)) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    Lazy lazy = PostTabHolderHelper.LIZ;
                    PostTabHolderHelper.LJIILJJIL(dmtTextView11, state.LIZ);
                    callResult.value = Unit.INSTANCE;
                }
                callScope.getCallResult();
            }
            DmtTextView dmtTextView12 = this.LJII;
            if (dmtTextView12 == null || (text = dmtTextView12.getText()) == null || (string = text.toString()) == null) {
                string = "";
            }
            this.LJIIL = string;
            DmtTextView dmtTextView13 = this.LJIIIIZZ;
            if (dmtTextView13 != null) {
                LJIIIZ();
                dmtTextView13.setText(C207520162h.LJI(aweme.getCreateTime() * 1000));
            }
            this.LJIILIIL = C207520162h.LJFF(aweme.getCreateTime() * 1000);
            DmtTextView dmtTextView14 = this.LJIIIZ;
            if (dmtTextView14 != null) {
                ViewExtensionsKt.makeGone(dmtTextView14);
            }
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
        this.LJIIJ = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.onm);
        this.LJIIJJI = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b9a);
        DmtTextView dmtTextView = this.LJII;
        if (dmtTextView != null) {
            dmtTextView.setMaxLines(2);
        }
        DmtTextView dmtTextView2 = this.LJII;
        if (dmtTextView2 != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            dmtTextView2.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(14));
        }
        DmtTextView dmtTextView3 = this.LJIIIIZZ;
        if (dmtTextView3 != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            dmtTextView3.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(11));
        }
    }
}
