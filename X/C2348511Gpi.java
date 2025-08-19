package X;

import O.O;
import android.animation.ObjectAnimator;
import android.graphics.drawable.GradientDrawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.init.YataSDK;
import com.bytedance.android.ec.yata.common.popup.IPopupConfig;
import com.bytedance.android.ec.yata.view.render.screenmanager.popup.PopupCard$initMaskView$1;
import com.bytedance.android.ec.yata.view.render.screenmanager.popup.PopupScreenManager$createPopupCard$card$1;
import com.bytedance.android.ec.yata.view.render.screenmanager.popup.v2.behavior.SheetBaseBehaviorV2;
import com.bytedance.android.ec.yata.view.render.screenmanager.popup.view.RoundFrameLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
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
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.1Gpi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2348511Gpi implements C1A9A {
    public static final /* synthetic */ KProperty[] LJIILJJIL;
    public final String LIZ;
    public SheetBaseBehaviorV2<?> LIZJ;
    public ObjectAnimator LIZLLL;
    public final YaTaInstance LJIIIZ;
    public final C0E7K LJIIJ;
    public final InterfaceC1830020xc5 LJIIJJI;
    public final IPopupConfig LJIIL;
    public final InterfaceC2348551Gpm LJIILIIL;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 28));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 32));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 31));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 30));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 29));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 27));

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C2348511Gpi.class), "containerView", "getContainerView()Landroid/view/View;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C2348511Gpi.class), "treeManager", "getTreeManager()Lcom/bytedance/android/ec/yata/view/render/tree/IRenderTreeManager;");
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C2348511Gpi.class), "innerContainerView", "getInnerContainerView()Landroid/view/View;");
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C2348511Gpi.class), "headView", "getHeadView()Landroid/widget/LinearLayout;");
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C2348511Gpi.class), "footerView", "getFooterView()Landroid/widget/LinearLayout;");
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C2348511Gpi.class), "bodyView", "getBodyView()Landroidx/recyclerview/widget/RecyclerView;");
        Reflection.property1(propertyReference1Impl6);
        LJIILJJIL = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public final View LIZIZ() {
        Lazy lazy = this.LIZIZ;
        KProperty[] kPropertyArr = LJIILJJIL;
        return (View) lazy.getValue();
    }

    public final View LIZJ() {
        Lazy lazy = this.LJFF;
        KProperty[] kPropertyArr = LJIILJJIL;
        return (View) lazy.getValue();
    }

    @Override // X.C1A9A
    public final IPopupConfig getConfig() {
        return this.LJIIL;
    }

    @Override // X.C1A9A
    public final String getId() {
        return this.LIZ;
    }

    @Override // X.C1A9A
    public final View optView() {
        return LIZIZ();
    }

    public final View LIZLLL() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.eiw);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "containerView.findViewBy…d.commerce_touch_outside)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C1A9A
    public final void dismiss() {
        this.LJIILIIL.LJII(this);
        LJFF(false);
        SheetBaseBehaviorV2<?> sheetBaseBehaviorV2 = this.LIZJ;
        if (sheetBaseBehaviorV2 != null) {
            sheetBaseBehaviorV2.setState(5);
        }
    }

    @Override // X.C1A9A
    public final void update() {
        C2348591Gpq c2348591Gpq = (C2348591Gpq) this.LJIIL.getData();
        if (c2348591Gpq != null) {
            Lazy lazy = this.LJ;
            KProperty[] kPropertyArr = LJIILJJIL;
            ((InterfaceC1829970xc0) lazy.getValue()).LIZJ(c2348591Gpq.LIZ, c2348591Gpq.LIZIZ, null);
        }
        this.LJIILIIL.LIZLLL(this);
    }

    @Override // X.C1A9A
    public final void show() {
        int iLJJIJ;
        ViewGroup.LayoutParams layoutParams;
        Object objCreateFailure;
        int iIntValue;
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        ViewGroup viewGroup;
        float fFloatValue4;
        Float fLIZJ;
        int iIntValue2;
        Integer numLIZLLL;
        Integer numLIZLLL2;
        this.LJIILIIL.LJI();
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.efx);
        if (viewGroup2 != null) {
            ViewGroup.LayoutParams layoutParams2 = viewGroup2.getLayoutParams();
            if (layoutParams2 instanceof CoordinatorLayout.LayoutParams) {
                CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams2).getBehavior();
                if (behavior instanceof SheetBaseBehaviorV2) {
                    SheetBaseBehaviorV2<?> sheetBaseBehaviorV2 = (SheetBaseBehaviorV2) behavior;
                    sheetBaseBehaviorV2.a = true;
                    sheetBaseBehaviorV2.c = true;
                    sheetBaseBehaviorV2.d = true;
                    sheetBaseBehaviorV2.b = new InterfaceC212668184h() { // from class: X.1Gpl
                        @Override // X.InterfaceC212668184h
                        public final void onSlide() {
                        }

                        @Override // X.InterfaceC212668184h
                        public final void onStateChanged(int i) {
                            if (i == 5) {
                                C2348511Gpi c2348511Gpi = this.LIZ;
                                c2348511Gpi.LJIILIIL.LJFF(c2348511Gpi);
                            } else {
                                if (i != 3) {
                                    return;
                                }
                                C2348511Gpi c2348511Gpi2 = this.LIZ;
                                c2348511Gpi2.LJIILIIL.LIZ(c2348511Gpi2);
                                Lazy lazy = this.LIZ.LJ;
                                KProperty[] kPropertyArr = C2348511Gpi.LJIILJJIL;
                                ((InterfaceC1829970xc0) lazy.getValue()).LJFF();
                            }
                        }
                    };
                    this.LIZJ = sheetBaseBehaviorV2;
                    LIZ("height", new ALambdaS877S0100000_46(this, 1));
                    Object objLIZ = this.LJIIL.LIZ("height");
                    if (objLIZ != null && (numLIZLLL2 = C02GR.LIZLLL(objLIZ)) != null) {
                        iLJJIJ = numLIZLLL2.intValue();
                    } else {
                        iLJJIJ = (int) (this.LJIIIZ.LJJIJ() * 0.73f);
                    }
                    ViewGroup.LayoutParams layoutParams3 = viewGroup2.getLayoutParams();
                    layoutParams3.height = iLJJIJ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams3);
                    LIZ("bottom_offset", new ALambdaS877S0100000_46(this, 2));
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.lv__res_0x7f0a504e);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                        layoutParams = null;
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (marginLayoutParams != null) {
                        Object objLIZ2 = this.LJIIL.LIZ("bottom_offset");
                        if (objLIZ2 != null && (numLIZLLL = C02GR.LIZLLL(objLIZ2)) != null) {
                            iIntValue2 = numLIZLLL.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        marginLayoutParams.bottomMargin = iIntValue2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
                    }
                    viewGroup2.addView(LIZJ());
                    LIZ("radius", new ALambdaS877S0100000_46(this, 3));
                    Object objLIZ3 = this.LJIIL.LIZ("radius");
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
                    LIZ("bg_color", new ALambdaS877S0100000_46(this, 4));
                    try {
                        Object objLIZ4 = this.LJIIL.LIZ("bg_color");
                        if (!(objLIZ4 instanceof String)) {
                            objLIZ4 = null;
                        }
                        String str = (String) objLIZ4;
                        if (str == null) {
                            str = "#FFFFFF";
                        }
                        objCreateFailure = LJ(str);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.e.y.v.ren.screenmanager.po.PopupCard", "inbotshe1ba", "java/lang/Throwable", ProfileManager.VERSION);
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
                    if (!(viewGroup2 instanceof RoundFrameLayout)) {
                        viewGroup = null;
                    } else {
                        viewGroup = viewGroup2;
                    }
                    RoundFrameLayout roundFrameLayout = (RoundFrameLayout) viewGroup;
                    if (roundFrameLayout != null) {
                        roundFrameLayout.b = fLIZ;
                        roundFrameLayout.c = fLIZ2;
                        roundFrameLayout.d = fLIZ3;
                        roundFrameLayout.e = fLIZ4;
                    }
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(iIntValue);
                    gradientDrawable.setCornerRadii(new float[]{fLIZ, fLIZ, fLIZ2, fLIZ2, fLIZ3, fLIZ3, fLIZ4, fLIZ4});
                    viewGroup2.setBackground(gradientDrawable);
                    viewGroup2.invalidate();
                    LIZ("render_safe_area", new ALambdaS877S0100000_46(this, 5));
                    Object objLIZ5 = this.LJIIL.LIZ("render_safe_area");
                    if (!(objLIZ5 instanceof Boolean)) {
                        objLIZ5 = null;
                    }
                    Boolean bool = (Boolean) objLIZ5;
                    if (bool != null && !bool.booleanValue()) {
                        viewGroup2.setPadding(0, 0, 0, 0);
                    } else {
                        viewGroup2.setPadding(0, 0, 0, (int) C836600Wl5.LIZ(20));
                    }
                } else {
                    throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
                }
            } else {
                throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZLLL(), new PopupCard$initMaskView$1(this));
        LIZLLL().setBackgroundColor(1711276032);
        LIZLLL().setAlpha(0.0f);
        this.LJIILIIL.LIZJ(this);
        C2348591Gpq c2348591Gpq = (C2348591Gpq) this.LJIIL.getData();
        if (c2348591Gpq != null) {
            Lazy lazy = this.LJ;
            KProperty[] kPropertyArr = LJIILJJIL;
            ((InterfaceC1829970xc0) lazy.getValue()).LIZJ(c2348591Gpq.LIZ, c2348591Gpq.LIZIZ, null);
        }
        SheetBaseBehaviorV2<?> sheetBaseBehaviorV22 = this.LIZJ;
        if (sheetBaseBehaviorV22 != null) {
            sheetBaseBehaviorV22.setState(5);
        }
        LJFF(true);
        TimonTransmit.android_view_View_post(LIZIZ(), new Runnable() { // from class: X.1Gpn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SheetBaseBehaviorV2<?> sheetBaseBehaviorV23 = this.a.LIZJ;
                if (sheetBaseBehaviorV23 != null) {
                    sheetBaseBehaviorV23.setState(3);
                }
            }
        });
        this.LJIILIIL.LJ(this);
    }

    public final Integer LJ(String str) {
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.y.v.ren.screenmanager.po.PopupCard", "pacol", "java/lang/Exception", ProfileManager.VERSION);
            YataErrorManager yataErrorManagerLIZLLL = this.LJIIIZ.LIZLLL();
            C363660E7l c363660E7lLJIIIZ = C363640E7j.LJIIIZ();
            c363660E7lLJIIIZ.LIZ("parse popup color crash");
            c363660E7lLJIIIZ.LJIIIZ = true;
            c363660E7lLJIIIZ.LJIIJ = "Popup配置的颜色字符串无法解析";
            yataErrorManagerLIZLLL.LIZIZ(c363660E7lLJIIIZ);
            return numValueOf;
        }
    }

    public final void LJFF(boolean z) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimator = this.LIZLLL;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        if (z) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(LIZLLL(), (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(LIZLLL(), (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
        }
        this.LIZLLL = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(200L);
        }
        ObjectAnimator objectAnimator2 = this.LIZLLL;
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
                CatcherTrace.reportThrowable(th, "c.b.a.e.y.v.ren.screenmanager.po.PopupCard", "checkParamsError", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                YataErrorManager yataErrorManagerLIZLLL = this.LJIIIZ.LIZLLL();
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

    public C2348511Gpi(YaTaInstance yaTaInstance, C0E7K c0e7k, InterfaceC1830020xc5 interfaceC1830020xc5, C0E3D c0e3d, PopupScreenManager$createPopupCard$card$1 popupScreenManager$createPopupCard$card$1) {
        this.LJIIIZ = yaTaInstance;
        this.LJIIJ = c0e7k;
        this.LJIIJJI = interfaceC1830020xc5;
        this.LJIIL = c0e3d;
        this.LJIILIIL = popupScreenManager$createPopupCard$card$1;
        this.LIZ = c0e3d.getUniqueId();
    }
}
