package X;

import X.C0GTL;
import Y.ACListenerS16S0200000_2;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationCreateProcessOptSettings;
import com.ss.android.ugc.aweme.property.AICreationCreateProcessOptNewPanelHint;
import com.ss.android.ugc.aweme.property.AICreationLoraAgreementLink;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.ViewPagerBottomSheetBehavior;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.0GTQ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GTQ extends UIScene<C0GTL, C1244204n7> {
    public ViewGroup a;
    public ViewPagerBottomSheetBehavior<?> b;
    public ViewGroup c;
    public ViewGroup d;
    public View e;
    public TextView f;
    public DuxCheckBox g;
    public TextView h;
    public View i;
    public final boolean j = true;

    public final void LLJJIJIIJIL() {
        View view = this.e;
        ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dismissButton");
            view = null;
        }
        view.setAlpha(0.0f);
        ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior2 = this.b;
        if (viewPagerBottomSheetBehavior2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelBehavior");
        } else {
            viewPagerBottomSheetBehavior = viewPagerBottomSheetBehavior2;
        }
        viewPagerBottomSheetBehavior.setState(5);
    }

    public final void LLJJIJIL() {
        String string;
        String string2;
        View view = this.i;
        TextView textView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("agreementContainer");
            view = null;
        }
        DuxCheckBox duxCheckBox = this.g;
        if (duxCheckBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("agreementCheckBox");
            duxCheckBox = null;
        }
        if (duxCheckBox.isChecked()) {
            Object[] objArr = new Object[1];
            TextView textView2 = this.h;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("agreementTextView");
                textView2 = null;
            }
            objArr[0] = textView2.getText();
            string = getString(R.string.__res_0x7f1103f5, objArr);
        } else {
            Object[] objArr2 = new Object[1];
            TextView textView3 = this.h;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("agreementTextView");
                textView3 = null;
            }
            objArr2[0] = textView3.getText();
            string = getString(R.string.__res_0x7f1103f6, objArr2);
        }
        view.setContentDescription(string);
        TextView textView4 = this.h;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("agreementTextView");
            textView4 = null;
        }
        DuxCheckBox duxCheckBox2 = this.g;
        if (duxCheckBox2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("agreementCheckBox");
            duxCheckBox2 = null;
        }
        if (duxCheckBox2.isChecked()) {
            Object[] objArr3 = new Object[1];
            TextView textView5 = this.h;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("agreementTextView");
            } else {
                textView = textView5;
            }
            objArr3[0] = textView.getText();
            string2 = getString(R.string.__res_0x7f1103f5, objArr3);
        } else {
            Object[] objArr4 = new Object[1];
            TextView textView6 = this.h;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("agreementTextView");
            } else {
                textView = textView6;
            }
            objArr4[0] = textView.getText();
            string2 = getString(R.string.__res_0x7f1103f6, objArr4);
        }
        textView4.setContentDescription(string2);
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id._33_res_0x7f0a0506);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.a = (ViewGroup) viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id._3__res_0x7f0a050f);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.c = (ViewGroup) viewRequireViewById2;
        Intrinsics.checkNotNullExpressionValue(requireViewById(R.id.m___res_0x7f0a595b), "requireViewById(...)");
        Intrinsics.checkNotNullExpressionValue(requireViewById(R.id._2r3_res_0x7f0abae3), "requireViewById(...)");
        View viewRequireViewById3 = requireViewById(R.id._3__res_0x7f0a0510);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.d = (ViewGroup) viewRequireViewById3;
        Intrinsics.checkNotNullExpressionValue(requireViewById(R.id.m___res_0x7f0a595c), "requireViewById(...)");
        Intrinsics.checkNotNullExpressionValue(requireViewById(R.id._2r5_res_0x7f0abae5), "requireViewById(...)");
        View viewRequireViewById4 = requireViewById(R.id._39_res_0x7f0a050c);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.e = viewRequireViewById4;
        View viewRequireViewById5 = requireViewById(R.id._37_res_0x7f0a050a);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        this.f = (TextView) viewRequireViewById5;
        View viewRequireViewById6 = requireViewById(R.id._38_res_0x7f0a050b);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById6, "requireViewById(...)");
        this.g = (DuxCheckBox) viewRequireViewById6;
        View viewRequireViewById7 = requireViewById(R.id._4b_res_0x7f0a0512);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById7, "requireViewById(...)");
        this.h = (TextView) viewRequireViewById7;
        View viewRequireViewById8 = requireViewById(R.id._3__res_0x7f0a050e);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById8, "requireViewById(...)");
        this.i = viewRequireViewById8;
        View viewRequireViewById9 = requireViewById(R.id._3__res_0x7f0a050d);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById9, "requireViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById9, new ACListenerS16S0200000_2(viewRequireViewById9, this, 971));
        View view = this.e;
        ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dismissButton");
            view = null;
        }
        view.setAlpha(1.0f);
        View view2 = this.e;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dismissButton");
            view2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS16S0200000_2(view2, this, 972));
        ViewGroup viewGroup = this.c;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftButton");
            viewGroup = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS16S0200000_2(viewGroup, this, 973));
        ViewGroup viewGroup2 = this.d;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightButton");
            viewGroup2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, new ACListenerS16S0200000_2(viewGroup2, this, 974));
        TextView textView = this.f;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("descriptionTextView");
            textView = null;
        }
        textView.setText((String) AICreationCreateProcessOptNewPanelHint.LIZ.getValue());
        SmartImageView smartImageView = (SmartImageView) requireViewById(R.id._35_res_0x7f0a0508);
        smartImageView.getHierarchy().setRoundingParams(RoundingParams.fromCornersRadii(UIUtils.dip2Px(20.0f), UIUtils.dip2Px(20.0f), 0.0f, 0.0f));
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(AICreationCreateProcessOptSettings.LIZ().LIZIZ());
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display();
        SmartImageView smartImageView2 = (SmartImageView) requireViewById(R.id._34_res_0x7f0a0507);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(AICreationCreateProcessOptSettings.LIZ().LIZ());
        lightenImageRequestBuilderLoad2.into(smartImageView2);
        lightenImageRequestBuilderLoad2.display();
        DuxCheckBox duxCheckBox = this.g;
        if (duxCheckBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("agreementCheckBox");
            duxCheckBox = null;
        }
        duxCheckBox.setOnCheckedChangeListener(new InterfaceC675100QTh() { // from class: X.05FJ
            @Override // X.InterfaceC675100QTh
            public final void LIZ(DuxCheckBox buttonView, boolean z) {
                Intrinsics.checkNotNullParameter(buttonView, "buttonView");
                this.LIZ.getUiActions().LIZLLL.invoke(Boolean.valueOf(z));
                this.LIZ.LLJJIJIL();
            }
        });
        TextView textView2 = this.h;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("agreementTextView");
            textView2 = null;
        }
        textView2.setHighlightColor(0);
        TextView textView3 = this.h;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("agreementTextView");
            textView3 = null;
        }
        textView3.setText(new SpannableStringBuilder().append(getString(R.string.__res_0x7f1103e5), new ClickableSpan() { // from class: X.0GTU
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                DuxCheckBox duxCheckBox2 = this.a.g;
                if (duxCheckBox2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("agreementCheckBox");
                    duxCheckBox2 = null;
                }
                duxCheckBox2.toggle();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                TextView textView4 = this.a.h;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("agreementTextView");
                    textView4 = null;
                }
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView4.getContext(), R.color.__res_0x7f0602fa));
                ds.setUnderlineText(false);
            }
        }, 33).append(getString(R.string.__res_0x7f1103e6), new ClickableSpan() { // from class: X.05JF
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                C2268221DjV.LIZ().LJI().LIZLLL((String) AICreationLoraAgreementLink.LIZ.getValue(), null);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.requireActivity(), R.color.__res_0x7f0602f6));
                ds.setUnderlineText(false);
            }
        }, 33));
        TextView textView4 = this.h;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("agreementTextView");
            textView4 = null;
        }
        textView4.setMovementMethod(LinkMovementMethod.getInstance());
        TextView textView5 = this.h;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("agreementTextView");
            textView5 = null;
        }
        ViewCompat.enableAccessibleClickableSpanSupport(textView5);
        LLJJIJIL();
        View view3 = this.i;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("agreementContainer");
            view3 = null;
        }
        ViewCompat.setAccessibilityDelegate(view3, new AccessibilityDelegateCompat() { // from class: X.0GTS
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(event, "event");
                super.onPopulateAccessibilityEvent(host, event);
                this.a.LLJJIJIL();
            }
        });
        ViewGroup viewGroup3 = this.a;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            viewGroup3 = null;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup3.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        ((CoordinatorLayout.LayoutParams) layoutParams).setBehavior(new ViewPagerBottomSheetBehavior(requireActivity()));
        ViewGroup viewGroup4 = this.a;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            viewGroup4 = null;
        }
        ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehaviorFrom = ViewPagerBottomSheetBehavior.from(viewGroup4);
        Intrinsics.checkNotNullExpressionValue(viewPagerBottomSheetBehaviorFrom, "from(...)");
        this.b = viewPagerBottomSheetBehaviorFrom;
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = -1.0f;
        ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior2 = this.b;
        if (viewPagerBottomSheetBehavior2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelBehavior");
        } else {
            viewPagerBottomSheetBehavior = viewPagerBottomSheetBehavior2;
        }
        viewPagerBottomSheetBehavior.setBottomSheetCallback(new AbstractC2260801DUd() { // from class: X.0GTO
            @Override // X.AbstractC2260801DUd
            public final void LIZIZ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                Ref.FloatRef floatRef2 = floatRef;
                if (floatRef2.element == -1.0f) {
                    floatRef2.element = f;
                    return;
                }
                ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior3 = this.LIZ.b;
                if (viewPagerBottomSheetBehavior3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("panelBehavior");
                    viewPagerBottomSheetBehavior3 = null;
                }
                if (viewPagerBottomSheetBehavior3.getState() != 2 || f >= floatRef.element) {
                    return;
                }
                this.LIZ.getUiActions().LIZJ.invoke();
            }

            @Override // X.AbstractC2260801DUd
            public final void LIZJ(View bottomSheet, int i) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i == 4) {
                    this.LIZ.getUiActions().LIZJ.invoke();
                } else {
                    if (i != 5) {
                        return;
                    }
                    C0GTQ c0gtq = this.LIZ;
                    if (c0gtq.j) {
                        return;
                    }
                    c0gtq.getUiActions().LIZJ.invoke();
                }
            }
        });
        viewPagerBottomSheetBehavior.setHideable(true);
        viewPagerBottomSheetBehavior.setState(5);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationCreateLoraPanelSceneNew$initObservers$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0GTL) obj).LIZ);
            }
        }, null, new ALambdaS893S0100000_9(this, 377), 2, null);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = getView();
        if (view2 != null) {
            TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0GTP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior = this.a.b;
                    if (viewPagerBottomSheetBehavior == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("panelBehavior");
                        viewPagerBottomSheetBehavior = null;
                    }
                    viewPagerBottomSheetBehavior.setState(3);
                }
            });
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d02bf, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
