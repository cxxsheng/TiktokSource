package X;

import O.O;
import X.C0XNL;
import X.C2348521Gpj;
import android.animation.ObjectAnimator;
import android.graphics.drawable.GradientDrawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.init.YataSDK;
import com.bytedance.android.ec.yata.common.popup.IPopupConfig;
import com.bytedance.android.ec.yata.view.render.screenmanager.popup.PopupScreenManager$createPopupCard$card$1;
import com.bytedance.android.ec.yata.view.render.screenmanager.popup.event.PopupModifyHandler;
import com.bytedance.android.ec.yata.view.render.screenmanager.popup.view.MaxHeightFrameLayout;
import com.bytedance.android.ec.yata.view.render.screenmanager.popup.view.RoundFrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.1Gpj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2348521Gpj implements C1A9A {
    public static final /* synthetic */ KProperty[] LJIIZILJ;
    public final String LIZ;
    public final boolean LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public BottomSheetBehavior<?> LJIIJ;
    public ObjectAnimator LJIIJJI;
    public final Lazy LJIIL;
    public final YaTaInstance LJIILIIL;
    public final InterfaceC1830020xc5 LJIILJJIL;
    public final IPopupConfig LJIILL;
    public final InterfaceC2348551Gpm LJIILLIIL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C2348521Gpj.class), "rootView", "getRootView()Landroid/view/View;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C2348521Gpj.class), "container1", "getContainer1()Landroid/widget/FrameLayout;");
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C2348521Gpj.class), "maskView", "getMaskView()Landroid/view/View;");
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C2348521Gpj.class), "behaviorPayloadView", "getBehaviorPayloadView()Lcom/bytedance/android/ec/yata/view/render/screenmanager/popup/view/MaxHeightFrameLayout;");
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C2348521Gpj.class), "yataPositionContainer", "getYataPositionContainer()Lcom/bytedance/android/ec/yata/view/render/screenmanager/popup/view/RoundFrameLayout;");
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C2348521Gpj.class), "headView", "getHeadView()Landroid/widget/LinearLayout;");
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C2348521Gpj.class), "footerView", "getFooterView()Landroid/widget/LinearLayout;");
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C2348521Gpj.class), "bodyView", "getBodyView()Landroidx/recyclerview/widget/RecyclerView;");
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C2348521Gpj.class), "treeManager", "getTreeManager()Lcom/bytedance/android/ec/yata/view/render/tree/IRenderTreeManager;");
        Reflection.property1(propertyReference1Impl9);
        LJIIZILJ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    public final MaxHeightFrameLayout LIZIZ() {
        Lazy lazy = this.LJFF;
        KProperty[] kPropertyArr = LJIIZILJ;
        return (MaxHeightFrameLayout) lazy.getValue();
    }

    public final View LIZJ() {
        Lazy lazy = this.LJ;
        KProperty[] kPropertyArr = LJIIZILJ;
        return (View) lazy.getValue();
    }

    public final View LIZLLL() {
        Lazy lazy = this.LIZJ;
        KProperty[] kPropertyArr = LJIIZILJ;
        return (View) lazy.getValue();
    }

    public final RoundFrameLayout LJ() {
        Lazy lazy = this.LJI;
        KProperty[] kPropertyArr = LJIIZILJ;
        return (RoundFrameLayout) lazy.getValue();
    }

    @Override // X.C1A9A
    public final IPopupConfig getConfig() {
        return this.LJIILL;
    }

    @Override // X.C1A9A
    public final String getId() {
        return this.LIZ;
    }

    @Override // X.C1A9A
    public final View optView() {
        View rootView = LIZLLL();
        Intrinsics.checkExpressionValueIsNotNull(rootView, "rootView");
        return rootView;
    }

    @Override // X.C1A9A
    public final void dismiss() {
        this.LJIILLIIL.LJII(this);
        LJI(false);
        BottomSheetBehavior<?> bottomSheetBehavior = this.LJIIJ;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(5);
        }
    }

    @Override // X.C1A9A
    public final void update() {
        C2348591Gpq c2348591Gpq = (C2348591Gpq) this.LJIILL.getData();
        if (c2348591Gpq != null) {
            Lazy lazy = this.LJIIL;
            KProperty[] kPropertyArr = LJIIZILJ;
            ((InterfaceC1829970xc0) lazy.getValue()).LIZJ(c2348591Gpq.LIZ, c2348591Gpq.LIZIZ, null);
        }
        this.LJIILLIIL.LIZLLL(this);
    }

    @Override // X.C1A9A
    public final void show() {
        ViewGroup.LayoutParams layoutParams;
        int iLJJIJ;
        Object objCreateFailure;
        int iIntValue;
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        float fFloatValue4;
        Float fLIZJ;
        Integer numLIZLLL;
        int iIntValue2;
        Integer numLIZLLL2;
        this.LJIILLIIL.LJI();
        LIZ("bottom_offset", new ALambdaS877S0100000_46(this, 7));
        LIZ("height", new ALambdaS877S0100000_46(this, 8));
        LIZ("radius", new ALambdaS877S0100000_46(this, 9));
        LIZ("bg_color", new ALambdaS877S0100000_46(this, 10));
        LIZ("render_safe_area", new ALambdaS877S0100000_46(this, 11));
        LIZ("allow_close_by_touch_mask", new ALambdaS877S0100000_46(this, 12));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJ(), new View.OnClickListener() { // from class: X.04eP
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1190204eP.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1190204eP viewOnClickListenerC1190204eP, View view) {
                String simpleName;
                viewOnClickListenerC1190204eP.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1190204eP.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.e.y.v.ren.screenmanager.po.PopupCardV2$show$1", "com_bytedance_android_ec_yata_view_render_screenmanager_popup_PopupCardV2$show$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        BottomSheetBehavior<?> bottomSheetBehaviorFrom = BottomSheetBehavior.from(LIZIZ());
        Intrinsics.checkExpressionValueIsNotNull(bottomSheetBehaviorFrom, "this");
        bottomSheetBehaviorFrom.setSkipCollapsed(true);
        bottomSheetBehaviorFrom.setHideable(true);
        bottomSheetBehaviorFrom.setFitToContents(true);
        bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.1Gpk
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View view, float f) {
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onStateChanged(View view, int i) {
                if (i == 5) {
                    C2348521Gpj c2348521Gpj = this.LIZ;
                    c2348521Gpj.LJIILLIIL.LJFF(c2348521Gpj);
                } else {
                    if (i != 3) {
                        return;
                    }
                    C2348521Gpj c2348521Gpj2 = this.LIZ;
                    c2348521Gpj2.LJIILLIIL.LIZ(c2348521Gpj2);
                    Lazy lazy = this.LIZ.LJIIL;
                    KProperty[] kPropertyArr = C2348521Gpj.LJIIZILJ;
                    ((InterfaceC1829970xc0) lazy.getValue()).LJFF();
                }
            }
        });
        this.LJIIJ = bottomSheetBehaviorFrom;
        bottomSheetBehaviorFrom.setState(5);
        Lazy lazy = this.LIZLLL;
        KProperty[] kPropertyArr = LJIIZILJ;
        View view = (View) lazy.getValue();
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            layoutParams = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (marginLayoutParams != null) {
            View container1 = (View) this.LIZLLL.getValue();
            Intrinsics.checkExpressionValueIsNotNull(container1, "container1");
            Object objLIZ = this.LJIILL.LIZ("bottom_offset");
            if (objLIZ != null && (numLIZLLL2 = C02GR.LIZLLL(objLIZ)) != null) {
                iIntValue2 = numLIZLLL2.intValue();
            } else {
                iIntValue2 = 0;
            }
            marginLayoutParams.bottomMargin = iIntValue2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(container1, marginLayoutParams);
        }
        Object objLIZ2 = this.LJIILL.LIZ("height");
        if (objLIZ2 != null && (numLIZLLL = C02GR.LIZLLL(objLIZ2)) != null) {
            iLJJIJ = numLIZLLL.intValue();
        } else {
            iLJJIJ = (int) (this.LJIILIIL.LJJIJ() * 0.73f);
        }
        if (this.LIZIZ) {
            LIZIZ().setMaxHeight(iLJJIJ);
        } else {
            MaxHeightFrameLayout behaviorPayloadView = LIZIZ();
            Intrinsics.checkExpressionValueIsNotNull(behaviorPayloadView, "behaviorPayloadView");
            MaxHeightFrameLayout behaviorPayloadView2 = LIZIZ();
            Intrinsics.checkExpressionValueIsNotNull(behaviorPayloadView2, "behaviorPayloadView");
            ViewGroup.LayoutParams layoutParams2 = behaviorPayloadView2.getLayoutParams();
            if (!(layoutParams2 instanceof ViewGroup.MarginLayoutParams)) {
                layoutParams2 = null;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.height = iLJJIJ;
            } else {
                marginLayoutParams2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(behaviorPayloadView, marginLayoutParams2);
        }
        Object objLIZ3 = this.LJIILL.LIZ("radius");
        if (!(objLIZ3 instanceof List)) {
            objLIZ3 = null;
        }
        List listListOf = (List) objLIZ3;
        if (listListOf == null) {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{20, 20, 0, 0});
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
        for (Object obj : listListOf) {
            if (obj != null && (fLIZJ = C02GR.LIZJ(obj)) != null) {
                fFloatValue4 = fLIZJ.floatValue();
            } else {
                fFloatValue4 = 0.0f;
            }
            arrayList.add(Float.valueOf(fFloatValue4));
        }
        try {
            Object objLIZ4 = this.LJIILL.LIZ("bg_color");
            if (!(objLIZ4 instanceof String)) {
                objLIZ4 = null;
            }
            String str = (String) objLIZ4;
            if (str == null) {
                str = "#FFFFFF";
            }
            objCreateFailure = LJFF(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.y.v.ren.screenmanager.po.PopupCardV2", "initRadiusAndBgColor", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Integer num = (Integer) objCreateFailure;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        Float f = (Float) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
        float fFloatValue5 = 20.0f;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 20.0f;
        }
        float fLIZ = C836600Wl5.LIZ(Float.valueOf(fFloatValue));
        Float f2 = (Float) CollectionsKt___CollectionsKt.getOrNull(arrayList, 1);
        if (f2 != null) {
            fFloatValue5 = f2.floatValue();
        }
        float fLIZ2 = C836600Wl5.LIZ(Float.valueOf(fFloatValue5));
        Float f3 = (Float) CollectionsKt___CollectionsKt.getOrNull(arrayList, 2);
        if (f3 != null) {
            fFloatValue2 = f3.floatValue();
        } else {
            fFloatValue2 = 0.0f;
        }
        float fLIZ3 = C836600Wl5.LIZ(Float.valueOf(fFloatValue2));
        Float f4 = (Float) CollectionsKt___CollectionsKt.getOrNull(arrayList, 3);
        if (f4 != null) {
            fFloatValue3 = f4.floatValue();
        } else {
            fFloatValue3 = 0.0f;
        }
        float fLIZ4 = C836600Wl5.LIZ(Float.valueOf(fFloatValue3));
        RoundFrameLayout roundFrameLayoutLJ = LJ();
        if (roundFrameLayoutLJ != null) {
            roundFrameLayoutLJ.b = fLIZ;
            roundFrameLayoutLJ.c = fLIZ2;
            roundFrameLayoutLJ.d = fLIZ3;
            roundFrameLayoutLJ.e = fLIZ4;
        }
        RoundFrameLayout yataPositionContainer = LJ();
        Intrinsics.checkExpressionValueIsNotNull(yataPositionContainer, "yataPositionContainer");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(iIntValue);
        gradientDrawable.setCornerRadii(new float[]{fLIZ, fLIZ, fLIZ2, fLIZ2, fLIZ3, fLIZ3, fLIZ4, fLIZ4});
        yataPositionContainer.setBackground(gradientDrawable);
        LJ().invalidate();
        Object objLIZ5 = this.LJIILL.LIZ("render_safe_area");
        if (!(objLIZ5 instanceof Boolean)) {
            objLIZ5 = null;
        }
        Boolean bool = (Boolean) objLIZ5;
        if (bool != null && !bool.booleanValue()) {
            LJ().setPadding(0, 0, 0, 0);
        } else {
            LJ().setPadding(0, 0, 0, (int) C836600Wl5.LIZ(20));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZJ(), new View.OnClickListener() { // from class: com.bytedance.android.ec.yata.view.render.screenmanager.popup.PopupCardV2$initMaskView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, PopupCardV2$initMaskView$1.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(PopupCardV2$initMaskView$1 popupCardV2$initMaskView$1, View view2) {
                C2348521Gpj c2348521Gpj = popupCardV2$initMaskView$1.a;
                c2348521Gpj.LJIILLIIL.LIZIZ(c2348521Gpj);
                Object objLIZ6 = popupCardV2$initMaskView$1.a.LJIILL.LIZ("allow_close_by_touch_mask");
                String simpleName = null;
                if (!(objLIZ6 instanceof Boolean)) {
                    objLIZ6 = null;
                }
                Boolean bool2 = (Boolean) objLIZ6;
                if (bool2 != null && bool2.booleanValue()) {
                    C2348521Gpj c2348521Gpj2 = popupCardV2$initMaskView$1.a;
                    PopupModifyHandler.LIZ(c2348521Gpj2.LJIILIIL, c2348521Gpj2.LJIILL.LIZJ(), popupCardV2$initMaskView$1.a.LJIILL.LIZLLL(), null, "mask点击关闭", AFLambdaS344S0000000_46.get$arr$(1), AFLambdaS405S0000000_46.get$arr$(1));
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(popupCardV2$initMaskView$1.toString());
                        sb.append(',');
                        if (view2 != null) {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.y.v.ren.screenmanager.po.PopupCardV2$initMaskView$1", "com_bytedance_android_ec_yata_view_render_screenmanager_popup_PopupCardV2$initMaskView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        LIZJ().setBackgroundColor(1711276032);
        LIZJ().setAlpha(0.0f);
        this.LJIILLIIL.LIZJ(this);
        C2348591Gpq c2348591Gpq = (C2348591Gpq) this.LJIILL.getData();
        if (c2348591Gpq != null) {
            Lazy lazy2 = this.LJIIL;
            KProperty[] kPropertyArr2 = LJIIZILJ;
            ((InterfaceC1829970xc0) lazy2.getValue()).LIZJ(c2348591Gpq.LIZ, c2348591Gpq.LIZIZ, null);
        }
        LJI(true);
        TimonTransmit.android_view_View_post(LIZLLL(), new Runnable() { // from class: X.1Gpo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BottomSheetBehavior<?> bottomSheetBehavior = this.a.LJIIJ;
                if (bottomSheetBehavior != null) {
                    bottomSheetBehavior.setState(3);
                }
            }
        });
        this.LJIILLIIL.LJ(this);
    }

    public final Integer LJFF(String str) {
        boolean z;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        Integer numValueOf = null;
        if (z) {
            return null;
        }
        try {
            if (!StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('#');
                sb.append(str);
                str = StringBuilderCache.release(sb);
            }
            numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            return numValueOf;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.y.v.ren.screenmanager.po.PopupCardV2", "pacol", "java/lang/Exception", ProfileManager.VERSION);
            YataErrorManager yataErrorManagerLIZLLL = this.LJIILIIL.LIZLLL();
            C363660E7l c363660E7lLJIIIZ = C363640E7j.LJIIIZ();
            c363660E7lLJIIIZ.LIZ("parse popup color crash");
            c363660E7lLJIIIZ.LJIIIZ = true;
            c363660E7lLJIIIZ.LJIIJ = "Popup配置的颜色字符串无法解析";
            yataErrorManagerLIZLLL.LIZIZ(c363660E7lLJIIIZ);
            return numValueOf;
        }
    }

    public final void LJI(boolean z) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimator = this.LJIIJJI;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        if (z) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(LIZJ(), (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(LIZJ(), (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
        }
        this.LJIIJJI = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(200L);
        }
        ObjectAnimator objectAnimator2 = this.LJIIJJI;
        if (objectAnimator2 != null) {
            objectAnimator2.start();
        }
    }

    public final void LIZ(String str, Function0<Unit> function0) {
        Object objCreateFailure;
        if (YataSDK.LIZIZ()) {
            try {
                function0.invoke();
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.y.v.ren.screenmanager.po.PopupCardV2", "checkParamsError", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                YataErrorManager yataErrorManagerLIZLLL = this.LJIILIIL.LIZLLL();
                C363660E7l c363660E7lLIZIZ = C363640E7j.LIZIZ();
                c363660E7lLIZIZ.LIZ(O.C("popup_params_", str, "_crash"));
                c363660E7lLIZIZ.LJ(Result.m1869exceptionOrNullimpl(objCreateFailure));
                String strC = O.C("popup配置的", str, "出现不兼容问题，32.4.0版本修复，之前版本会Crash");
                c363660E7lLIZIZ.LJIIIZ = true;
                c363660E7lLIZIZ.LJIIJ = strC;
                c363660E7lLIZIZ.LJIIJJI = true;
                yataErrorManagerLIZLLL.LIZIZ(c363660E7lLIZIZ);
            }
        }
    }

    public C2348521Gpj(YaTaInstance yaTaInstance, InterfaceC1830020xc5 interfaceC1830020xc5, C0E3D c0e3d, PopupScreenManager$createPopupCard$card$1 popupScreenManager$createPopupCard$card$1) {
        boolean zBooleanValue;
        this.LJIILIIL = yaTaInstance;
        this.LJIILJJIL = interfaceC1830020xc5;
        this.LJIILL = c0e3d;
        this.LJIILLIIL = popupScreenManager$createPopupCard$card$1;
        this.LIZ = c0e3d.getUniqueId();
        Object objLIZ = c0e3d.LIZ("fit_content");
        Boolean bool = (Boolean) (objLIZ instanceof Boolean ? objLIZ : null);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.LIZIZ = zBooleanValue;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 33));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 20));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 23));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 18));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 24));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 22));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 21));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 19));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 34));
    }
}
