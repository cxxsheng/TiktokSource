package X;

import X.C763830Tr0;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.property.MomentStylePublisherBottomButtonColor;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* renamed from: X.0mKn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396460mKn extends UIScene<C763830Tr0, C1270204rJ> {
    public static final /* synthetic */ int k = 0;
    public View a;
    public View b;
    public DmtTextView c;
    public View d;
    public View e;
    public View f;
    public View g;
    public TextView h;
    public final int i = C2276541Dwv.LIZIZ();
    public final int j = C2276541Dwv.LIZJ();

    public C1396460mKn() {
        C2276541Dwv.LIZ();
    }

    public final Drawable LLJJIJIIJIL(String str) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        return gradientDrawable;
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        boolean z;
        DmtTextView dmtTextView;
        Typeface typefaceCreate;
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id.u_7_res_0x7f0a8bd2);
        this.a = viewRequireViewById;
        Intrinsics.checkNotNull(viewRequireViewById);
        if (viewRequireViewById.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            viewRequireViewById.setAccessibilityTraversalAfter(R.id.vqr);
        }
        View viewRequireViewById2 = requireViewById(R.id.ll_);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        String stringValue = SettingsManager.getInstance().getStringValue("moment_mini_publish_publish_image", "");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LLJJIJIL(R.drawable.__res_0x7f082a1f, (SmartImageView) viewRequireViewById2, stringValue, null);
        View view = this.a;
        if (view != null) {
            String string = BrandService.INSTANCE.getString("发{social_brand}");
            C1473905j4.LIZJ(view, string, string);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0mKp
                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final boolean LIZIZ() {
                    return true;
                }

                {
                    super(1000L);
                }

                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View view2) {
                    this.d.getUiActions().LIZIZ.invoke();
                }
            });
            if (getUiStates().LIZ.LIZJ) {
                view.setAlpha(0.34f);
                View view2 = this.a;
                if (view2 != null) {
                    view2.setEnabled(false);
                }
            } else {
                View view3 = this.a;
                if (view3 != null) {
                    view3.setEnabled(true);
                }
            }
        }
        View viewFindViewById = findViewById(R.id.lnf);
        View viewFindViewById2 = findViewById(R.id.m8c);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setBackground(LLJJIJIIJIL(MomentStylePublisherBottomButtonColor.LIZ().LIZ()));
        }
        if (getUiStates().LIZ.LJ) {
            TextView textView = (TextView) findViewById(R.id.tv_left_text);
            if (textView != null) {
                textView.setText(C301900zW.LIZ());
            }
            SmartImageView smartImageView = (SmartImageView) findViewById(R.id.iv_left_icon);
            if (smartImageView != null) {
                LLJJIJIL(R.drawable.__res_0x7f083312, smartImageView, C303100zi.LIZ(), MomentStylePublisherBottomButtonColor.LIZ().LIZIZ());
            }
            this.d = viewFindViewById2;
            if (viewFindViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 4233));
            }
            if (viewFindViewById != null) {
                C1473905j4.LIZJ(viewFindViewById, C301900zW.LIZ(), C301900zW.LIZ());
            }
        } else {
            TextView textView2 = (TextView) findViewById(R.id.tv_left_text);
            if (textView2 != null) {
                textView2.setText(C301800zV.LIZ());
            }
            SmartImageView smartImageView2 = (SmartImageView) findViewById(R.id.iv_left_icon);
            if (smartImageView2 != null) {
                LLJJIJIL(R.drawable.__res_0x7f08277e, smartImageView2, C303100zi.LIZ(), MomentStylePublisherBottomButtonColor.LIZ().LIZIZ());
            }
            this.e = viewFindViewById2;
            if (viewFindViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS16S0200000_2(this, viewFindViewById2, 1131));
            }
            if (viewFindViewById != null) {
                C1473905j4.LIZJ(viewFindViewById, C301800zV.LIZ(), C301800zV.LIZ());
            }
        }
        View viewFindViewById3 = findViewById(R.id.r5__res_0x7f0a77b1);
        View viewFindViewById4 = findViewById(R.id.nf__res_0x7f0a5a76);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setBackground(LLJJIJIIJIL(MomentStylePublisherBottomButtonColor.LIZ().LIZJ()));
        }
        if (getUiStates().LIZ.LJFF) {
            TextView textView3 = (TextView) findViewById(R.id.tv_right_text);
            if (textView3 != null) {
                textView3.setText(C302100zY.LIZ());
            }
            SmartImageView smartImageView3 = (SmartImageView) findViewById(R.id.iv_right_icon);
            if (smartImageView3 != null) {
                String stringValue2 = SettingsManager.getInstance().getStringValue("moment_mini_publish_save_image", "");
                Intrinsics.checkNotNullExpressionValue(stringValue2, "getStringValue(...)");
                LLJJIJIL(R.drawable.__res_0x7f08277f, smartImageView3, stringValue2, MomentStylePublisherBottomButtonColor.LIZ().LIZLLL());
            }
            this.f = viewFindViewById4;
            if (viewFindViewById4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById4, new ACListenerS40S0100000_2(this, 4234));
            }
            if (viewFindViewById3 != null) {
                C1473905j4.LIZJ(viewFindViewById3, C302100zY.LIZ(), C302100zY.LIZ());
            }
        } else {
            View viewFindViewById5 = findViewById(R.id.tv_right_text);
            if (viewFindViewById5 instanceof DmtTextView) {
                dmtTextView = (DmtTextView) viewFindViewById5;
            } else {
                dmtTextView = null;
            }
            this.c = dmtTextView;
            if (dmtTextView != null) {
                dmtTextView.setText(C302000zX.LIZ());
            }
            SmartImageView smartImageView4 = (SmartImageView) findViewById(R.id.iv_right_icon);
            if (smartImageView4 != null) {
                String stringValue3 = SettingsManager.getInstance().getStringValue("moment_mini_publish_next_image", "");
                Intrinsics.checkNotNullExpressionValue(stringValue3, "getStringValue(...)");
                LLJJIJIL(R.drawable.__res_0x7f082786, smartImageView4, stringValue3, MomentStylePublisherBottomButtonColor.LIZ().LIZLLL());
            }
            this.b = viewFindViewById4;
            if (viewFindViewById4 != null) {
                C1373670lk2.LIZLLL(viewFindViewById4, new ALambdaS833S0100000_2(this, 430));
            }
            if (viewFindViewById3 != null) {
                C1473905j4.LIZJ(viewFindViewById3, C302000zX.LIZ(), C302000zX.LIZ());
            }
        }
        this.g = findViewById(R.id.s_3_res_0x7f0a7eae);
        TextView textView4 = (TextView) findViewById(R.id.po6);
        this.h = textView4;
        if (textView4 != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                typefaceCreate = Typeface.create(null, 600, false);
            } else {
                typefaceCreate = Typeface.DEFAULT_BOLD;
            }
            textView4.setTypeface(typefaceCreate);
        }
        View view4 = this.g;
        if (view4 != null) {
            C1373670lk2.LIZLLL(view4, new ALambdaS833S0100000_2(this, 429));
            C1473905j4.LIZIZ(view4);
            getUiActions().LJII.invoke(this.h, view4);
        }
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniMomentStyleBottomBarScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C763830Tr0) obj).LIZIZ);
            }
        }), new ALambdaS913S0100000_29(this, 673));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniMomentStyleBottomBarScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C763830Tr0) obj).LIZJ);
            }
        }), new ALambdaS913S0100000_29(this, 674));
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniMomentStyleBottomBarScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C763830Tr0) obj).LJI;
            }
        }, null, new ALambdaS913S0100000_29(this, 675), 2, null);
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniMomentStyleBottomBarScene$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C763830Tr0) obj).LJII);
            }
        }), new ALambdaS886S0100000_2(this, 395));
        if (getUiStates().LIZ.LJ) {
            observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniMomentStyleBottomBarScene$initObserver$9
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C763830Tr0) obj).LJIIIIZZ);
                }
            }), new ALambdaS913S0100000_29(this, 672));
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e0a, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void LLJJIJIL(int i, SmartImageView smartImageView, String str, String str2) {
        if (str != null && str.length() != 0) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.LJIJI = i;
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.display();
        } else {
            smartImageView.setActualImageResource(i);
        }
        if (str2 != null) {
            smartImageView.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2));
        }
    }
}
