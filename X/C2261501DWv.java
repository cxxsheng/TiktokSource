package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.experiment.HolderCornerConfig;
import com.ss.android.ugc.aweme.experiment.ProfileAwemeHolderCornerAbilityExperiment;
import com.ss.android.ugc.aweme.experiment.ProfileAwemeHolderCornerVisibleExperiment;
import com.ss.android.ugc.aweme.experiment.ProfileHolderMethodCostOptExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.PostUnreadNoticeInfo;
import com.ss.android.ugc.aweme.profile.tab.adapter.awemelist.lefttop.LeftTopLabelType;
import com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.setting.OtherProfileScrollOptExperiment;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1DWv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2261501DWv extends AbstractC19264310Ic {
    public ImageView LJII;
    public C1693150u3K LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public ImageView LJIIJJI;
    public C1693150u3K LJIIL;
    public TextView LJIILIIL;
    public C1693150u3K LJIILJJIL;
    public View LJIILL;
    public TextView LJIILLIIL;
    public C1693150u3K LJIIZILJ;
    public ViewGroup LJIJ;
    public C1693150u3K LJIJI;
    public boolean LJIJJ;
    public final C2261521DWx LJIJJLI = new InterfaceC21293918Es() { // from class: X.1DWx
        @Override // X.InterfaceC21293718Eq
        public final String getToken() {
            return "right_top";
        }

        @Override // X.InterfaceC21293718Eq
        public final void hide() {
            ImageView imageView = this.LIZ.LJII;
            if (imageView != null) {
                ViewExtensionsKt.makeGone(imageView);
            }
        }

        @Override // X.InterfaceC21293718Eq
        public final boolean LIZ(Aweme aweme) {
            Aweme aweme2 = aweme;
            Intrinsics.checkNotNullParameter(aweme2, "aweme");
            this.LIZ.LJJIII(aweme2);
            ImageView imageView = this.LIZ.LJII;
            if (imageView != null && imageView.getVisibility() == 0) {
                return true;
            }
            return false;
        }
    };
    public final C2261511DWw LJIL = new InterfaceC21293918Es() { // from class: X.1DWw
        @Override // X.InterfaceC21293718Eq
        public final String getToken() {
            return "flash_right_top";
        }

        @Override // X.InterfaceC21293718Eq
        public final void hide() {
            ImageView imageView = this.LIZ.LJIIJJI;
            if (imageView != null) {
                ViewExtensionsKt.makeGone(imageView);
            }
        }

        @Override // X.InterfaceC21293718Eq
        public final boolean LIZ(Aweme aweme) {
            Aweme aweme2 = aweme;
            Intrinsics.checkNotNullParameter(aweme2, "aweme");
            this.LIZ.LJJIFFI(aweme2);
            ImageView imageView = this.LIZ.LJIIJJI;
            if (imageView != null && imageView.getVisibility() == 0) {
                return true;
            }
            return false;
        }
    };
    public final C2261531DWy LJJ = new InterfaceC21293918Es() { // from class: X.1DWy
        @Override // X.InterfaceC21293718Eq
        public final String getToken() {
            return "live_right_top_corner";
        }

        @Override // X.InterfaceC21293718Eq
        public final void hide() {
            TextView textView = this.LIZ.LJIILIIL;
            if (textView != null) {
                ViewExtensionsKt.makeGone(textView);
            }
        }

        @Override // X.InterfaceC21293718Eq
        public final boolean LIZ(Aweme aweme) {
            Aweme aweme2 = aweme;
            Intrinsics.checkNotNullParameter(aweme2, "aweme");
            this.LIZ.LJJII(aweme2);
            TextView textView = this.LIZ.LJIILIIL;
            if (textView != null && textView.getVisibility() == 0) {
                return true;
            }
            return false;
        }
    };
    public final C1DX0 LJJI = new InterfaceC21293918Es() { // from class: X.1DX0
        @Override // X.InterfaceC21293718Eq
        public final String getToken() {
            return "star_label";
        }

        @Override // X.InterfaceC21293718Eq
        public final void hide() {
            View view = this.LIZ.LJIILL;
            if (view != null) {
                ViewExtensionsKt.makeGone(view);
            }
        }

        @Override // X.InterfaceC21293718Eq
        public final boolean LIZ(Aweme aweme) {
            Aweme aweme2 = aweme;
            Intrinsics.checkNotNullParameter(aweme2, "aweme");
            this.LIZ.LJJIIJ(aweme2);
            View view = this.LIZ.LJIILL;
            if (view != null && view.getVisibility() == 0) {
                return true;
            }
            return false;
        }
    };
    public final C2261541DWz LJJIFFI = new InterfaceC21293918Es() { // from class: X.1DWz
        @Override // X.InterfaceC21293718Eq
        public final String getToken() {
            return "video_diary_tag";
        }

        @Override // X.InterfaceC21293718Eq
        public final void hide() {
            ViewGroup viewGroup = this.LIZ.LJIJ;
            if (viewGroup != null) {
                ViewExtensionsKt.makeGone(viewGroup);
            }
        }

        @Override // X.InterfaceC21293718Eq
        public final boolean LIZ(Aweme aweme) {
            Aweme aweme2 = aweme;
            Intrinsics.checkNotNullParameter(aweme2, "aweme");
            this.LIZ.LJJIIJZLJL(aweme2);
            ViewGroup viewGroup = this.LIZ.LJIJ;
            if (viewGroup != null && viewGroup.getVisibility() == 0) {
                return true;
            }
            return false;
        }
    };

    public final void LJJ() {
        ImageView imageView;
        ImageView imageView2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ImageView imageView3;
        if (this.LJII == null) {
            C1693150u3K c1693150u3K = this.LJIIIIZZ;
            Boolean boolValueOf = null;
            ViewGroup.LayoutParams layoutParams2 = null;
            if (c1693150u3K != null) {
                imageView = (ImageView) c1693150u3K.LIZ(R.id.lkw);
            } else {
                imageView = null;
            }
            this.LJII = imageView;
            if (ProfileAwemeHolderCornerVisibleExperiment.LIZ() && (imageView3 = this.LJII) != null) {
                imageView3.setVisibility(8);
            }
            if (this.LJIIIZ) {
                ImageView imageView4 = this.LJII;
                if (imageView4 != null) {
                    layoutParams2 = imageView4.getLayoutParams();
                }
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    float f = 6;
                    marginLayoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    marginLayoutParams2.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    ProfileLargeFontModeUtil profileLargeFontModeUtil = ProfileLargeFontModeUtil.LIZ;
                    profileLargeFontModeUtil.getClass();
                    marginLayoutParams2.width = ProfileLargeFontModeUtil.LJIIZILJ(16);
                    profileLargeFontModeUtil.getClass();
                    marginLayoutParams2.height = ProfileLargeFontModeUtil.LJIIZILJ(16);
                    ImageView imageView5 = this.LJII;
                    if (imageView5 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView5, marginLayoutParams2);
                        return;
                    }
                    return;
                }
                return;
            }
            C1DXT c1dxtLIZ = C1DXD.LIZ(this);
            if (c1dxtLIZ != null) {
                boolValueOf = Boolean.valueOf(c1dxtLIZ.LJJIFFI());
            }
            if (!C098S.LIZIZ(boolValueOf) || (imageView2 = this.LJII) == null) {
                return;
            }
            if (ViewUtils.LJI(imageView2)) {
                ProfileLargeFontModeUtil.LIZ.getClass();
                if (ProfileLargeFontModeUtil.LJIJI() > 1.0f && (layoutParams = imageView2.getLayoutParams()) != null) {
                    Context context = imageView2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    int iLIZ = C0ZPC.LIZ(context, 23);
                    layoutParams.width = iLIZ;
                    layoutParams.height = iLIZ;
                }
            }
            ViewGroup.LayoutParams layoutParams3 = imageView2.getLayoutParams();
            if (!(layoutParams3 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) == null) {
                return;
            }
            float f2 = 8;
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, marginLayoutParams);
        }
    }

    public static boolean LJJI(View view) {
        if (view != null && view.getVisibility() != 8) {
            return false;
        }
        return true;
    }

    public final void LJJIFFI(Aweme aweme) {
        ImageView imageView;
        ImageView imageView2;
        ViewUtils.LJIILIIL(this.LJIIJJI, 8);
        if (aweme.isMeteor()) {
            if (this.LJIIJJI == null) {
                C1693150u3K c1693150u3K = this.LJIIL;
                if (c1693150u3K != null) {
                    imageView = (ImageView) c1693150u3K.LIZ(R.id.i_m_res_0x7f0a3f43);
                } else {
                    imageView = null;
                }
                this.LJIIJJI = imageView;
                if (ProfileAwemeHolderCornerVisibleExperiment.LIZ() && (imageView2 = this.LJIIJJI) != null) {
                    imageView2.setVisibility(8);
                }
            }
            ImageView imageView3 = this.LJIIJJI;
            if (imageView3 != null) {
                imageView3.setVisibility(0);
            }
            ImageView imageView4 = this.LJIIJJI;
            if (imageView4 != null) {
                imageView4.setImageResource(R.drawable.__res_0x7f084fbf);
            }
        }
    }

    public final void LJJII(Aweme aweme) {
        boolean z;
        TextView textView;
        TextView textView2;
        C1DXT c1dxtLIZ = C1DXD.LIZ(this);
        if (c1dxtLIZ != null && !c1dxtLIZ.LJJIIZI(aweme)) {
            z = true;
        } else {
            z = false;
        }
        ViewUtils.LJIILIIL(this.LJIILIIL, 8);
        if (!z || !aweme.isLiveReplay() || !TextUtils.isEmpty(aweme.getStarRecommendTag())) {
            return;
        }
        if (this.LJIILIIL == null) {
            C1693150u3K c1693150u3K = this.LJIILJJIL;
            if (c1693150u3K != null) {
                textView = (TextView) c1693150u3K.LIZ(R.id.zym);
            } else {
                textView = null;
            }
            this.LJIILIIL = textView;
            if (ProfileAwemeHolderCornerVisibleExperiment.LIZ() && (textView2 = this.LJIILIIL) != null) {
                textView2.setVisibility(8);
            }
        }
        TextView textView3 = this.LJIILIIL;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
        TextView textView4 = this.LJIILIIL;
        if (textView4 != null) {
            textView4.setText(R.string.__res_0x7f110ad3);
        }
    }

    public final void LJJIIJ(Aweme aweme) {
        C1DYI c1dyi;
        View viewLIZ;
        View view;
        String starRecommendTag = aweme.getStarRecommendTag();
        if (!TextUtils.isEmpty(starRecommendTag) && (c1dyi = (C1DYI) LJIIIIZZ(C1DYI.class)) != null) {
            C1DY5 c1dy5 = (C1DY5) ((LinkedHashMap) c1dyi.LJII).get(LeftTopLabelType.HOT_SPOT);
            if (c1dy5 != null && c1dy5.isVisible()) {
                return;
            }
            if (this.LJIILL == null) {
                C1693150u3K c1693150u3K = this.LJIIZILJ;
                TextView textView = null;
                if (c1693150u3K != null) {
                    viewLIZ = c1693150u3K.LIZ(R.id.yxv);
                } else {
                    viewLIZ = null;
                }
                this.LJIILL = viewLIZ;
                C1693150u3K c1693150u3K2 = this.LJIIZILJ;
                if (c1693150u3K2 != null) {
                    textView = (TextView) c1693150u3K2.LIZ(R.id.yxx);
                }
                this.LJIILLIIL = textView;
                if (ProfileAwemeHolderCornerVisibleExperiment.LIZ() && (view = this.LJIILL) != null) {
                    view.setVisibility(8);
                }
            }
            View view2 = this.LJIILL;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            TextView textView2 = this.LJIILLIIL;
            if (textView2 == null) {
                return;
            }
            textView2.setText(starRecommendTag);
        }
    }

    public final void LJJIIJZLJL(Aweme aweme) {
        ViewGroup viewGroup;
        if (aweme.getVideoDiaryInfo() != null && LJJI(this.LJII) && LJJI(this.LJIIJJI) && LJJI(this.LJIILIIL) && LJJI(this.LJIILL)) {
            if (ProfileHolderMethodCostOptExp.LIZ() && this.LJIJ == null) {
                C1693150u3K c1693150u3K = this.LJIJI;
                if (c1693150u3K != null) {
                    viewGroup = (ViewGroup) c1693150u3K.LIZ(R.id._4et_res_0x7f0ac56a);
                } else {
                    viewGroup = null;
                }
                this.LJIJ = viewGroup;
            }
            ViewUtils.LJIILIIL(this.LJIJ, 0);
            return;
        }
        ViewUtils.LJIILIIL(this.LJIJ, 8);
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, kotlin.Unit] */
    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        PostUnreadNoticeInfo postUnreadNoticeInfo;
        ProfileAwemeHolder profileAwemeHolder;
        C1DX3 c1dx3;
        Integer unreadDiggCount;
        Integer unreadCommentCount;
        C19264210Ib state = (C19264210Ib) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        Aweme aweme = state.LIZ;
        if (aweme != null) {
            PostUnreadNoticeInfo postUnreadNoticeInfo2 = aweme.postUnreadNoticeInfo;
            if ((postUnreadNoticeInfo2 != null && (unreadCommentCount = postUnreadNoticeInfo2.getUnreadCommentCount()) != null && unreadCommentCount.intValue() > 0) || ((postUnreadNoticeInfo = aweme.postUnreadNoticeInfo) != null && (unreadDiggCount = postUnreadNoticeInfo.getUnreadDiggCount()) != null && unreadDiggCount.intValue() > 0)) {
                ImageView imageView = this.LJII;
                if (imageView != null) {
                    ViewExtensionsKt.makeGone(imageView);
                }
                ImageView imageView2 = this.LJIIJJI;
                if (imageView2 != null) {
                    ViewExtensionsKt.makeGone(imageView2);
                }
                TextView textView = this.LJIILIIL;
                if (textView != null) {
                    ViewExtensionsKt.makeGone(textView);
                }
                View view = this.LJIILL;
                if (view != null) {
                    ViewExtensionsKt.makeGone(view);
                }
                ViewGroup viewGroup = this.LJIJ;
                if (viewGroup != null) {
                    ViewExtensionsKt.makeGone(viewGroup);
                    return;
                }
                return;
            }
            if (((HolderCornerConfig) ProfileAwemeHolderCornerAbilityExperiment.LIZIZ.getValue()).getRightTopEnabled()) {
                Intrinsics.checkNotNullParameter(this, "<this>");
                RecyclerView.ViewHolder viewHolderLJIIJJI = LJIIJJI();
                if ((viewHolderLJIIJJI instanceof ProfileAwemeHolder) && (profileAwemeHolder = (ProfileAwemeHolder) viewHolderLJIIJJI) != null && (c1dx3 = profileAwemeHolder.c) != null) {
                    c1dx3.LIZ(this.LJIJJLI);
                    c1dx3.LIZ(this.LJIL);
                    c1dx3.LIZ(this.LJJ);
                    c1dx3.LIZ(this.LJJI);
                    if (OtherProfileScrollOptExperiment.isOptOpened) {
                        CallScope callScope = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope.getHasMatched()) {
                            callScope.getCallResult().value = Unit.INSTANCE;
                        }
                        callScope.getCallResult();
                        return;
                    }
                    c1dx3.LIZ(this.LJJIFFI);
                    return;
                }
            }
            LJJIII(aweme);
            LJJIFFI(aweme);
            LJJII(aweme);
            LJJIIJ(aweme);
            if (OtherProfileScrollOptExperiment.isOptOpened) {
                CallScope callScope2 = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope2.getHasMatched()) {
                    callScope2.getCallResult().value = Unit.INSTANCE;
                }
                callScope2.getCallResult();
                return;
            }
            LJJIIJZLJL(aweme);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIII(com.ss.android.ugc.aweme.feed.model.Aweme r10) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2261501DWv.LJJIII(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        ViewGroup viewGroup;
        ViewStub viewStub;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lkx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIIIIZZ = new C1693150u3K((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i_n_res_0x7f0a3f44);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJIIL = new C1693150u3K((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zyo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJIILJJIL = new C1693150u3K((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yxw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJIIZILJ = new C1693150u3K((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        if (ProfileHolderMethodCostOptExp.LIZ() && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4eu_res_0x7f0ac56b)) != null) {
            this.LJIJI = new C1693150u3K(viewStub);
        } else {
            this.LJIJ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4et_res_0x7f0ac56a);
        }
        if (ProfileAwemeHolderCornerVisibleExperiment.LIZ() && (viewGroup = this.LJIJ) != null) {
            viewGroup.setVisibility(8);
        }
    }
}
