package X;

import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBannerStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.detail.utils.BannerRenderHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import java.util.Queue;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS230S0300000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0D4a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337290D4a extends LinearLayout implements InterfaceC339800DDr {
    @Override // X.InterfaceC339800DDr
    public final void onRecycled() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C337290D4a(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.v.InflowFeedBannerView", "com_bytedance_android_shopping_feed_view_InflowFeedBannerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(PromotionProductStruct promotionProductStruct, AnchorV3Param anchorV3Param) {
        List<PromotionProductBannerStruct> banners;
        PromotionProductBannerStruct promotionProductBannerStruct;
        View viewPoll;
        C337310D4c c337310D4c;
        C337300D4b c337300D4b;
        View viewPoll2;
        LinearLayout.LayoutParams layoutParams;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        PromotionProductPrivilegesStruct privilegeInfo = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo != null && (banners = privilegeInfo.getBanners()) != null && (promotionProductBannerStruct = (PromotionProductBannerStruct) CollectionsKt___CollectionsKt.firstOrNull((List) banners)) != null) {
            Integer bannerType = promotionProductBannerStruct.getBannerType();
            View view = null;
            if (bannerType != null && bannerType.intValue() == 2) {
                HashMap<String, Queue<View>> map = C338660D9h.LIZ;
                if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                    Queue<View> queue = C338660D9h.LIZ.get(C0D3I.class.getName());
                    if (queue != null) {
                        viewPoll2 = queue.poll();
                    } else {
                        viewPoll2 = null;
                    }
                    if (!(viewPoll2 instanceof C0D3I)) {
                        viewPoll2 = null;
                    }
                    C0D3I c0d3i = (C0D3I) viewPoll2;
                    if (c0d3i == null) {
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        c0d3i = new C0D3I(context);
                    }
                    c0d3i.setVisibility(0);
                    c0d3i.b.setText(promotionProductBannerStruct.getContent());
                    ECUrlModel icon = promotionProductBannerStruct.getIcon();
                    if (icon != null) {
                        ViewGroup.LayoutParams layoutParams2 = c0d3i.a.getLayoutParams();
                        if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
                            layoutParams.width = C357840Dtj.LIZIZ(Integer.valueOf(icon.getWidth()));
                            layoutParams.height = C357840Dtj.LIZIZ(Integer.valueOf(icon.getHeight()));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0d3i.a, layoutParams);
                        }
                        ECFrescoHelper.bindImage(c0d3i.a, icon);
                    }
                    promotionProductBannerStruct.getUrl();
                    c0d3i.getClass();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0d3i, null);
                    c0d3i.c.setVisibility(8);
                    addView(c0d3i);
                    return;
                }
                throw new IllegalStateException("only main thread can touch");
            }
            if (bannerType != null) {
                if (bannerType.intValue() == 1) {
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    if (C337190D3q.LIZ()) {
                        View view2 = ShoppingAsyncCacheInflater.Companion.get(context2).getView("ec_commerce_anchor_v3_brand_layout", new ICachedAsyncInflater.ViewCreator() { // from class: X.0D4e
                            @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater.ViewCreator
                            public final View createView(Activity activity) {
                                Intrinsics.checkNotNullParameter(activity, "activity");
                                return new C337300D4b(activity);
                            }
                        });
                        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.bytedance.android.shopping.inflow.detail.widget.AnchorV3ProductBrandView");
                        c337300D4b = (C337300D4b) view2;
                    } else {
                        c337300D4b = new C337300D4b(context2);
                    }
                    c337300D4b.setPageType("half_screen");
                    c337300D4b.e = true;
                    c337300D4b.c = promotionProductStruct;
                    c337300D4b.setVisibility(0);
                    c337300D4b.b.setText(promotionProductBannerStruct.getContent());
                    BannerRenderHelper.LIZ(c337300D4b.b, promotionProductBannerStruct, false);
                    ECUrlModel icon2 = promotionProductBannerStruct.getIcon();
                    if (icon2 != null) {
                        if (ECAppInfoService.INSTANCE.fontLargeScale()) {
                            c337300D4b.a.setAdjustMode(1);
                            c337300D4b.a.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        } else {
                            c337300D4b.a.setAdjustMode(33);
                        }
                        ECFrescoHelper.bindImage(c337300D4b.a, icon2);
                        c337300D4b.a.setVisibility(0);
                    } else {
                        c337300D4b.a.setVisibility(8);
                    }
                    addView(c337300D4b);
                    return;
                }
                if (bannerType.intValue() == 133) {
                    Context context3 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    if (C337190D3q.LIZ()) {
                        View view3 = ShoppingAsyncCacheInflater.Companion.get(context3).getView("ec_douyin_flagship_banner_view", new ICachedAsyncInflater.ViewCreator() { // from class: X.0D4d
                            @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater.ViewCreator
                            public final View createView(Activity activity) {
                                Intrinsics.checkNotNullParameter(activity, "activity");
                                return new C337310D4c(activity);
                            }
                        });
                        Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type com.bytedance.android.shopping.feed.view.DouyinFlagshipBannerView");
                        c337310D4c = (C337310D4c) view3;
                    } else {
                        c337310D4c = new C337310D4c(context3);
                    }
                    c337310D4c.getClass();
                    ECFrescoHelper.bindImage(c337310D4c.a, promotionProductBannerStruct.getIcon());
                    try {
                        c337310D4c.c.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(promotionProductBannerStruct.getDrawableRightColor()));
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.f.v.dou13", "bi", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    c337310D4c.b.setText(promotionProductBannerStruct.getContent());
                    try {
                        c337310D4c.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(promotionProductBannerStruct.getTextColor()));
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.sh.f.v.dou13", "bi", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                    addView(c337310D4c);
                    return;
                }
            }
            HashMap<String, Queue<View>> map2 = C338660D9h.LIZ;
            if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                Queue<View> queue2 = C338660D9h.LIZ.get(C326650CkW.class.getName());
                if (queue2 != null) {
                    viewPoll = queue2.poll();
                } else {
                    viewPoll = null;
                }
                if (viewPoll instanceof C326650CkW) {
                    view = viewPoll;
                }
                C326650CkW c326650CkW = (C326650CkW) view;
                if (c326650CkW == null) {
                    Context context4 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    c326650CkW = new C326650CkW(context4);
                }
                C326650CkW.LIZ(c326650CkW, promotionProductBannerStruct, new ALambdaS230S0300000_7(this, promotionProductStruct, anchorV3Param, 19), true, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), false, 32);
                addView(c326650CkW);
                return;
            }
            throw new IllegalStateException("only main thread can touch");
        }
    }
}
