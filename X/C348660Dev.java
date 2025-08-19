package X;

import Y.ACListenerS18S0200000_4;
import Y.ACListenerS44S0100000_7;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.sku.SkuStatusDetail;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.richtext.SpanUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Dev, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348660Dev extends ConstraintLayout {
    public final InterfaceC349250Dfs a;
    public boolean b;
    public C348730Df2 c;
    public boolean d;
    public boolean e;
    public final ConstraintLayout f;
    public final ConstraintLayout g;
    public final SimpleDraweeView h;
    public final TextView i;
    public final ImageView j;
    public final ConstraintLayout k;
    public final SimpleDraweeView l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f1526m;
    public final TextView n;
    public final TextView o;
    public SkuViewModel p;
    public int q;
    public Function1<? super Integer, Unit> r;

    private final int getAtmosphereColor() {
        QLiveData<Integer> qLiveData;
        Integer value;
        SkuViewModel skuViewModel = this.p;
        if (skuViewModel != null && (qLiveData = skuViewModel.V3) != null && (value = qLiveData.getValue()) != null) {
            if (value.intValue() == 2) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#9E2DF5");
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF3B52");
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF3B52");
    }

    public final void H1() {
        SkuStatusDetail skuStatusDetail;
        L1();
        this.g.setAlpha(0.34f);
        this.k.setAlpha(0.34f);
        if (ECExperiments.LJIILIIL()) {
            this.j.setVisibility(0);
        } else {
            this.j.setVisibility(8);
        }
        C348730Df2 c348730Df2 = this.c;
        if (c348730Df2 != null) {
            skuStatusDetail = c348730Df2.LJIIIIZZ;
        } else {
            skuStatusDetail = null;
        }
        T1(skuStatusDetail, false);
        this.j.setVisibility(8);
    }

    public final void P1() {
        C348730Df2 c348730Df2;
        if (!this.b || ((c348730Df2 = this.c) != null && !c348730Df2.LJII)) {
            H1();
            return;
        }
        SkuStatusDetail skuStatusDetail = null;
        if (this.d) {
            I1();
            C348730Df2 c348730Df22 = this.c;
            if (c348730Df22 != null) {
                skuStatusDetail = c348730Df22.LJIIIIZZ;
            }
            T1(skuStatusDetail, true);
            return;
        }
        L1();
        C348730Df2 c348730Df23 = this.c;
        if (c348730Df23 != null) {
            skuStatusDetail = c348730Df23.LJIIIIZZ;
        }
        T1(skuStatusDetail, false);
    }

    public final int getCurrentPosition() {
        String str;
        SkuViewModel skuViewModel;
        List<String> list;
        C348730Df2 c348730Df2 = this.c;
        if (c348730Df2 != null && (str = c348730Df2.LIZ) != null && (skuViewModel = this.p) != null && (list = skuViewModel.F) != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (TextUtils.equals(str, list.get(i))) {
                    return i + 1;
                }
            }
        }
        return 0;
    }

    public final void L1() {
        this.g.setAlpha(1.0f);
        this.k.setAlpha(1.0f);
        if (this.e) {
            this.i.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
            this.i.setTypeface(Typeface.defaultFromStyle(0));
            this.g.setBackgroundResource(R.drawable.__res_0x7f085b92);
            this.j.setVisibility(0);
        } else {
            this.f1526m.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
            this.n.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
            this.f1526m.setTypeface(Typeface.defaultFromStyle(0));
            this.n.setTypeface(Typeface.defaultFromStyle(0));
            this.k.setBackgroundResource(R.drawable.__res_0x7f085b92);
            if (ECExperiments.LJIILIIL()) {
                this.j.setVisibility(0);
            } else {
                this.j.setVisibility(8);
            }
        }
        this.o.setVisibility(4);
    }

    public final void I1() {
        this.g.setAlpha(1.0f);
        this.k.setAlpha(1.0f);
        int atmosphereColor = getAtmosphereColor();
        if (this.e) {
            this.i.setTextColor(atmosphereColor);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(DimensUtilKt.getDpFloat(6));
            gradientDrawable.setColor(C349340Dg1.LIZ(0.05f, atmosphereColor));
            gradientDrawable.setStroke(com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(1), C349340Dg1.LIZ(0.5f, atmosphereColor));
            this.g.setBackgroundDrawable(gradientDrawable);
            this.i.setTypeface(Typeface.defaultFromStyle(1));
            this.j.setVisibility(0);
        } else {
            this.f1526m.setTextColor(atmosphereColor);
            this.n.setTextColor(atmosphereColor);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setCornerRadius(DimensUtilKt.getDpFloat(6));
            gradientDrawable2.setColor(C349340Dg1.LIZ(0.05f, atmosphereColor));
            gradientDrawable2.setStroke(com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(1), C349340Dg1.LIZ(0.5f, atmosphereColor));
            this.k.setBackgroundDrawable(gradientDrawable2);
            this.f1526m.setTypeface(Typeface.defaultFromStyle(1));
            this.n.setTypeface(Typeface.defaultFromStyle(1));
            if (ECExperiments.LJIILIIL()) {
                this.j.setVisibility(0);
            } else {
                this.j.setVisibility(8);
            }
        }
        this.o.setVisibility(4);
    }

    public final void setItemClickListener(InterfaceC2161508Sc clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS18S0200000_4(this, clickListener, 2));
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.v.spe21", "com_bytedance_android_ec_common_impl_sku_view_SpecItemOptimizeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void Q1(final C348730Df2 c348730Df2) {
        boolean z;
        boolean z2;
        int dp;
        int dp2;
        String str;
        String str2;
        if (c348730Df2 == null) {
            return;
        }
        if (this.e) {
            this.g.setVisibility(0);
            this.j.setVisibility(0);
            this.k.setVisibility(8);
            SimpleDraweeView simpleDraweeView = this.h;
            Map<String, String> map = c348730Df2.LJI;
            if (map != null) {
                str2 = map.get(c348730Df2.LIZ);
            } else {
                str2 = null;
            }
            ECFrescoHelper.bindImage(simpleDraweeView, str2);
            this.i.setText(c348730Df2.LIZIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.j, new ACListenerS44S0100000_7(this, 8));
            try {
                int screenWidth = UIUtils.getScreenWidth(getContext());
                this.f.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                int dp3 = ((((((((screenWidth - com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(8)) - com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(8)) - com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(12)) - com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(8)) - com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(8)) - com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(8)) - com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(4)) - com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(3)) / 3;
                float f = dp3;
                float dp4 = f / com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(106);
                ConstraintLayout constraintLayout = this.f;
                ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                layoutParams.width = dp3;
                layoutParams.height = (int) (f * (com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(149) / com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(106)));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, layoutParams);
                int dp5 = (int) (dp4 * com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(104));
                SimpleDraweeView simpleDraweeView2 = this.h;
                ViewGroup.LayoutParams layoutParams2 = simpleDraweeView2.getLayoutParams();
                layoutParams2.width = dp5;
                layoutParams2.height = dp5;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView2, layoutParams2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.v.spe21", "adjbigpiclay", "java/lang/Exception", ProfileManager.VERSION);
            }
            ECUrlModel eCUrlModel = c348730Df2.LJ;
            if (eCUrlModel != null) {
                ECFrescoHelper.loadBitmapSynchronized(eCUrlModel, 0, 0, new ECFrescoHelper.ConsumerC() { // from class: X.0DfF
                    @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.ConsumerC
                    public final void accept(Object obj) {
                        final Bitmap bitmap = (Bitmap) obj;
                        final C348660Dev c348660Dev = this.LIZ;
                        final C348730Df2 c348730Df22 = c348730Df2;
                        TimonTransmit.android_view_View_post(c348660Dev, new Runnable() { // from class: X.0DfD
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                SpanUtils spanUtilsWith = SpanUtils.with(c348660Dev.i);
                                spanUtilsWith.appendImage(bitmap, 2);
                                spanUtilsWith.append(" ");
                                spanUtilsWith.append(c348730Df22.LIZIZ);
                                spanUtilsWith.create();
                            }
                        });
                    }
                });
            } else {
                SpanUtils spanUtilsWith = SpanUtils.with(this.i);
                spanUtilsWith.append(c348730Df2.LIZIZ);
                spanUtilsWith.create();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.i.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0DfC
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    if (this.a.i.getLineCount() > 1) {
                        this.a.i.setTextSize(13.0f);
                        this.a.i.setGravity(16);
                    } else {
                        this.a.i.setTextSize(14.0f);
                        this.a.i.setGravity(17);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.i.getViewTreeObserver(), this);
                }
            });
            return;
        }
        this.g.setVisibility(8);
        this.j.setVisibility(8);
        this.k.setVisibility(0);
        this.f1526m.setText(c348730Df2.LIZIZ);
        String str3 = c348730Df2.LIZJ;
        if (str3 != null && str3.length() != 0) {
            this.n.setVisibility(0);
            this.n.setText(c348730Df2.LIZJ);
        } else {
            this.n.setVisibility(8);
        }
        Map<String, String> map2 = c348730Df2.LJFF;
        if (map2 != null && (str = map2.get(c348730Df2.LIZ)) != null) {
            this.l.setVisibility(0);
            ECFrescoHelper.bindImage(this.l, str);
        } else {
            this.l.setVisibility(8);
        }
        ECUrlModel eCUrlModel2 = c348730Df2.LJ;
        if (eCUrlModel2 != null) {
            ECFrescoHelper.loadBitmapSynchronized(eCUrlModel2, 0, 0, new ECFrescoHelper.ConsumerC() { // from class: X.0DfG
                @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.ConsumerC
                public final void accept(Object obj) {
                    final Bitmap bitmap = (Bitmap) obj;
                    final C348660Dev c348660Dev = this.LIZ;
                    final C348730Df2 c348730Df22 = c348730Df2;
                    TimonTransmit.android_view_View_post(c348660Dev, new Runnable() { // from class: X.0DfE
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            SpanUtils spanUtilsWith2 = SpanUtils.with(c348660Dev.f1526m);
                            spanUtilsWith2.appendImage(bitmap, 2);
                            spanUtilsWith2.append(" ");
                            spanUtilsWith2.append(c348730Df22.LIZIZ);
                            spanUtilsWith2.create();
                        }
                    });
                }
            });
        } else {
            SpanUtils spanUtilsWith2 = SpanUtils.with(this.f1526m);
            spanUtilsWith2.append(c348730Df2.LIZIZ);
            spanUtilsWith2.create();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.f1526m.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0DfH
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                if (this.a.f1526m.getLineCount() > 1) {
                    this.a.f1526m.setTextSize(13.0f);
                } else {
                    this.a.f1526m.setTextSize(14.0f);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.f1526m.getViewTreeObserver(), this);
            }
        });
        if (this.l.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.f1526m.setPadding(com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(8), 0, com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(12), 0);
        } else if (this.n.getVisibility() == 0) {
            this.f1526m.setPadding(com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(16), 0, com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(8), 0);
        } else {
            this.f1526m.setPadding(com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(16), 0, com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(16), 0);
        }
        int screenWidth2 = UIUtils.getScreenWidth(getContext());
        ConstraintLayout constraintLayout2 = this.f;
        ViewGroup.LayoutParams layoutParams3 = constraintLayout2.getLayoutParams();
        layoutParams3.width = -2;
        layoutParams3.height = -2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, layoutParams3);
        if (this.n.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            this.f.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredWidth = this.f.getMeasuredWidth();
            int dp6 = (((screenWidth2 - com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(16)) - com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(24)) - com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(12)) / 2;
            TextView textView = this.f1526m;
            ViewGroup.LayoutParams layoutParams4 = textView.getLayoutParams();
            layoutParams4.width = com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams4);
            if (measuredWidth > dp6) {
                ConstraintLayout constraintLayout3 = this.k;
                ViewGroup.LayoutParams layoutParams5 = constraintLayout3.getLayoutParams();
                layoutParams5.width = ((screenWidth2 - com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(16)) - com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(24)) - com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(6);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout3, layoutParams5);
                return;
            }
            ConstraintLayout constraintLayout4 = this.k;
            ViewGroup.LayoutParams layoutParams6 = constraintLayout4.getLayoutParams();
            layoutParams6.width = dp6;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout4, layoutParams6);
            return;
        }
        TextView textView2 = this.f1526m;
        ViewGroup.LayoutParams layoutParams7 = textView2.getLayoutParams();
        layoutParams7.width = -2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams7);
        TextView textView3 = this.f1526m;
        if (this.l.getVisibility() == 0) {
            dp = ((screenWidth2 - com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(16)) - com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(24)) - com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(6);
            dp2 = com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(48);
        } else {
            dp = ((screenWidth2 - com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(16)) - com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(24)) - com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(6);
            dp2 = com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(20);
        }
        textView3.setMaxWidth(dp - dp2);
    }

    public final void E1(int i, C348730Df2 c348730Df2) {
        Map<String, String> map;
        if (i == 0 && !this.e) {
            boolean z = false;
            SkuViewModel skuViewModel = this.p;
            if (skuViewModel != null) {
                if (c348730Df2 != null && (map = c348730Df2.LJFF) != null) {
                    z = !map.isEmpty();
                }
                skuViewModel.l4 = z;
            }
        }
    }

    public final void D1(C348730Df2 viewInfo, String str) {
        Intrinsics.checkNotNullParameter(viewInfo, "viewInfo");
        this.c = viewInfo.LIZ();
        if (this.b && viewInfo.LJII) {
            InterfaceC349250Dfs interfaceC349250Dfs = this.a;
            if (interfaceC349250Dfs != null && interfaceC349250Dfs.getCheckedItemViewInfo() != null && TextUtils.equals(str, viewInfo.LIZ)) {
                I1();
                T1(viewInfo.LJIIIIZZ, true);
                this.d = true;
                return;
            } else {
                L1();
                T1(viewInfo.LJIIIIZZ, false);
                this.d = false;
                return;
            }
        }
        H1();
        this.d = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C348660Dev(Context context, C348520Deh c348520Deh) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = c348520Deh;
        ViewGroup.inflate(context, R.layout.__res_0x7f0d34b8, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dsx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dm7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.g = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wzx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.h = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1r__res_0x7f0ab49f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.i = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mnk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.j = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dsn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.k = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w0e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.l = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2_g_res_0x7f0abe44);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.f1526m = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2_f_res_0x7f0abe43);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.n = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2_5_res_0x7f0abe35);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.o = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: X.0Df9
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                String str;
                C348730Df2 checkedItemViewInfo;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                C348730Df2 c348730Df2 = this.a.c;
                if (c348730Df2 != null && c348730Df2.LJII) {
                    info.setCheckable(true);
                    InterfaceC349250Dfs interfaceC349250Dfs = this.a.a;
                    String str2 = null;
                    if (interfaceC349250Dfs != null && (checkedItemViewInfo = interfaceC349250Dfs.getCheckedItemViewInfo()) != null) {
                        str = checkedItemViewInfo.LIZ;
                    } else {
                        str = null;
                    }
                    C348730Df2 c348730Df22 = this.a.c;
                    if (c348730Df22 != null) {
                        str2 = c348730Df22.LIZ;
                    }
                    info.setChecked(Intrinsics.areEqual(str, str2));
                    return;
                }
                info.setCheckable(false);
            }
        });
    }

    public final void T1(SkuStatusDetail skuStatusDetail, boolean z) {
        String desc;
        String descBgColor;
        SkuStatusDetail skuStatusDetail2;
        String desc2;
        SkuStatusDetail skuStatusDetail3;
        Drawable drawableMutate;
        SkuStatusDetail skuStatusDetail4;
        SkuStatusDetail skuStatusDetail5;
        if (skuStatusDetail == null) {
            return;
        }
        int i = 8;
        if (skuStatusDetail.canAppointNoStock()) {
            if (z) {
                this.g.setAlpha(1.0f);
                this.k.setAlpha(1.0f);
                int atmosphereColor = getAtmosphereColor();
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
                if (this.e) {
                    this.i.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setCornerRadius(DimensUtilKt.getDpFloat(6));
                    gradientDrawable.setColor(C349340Dg1.LIZ(0.05f, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor));
                    gradientDrawable.setStroke(com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(1), C349340Dg1.LIZ(0.5f, atmosphereColor));
                    this.g.setBackgroundDrawable(gradientDrawable);
                    this.i.setTypeface(Typeface.defaultFromStyle(0));
                    this.j.setVisibility(0);
                } else {
                    this.f1526m.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
                    this.n.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    gradientDrawable2.setCornerRadius(DimensUtilKt.getDpFloat(6));
                    gradientDrawable2.setColor(C349340Dg1.LIZ(0.05f, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor));
                    gradientDrawable2.setStroke(com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(1), C349340Dg1.LIZ(0.5f, atmosphereColor));
                    this.k.setBackgroundDrawable(gradientDrawable2);
                    this.f1526m.setTypeface(Typeface.defaultFromStyle(0));
                    this.n.setTypeface(Typeface.defaultFromStyle(0));
                    if (ECExperiments.LJIILIIL()) {
                        this.j.setVisibility(0);
                    } else {
                        this.j.setVisibility(8);
                    }
                }
            } else {
                this.g.setAlpha(1.0f);
                this.k.setAlpha(1.0f);
                if (this.e) {
                    this.i.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
                    this.i.setTypeface(Typeface.defaultFromStyle(0));
                    this.g.setBackgroundResource(R.drawable.__res_0x7f085b92);
                    this.j.setVisibility(0);
                } else {
                    this.f1526m.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
                    this.n.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
                    this.f1526m.setTypeface(Typeface.defaultFromStyle(0));
                    this.n.setTypeface(Typeface.defaultFromStyle(0));
                    this.k.setBackgroundResource(R.drawable.__res_0x7f085b92);
                    if (ECExperiments.LJIILIIL()) {
                        this.j.setVisibility(0);
                    } else {
                        this.j.setVisibility(8);
                    }
                }
            }
        }
        TextView textView = this.o;
        C348730Df2 c348730Df2 = this.c;
        if (c348730Df2 == null || (skuStatusDetail5 = c348730Df2.LJIIIIZZ) == null || (desc = skuStatusDetail5.getDesc()) == null) {
            desc = "";
        }
        textView.setText(desc);
        ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
        C348730Df2 c348730Df22 = this.c;
        String fontColor = null;
        if (c348730Df22 != null && (skuStatusDetail4 = c348730Df22.LJIIIIZZ) != null) {
            descBgColor = skuStatusDetail4.getDescBgColor();
        } else {
            descBgColor = null;
        }
        eCColorUtils.getClass();
        Integer numLIZIZ = ECColorUtils.LIZIZ(descBgColor);
        if (numLIZIZ != null) {
            int iIntValue = numLIZIZ.intValue();
            ResourceHelper.Companion companion = ResourceHelper.Companion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Drawable drawable = companion.getDrawable(context, R.drawable.__res_0x7f085b90);
            if (drawable != null) {
                drawableMutate = drawable.mutate();
                if (drawableMutate != null) {
                    drawableMutate.setColorFilter(iIntValue, PorterDuff.Mode.SRC_IN);
                }
            } else {
                drawableMutate = null;
            }
            this.o.setBackground(drawableMutate);
        }
        C348730Df2 c348730Df23 = this.c;
        if (c348730Df23 != null && (skuStatusDetail3 = c348730Df23.LJIIIIZZ) != null) {
            fontColor = skuStatusDetail3.getFontColor();
        }
        Integer numLIZIZ2 = ECColorUtils.LIZIZ(fontColor);
        if (numLIZIZ2 != null) {
            this.o.setTextColor(numLIZIZ2.intValue());
        }
        TextView textView2 = this.o;
        C348730Df2 c348730Df24 = this.c;
        if (c348730Df24 != null && (skuStatusDetail2 = c348730Df24.LJIIIIZZ) != null && (desc2 = skuStatusDetail2.getDesc()) != null && desc2.length() != 0) {
            i = 0;
        }
        textView2.setVisibility(i);
    }
}
