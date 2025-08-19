package X;

import Y.ACListenerS6S0400000_9;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.uikit.animator.CubicBezierInterpolator;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.IconText;
import com.ss.android.ugc.aweme.discover.model.LabelAnimation;
import com.ss.android.ugc.aweme.discover.model.ProductRecommendInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.Segment;
import com.ss.android.ugc.aweme.discover.model.ShopInfo;
import com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent;
import com.ss.android.ugc.aweme.search.mob.MainPictureFindSimilarEntranceClick;
import com.ss.android.ugc.aweme.search.mob.MainPictureFindSimilarEntranceShow;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0X68, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X68 {
    public static final C0X68 LIZ = new C0X68();

    public static String LIZJ(IconText iconText) {
        List<Segment> segments;
        String words;
        if (iconText == null || (segments = iconText.getSegments()) == null || !(!segments.isEmpty()) || (words = segments.get(0).getWords()) == null) {
            return "";
        }
        return words;
    }

    public static String LIZLLL(IconText iconText) {
        List<Segment> segments;
        String argb;
        if (iconText == null || (segments = iconText.getSegments()) == null || !(!segments.isEmpty()) || (argb = segments.get(0).getArgb()) == null) {
            return "#FFFFFF";
        }
        return argb;
    }

    public static boolean LIZIZ(SearchAggregateCommodity searchAggregateCommodity) {
        Commodity commodity;
        ProductRecommendInfo recommendInfo;
        ShopInfo shopInfo;
        ProductRecommendInfo recommendInfo2;
        if (searchAggregateCommodity == null) {
            return false;
        }
        Commodity commodity2 = searchAggregateCommodity.getCommodity();
        if ((commodity2 == null || (recommendInfo2 = commodity2.getRecommendInfo()) == null || recommendInfo2.getComparePriceInfo() == null) && ((commodity = searchAggregateCommodity.getCommodity()) == null || (recommendInfo = commodity.getRecommendInfo()) == null || (shopInfo = recommendInfo.getShopInfo()) == null || shopInfo.getJumpType() != 2)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0108 A[Catch: Exception -> 0x010d, TRY_LEAVE, TryCatch #0 {Exception -> 0x010d, blocks: (B:55:0x00f9, B:57:0x00ff, B:58:0x0108), top: B:129:0x00f9 }] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.view.View LIZ(final com.ss.android.ugc.aweme.discover.model.TagLabel r15, final android.view.ViewGroup r16, final kotlin.jvm.functions.Function1 r17, final com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r18) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 779
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0X68.LIZ(com.ss.android.ugc.aweme.discover.model.TagLabel, android.view.ViewGroup, kotlin.jvm.functions.Function1, com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity):android.view.View");
    }

    public static void LJFF(View view, String type, Function1 function1, JSONObject jSONObject, SearchAggregateCommodity searchAggregateCommodity) {
        String strOptString;
        String str;
        MainPictureFindSimilarEntranceShow mainPictureFindSimilarEntranceShow = new MainPictureFindSimilarEntranceShow();
        if (function1 != null) {
            function1.invoke(mainPictureFindSimilarEntranceShow);
        }
        Intrinsics.checkNotNullParameter(type, "type");
        mainPictureFindSimilarEntranceShow.LJJI("entrance_type", type);
        Intrinsics.checkNotNull(mainPictureFindSimilarEntranceShow, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.MainPictureFindSimilarEvent");
        LIZ.getClass();
        if (LIZIZ(searchAggregateCommodity)) {
            mainPictureFindSimilarEntranceShow.LJZI(ProfileManager.VERSION);
        } else {
            mainPictureFindSimilarEntranceShow.LJZI("0");
        }
        if (jSONObject == null || (strOptString = jSONObject.optString("pitaya_trace_id")) == null) {
            strOptString = "";
        }
        mainPictureFindSimilarEntranceShow.LJJI("pitaya_trace_id", strOptString);
        Intrinsics.checkNotNull(mainPictureFindSimilarEntranceShow, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.MainPictureFindSimilarEvent");
        mainPictureFindSimilarEntranceShow.LJZL(String.valueOf(jSONObject));
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        if (Intrinsics.areEqual(type, "icon")) {
            str = "c6098.d51368";
        } else {
            str = "c6098.d301949";
        }
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        for (Map.Entry<String, Object> entry : btmSDK.createReportParams(str, pageFinderVia).entrySet()) {
            if (entry.getValue() != null) {
                mainPictureFindSimilarEntranceShow.LJJI(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        mainPictureFindSimilarEntranceShow.post();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, android.view.View] */
    public static void LJI(final LabelAnimation labelAnimation, final ViewGroup viewGroup, final List list, final Function1 function1, final JSONObject jSONObject, final SearchAggregateCommodity searchAggregateCommodity) {
        Intrinsics.checkNotNullParameter(labelAnimation, "labelAnimation");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ?? r2 = (View) it.next();
                if (Intrinsics.areEqual(r2.getTag(), "find_similar_icon")) {
                    objectRef.element = r2;
                }
                if (Intrinsics.areEqual(r2.getTag(), "find_similar_label")) {
                    objectRef2.element = r2;
                }
            }
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0Woh
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r10v1, types: [android.view.View] */
            /* JADX WARN: Type inference failed for: r11v1 */
            /* JADX WARN: Type inference failed for: r11v2, types: [T] */
            /* JADX WARN: Type inference failed for: r11v4 */
            /* JADX WARN: Type inference failed for: r11v6 */
            /* JADX WARN: Type inference failed for: r11v7 */
            /* JADX WARN: Type inference failed for: r14v0, types: [android.view.ViewGroup, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
            /* JADX WARN: Type inference failed for: r8v2, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
            /* JADX WARN: Type inference failed for: r9v1, types: [android.view.View] */
            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                List<View> list2;
                Long duration;
                Ref.ObjectRef<View> objectRef3 = objectRef2;
                if (objectRef3.element == null) {
                    C0X68 c0x68 = C0X68.LIZ;
                    LabelAnimation labelAnimation2 = labelAnimation;
                    ?? r14 = viewGroup;
                    Function1<BaseSearchResultMobEvent<?>, Unit> function12 = function1;
                    JSONObject jSONObject2 = jSONObject;
                    c0x68.getClass();
                    String text = labelAnimation2.getText();
                    if (text != null && text.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ?? r11 = 0;
                    r11 = 0;
                    r11 = 0;
                    if (!z && (duration = labelAnimation2.getDuration()) != null && duration.longValue() > 0) {
                        ?? frameLayout = new FrameLayout(UGFileUtilsKt.getContext());
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, C23573095k.LIZLLL(24));
                        layoutParams.gravity = 8388693;
                        layoutParams.bottomMargin = C23573095k.LIZLLL(7);
                        layoutParams.leftMargin = C23573095k.LIZLLL(10);
                        layoutParams.rightMargin = C23573095k.LIZLLL(10);
                        frameLayout.setBackgroundResource(R.drawable.__res_0x7f081a72);
                        String type = labelAnimation2.getType();
                        if (type == null) {
                            type = "";
                        }
                        frameLayout.setTag(type);
                        ?? linearLayout = new LinearLayout(UGFileUtilsKt.getContext());
                        linearLayout.setGravity(17);
                        linearLayout.setOrientation(0);
                        DmtTextView dmtTextView = new DmtTextView(UGFileUtilsKt.getContext());
                        dmtTextView.setText(labelAnimation2.getText());
                        dmtTextView.setTypeface(Typeface.DEFAULT_BOLD);
                        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                        dmtTextView.setTextSize(12.0f);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, new LinearLayout.LayoutParams(-2, -2));
                        dmtTextView.setMaxLines(1);
                        dmtTextView.setGravity(17);
                        DuxImageView duxImageView = new DuxImageView(UGFileUtilsKt.getContext(), null, 6, 0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, new LinearLayout.LayoutParams(C23573095k.LIZLLL(12), C23573095k.LIZLLL(12)));
                        duxImageView.setImageResource(R.drawable.__res_0x7f0856c1);
                        linearLayout.addView(dmtTextView);
                        linearLayout.addView(duxImageView);
                        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
                        if (StringExtKt.isNotNullOrEmpty(labelAnimation2.getSchema())) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS6S0400000_9(function12, jSONObject2, r14, labelAnimation2, 2));
                        }
                        if (r14 != 0) {
                            r14.addView(frameLayout, layoutParams);
                        }
                        r11 = frameLayout;
                    }
                    objectRef3.element = r11;
                    View view = objectRef2.element;
                    if (view != null && (list2 = list) != null) {
                        list2.add(view);
                    }
                }
                C0X68 c0x682 = C0X68.LIZ;
                final LabelAnimation labelAnimation3 = labelAnimation;
                final View view2 = objectRef2.element;
                final View view3 = objectRef.element;
                Function1<BaseSearchResultMobEvent<?>, Unit> function13 = function1;
                JSONObject jSONObject3 = jSONObject;
                SearchAggregateCommodity searchAggregateCommodity2 = searchAggregateCommodity;
                c0x682.getClass();
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                CubicBezierInterpolator cubicBezierInterpolator = new CubicBezierInterpolator(0.42f, 0.0f, 1.0f, 1.0f);
                AnimationSet animationSet = new AnimationSet(true);
                animationSet.addAnimation(alphaAnimation);
                animationSet.setInterpolator(cubicBezierInterpolator);
                animationSet.setDuration(200L);
                animationSet.setRepeatCount(0);
                animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: X.0Woj
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        View view4 = view3;
                        if (view4 != null) {
                            view4.setVisibility(8);
                        }
                    }
                });
                if (view3 != null) {
                    view3.startAnimation(animationSet);
                }
                AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
                CubicBezierInterpolator cubicBezierInterpolator2 = new CubicBezierInterpolator(0.42f, 0.0f, 0.58f, 1.0f);
                AnimationSet animationSet2 = new AnimationSet(true);
                animationSet2.addAnimation(alphaAnimation2);
                animationSet2.setInterpolator(cubicBezierInterpolator2);
                animationSet2.setDuration(300L);
                animationSet2.setRepeatCount(0);
                animationSet2.setAnimationListener(new Animation.AnimationListener() { // from class: X.0Woi
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) {
                        View view4 = view2;
                        if (view4 != null) {
                            view4.setVisibility(0);
                        }
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        long jLongValue;
                        final View view4 = view2;
                        if (view4 != null) {
                            final View view5 = view3;
                            Runnable runnable = new Runnable() { // from class: X.0Wok
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    View view6 = view5;
                                    if (view6 != null) {
                                        view6.setVisibility(0);
                                    }
                                    view4.setVisibility(8);
                                }
                            };
                            Long duration2 = labelAnimation3.getDuration();
                            if (duration2 != null) {
                                jLongValue = duration2.longValue();
                            } else {
                                jLongValue = 5000;
                            }
                            TimonTransmit.android_view_View_postDelayed(view4, runnable, jLongValue);
                        }
                    }
                });
                if (view2 != null) {
                    C0X68.LJFF(view2, "label", function13, jSONObject3, searchAggregateCommodity2);
                    view2.startAnimation(animationSet2);
                }
            }
        });
    }

    public static void LJ(C0X68 c0x68, View view, String type, Function1 function1, JSONObject jSONObject, SearchAggregateCommodity searchAggregateCommodity, int i) {
        String strOptString;
        String str;
        if ((i & 4) != 0) {
            function1 = null;
        }
        if ((i & 8) != 0) {
            jSONObject = null;
        }
        if ((i & 16) != 0) {
            searchAggregateCommodity = null;
        }
        c0x68.getClass();
        MainPictureFindSimilarEntranceClick mainPictureFindSimilarEntranceClick = new MainPictureFindSimilarEntranceClick();
        if (function1 != null) {
            function1.invoke(mainPictureFindSimilarEntranceClick);
        }
        Intrinsics.checkNotNullParameter(type, "type");
        mainPictureFindSimilarEntranceClick.LJJI("entrance_type", type);
        Intrinsics.checkNotNull(mainPictureFindSimilarEntranceClick, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.MainPictureFindSimilarEvent");
        LIZ.getClass();
        if (LIZIZ(searchAggregateCommodity)) {
            mainPictureFindSimilarEntranceClick.LJZI(ProfileManager.VERSION);
        } else {
            mainPictureFindSimilarEntranceClick.LJZI("0");
        }
        if (jSONObject == null || (strOptString = jSONObject.optString("pitaya_trace_id")) == null) {
            strOptString = "";
        }
        mainPictureFindSimilarEntranceClick.LJJI("pitaya_trace_id", strOptString);
        Intrinsics.checkNotNull(mainPictureFindSimilarEntranceClick, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.MainPictureFindSimilarEvent");
        mainPictureFindSimilarEntranceClick.LJZL(String.valueOf(jSONObject));
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        if (Intrinsics.areEqual(type, "icon")) {
            str = "c6098.d51368";
        } else {
            str = "c6098.d301949";
        }
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        for (Map.Entry<String, Object> entry : btmSDK.createReportParams(str, pageFinderVia).entrySet()) {
            if (entry.getValue() != null) {
                mainPictureFindSimilarEntranceClick.LJJI(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        mainPictureFindSimilarEntranceClick.post();
    }
}
