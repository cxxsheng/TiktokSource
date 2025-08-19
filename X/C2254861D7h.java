package X;

import Y.ACListenerS40S0100000_2;
import Y.ATListenerS652S0100000_48;
import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.homepage.tab.ab.HpBadgeAdapterBackgroundExp;
import com.ss.android.ugc.aweme.service.MainTopbarIconService;
import com.ss.android.ugc.aweme.service.MainTopbarIconServiceImpl;
import defpackage.v2;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1D7h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2254861D7h extends FrameLayout implements InterfaceC20517815Af {
    public DuxBadgeView a;
    public final ViewGroup b;
    public String c;
    public final ImageView d;
    public View e;

    public int getCurrentStatus() {
        return 0;
    }

    @Override // X.InterfaceC20517815Af
    public View getView() {
        return this;
    }

    @Override // X.InterfaceC20517815Af
    public ViewGroup getContentContainerView() {
        return this.b;
    }

    @Override // X.InterfaceC20517815Af
    public final void hideDotAndBadge() {
        DuxBadgeView duxBadgeView = this.a;
        if (duxBadgeView != null) {
            duxBadgeView.hide();
        }
    }

    @Override // X.InterfaceC20517815Af
    public final void onDestroy() {
        hideCustomView(true);
        hideDotAndBadge();
    }

    @Override // X.InterfaceC20517815Af
    public ImageView getIconView() {
        ImageView imageView = this.d;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultIconView");
            return null;
        }
        return imageView;
    }

    @Override // X.InterfaceC20517815Af
    public int getShowingBadgeType() {
        DuxBadgeView duxBadgeView = this.a;
        if (duxBadgeView == null || duxBadgeView.getVisibility() != 0) {
            return -1;
        }
        return duxBadgeView.getMode();
    }

    @Override // X.InterfaceC20517815Af
    public final boolean isAnyBadgeShowing() {
        DuxBadgeView duxBadgeView = this.a;
        if (duxBadgeView == null || duxBadgeView.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC20517815Af
    public final boolean isVisible() {
        if (getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20517815Af
    public String getBadgeContent() {
        DuxBadgeView duxBadgeView;
        CharSequence text;
        DuxBadgeView duxBadgeView2 = this.a;
        boolean z = false;
        if (duxBadgeView2 != null && duxBadgeView2.getVisibility() == 0) {
            z = true;
        }
        if (!z || (duxBadgeView = this.a) == null || (text = duxBadgeView.getText()) == null) {
            return null;
        }
        return text.toString();
    }

    @Override // X.InterfaceC20517815Af
    public Integer getShowingBadgeStyle() {
        DuxBadgeView duxBadgeView = this.a;
        if (duxBadgeView == null || duxBadgeView.getVisibility() != 0) {
            return null;
        }
        return Integer.valueOf(duxBadgeView.getBadgeStyle());
    }

    @Override // X.InterfaceC20517815Af
    public final void showRedDot() {
        LIZ();
        DuxBadgeView duxBadgeView = this.a;
        if (duxBadgeView != null) {
            duxBadgeView.setMode(1);
            C1FJ4.LIZ.C3(duxBadgeView);
            LIZIZ();
            duxBadgeView.setVisibility(0);
        }
    }

    public int getEntranceWidth() {
        int width = getWidth();
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return RangesKt___RangesKt.coerceAtLeast(width, marginLayoutParams.width + marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd());
    }

    private final Pair<Integer, Integer> getDefaultBadgeTranslation() {
        int marginStart;
        int iRoundToInt = 0;
        if (this.a != null) {
            if (this.b.getRight() != 0) {
                marginStart = this.b.getRight();
            } else {
                ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginStart = marginLayoutParams.getMarginStart() + marginLayoutParams.width;
            }
            C1FJ4 c1fj4 = C1FJ4.LIZ;
            if (!C1FJ4.LIZ()) {
                if (this.b.getTop() != 0) {
                    iRoundToInt = this.b.getTop();
                } else {
                    iRoundToInt = (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - this.b.getLayoutParams().height) / 2;
                }
            }
            return new Pair<>(Integer.valueOf(marginStart), Integer.valueOf(iRoundToInt));
        }
        return new Pair<>(0, 0);
    }

    public final void LIZ() {
        ITopTabAbility topTabAbility;
        C2209671BTm viewModel;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        if (this.a != null) {
            return;
        }
        DuxBadgeView duxBadgeView = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._46__res_0x7f0ac9ec)).inflate(), R.id._0xo_res_0x7f0aaf32);
        this.a = duxBadgeView;
        if (duxBadgeView != null) {
            duxBadgeView.setUseDefaultDraw(true);
            duxBadgeView.E = true;
            if (HpBadgeAdapterBackgroundExp.LIZIZ() && (topTabAbility = EzHomePage.getTopTabAbility()) != null && (viewModel = topTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.k) != null && (value = mutableLiveData.getValue()) != null) {
                duxBadgeView.setBadgeStyle(value.intValue());
            }
            duxBadgeView.bringToFront();
        }
    }

    public final void LIZIZ() {
        Pair pair;
        Pair<Integer, Integer> pairT4;
        DuxBadgeView duxBadgeView = this.a;
        if (duxBadgeView != null) {
            duxBadgeView.measure(0, 1073741824);
            C1FJ4 c1fj4 = C1FJ4.LIZ;
            if (C1FJ4.LIZ()) {
                if (duxBadgeView.getMode() != 1) {
                    pairT4 = c1fj4.p4(duxBadgeView);
                } else {
                    pairT4 = c1fj4.t4();
                }
                int iIntValue = pairT4.getFirst().intValue();
                int iIntValue2 = pairT4.getSecond().intValue();
                Pair<Integer, Integer> defaultBadgeTranslation = getDefaultBadgeTranslation();
                int iIntValue3 = defaultBadgeTranslation.getFirst().intValue();
                int iIntValue4 = defaultBadgeTranslation.getSecond().intValue();
                duxBadgeView.setTranslationX(iIntValue + iIntValue3);
                duxBadgeView.setTranslationY(iIntValue2 + iIntValue4);
                return;
            }
            if (duxBadgeView.getMode() != 1) {
                pair = new Pair(Integer.valueOf((-duxBadgeView.getMeasuredWidth()) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            } else {
                pair = new Pair(Integer.valueOf((-duxBadgeView.getMeasuredWidth()) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            }
            int iIntValue5 = ((Number) pair.getFirst()).intValue();
            int iIntValue6 = ((Number) pair.getSecond()).intValue();
            Pair<Integer, Integer> defaultBadgeTranslation2 = getDefaultBadgeTranslation();
            int iIntValue7 = defaultBadgeTranslation2.getFirst().intValue();
            int iIntValue8 = defaultBadgeTranslation2.getSecond().intValue();
            duxBadgeView.setTranslationX(iIntValue5 + iIntValue7);
            duxBadgeView.setTranslationY(iIntValue6 + iIntValue8);
        }
    }

    public void setEntranceVisibility(int i) {
        setVisibility(i);
    }

    @Override // X.InterfaceC20517815Af
    public final void hideCustomView(boolean z) {
        View view = this.e;
        if (view != null) {
            ViewExtensionsKt.LJIIIZ(view);
        }
        ImageView imageView = null;
        this.e = null;
        ImageView imageView2 = this.d;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultIconView");
        } else {
            imageView = imageView2;
        }
        imageView.setVisibility(0);
    }

    @Override // X.InterfaceC20517815Af
    public void setIconViewAlpha(float f) {
        MainTopbarIconService mainTopbarIconServiceLJFF = MainTopbarIconServiceImpl.LJFF();
        ImageView imageView = this.d;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultIconView");
            imageView = null;
        }
        mainTopbarIconServiceLJFF.LIZJ(imageView, f);
        ImageView imageView3 = this.d;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultIconView");
        } else {
            imageView2 = imageView3;
        }
        mainTopbarIconServiceLJFF.LIZIZ(imageView2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2254861D7h(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C2234501CQz.LIZJ(context, R.layout.__res_0x7f0d15c2, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content_container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0xp_res_0x7f0aaf33);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        setClipChildren(false);
    }

    @Override // X.InterfaceC20517815Af
    public final void addCustomView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View view2 = this.e;
        if (view2 != null) {
            ViewExtensionsKt.LJIIIZ(view2);
        }
        ViewExtensionsKt.LJIIIZ(view);
        this.b.addView(view, new ViewGroup.LayoutParams(-1, -1));
        view.setVisibility(8);
        this.e = view;
    }

    @Override // X.InterfaceC20517815Af
    public final void bindEntrance(InterfaceC2254871D7i entrance) {
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        if (this.c != null) {
            return;
        }
        this.c = ((C20517915Ag) entrance).LJI();
        Integer numValueOf = Integer.valueOf(entrance.LIZIZ());
        if (numValueOf.intValue() > 0) {
            C2234501CQz.LIZJ(getContext(), numValueOf.intValue(), this.b);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.cta.ui.TopCornerEntranceView", "com_ss_android_ugc_aweme_homepage_cta_ui_TopCornerEntranceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        C1BUI c1bui = C1BUI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        String str = this.c;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entranceId");
            str = null;
        }
        sb.append(str);
        sb.append(" setVisibility: ");
        sb.append(i);
        c1bui.LIZLLL("TopCornerEntranceView", StringBuilderCache.release(sb));
        super.setVisibility(i);
    }

    @Override // X.InterfaceC20517815Af
    public final void showCountBadge(int i) {
        if (i <= 0) {
            return;
        }
        LIZ();
        DuxBadgeView duxBadgeView = this.a;
        if (duxBadgeView != null) {
            duxBadgeView.setMode(2);
            C1FJ4 c1fj4 = C1FJ4.LIZ;
            c1fj4.s4(duxBadgeView);
            duxBadgeView.setHorizontalPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.Z3(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            duxBadgeView.setCount(i);
            LIZIZ();
            duxBadgeView.setVisibility(0);
        }
    }

    @Override // X.InterfaceC20517815Af
    public final void showCustomView(boolean z) {
        View view = this.e;
        if (view != null) {
            view.bringToFront();
        }
        DuxBadgeView duxBadgeView = this.a;
        if (duxBadgeView != null) {
            duxBadgeView.bringToFront();
        }
        View view2 = this.e;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        ImageView imageView = this.d;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultIconView");
            imageView = null;
        }
        imageView.setVisibility(8);
    }

    @Override // X.InterfaceC20517815Af
    public final void showTextBadge(String str) {
        if ("金币".length() == 0) {
            return;
        }
        LIZ();
        DuxBadgeView duxBadgeView = this.a;
        if (duxBadgeView != null) {
            duxBadgeView.setMode(3);
            C1FJ4 c1fj4 = C1FJ4.LIZ;
            c1fj4.o4(duxBadgeView);
            duxBadgeView.setHorizontalPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.b4(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            duxBadgeView.setText("金币");
            LIZIZ();
            duxBadgeView.setVisibility(0);
        }
    }

    @Override // X.InterfaceC20517815Af
    public final void updateBadgeStyle(int i) {
        Integer numLIZ;
        if (!HpBadgeAdapterBackgroundExp.LIZIZ() || ((numLIZ = HpBadgeAdapterBackgroundExp.LIZ()) != null && numLIZ.intValue() == 0)) {
            ALog.d("MFTopTabBadgeStyleComponent", "updateBadgeBackgroundStyle fail, experiment is disable");
            return;
        }
        DuxBadgeView duxBadgeView = this.a;
        if (duxBadgeView != null) {
            duxBadgeView.setBadgeStyle(i);
        }
    }

    @Override // X.InterfaceC20517815Af
    public final void init(InterfaceC2254871D7i realEntrance) {
        int i;
        Intrinsics.checkNotNullParameter(realEntrance, "realEntrance");
        C20517915Ag c20517915Ag = (C20517915Ag) realEntrance;
        String strLJI = c20517915Ag.LJI();
        String str = this.c;
        ImageView imageView = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entranceId");
            str = null;
        }
        if (!Intrinsics.areEqual(strLJI, str)) {
            return;
        }
        setId(hashCode());
        SceneContextHookUtil.setViewInvokePoint(this, "com.ss.android.ugc.aweme.homepage.cta.ui.TopCornerEntranceView.init()");
        C20524115Cq c20524115CqLIZ = realEntrance.LIZ();
        if (c20524115CqLIZ != null) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            boolean z = false;
            if (topTabAbility != null && !topTabAbility.isCurrentDarkMode(false)) {
                z = true;
            }
            boolean z2 = !z;
            ImageView imageView2 = this.d;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultIconView");
                imageView2 = null;
            }
            if (z2) {
                i = c20524115CqLIZ.LIZIZ;
            } else {
                i = c20524115CqLIZ.LIZ;
            }
            imageView2.setImageResource(i);
            if (c20524115CqLIZ.LJ) {
                MainTopbarIconService mainTopbarIconServiceLJFF = MainTopbarIconServiceImpl.LJFF();
                ImageView imageView3 = this.d;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("defaultIconView");
                } else {
                    imageView = imageView3;
                }
                mainTopbarIconServiceLJFF.LIZLLL(imageView, c20524115CqLIZ.LIZIZ, c20524115CqLIZ.LIZ, c20524115CqLIZ.LIZJ, c20524115CqLIZ.LIZLLL);
            }
        } else {
            ImageView imageView4 = this.d;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultIconView");
            } else {
                imageView = imageView4;
            }
            imageView.setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(c20517915Ag, 2323));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new ATListenerS652S0100000_48(c20517915Ag, 3));
    }

    @Override // X.InterfaceC20517815Af
    public final void setContentSize(int i, int i2) {
        ViewGroup viewGroup = this.b;
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i;
            layoutParams.height = i2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
            ViewGroup viewGroup2 = this.b;
            C1FJ4 c1fj4 = C1FJ4.LIZ;
            if (C1FJ4.LIZ()) {
                float fX3 = c1fj4.x3();
                int childCount = viewGroup2.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup2, i3);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
                    ViewExtensionsKt.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, fX3, -1);
                }
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    @Override // X.InterfaceC20517815Af
    public final void updateEntranceSpace(int i, int i2, int i3, int i4, boolean z) {
        FrameLayout.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        ViewGroup viewGroup = this.b;
        ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
        if (layoutParams3 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
            marginLayoutParams.setMarginStart(i3);
            marginLayoutParams.setMarginEnd(i4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams);
            ViewGroup.LayoutParams layoutParams4 = getLayoutParams();
            if (layoutParams4 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4;
                marginLayoutParams2.setMarginStart(i);
                marginLayoutParams2.setMarginEnd(i2);
                ViewGroup.LayoutParams layoutParams5 = this.b.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams5;
                marginLayoutParams2.width = Integer.valueOf(marginLayoutParams3.width + marginLayoutParams3.getMarginStart() + marginLayoutParams3.getMarginEnd()).intValue();
                marginLayoutParams2.height = -1;
                if (z) {
                    if ((marginLayoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) marginLayoutParams2) != null) {
                        layoutParams2.gravity = 8388613;
                    }
                } else if ((marginLayoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) marginLayoutParams2) != null) {
                    layoutParams.gravity = 8388611;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, marginLayoutParams2);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }
}
