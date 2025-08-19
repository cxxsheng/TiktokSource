package X;

import android.animation.Animator;
import android.graphics.Bitmap;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.animate.MallSpCardAnimateSetting;
import com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.animate.base.AnimateUtil;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1BUg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2209871BUg {
    public final Fragment LIZ;
    public final C2209851BUe LIZIZ;

    public static boolean LIZIZ() {
        if (System.currentTimeMillis() - ECSPService.INSTANCE.getLong("feed_product_card_dislike_animate_last_time", 0L) > MallSpCardAnimateSetting.LIZ().getDislikeAnimationFrequencyTime()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1BUe] */
    public C2209871BUg(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
        this.LIZIZ = new JsEventSubscriber() { // from class: X.1BUe
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Boolean boolValueOf;
                String string;
                String string2;
                View tabView;
                XDynamic xDynamic;
                XReadableMap xReadableMapAsMap;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                FrameLayout frameLayout = null;
                if (params != null && (xDynamic = params.get("scrollParams")) != null && (xReadableMapAsMap = xDynamic.asMap()) != null) {
                    boolValueOf = Boolean.valueOf(xReadableMapAsMap.getBoolean("visible"));
                } else {
                    boolValueOf = null;
                }
                if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                    XReadableMap params2 = jsEvent.getParams();
                    if (params2 != null) {
                        string = params2.getString("schema");
                    } else {
                        string = null;
                    }
                    if (AnimateUtil.LIZ(string)) {
                        XReadableMap params3 = jsEvent.getParams();
                        if (params3 != null) {
                            string2 = params3.getString("awemeId");
                        } else {
                            string2 = null;
                        }
                        C2209871BUg c2209871BUg = this.a;
                        c2209871BUg.getClass();
                        if (Intrinsics.areEqual(C1BTA.LIZIZ.LJIJJLI("homepage_mall"), "homepage_bottom") && C2209871BUg.LIZIZ()) {
                            LynxView lynxViewLIZJ = AnimateUtil.LIZJ(string2);
                            if (lynxViewLIZJ == null) {
                                Lazy lazy = ECMallLogUtil.LIZ;
                                ECMallLogUtil.LIZIZ(C0NFT.LIZIZ, "feedCardDislike, mall bottom tab target card lynxView is null.");
                            } else {
                                View viewFindViewByName = lynxViewLIZJ.findViewByName("card_template_content");
                                if (viewFindViewByName != null) {
                                    Bitmap bitmapLIZIZ = AnimateUtil.LIZIZ(viewFindViewByName);
                                    if (bitmapLIZIZ == null) {
                                        return;
                                    }
                                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                                    if (bottomTabAbility != null) {
                                        tabView = bottomTabAbility.getTabView("homepage_mall");
                                    } else {
                                        tabView = null;
                                    }
                                    View view = c2209871BUg.LIZ.getView();
                                    if (view instanceof FrameLayout) {
                                        frameLayout = (FrameLayout) view;
                                    }
                                    c2209871BUg.LIZ(tabView, viewFindViewByName, bitmapLIZIZ, frameLayout, false);
                                    return;
                                }
                            }
                            Lazy lazy2 = ECMallLogUtil.LIZ;
                            ECMallLogUtil.LIZLLL(C0NFT.LIZIZ, "feedCardDislike, mall top tab target contentView is null.");
                            return;
                        }
                        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                        if (topTabAbility == null || !topTabAbility.tabViewCompletedShow("homepage_mall") || !C2209871BUg.LIZIZ()) {
                            return;
                        }
                        LynxView lynxViewLIZJ2 = AnimateUtil.LIZJ(string2);
                        if (lynxViewLIZJ2 == null) {
                            Lazy lazy3 = ECMallLogUtil.LIZ;
                            ECMallLogUtil.LIZIZ(C0NFT.LIZIZ, "feedCardDislike, mall top tab target card lynxView is null.");
                        } else {
                            View viewFindViewByName2 = lynxViewLIZJ2.findViewByName("card_template_content");
                            if (viewFindViewByName2 != null) {
                                Bitmap bitmapLIZIZ2 = AnimateUtil.LIZIZ(viewFindViewByName2);
                                if (bitmapLIZIZ2 == null) {
                                    return;
                                }
                                View tabView2 = topTabAbility.getTabView("homepage_mall");
                                View view2 = c2209871BUg.LIZ.getView();
                                if (view2 instanceof FrameLayout) {
                                    frameLayout = (FrameLayout) view2;
                                }
                                c2209871BUg.LIZ(tabView2, viewFindViewByName2, bitmapLIZIZ2, frameLayout, true);
                                return;
                            }
                        }
                        Lazy lazy4 = ECMallLogUtil.LIZ;
                        ECMallLogUtil.LIZLLL(C0NFT.LIZIZ, "feedCardDislike, mall top tab target contentView is null.");
                    }
                }
            }
        };
    }

    public final void LIZ(View view, View view2, final Bitmap bitmap, final FrameLayout frameLayout, boolean z) {
        FragmentActivity activity;
        float targetY;
        if (frameLayout == null || view == null || (activity = this.LIZ.getActivity()) == null) {
            return;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C0NFT.LIZIZ, "animateDislike execute.");
        ECSPService.INSTANCE.setLong("feed_product_card_dislike_animate_last_time", System.currentTimeMillis());
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr);
        int[] iArr2 = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr2);
        final C2209891BUi c2209891BUi = new C2209891BUi(activity);
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        c2209891BUi.k = bitmap;
        int i = iArr[0];
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 144, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        c2209891BUi.e = i;
        c2209891BUi.f = iRoundToInt;
        int i2 = iArr2[0];
        int i3 = iArr2[1];
        c2209891BUi.g = i2;
        c2209891BUi.h = i3;
        c2209891BUi.o = Float.valueOf(0.0f);
        c2209891BUi.l = 0;
        int width = view.getWidth();
        int height = view.getHeight();
        c2209891BUi.p = width;
        c2209891BUi.q = height;
        c2209891BUi.i = MallSpCardAnimateSetting.LIZ().getDislikeAnimationDuration();
        c2209891BUi.r = new Animator.AnimatorListener() { // from class: X.1BUo
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                final C2209871BUg c2209871BUg = this.a;
                final AbstractRunnableC2209881BUh abstractRunnableC2209881BUh = c2209891BUi;
                final FrameLayout frameLayout2 = frameLayout;
                final Bitmap bitmap2 = bitmap;
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1BUp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c2209871BUg.getClass();
                        C1022180cb7 c1022180cb7 = new C1022180cb7("homepage_mall", MallSpCardAnimateSetting.LIZ().getDislikeBubbleText(), 5);
                        c1022180cb7.LIZ(MallSpCardAnimateSetting.LIZ().getDislikeBubbleComponentId());
                        final Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("EVENT_ORIGIN_FEATURE", "TMEAI"), TuplesKt.to("source", "feed_product_card_dislike"));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_mall_try_show_bubble", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.animate.FeedProductAnimateManager", "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.animate.FeedProductAnimateManager", "showBubble", "()V", "0");
                        C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
                        if (mPFHomeTabBubbleAbility != null) {
                            mPFHomeTabBubbleAbility.Cb0(c1022180cb7, new InterfaceC1005100c9Z() { // from class: X.1BUq
                                @Override // X.InterfaceC1005100c9Z
                                public final void onDismiss() {
                                }

                                @Override // X.InterfaceC1005100c9Z
                                public final void LIZ() {
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_mall_click_bubble", mapMutableMapOf, "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.animate.FeedProductAnimateManager", "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.animate.FeedProductAnimateManager$showBubble$1", "onclick", "()V", "0");
                                }

                                @Override // X.InterfaceC1005100c9Z
                                public final void onShow() {
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_mall_did_show_bubble", mapMutableMapOf, "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.animate.FeedProductAnimateManager", "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.animate.FeedProductAnimateManager$showBubble$1", "onShow", "()V", "0");
                                }

                                @Override // X.InterfaceC1005100c9Z
                                public final void onFail(String failMessage) {
                                    Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                                    Map<String, String> map = mapMutableMapOf;
                                    map.put(MiPushCommandMessage.KEY_REASON, failMessage);
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_mall_fail_show_bubble", map, "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.animate.FeedProductAnimateManager", "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.animate.FeedProductAnimateManager$showBubble$1", "onFail", "(Ljava/lang/String;)V", "0");
                                }
                            });
                        }
                        abstractRunnableC2209881BUh.setVisibility(8);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout2, abstractRunnableC2209881BUh);
                        bitmap2.recycle();
                    }
                });
            }
        };
        c2209891BUi.setTopTab(z);
        if (c2209891BUi.getBitmap() != null) {
            c2209891BUi.w = c2209891BUi.getStartX() + (r4.getWidth() / 2.0f);
            c2209891BUi.x = c2209891BUi.getStartY() + (r4.getHeight() / 2.0f);
            c2209891BUi.y = c2209891BUi.getTargetX() + (c2209891BUi.getTargetWidth() / 2.0f);
            if (c2209891BUi.C) {
                targetY = c2209891BUi.getTargetY() + (c2209891BUi.getTargetHeight() / 2.0f);
            } else {
                targetY = c2209891BUi.getTargetY();
            }
            c2209891BUi.z = targetY;
            c2209891BUi.A = c2209891BUi.w;
            c2209891BUi.B = c2209891BUi.x;
        }
        frameLayout.addView(c2209891BUi, new FrameLayout.LayoutParams(-1, -1));
    }
}
