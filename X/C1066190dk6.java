package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.titlebar.DuxTextTitleBar;
import com.bytedance.dux.titlebar.listener.OnTitleBarClickListener;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.photodraweeview.ExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.AdsUriJumperServiceImpl;
import com.ss.android.ugc.aweme.app.IAdsUriJumperService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.feed.experiment.LongPressAdFeedbackUrlSettings;
import com.ss.android.ugc.aweme.views.RoundedFrameLayout;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dk6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1066190dk6 extends AbsFragment {
    public static final /* synthetic */ int j = 0;
    public long c;
    public Long d;
    public Long e;
    public Long f;
    public boolean g;
    public Boolean h = Boolean.FALSE;

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/ad/comment/fragment/AdCommentDetailFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AdCommentDetailFragment";
    }

    public final void uV() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (this.g) {
            return;
        }
        this.g = true;
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x__res_0x7f0a041d)) != null) {
            ExtensionsKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        View view2 = getView();
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.x__res_0x7f0a041c)) != null) {
            ExtensionsKt.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        long j2;
        Long lValueOf;
        Long lValueOf2;
        Long lValueOf3;
        RoundedFrameLayout roundedFrameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            j2 = arguments.getLong("creative_id");
        } else {
            j2 = 0;
        }
        this.c = j2;
        Bundle arguments2 = getArguments();
        Boolean boolValueOf = null;
        if (arguments2 != null) {
            lValueOf = Long.valueOf(arguments2.getLong("id"));
        } else {
            lValueOf = null;
        }
        this.d = lValueOf;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            lValueOf2 = Long.valueOf(arguments3.getLong("gid"));
        } else {
            lValueOf2 = null;
        }
        this.e = lValueOf2;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            lValueOf3 = Long.valueOf(arguments4.getLong("cid"));
        } else {
            lValueOf3 = null;
        }
        this.f = lValueOf3;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            boolValueOf = Boolean.valueOf(arguments5.getBoolean("is_from_anchor_page", false));
        }
        this.h = boolValueOf;
        final DuxTextTitleBar duxTextTitleBar = (DuxTextTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yg);
        if (duxTextTitleBar != null) {
            duxTextTitleBar.setOnTitleBarClickListener(new OnTitleBarClickListener() { // from class: X.0X5O
                @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                public final void onBackClick(View view2) {
                    FragmentActivity activity = this.a.getActivity();
                    if (activity != null) {
                        activity.onBackPressed();
                    }
                }

                @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                public final void onEndBtnClick(View view2) {
                    Lazy lazy = LongPressAdFeedbackUrlSettings.LIZ;
                    String strLIZ = CommonAdUtilsKt.LIZ((String) lazy.getValue(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", "comment_detail")));
                    if (strLIZ == null) {
                        strLIZ = (String) lazy.getValue();
                    }
                    IAdsUriJumperService iAdsUriJumperServiceLIZ = AdsUriJumperServiceImpl.LIZ();
                    Context context = duxTextTitleBar.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    iAdsUriJumperServiceLIZ.startAdRifleContainer(context, strLIZ, null);
                }
            });
            Bundle arguments6 = getArguments();
            if (arguments6 != null && arguments6.getInt("show_feedback_icon") == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                TextView endText = duxTextTitleBar.getEndText();
                Intrinsics.checkNotNullExpressionValue(endText, "getEndText(...)");
                ExtensionsKt.LIZLLL(endText);
            } else {
                TextView endText2 = duxTextTitleBar.getEndText();
                Intrinsics.checkNotNullExpressionValue(endText2, "getEndText(...)");
                ExtensionsKt.LIZIZ(endText2);
            }
        }
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(this);
        Intrinsics.checkNotNullExpressionValue(viewModelProviderOf, "of(...)");
        C1066080djv c1066080djvLIZ = C1064590dhW.LIZ(viewModelProviderOf);
        c1066080djvLIZ.d.observe(getViewLifecycleOwner(), new C507400JoN(new ALambdaS497S0200000_24(c1066080djvLIZ, this, 6)));
        c1066080djvLIZ.b.observe(getViewLifecycleOwner(), new C507400JoN(new ALambdaS497S0200000_24(c1066080djvLIZ, this, 7)));
        View view2 = getView();
        if (view2 != null && (roundedFrameLayout = (RoundedFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.yi)) != null) {
            roundedFrameLayout.setRadius(0);
            C1066140dk1 c1066140dk1 = new C1066140dk1(this, Long.valueOf(this.c), "ad_comment_list_page", this.d, this.e, this.f, Boolean.TRUE, this.h, false, 256);
            c1066140dk1.LIZIZ(roundedFrameLayout);
            TextView textView = c1066140dk1.LJIIJJI;
            if (textView != null) {
                textView.setVisibility(8);
            }
            View view3 = c1066140dk1.LJIILIIL;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            c1066140dk1.LJIIIZ = true;
            c1066140dk1.LIZLLL();
            View view4 = getView();
            if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.yj)) != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams2.topMargin = (int) UIUtils.dip2Px(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getContext(), 12.0f);
                }
            }
            View view5 = getView();
            if (view5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.rou)) != null) {
                ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    marginLayoutParams.topMargin = (int) UIUtils.dip2Px(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext(), 6.0f);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d01b3, viewGroup, false);
    }
}
