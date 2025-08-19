package com.bytedance.android.ec.core.widget;

import X.C0DU9;
import X.C0XNL;
import X.C301280Bkh;
import android.content.Context;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.ECLiveImageUtils;
import com.bytedance.android.ec.model.response.ECProductBottomItem;
import com.bytedance.android.ec.model.response.ECProductBottomStruct;
import com.bytedance.android.ec.model.response.ECSpannableText;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.common.util.UriUtil;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ECProductBottomView extends ConstraintLayout implements View.OnClickListener {
    public final Guideline a;
    public final ECDraweeView b;
    public final List<View> c;
    public int d;
    public final TextView e;
    public final ECAutoScaleLayout f;
    public final ECDraweeView g;
    public final Lazy h;
    public final ECDraweeView i;
    public ECProductBottomStruct j;

    private final View getAnchorPriceView() {
        return (View) this.h.getValue();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            D1(this, view);
        } else {
            OperateMonitor.onClick(view, ECProductBottomView.class.getName());
            D1(this, view);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.ECProductBottomView", "com_bytedance_android_ec_core_widget_ECProductBottomView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ECProductBottomView(Context context) {
        super(context);
        Guideline guideline = new Guideline(getContext());
        guideline.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(guideline, "com.bytedance.android.ec.core.widget.ECProductBottomView.<init>()");
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams.orientation = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(guideline, layoutParams);
        this.a = guideline;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ECDraweeView eCDraweeView = new ECDraweeView(context2, null, 0);
        eCDraweeView.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(eCDraweeView, "com.bytedance.android.ec.core.widget.ECProductBottomView.<init>()");
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(eCDraweeView.getDp(20), eCDraweeView.getDp(42));
        layoutParams2.setMargins(eCDraweeView.getDp(8), eCDraweeView.getDp(6), 0, eCDraweeView.getDp(6));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, layoutParams2);
        this.b = eCDraweeView;
        this.c = new ArrayList();
        TextView textView = new TextView(getContext());
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams3.gravity = 5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams3);
        textView.setTextSize(12.0f);
        Context context3 = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        textView.setTextColor(PluginResourcesKt.color(context3, R.color.__res_0x7f061974));
        this.e = textView;
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        ECAutoScaleLayout eCAutoScaleLayout = new ECAutoScaleLayout(context4);
        eCAutoScaleLayout.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(eCAutoScaleLayout, "com.bytedance.android.ec.core.widget.ECProductBottomView.<init>()");
        ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(0, -2);
        layoutParams4.setMargins(DimensUtilKt.getDp(16), DimensUtilKt.getDp(Double.valueOf(19.3d)), DimensUtilKt.getDp(1), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCAutoScaleLayout, layoutParams4);
        eCAutoScaleLayout.setScaleType(2);
        eCAutoScaleLayout.addView(textView);
        this.f = eCAutoScaleLayout;
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        ECDraweeView eCDraweeView2 = new ECDraweeView(context5, null, 0);
        eCDraweeView2.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(eCDraweeView2, "com.bytedance.android.ec.core.widget.ECProductBottomView.<init>()");
        ConstraintLayout.LayoutParams layoutParams5 = new ConstraintLayout.LayoutParams(eCDraweeView2.getDp(9), eCDraweeView2.getDp(9));
        layoutParams5.setMargins(0, 0, eCDraweeView2.getDp(8), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView2, layoutParams5);
        this.g = eCDraweeView2;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 2));
        Context context6 = getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        ECDraweeView eCDraweeView3 = new ECDraweeView(context6, null, 0);
        eCDraweeView3.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(eCDraweeView3, "com.bytedance.android.ec.core.widget.ECProductBottomView.<init>()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView3, new ConstraintLayout.LayoutParams(-1, -1));
        this.i = eCDraweeView3;
        addView(eCDraweeView3);
        addView(guideline);
        addView(eCDraweeView);
        addView(eCAutoScaleLayout);
        addView(eCDraweeView2);
    }

    public static void D1(ECProductBottomView eCProductBottomView, View v) {
        Function2<View, Integer, Unit> clickListener;
        eCProductBottomView.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        ECProductBottomStruct eCProductBottomStruct = eCProductBottomView.j;
        if (eCProductBottomStruct != null && (clickListener = eCProductBottomStruct.getClickListener()) != null) {
            int i = eCProductBottomView.d;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i3 >= i) {
                    break;
                }
                if (Intrinsics.areEqual(((ArrayList) eCProductBottomView.c).get(i3), v)) {
                    i2 = i3 + 1;
                    break;
                }
                i3++;
            }
            clickListener.invoke(v, Integer.valueOf(i2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + eCProductBottomView.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.ECProductBottomView", "com_bytedance_android_ec_core_widget_ECProductBottomView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ECProductBottomView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Guideline guideline = new Guideline(getContext());
        guideline.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(guideline, "com.bytedance.android.ec.core.widget.ECProductBottomView.<init>()");
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams.orientation = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(guideline, layoutParams);
        this.a = guideline;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ECDraweeView eCDraweeView = new ECDraweeView(context2, null, 0);
        eCDraweeView.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(eCDraweeView, "com.bytedance.android.ec.core.widget.ECProductBottomView.<init>()");
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(eCDraweeView.getDp(20), eCDraweeView.getDp(42));
        layoutParams2.setMargins(eCDraweeView.getDp(8), eCDraweeView.getDp(6), 0, eCDraweeView.getDp(6));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, layoutParams2);
        this.b = eCDraweeView;
        this.c = new ArrayList();
        TextView textView = new TextView(getContext());
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams3.gravity = 5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams3);
        textView.setTextSize(12.0f);
        Context context3 = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        textView.setTextColor(PluginResourcesKt.color(context3, R.color.__res_0x7f061974));
        this.e = textView;
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        ECAutoScaleLayout eCAutoScaleLayout = new ECAutoScaleLayout(context4);
        eCAutoScaleLayout.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(eCAutoScaleLayout, "com.bytedance.android.ec.core.widget.ECProductBottomView.<init>()");
        ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(0, -2);
        layoutParams4.setMargins(DimensUtilKt.getDp(16), DimensUtilKt.getDp(Double.valueOf(19.3d)), DimensUtilKt.getDp(1), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCAutoScaleLayout, layoutParams4);
        eCAutoScaleLayout.setScaleType(2);
        eCAutoScaleLayout.addView(textView);
        this.f = eCAutoScaleLayout;
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        ECDraweeView eCDraweeView2 = new ECDraweeView(context5, null, 0);
        eCDraweeView2.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(eCDraweeView2, "com.bytedance.android.ec.core.widget.ECProductBottomView.<init>()");
        ConstraintLayout.LayoutParams layoutParams5 = new ConstraintLayout.LayoutParams(eCDraweeView2.getDp(9), eCDraweeView2.getDp(9));
        layoutParams5.setMargins(0, 0, eCDraweeView2.getDp(8), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView2, layoutParams5);
        this.g = eCDraweeView2;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 2));
        Context context6 = getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        ECDraweeView eCDraweeView3 = new ECDraweeView(context6, null, 0);
        eCDraweeView3.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(eCDraweeView3, "com.bytedance.android.ec.core.widget.ECProductBottomView.<init>()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView3, new ConstraintLayout.LayoutParams(-1, -1));
        this.i = eCDraweeView3;
        addView(eCDraweeView3);
        addView(guideline);
        addView(eCDraweeView);
        addView(eCAutoScaleLayout);
        addView(eCDraweeView2);
    }

    public final void bindData(ECProductBottomStruct data, int i) {
        int dp;
        int dp2;
        int dp3;
        int dp4;
        int dp5;
        int dp6;
        int dp7;
        boolean z;
        Intrinsics.checkNotNullParameter(data, "data");
        this.j = data;
        if (i == 1) {
            dp = DimensUtilKt.getDp(48);
            dp2 = DimensUtilKt.getDp(6);
            dp3 = DimensUtilKt.getDp(6);
            dp4 = DimensUtilKt.getDp(6);
            dp5 = DimensUtilKt.getDp(6);
            dp6 = DimensUtilKt.getDp(6);
            dp7 = DimensUtilKt.getDp(48);
            z = true;
            getAnchorPriceView().setVisibility(0);
            this.f.setVisibility(8);
            this.g.setVisibility(8);
            ((com.bytedance.android.ec.core.widget.price.PriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getAnchorPriceView(), R.id.u9_)).updatePrice(new ALambdaS890S0100000_6(data, 4));
            ((com.bytedance.android.ec.core.widget.price.PriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getAnchorPriceView(), R.id.u_e_res_0x7f0a8b3c)).updatePrice(new ALambdaS890S0100000_6(data, 5));
            C301280Bkh.LIZ(this.b, data.getLeftIcon(), data.getLeftRes());
            C301280Bkh.LIZ(this.i, data.getBackground(), data.getBackgroundRes());
            if (getAnchorPriceView().getParent() == null) {
                addView(getAnchorPriceView());
            }
        } else {
            dp = DimensUtilKt.getDp(42);
            dp2 = DimensUtilKt.getDp(8);
            dp3 = DimensUtilKt.getDp(6);
            dp4 = DimensUtilKt.getDp(6);
            dp5 = DimensUtilKt.getDp(6);
            dp6 = DimensUtilKt.getDp(6);
            dp7 = DimensUtilKt.getDp(42);
            z = false;
            getAnchorPriceView().setVisibility(8);
            this.f.setVisibility(0);
            this.g.setVisibility(0);
            C301280Bkh.LIZ(this.g, data.getRightIcon(), data.getRightRes());
            TextView textView = this.e;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            List<ECSpannableText> poi = data.getPoi();
            if (poi != null) {
                for (ECSpannableText eCSpannableText : poi) {
                    String text = eCSpannableText.getText();
                    ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
                    String color = eCSpannableText.getColor();
                    eCColorUtils.getClass();
                    Integer numLIZIZ = ECColorUtils.LIZIZ(color);
                    if (text != null && numLIZIZ != null) {
                        int iIntValue = numLIZIZ.intValue();
                        int length = spannableStringBuilder.length();
                        spannableStringBuilder.append((CharSequence) text);
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(iIntValue), length, spannableStringBuilder.length(), 33);
                    }
                }
            }
            textView.setText(spannableStringBuilder);
            C301280Bkh.LIZ(this.b, data.getLeftIcon(), data.getLeftRes());
            if (data.getArrowRes() != null) {
                this.i.getRoundingParams().setCornersRadius(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                this.i.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                Rect backgroundMargin = data.getBackgroundMargin();
                if (backgroundMargin != null) {
                    C0DU9.LJ(this.i, false, DimensUtilKt.getDp(Integer.valueOf(backgroundMargin.left)), DimensUtilKt.getDp(Integer.valueOf(backgroundMargin.top)), DimensUtilKt.getDp(Integer.valueOf(backgroundMargin.right)), DimensUtilKt.getDp(Integer.valueOf(backgroundMargin.bottom)));
                }
                Integer backgroundRes = data.getBackgroundRes();
                if (backgroundRes != null) {
                    ImageHelper.LJ(this.i, UriUtil.getUriForResourceId(backgroundRes.intValue()).toString(), null, null, null, 120);
                    backgroundRes.intValue();
                } else {
                    C301280Bkh.LIZ(this.i, data.getBackground(), null);
                }
            } else {
                C301280Bkh.LIZ(this.i, data.getBackground(), data.getBackgroundRes());
            }
        }
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.height = dp7;
        marginLayoutParams.setMargins(DimensUtilKt.getDp(8), dp5, 0, dp6);
        List<ECProductBottomItem> items = data.getItems();
        if (items != null) {
            int i2 = 0;
            for (Object obj : items) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ECProductBottomItem eCProductBottomItem = (ECProductBottomItem) obj;
                if (i2 >= ((ArrayList) this.c).size()) {
                    View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3461, (ViewGroup) null);
                    viewInflate.setId(ViewCompat.generateViewId());
                    SceneContextHookUtil.setViewInvokePoint(viewInflate, "com.bytedance.android.ec.core.widget.ECProductBottomView.bindData()");
                    ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(dp, dp);
                    layoutParams2.setMargins(dp2, dp3, 0, dp4);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, layoutParams2);
                    this.d++;
                    List<View> list = this.c;
                    Intrinsics.checkNotNull(viewInflate);
                    ((ArrayList) list).add(viewInflate);
                    addView(viewInflate);
                }
                int i4 = this.d;
                if (i2 >= i4) {
                    this.d = i4 + 1;
                    ((View) ((ArrayList) this.c).get(i2)).setVisibility(0);
                }
                ECLiveImageUtils.loadPromotionSmallImage((SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) ((ArrayList) this.c).get(i2), R.id.ndz), eCProductBottomItem.getCoverUrl());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) ((ArrayList) this.c).get(i2), this);
                if (z) {
                    View view = (View) ((ArrayList) this.c).get(i2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i5d).setVisibility(0);
                    ((com.bytedance.android.ec.core.widget.price.PriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u_h_res_0x7f0a8b3f)).updatePrice(new ALambdaS890S0100000_6(eCProductBottomItem, 6));
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) ((ArrayList) this.c).get(i2), R.id.i5d).setVisibility(8);
                }
                i2 = i3;
            }
        }
        List<ECProductBottomItem> items2 = data.getItems();
        if (items2 == null) {
            items2 = CollectionsKt__CollectionsKt.emptyList();
        }
        if (this.d > items2.size()) {
            int i5 = this.d;
            for (int size = items2.size(); size < i5; size++) {
                this.d--;
                ((View) ((ArrayList) this.c).get(size)).setVisibility(8);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, this);
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this);
        constraintSet.connect(this.a.getId(), 3, 0, 3);
        constraintSet.connect(this.i.getId(), 6, 0, 6);
        constraintSet.connect(this.i.getId(), 3, 0, 3);
        constraintSet.connect(this.b.getId(), 6, 0, 6);
        constraintSet.connect(this.b.getId(), 3, this.a.getId(), 4);
        int id = this.b.getId();
        int i6 = this.d;
        int i7 = 0;
        while (i7 < i6) {
            int id2 = ((View) ((ArrayList) this.c).get(i7)).getId();
            constraintSet.connect(id2, 6, id, 7);
            constraintSet.connect(id2, 3, this.a.getId(), 4);
            constraintSet.connect(id2, 4, 0, 4);
            i7++;
            id = id2;
        }
        if (i == 1) {
            constraintSet.connect(getAnchorPriceView().getId(), 6, id, 7);
            constraintSet.connect(getAnchorPriceView().getId(), 7, 0, 7);
            constraintSet.connect(getAnchorPriceView().getId(), 3, this.a.getId(), 4);
            constraintSet.connect(getAnchorPriceView().getId(), 4, 0, 4);
        } else {
            constraintSet.connect(this.f.getId(), 6, id, 7);
            constraintSet.connect(this.f.getId(), 7, this.g.getId(), 6);
            constraintSet.connect(this.f.getId(), 3, this.a.getId(), 4);
            constraintSet.connect(this.g.getId(), 6, this.f.getId(), 7);
            constraintSet.connect(this.g.getId(), 7, 0, 7);
            constraintSet.connect(this.g.getId(), 3, this.f.getId(), 3);
            constraintSet.connect(this.g.getId(), 4, this.f.getId(), 4);
        }
        constraintSet.applyTo(this);
    }

    public ECProductBottomView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Guideline guideline = new Guideline(getContext());
        guideline.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(guideline, "com.bytedance.android.ec.core.widget.ECProductBottomView.<init>()");
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams.orientation = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(guideline, layoutParams);
        this.a = guideline;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ECDraweeView eCDraweeView = new ECDraweeView(context2, null, 0);
        eCDraweeView.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(eCDraweeView, "com.bytedance.android.ec.core.widget.ECProductBottomView.<init>()");
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(eCDraweeView.getDp(20), eCDraweeView.getDp(42));
        layoutParams2.setMargins(eCDraweeView.getDp(8), eCDraweeView.getDp(6), 0, eCDraweeView.getDp(6));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, layoutParams2);
        this.b = eCDraweeView;
        this.c = new ArrayList();
        TextView textView = new TextView(getContext());
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams3.gravity = 5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams3);
        textView.setTextSize(12.0f);
        Context context3 = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        textView.setTextColor(PluginResourcesKt.color(context3, R.color.__res_0x7f061974));
        this.e = textView;
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        ECAutoScaleLayout eCAutoScaleLayout = new ECAutoScaleLayout(context4);
        eCAutoScaleLayout.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(eCAutoScaleLayout, "com.bytedance.android.ec.core.widget.ECProductBottomView.<init>()");
        ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(0, -2);
        layoutParams4.setMargins(DimensUtilKt.getDp(16), DimensUtilKt.getDp(Double.valueOf(19.3d)), DimensUtilKt.getDp(1), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCAutoScaleLayout, layoutParams4);
        eCAutoScaleLayout.setScaleType(2);
        eCAutoScaleLayout.addView(textView);
        this.f = eCAutoScaleLayout;
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        ECDraweeView eCDraweeView2 = new ECDraweeView(context5, null, 0);
        eCDraweeView2.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(eCDraweeView2, "com.bytedance.android.ec.core.widget.ECProductBottomView.<init>()");
        ConstraintLayout.LayoutParams layoutParams5 = new ConstraintLayout.LayoutParams(eCDraweeView2.getDp(9), eCDraweeView2.getDp(9));
        layoutParams5.setMargins(0, 0, eCDraweeView2.getDp(8), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView2, layoutParams5);
        this.g = eCDraweeView2;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 2));
        Context context6 = getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        ECDraweeView eCDraweeView3 = new ECDraweeView(context6, null, 0);
        eCDraweeView3.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(eCDraweeView3, "com.bytedance.android.ec.core.widget.ECProductBottomView.<init>()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView3, new ConstraintLayout.LayoutParams(-1, -1));
        this.i = eCDraweeView3;
        addView(eCDraweeView3);
        addView(guideline);
        addView(eCDraweeView);
        addView(eCAutoScaleLayout);
        addView(eCDraweeView2);
    }
}
