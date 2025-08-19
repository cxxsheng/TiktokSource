package X;

import Y.ACListenerS29S0200000_16;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.api.DuxComponent;
import com.bytedance.dux.common.DuxConfig;
import com.bytedance.dux.common.PadAdaptScene;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.largefont.DuxLargeFontHelper;
import com.bytedance.dux.radio.DuxRadio;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendPreRenderAb;
import com.ss.android.ugc.aweme.experiment.HpDisableTopTabSingleClickListExp;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Wpc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC839410Wpc extends LinearLayout {
    public static final DuxComponent o = DuxComponent.SELECTION;
    public final boolean a;
    public final boolean b;
    public final LinearLayout c;
    public final FrameLayout d;
    public final NestedScrollView e;
    public final ConstraintLayout f;
    public InterfaceC839450Wpg g;
    public boolean h;
    public View i;
    public boolean j;
    public final List<C810660VkL> k;
    public C0QQ6 l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2392m;
    public boolean n;

    public abstract void LIZIZ();

    public abstract void LIZJ();

    public final InterfaceC839470Wpi getOnMultiItemSelectListener() {
        return null;
    }

    public final void setOnMultiItemSelectListener(InterfaceC839470Wpi interfaceC839470Wpi) {
    }

    public final boolean getAdaptLargeFont() {
        return this.f2392m;
    }

    public final List<C810660VkL> getItemViews() {
        return this.k;
    }

    public final C0QQ6 getOnItemSelectListener() {
        return this.l;
    }

    public final boolean getUseCheckBox() {
        return this.n;
    }

    public final View getBottomDivider() {
        View view = this.i;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bottomDivider");
        return null;
    }

    public final void LIZ() {
        boolean z = DuxConfig.LIZ;
        if (!DuxConfig.LIZIZ(PadAdaptScene.SELECTION_PANEL)) {
            return;
        }
        this.f.setMinHeight(0);
        this.f.setMinimumHeight(0);
        this.h = false;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iLIZLLL = C10D1.LIZLLL(context);
        if (iLIZLLL == -1) {
            LIZIZ();
        } else {
            setScrollViewHeight(iLIZLLL);
        }
    }

    public final void setAdaptLargeFont(boolean z) {
        this.f2392m = z;
    }

    public final void setOnItemSelectListener(C0QQ6 c0qq6) {
        this.l = c0qq6;
    }

    public final void setUseCheckBox(boolean z) {
        this.n = z;
    }

    public final void setBottomDivider(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.i = view;
    }

    public final void setIconLoader(InterfaceC839450Wpg loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        this.g = loader;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2.v.CustomSelectionPanelView", "com_ss_android_ugc_aweme_c2feed_view_CustomSelectionPanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setScrollViewHeight(int i) {
        ConstraintLayout.LayoutParams layoutParams;
        if (this.f2392m) {
            ViewGroup.LayoutParams layoutParams2 = this.e.getLayoutParams();
            if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
                ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
                ((ViewGroup.MarginLayoutParams) layoutParams).height = i;
            } else {
                layoutParams = new ConstraintLayout.LayoutParams(-1, i);
            }
        } else {
            layoutParams = new ConstraintLayout.LayoutParams(-1, i);
        }
        if (((ArrayList) this.k).size() < 4 && this.h) {
            ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-1, -2);
            layoutParams3.topToBottom = -1;
            layoutParams3.bottomToBottom = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, layoutParams3);
            layoutParams.bottomToTop = -1;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, layoutParams);
    }

    public final void setItems(List<C839420Wpd> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        int i = 0;
        for (Object obj : items) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C839420Wpd c839420Wpd = (C839420Wpd) obj;
            List<C810660VkL> list = this.k;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C810660VkL c810660VkL = new C810660VkL(context, this.n, this.j, this.a);
            float f = 16;
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            ViewGroup.LayoutParams layoutParams = c810660VkL.i.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(iRoundToInt, 0, iRoundToInt2, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c810660VkL.i, marginLayoutParams);
            LIZJ();
            c810660VkL.setSelectMode(false);
            if (c839420Wpd.LIZ == null && TextUtils.isEmpty(c839420Wpd.LIZJ)) {
                ViewExtensionsKt.makeGone(c810660VkL.getIconView());
            } else {
                ViewExtensionsKt.LJIIIIZZ(c810660VkL.getIconView());
                InterfaceC839450Wpg interfaceC839450Wpg = this.g;
                DuxImageView iconView = c810660VkL.getIconView();
                Context context2 = c810660VkL.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                interfaceC839450Wpg.LIZ(iconView, c839420Wpd, context2);
            }
            c810660VkL.getTextView().setText(c839420Wpd.LIZIZ);
            C2RecommendPreRenderAb.LIZ.getClass();
            if (!C2RecommendPreRenderAb.LJI() && !HpDisableTopTabSingleClickListExp.LIZ()) {
                String str = c839420Wpd.LIZLLL;
                if (str != null && str.length() != 0) {
                    c810660VkL.f.setText(str);
                    ViewExtensionsKt.LJIIIIZZ(c810660VkL.f);
                    int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    ConstraintLayout constraintLayout = c810660VkL.j;
                    Intrinsics.checkNotNullParameter(constraintLayout, "<this>");
                    constraintLayout.setPadding(constraintLayout.getPaddingLeft(), iRoundToInt3, constraintLayout.getPaddingRight(), iRoundToInt3);
                } else {
                    ViewExtensionsKt.makeGone(c810660VkL.f);
                }
                if (Intrinsics.areEqual(c839420Wpd.LJ, Boolean.TRUE)) {
                    c810660VkL.setTextHintColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c810660VkL.getContext(), R.color.__res_0x7f0608cc));
                } else {
                    c810660VkL.setTextHintColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c810660VkL.getContext(), R.color.__res_0x7f0608cd));
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c810660VkL, new ACListenerS29S0200000_16(this, c810660VkL, i, 75));
            DuxRadio radioView = c810660VkL.getRadioView();
            if (this.b) {
                radioView.setAdaptDarkModeForStyle1(true);
            }
            this.c.addView(c810660VkL);
            ((ArrayList) list).add(c810660VkL);
            i = i2;
        }
        ViewExtensionsKt.makeGone(((C810660VkL) CollectionsKt___CollectionsKt.last((List) this.k)).i);
        LIZIZ();
        LIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC839410Wpc(int i, Context context, AttributeSet attributeSet, Boolean bool, boolean z, boolean z2) {
        super(new ContextThemeWrapper(context, i), attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = z;
        this.b = z2;
        this.g = new InterfaceC839450Wpg() { // from class: X.0Wpe
            @Override // X.InterfaceC839450Wpg
            public final void LIZ(DuxImageView iconImageView, C839420Wpd data, Context context2) {
                Intrinsics.checkNotNullParameter(iconImageView, "iconImageView");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(context2, "context");
                iconImageView.setImageDrawable(data.LIZ);
            }
        };
        this.h = true;
        this.k = new ArrayList();
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.f2392m = DuxLargeFontHelper.LIZ(o, bool);
        LinearLayout.inflate(getContext(), R.layout.__res_0x7f0d0c39, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, -1));
        setOrientation(1);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jqf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.c = linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cgo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.md7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        NestedScrollView nestedScrollView = (NestedScrollView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.e = nestedScrollView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tmc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a7l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        setBottomDivider(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
        if (this.f2392m) {
            linearLayout.setPadding(0, 0, 0, 0);
        }
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        BreakPointConfig breakPointConfig = new BreakPointConfig(nestedScrollView);
        final C674940QSr c674940QSr = (C674940QSr) this;
        OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.0Wpf
            @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
            public final void onChange(BreakPointUpdate breakPointUpdate) {
                Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                c674940QSr.LIZ();
            }
        };
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LIZIZ(breakPointConfig, true, onBreakPointChangeListener);
    }
}
