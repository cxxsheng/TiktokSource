package com.bytedance.android.ecom.arch.slice.render.widget;

import X.AccessibilityManagerAccessibilityStateChangeListenerC1897200zMR;
import X.C0XNL;
import X.C1870860yfx;
import X.C1870910yg2;
import X.C1896230zKs;
import X.InterfaceC1895800zKB;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeProvider;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.util.accessibility.SlcA11yDelegate;
import com.bytedance.android.ecom.arch.slice.render.widget.yoga.SlcYogaLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.yoga.YogaAlign;
import com.facebook.yoga.YogaFlexDirection;
import com.facebook.yoga.YogaNode;
import com.facebook.yoga.YogaUnit;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class SlcRootView extends SlcYogaLayout {
    public static final /* synthetic */ KProperty[] n;
    public final YogaNode e;
    public final View f;
    public final Lazy g;
    public final Lazy h;
    public BaseSlcViewManager<?> i;
    public YogaNode j;
    public InterfaceC1895800zKB k;
    public SlcA11yDelegate l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5352m;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcRootView.class), "tagHeight", "getTagHeight()I");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcRootView.class), "tagWidth", "getTagWidth()I");
        Reflection.property1(propertyReference1Impl2);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    private final int getTagHeight() {
        Lazy lazy = this.g;
        KProperty[] kPropertyArr = n;
        return ((Number) lazy.getValue()).intValue();
    }

    private final int getTagWidth() {
        Lazy lazy = this.h;
        KProperty[] kPropertyArr = n;
        return ((Number) lazy.getValue()).intValue();
    }

    public final void LJI() {
        YogaNode yogaNode = this.j;
        if (yogaNode != null) {
            int childCount = this.e.getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (Intrinsics.areEqual(this.e.getChildAt(i).getData(), yogaNode.getData())) {
                    this.e.removeChildAt(i);
                    return;
                }
            }
        }
    }

    @Override // android.view.View
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        BaseSlcViewManager<?> baseSlcViewManager;
        if (SliceRender.INSTANCE.getEnableCustomA11yProcess$slice_render_release()) {
            if (!this.f5352m && (baseSlcViewManager = this.i) != null) {
                SlcA11yDelegate slcA11yDelegate = this.l;
                if (slcA11yDelegate == null) {
                    this.f5352m = true;
                    slcA11yDelegate = new SlcA11yDelegate(this, baseSlcViewManager);
                    this.l = slcA11yDelegate;
                    ViewCompat.setAccessibilityDelegate(this, slcA11yDelegate);
                    this.f5352m = false;
                }
                Object provider = slcA11yDelegate.a.getProvider();
                if (!(provider instanceof AccessibilityNodeProvider)) {
                    provider = null;
                }
                AccessibilityNodeProvider accessibilityNodeProvider = (AccessibilityNodeProvider) provider;
                if (accessibilityNodeProvider != null) {
                    return accessibilityNodeProvider;
                }
                SlcDebug.assertNotPossible(null, AFLambdaS335S0000000_37.get$arr$(56));
            }
            return null;
        }
        return super.getAccessibilityNodeProvider();
    }

    public final void setCreateLayoutListener$slice_render_release(InterfaceC1895800zKB interfaceC1895800zKB) {
        this.k = interfaceC1895800zKB;
    }

    public /* synthetic */ SlcRootView(Context context) {
        this(context, null, 0);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.widget.yoga.SlcYogaLayout, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        BaseSlcViewManager<?> baseSlcViewManager = this.i;
        if (baseSlcViewManager != null && baseSlcViewManager.getTemplateContext().getActiveStyleCount$slice_render_release() > 0) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            baseSlcViewManager.dispatchTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void setRootViewManager$slice_render_release(BaseSlcViewManager<?> baseSlcViewManager) {
        boolean z;
        if (this.i == null) {
            z = true;
        } else {
            z = false;
        }
        SlcDebug.LIZ(z, null, null);
        LJI();
        this.i = baseSlcViewManager;
        this.e.addChildAt(baseSlcViewManager.f, 0);
        addView(baseSlcViewManager.getView(), 0);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.widget.yoga.SlcYogaLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.w.SlcRootView", "com_bytedance_android_ecom_arch_slice_render_widget_SlcRootView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        BaseSlcViewManager<?> baseSlcViewManager = this.i;
        if (SliceRender.INSTANCE.getEnableCustomA11yProcess$slice_render_release() && AccessibilityManagerAccessibilityStateChangeListenerC1897200zMR.LIZLLL.LIZJ(getContext()) && baseSlcViewManager != null) {
            boolean zDispatchHoverEvent = false;
            try {
                SlcA11yDelegate slcA11yDelegate = this.l;
                if (slcA11yDelegate == null) {
                    this.f5352m = true;
                    slcA11yDelegate = new SlcA11yDelegate(this, baseSlcViewManager);
                    this.l = slcA11yDelegate;
                    ViewCompat.setAccessibilityDelegate(this, slcA11yDelegate);
                    this.f5352m = false;
                }
                zDispatchHoverEvent = slcA11yDelegate.dispatchHoverEvent(motionEvent);
                return zDispatchHoverEvent;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.w.SlcRootView", "dispatchHoverEvent", "java/lang/Throwable", ProfileManager.VERSION);
                SlcDebug.ensureNotReachHere(th, null);
                return zDispatchHoverEvent;
            }
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.widget.yoga.SlcYogaLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        InterfaceC1895800zKB interfaceC1895800zKB = this.k;
        if (interfaceC1895800zKB != null) {
            interfaceC1895800zKB.onStart();
        }
        super.onMeasure(i, i2);
        InterfaceC1895800zKB interfaceC1895800zKB2 = this.k;
        if (interfaceC1895800zKB2 != null) {
            interfaceC1895800zKB2.LIZ(false);
        }
        View view = this.f;
        if (view != null) {
            view.measure(View.MeasureSpec.makeMeasureSpec(getTagWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getTagHeight(), 1073741824));
        }
    }

    public SlcRootView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        YogaNode yogaNodeLJ = C1870860yfx.LJ(this, false);
        yogaNodeLJ.setFlexDirection(YogaFlexDirection.COLUMN);
        yogaNodeLJ.setAlignItems(YogaAlign.STRETCH);
        yogaNodeLJ.setMeasureFunction(null);
        this.e = yogaNodeLJ;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, NitaOptAB.OPEN_ALL));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 128));
        setId(2022101921);
        SceneContextHookUtil.setViewInvokePoint(this, "com.bytedance.android.ecom.arch.slice.render.widget.SlcRootView.<init>()");
        this.a = yogaNodeLJ;
        SliceRender sliceRender = SliceRender.INSTANCE;
        if (!sliceRender.getEnableCustomA11yProcess$slice_render_release()) {
            setImportantForAccessibility(2);
        }
        if (sliceRender.isShowSliceIcon()) {
            TextView textView = new TextView(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(getTagHeight(), getTagWidth()));
            textView.setText("Slice");
            textView.setTextColor(-1);
            textView.setTextSize(10.0f);
            textView.setGravity(17);
            textView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF98B3"));
            textView.setIncludeFontPadding(false);
            textView.setLongClickable(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(textView, new View.OnLongClickListener() { // from class: X.0CfQ
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, ViewOnLongClickListenerC323490CfQ.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(ViewOnLongClickListenerC323490CfQ viewOnLongClickListenerC323490CfQ, View view) {
                    SlcTemplateContext templateContext;
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC323490CfQ.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.w.SlcRootView$$special$$inlined$apply$lambda$1", "com_bytedance_android_ecom_arch_slice_render_widget_SlcRootView$$special$$inlined$apply$lambda$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    BaseSlcViewManager<?> baseSlcViewManager = viewOnLongClickListenerC323490CfQ.a.i;
                    if (baseSlcViewManager != null && (templateContext = baseSlcViewManager.getTemplateContext()) != null) {
                        templateContext.openDebugPanel();
                    }
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
            textView.setAlpha(0.5f);
            textView.setImportantForAccessibility(2);
            this.f = textView;
            addView(textView);
            textView.setZ(FloatCompanionObject.INSTANCE.getMAX_VALUE());
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.widget.yoga.SlcYogaLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        YogaUnit yogaUnit;
        YogaUnit yogaUnit2;
        YogaUnit yogaUnit3;
        YogaUnit yogaUnit4;
        YogaUnit yogaUnit5;
        YogaUnit yogaUnit6;
        InterfaceC1895800zKB interfaceC1895800zKB = this.k;
        if (interfaceC1895800zKB != null) {
            interfaceC1895800zKB.onStart();
        }
        super.onLayout(z, i, i2, i3, i4);
        InterfaceC1895800zKB interfaceC1895800zKB2 = this.k;
        if (interfaceC1895800zKB2 != null) {
            interfaceC1895800zKB2.LIZ(true);
        }
        BaseSlcViewManager<?> baseSlcViewManager = this.i;
        if (baseSlcViewManager != null && !baseSlcViewManager.getTemplateContext().getRenderContext().isPreRender() && z && isAttachedToWindow() && (i3 - i == 0 || i4 - i2 == 0)) {
            boolean zIsHidden = baseSlcViewManager.isHidden();
            SlcTemplateContext templateContext = baseSlcViewManager.getTemplateContext();
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (!zIsHidden && templateContext.getBindCount$slice_render_release() != 0 && layoutParams.height != 0 && layoutParams.width != 0) {
                YogaNode yogaNode = this.e;
                C1870910yg2 width = yogaNode.getWidth();
                C1870910yg2 height = yogaNode.getHeight();
                C1870910yg2 maxWidth = yogaNode.getMaxWidth();
                C1870910yg2 maxHeight = yogaNode.getMaxHeight();
                YogaUnit yogaUnit7 = height.LIZIZ;
                YogaUnit yogaUnit8 = YogaUnit.POINT;
                if (((yogaUnit7 != yogaUnit8 && yogaUnit7 != YogaUnit.PERCENT) || height.LIZ != 0.0f) && ((((yogaUnit = width.LIZIZ) != yogaUnit8 && yogaUnit != YogaUnit.PERCENT) || width.LIZ != 0.0f) && ((((yogaUnit2 = maxHeight.LIZIZ) != yogaUnit8 && yogaUnit2 != YogaUnit.PERCENT) || maxHeight.LIZ != 0.0f) && (((yogaUnit3 = maxWidth.LIZIZ) != yogaUnit8 && yogaUnit3 != YogaUnit.PERCENT) || maxWidth.LIZ != 0.0f)))) {
                    YogaNode yogaNode2 = baseSlcViewManager.f;
                    C1870910yg2 width2 = yogaNode2.getWidth();
                    C1870910yg2 height2 = yogaNode2.getHeight();
                    C1870910yg2 maxWidth2 = yogaNode2.getMaxWidth();
                    C1870910yg2 maxHeight2 = yogaNode2.getMaxHeight();
                    YogaUnit yogaUnit9 = height2.LIZIZ;
                    if (((yogaUnit9 != yogaUnit8 && yogaUnit9 != YogaUnit.PERCENT) || height2.LIZ != 0.0f) && ((((yogaUnit4 = width2.LIZIZ) != yogaUnit8 && yogaUnit4 != YogaUnit.PERCENT) || width2.LIZ != 0.0f) && ((((yogaUnit5 = maxHeight2.LIZIZ) != yogaUnit8 && yogaUnit5 != YogaUnit.PERCENT) || maxHeight2.LIZ != 0.0f) && (((yogaUnit6 = maxWidth2.LIZIZ) != yogaUnit8 && yogaUnit6 != YogaUnit.PERCENT) || maxWidth2.LIZ != 0.0f)))) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("l:");
                        sb.append(i);
                        sb.append(",t:");
                        sb.append(i2);
                        sb.append(",r:");
                        sb.append(i3);
                        sb.append(",b:");
                        sb.append(i4);
                        sb.append(",bindCount:");
                        sb.append(templateContext.getBindCount$slice_render_release());
                        C1896230zKs.LIZ(new C1896230zKs("SIZE_INVALID", "layout_size_invalid", StringBuilderCache.release(sb), null, null, null, 56), templateContext, null, false, 6);
                    }
                }
            }
        }
        View view = this.f;
        if (view != null) {
            if (getHeight() > getTagHeight()) {
                view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            } else {
                view.layout(0, 0, 0, 0);
            }
        }
    }
}
