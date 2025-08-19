package X;

import Y.ACListenerS2S3200000_48;
import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.TagLayout;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.DySelectAnchorAndLabelFrequencyControlExp;
import com.ss.android.ugc.aweme.feed.experiment.DailyWeeklyAndRecommendGuideTagShowConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationLabelHelper;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.tag.CommonFeedTagManager;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagContainer;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagView;
import com.ss.android.ugc.aweme.ml.video.brand.JXBrandExposeService;
import com.ss.android.ugc.aweme.ml.video.channel.brand.FeedBrandExposeVM;
import com.ss.android.ugc.aweme.ml.video.channel.brand.JXBrandExposeServiceImpl;
import com.ss.ugc.aweme.LabelCandidate;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.14FP, reason: invalid class name */
/* loaded from: classes36.dex */
public class C14FP extends C14FV {
    public final AnimatorSet LIZ;

    public C14FP() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new InterpolatorC699100RNp(0.5f, 0.0f, 0.0f, 1.0f));
        animatorSet.setDuration(500L);
        this.LIZ = animatorSet;
    }

    public static String LJIILLIIL(LabelCandidate labelCandidate) {
        Intrinsics.checkNotNullParameter(labelCandidate, "labelCandidate");
        if (Intrinsics.areEqual(labelCandidate.businessId, "weekly_recommend")) {
            return "weekly_select";
        }
        if (Intrinsics.areEqual(labelCandidate.businessId, "daily_recommend")) {
            return "daily_select";
        }
        if (Intrinsics.areEqual(labelCandidate.businessId, "select_contract_unique_video")) {
            return "exclusive_content";
        }
        return "";
    }

    public static void LJIIZILJ(CommonFeedTagManager commonFeedTagManager) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        TagLayout tagLayoutLIZJ = commonFeedTagManager.LIZJ();
        if (tagLayoutLIZJ != null) {
            ViewGroup.LayoutParams layoutParams = tagLayoutLIZJ.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.width = -2;
                marginLayoutParams.height = -2;
                marginLayoutParams.leftMargin = UnitUtils.dp2px(12.0d);
                marginLayoutParams.topMargin = UnitUtils.dp2px(0.0d);
                marginLayoutParams.bottomMargin = UnitUtils.dp2px(0.0d);
                marginLayoutParams.rightMargin = UnitUtils.dp2px(0.0d);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tagLayoutLIZJ, tagLayoutLIZJ.getLayoutParams());
        }
    }

    public static View LJIILL(CommonFeedTagManager commonFeedTagManager, String str) {
        Aweme aweme;
        String eventType;
        VideoItemParams videoItemParamsLIZIZ = commonFeedTagManager.LIZIZ();
        String strLIZIZ = null;
        if (videoItemParamsLIZIZ != null) {
            aweme = videoItemParamsLIZIZ.getAweme();
        } else {
            aweme = null;
        }
        TemplateTagView templateTagViewLIZ = commonFeedTagManager.LIZ().LIZ();
        if (templateTagViewLIZ == null) {
            return null;
        }
        VideoItemParams videoItemParamsLIZIZ2 = commonFeedTagManager.LIZIZ();
        if (videoItemParamsLIZIZ2 != null) {
            eventType = videoItemParamsLIZIZ2.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParamsLIZIZ3 = commonFeedTagManager.LIZIZ();
        if (videoItemParamsLIZIZ3 != null) {
            strLIZIZ = C1671410tUG.LIZIZ(videoItemParamsLIZIZ3);
        }
        return C2253641D2p.LIZIZ.LJJ(templateTagViewLIZ, new ACListenerS2S3200000_48(aweme, eventType, strLIZIZ, str, commonFeedTagManager, 1));
    }

    @Override // X.C14FR
    public final void LJI(CommonFeedTagManager ability, LabelCandidate labelCandidate) {
        VideoItemParams videoItemParamsLIZIZ;
        FeedBrandExposeVM feedBrandExposeVMLIZJ;
        String str;
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(labelCandidate, "labelCandidate");
        super.LJI(ability, labelCandidate);
        if (!JXBrandExposeServiceImpl.LJ().isEnable() || (videoItemParamsLIZIZ = ability.LIZIZ()) == null) {
            return;
        }
        JXBrandExposeService jXBrandExposeServiceLJ = JXBrandExposeServiceImpl.LJ();
        if (jXBrandExposeServiceLJ != null) {
            C1025120cfr feedItemFragment = videoItemParamsLIZIZ.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            feedBrandExposeVMLIZJ = jXBrandExposeServiceLJ.LIZJ(feedItemFragment);
        } else {
            feedBrandExposeVMLIZJ = null;
        }
        String eventType = videoItemParamsLIZIZ.getEventType();
        Intrinsics.checkNotNull(eventType);
        if (!StringsKt__StringsKt.contains$default((CharSequence) eventType, (CharSequence) "weekly", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) eventType, (CharSequence) "daily", false, 2, (Object) null)) {
            str = "feed";
        } else {
            str = "brand_context";
        }
        String eventType2 = videoItemParamsLIZIZ.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType2, "getEventType(...)");
        String strLJIILLIIL = LJIILLIIL(labelCandidate);
        Aweme aweme = videoItemParamsLIZIZ.getAweme();
        C1025120cfr feedItemFragment2 = videoItemParamsLIZIZ.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
        Fragment fragment = videoItemParamsLIZIZ.fragment;
        Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
        C2266471Dgg c2266471Dgg = new C2266471Dgg(eventType2, strLJIILLIIL, str, aweme, feedItemFragment2, fragment);
        if (feedBrandExposeVMLIZJ != null) {
            ability.LIZ().LIZ();
            feedBrandExposeVMLIZJ.bl1(c2266471Dgg);
        }
    }

    @Override // X.C14FR
    public final void LJFF(CommonFeedTagManager ability, LabelCandidate labelCandidate) {
        VideoItemParams videoItemParamsLIZIZ;
        Aweme aweme;
        String aid;
        VideoItemParams videoItemParamsLIZIZ2;
        TemplateTagView templateTagViewLIZ;
        FeedBrandExposeVM feedBrandExposeVMLIZJ;
        String str;
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(labelCandidate, "labelCandidate");
        super.LJFF(ability, labelCandidate);
        String eventType = null;
        if (JXBrandExposeServiceImpl.LJ().isEnable() && ability.LIZ().LIZIZ() && (videoItemParamsLIZIZ2 = ability.LIZIZ()) != null && (templateTagViewLIZ = ability.LIZ().LIZ()) != null) {
            JXBrandExposeService jXBrandExposeServiceLJ = JXBrandExposeServiceImpl.LJ();
            if (jXBrandExposeServiceLJ != null) {
                C1025120cfr feedItemFragment = videoItemParamsLIZIZ2.feedItemFragment;
                Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                feedBrandExposeVMLIZJ = jXBrandExposeServiceLJ.LIZJ(feedItemFragment);
            } else {
                feedBrandExposeVMLIZJ = null;
            }
            String eventType2 = videoItemParamsLIZIZ2.getEventType();
            Intrinsics.checkNotNull(eventType2);
            if (!StringsKt__StringsKt.contains$default((CharSequence) eventType2, (CharSequence) "weekly", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) eventType2, (CharSequence) "daily", false, 2, (Object) null)) {
                str = "feed";
            } else {
                str = "brand_context";
            }
            String eventType3 = videoItemParamsLIZIZ2.getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType3, "getEventType(...)");
            String strLJIILLIIL = LJIILLIIL(labelCandidate);
            Aweme aweme2 = videoItemParamsLIZIZ2.getAweme();
            C1025120cfr feedItemFragment2 = videoItemParamsLIZIZ2.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
            Fragment fragment = videoItemParamsLIZIZ2.fragment;
            Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
            C2266471Dgg c2266471Dgg = new C2266471Dgg(eventType3, strLJIILLIIL, str, aweme2, feedItemFragment2, fragment);
            if (feedBrandExposeVMLIZJ != null) {
                feedBrandExposeVMLIZJ.cl1(templateTagViewLIZ, c2266471Dgg);
            }
        }
        C20027913Hu c20027913Hu = DySelectAnchorAndLabelFrequencyControlExp.LIZ;
        if (DySelectAnchorAndLabelFrequencyControlExp.LIZJ(labelCandidate.businessId, null, 2)) {
            Keva keva = C20027813Ht.LIZ;
            VideoItemParams videoItemParamsLIZIZ3 = ability.LIZIZ();
            if (videoItemParamsLIZIZ3 != null) {
                eventType = videoItemParamsLIZIZ3.getEventType();
            }
            if (Intrinsics.areEqual(eventType, "homepage_hot")) {
                C20027813Ht.LIZ();
                if (C20027813Ht.LJ.size() < DySelectAnchorAndLabelFrequencyControlExp.LIZIZ().LJ() && (videoItemParamsLIZIZ = ability.LIZIZ()) != null && (aweme = videoItemParamsLIZIZ.getAweme()) != null && (aid = aweme.getAid()) != null && !C20027813Ht.LJ.contains(aid)) {
                    C20027813Ht.LIZ();
                    C20027813Ht.LIZIZ("dy_select_label_show_count");
                    C20027813Ht.LJ.add(aid);
                    Keva keva2 = C20027813Ht.LIZ;
                    keva2.storeStringSet("dy_select_processed_items", C20027813Ht.LJ);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C20027813Ht.LIZLLL = jCurrentTimeMillis;
                    keva2.storeLong("last_update_date", jCurrentTimeMillis);
                }
            }
        }
    }

    @Override // X.C14FV, X.C14FR
    public void LJII(CommonFeedTagManager ability, LabelCandidate labelCandidate) {
        Aweme aweme;
        Aweme aweme2;
        String eventType;
        View viewLJIILL;
        DuxTextView duxTextView;
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(labelCandidate, "labelCandidate");
        super.LJII(ability, labelCandidate);
        VideoItemParams videoItemParamsLIZIZ = ability.LIZIZ();
        if (DailyWeeklyAndRecommendGuideTagShowConfig.LIZ(videoItemParamsLIZIZ)) {
            if (videoItemParamsLIZIZ != null) {
                aweme = videoItemParamsLIZIZ.getAweme();
            } else {
                aweme = null;
            }
            if (RelationLabelHelper.LIZLLL(aweme)) {
                C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
                if (videoItemParamsLIZIZ != null) {
                    aweme2 = videoItemParamsLIZIZ.getAweme();
                    eventType = videoItemParamsLIZIZ.getEventType();
                } else {
                    aweme2 = null;
                    eventType = null;
                }
                if (c2253641D2p.LJIJJLI(aweme2, eventType) && (viewLJIILL = LJIILL(ability, null)) != null) {
                    TemplateTagView templateTagViewLIZ = ability.LIZ().LIZ();
                    if (templateTagViewLIZ != null) {
                        templateTagViewLIZ.addView(viewLJIILL);
                        templateTagViewLIZ.setPadding(templateTagViewLIZ.getPaddingLeft(), 0, templateTagViewLIZ.getPaddingRight(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(templateTagViewLIZ, 0);
                        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof TemplateTagContainer)) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
                        }
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C1670080tS7.LIZ(28), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams());
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setPadding(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getPaddingLeft(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getPaddingTop(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getPaddingBottom());
                            Drawable background = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBackground();
                            if (background != null) {
                                background.setAlpha(229);
                            }
                            for (View view : DitoUIUtils.INSTANCE.getChildren(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) {
                                if ((view instanceof C1894750zIU) && (duxTextView = (DuxTextView) view) != null) {
                                    duxTextView.setTextSize(13.0f);
                                }
                            }
                            List<View> children = DitoUIUtils.INSTANCE.getChildren(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : children) {
                                if (obj instanceof C1893700zGn) {
                                    arrayList.add(obj);
                                }
                            }
                            View view2 = (View) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                            if (view2 != null) {
                                float f = 18;
                                view2.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                view2.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, view2.getLayoutParams());
                            }
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(templateTagViewLIZ, R.id.h_d_res_0x7f0a3949);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(1.0f);
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C1670080tS7.LIZ(28), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams());
                        }
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(templateTagViewLIZ, R.id.i2r);
                        if (textView != null) {
                            textView.setTextSize(13.0f);
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(templateTagViewLIZ, R.id.kfb);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                            float f2 = 20;
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams());
                        }
                    }
                    LJIIZILJ(ability);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02c5  */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v9, types: [java.util.ArrayList] */
    @Override // X.C14FR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(com.ss.android.ugc.aweme.feed.tag.CommonFeedTagManager r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 738
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C14FP.LJIIIIZZ(com.ss.android.ugc.aweme.feed.tag.CommonFeedTagManager, java.lang.String):void");
    }

    @Override // X.C14FV, X.C14FR
    public boolean LJIIL(Aweme aweme, String str, LabelCandidate labelCandidate) {
        Intrinsics.checkNotNullParameter(labelCandidate, "labelCandidate");
        C20027913Hu c20027913Hu = DySelectAnchorAndLabelFrequencyControlExp.LIZ;
        String aid = null;
        if (DySelectAnchorAndLabelFrequencyControlExp.LIZLLL(labelCandidate.businessId, null, 2)) {
            Keva keva = C20027813Ht.LIZ;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            if (C20027813Ht.LIZJ(str, aid)) {
                C20027813Ht.LIZLLL(aweme, str, LJIILLIIL(labelCandidate));
                return false;
            }
        }
        return super.LJIIL(aweme, str, labelCandidate);
    }
}
