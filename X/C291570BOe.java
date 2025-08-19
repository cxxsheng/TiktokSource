package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Arrays;
import java.util.Locale;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BOe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C291570BOe extends RelativeLayout implements IIndicatorView {
    public final String a;
    public final TextView b;
    public Function0<Unit> c;
    public final View d;
    public int e;
    public int f;

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView
    public final void onDataChanged(TransitionPagerAdapter<?> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public final void onTransitionChanged(int i, float f) {
    }

    public final int getCount() {
        return this.e;
    }

    public final int getCurrentPos() {
        return this.f;
    }

    public final void LIZ() {
        TextView textView = this.b;
        if (textView != null) {
            String str = String.format(Locale.getDefault(), this.a, Arrays.copyOf(new Object[]{Integer.valueOf(this.f + 1), Integer.valueOf(this.e)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
        }
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView
    public final void onPageSelected(int i) {
        setCurrentPos(i);
    }

    public final void setCount(int i) {
        this.e = i;
        LIZ();
    }

    public final void setCurrentPos(int i) {
        this.f = i;
        LIZ();
    }

    public final void setOnBackPressListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c = listener;
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public final void onTransitionBegin(int i) {
        if (i != 0 && i != 3) {
            return;
        }
        setVisibility(8);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public final void onTransitionEnd(int i) {
        if (i != 0 && i != 1) {
            return;
        }
        setVisibility(0);
    }

    public final void setOnClickDetailButton(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        View view = this.d;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(listener, 58));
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.gallery2.op.TopIndexIndicator", "com_bytedance_android_ec_core_gallery2_opt_TopIndexIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView
    public final void onAttach(int i, TransitionPagerAdapter<?> transitionPagerAdapter) {
        IIndicatorView.DefaultImpls.onAttach(this, i, transitionPagerAdapter);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView
    public final void onDetach(int i, TransitionPagerAdapter<?> transitionPagerAdapter) {
        IIndicatorView.DefaultImpls.onDetach(this, i, transitionPagerAdapter);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C291570BOe(Context context, boolean z, InterfaceC291580BOf interfaceC291580BOf) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "%s/%s";
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, DimensUtilKt.getDp(44));
        layoutParams.topMargin = DimensUtilKt.getDp(36);
        layoutParams.rightMargin = DimensUtilKt.getDp(16);
        layoutParams.leftMargin = DimensUtilKt.getDp(16);
        setGravity(48);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTextColor(-1);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        textView.setPadding(DimensUtilKt.getDp(25), DimensUtilKt.getDp(6), DimensUtilKt.getDp(25), DimensUtilKt.getDp(6));
        layoutParams2.addRule(13);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
        textView.setMinimumWidth(DimensUtilKt.getDp(84));
        textView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061939));
        C337470D4s.LJI(textView, true, 90.0f, 90.0f, 90.0f, 90.0f);
        this.b = textView;
        addView(textView);
        View imageView = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(DimensUtilKt.getDp(24), DimensUtilKt.getDp(24));
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams3);
        imageView.setBackgroundResource(R.drawable.__res_0x7f082158);
        imageView.setContentDescription(ResUtilKt.getString(R.string.__res_0x7f11277b));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 57));
        addView(imageView);
        if (z) {
            LinearLayout linearLayout = new LinearLayout(context);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams4.addRule(21);
            layoutParams4.addRule(15);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams4);
            linearLayout.setPadding(DimensUtilKt.getDp(10), DimensUtilKt.getDp(2), DimensUtilKt.getDp(6), DimensUtilKt.getDp(2));
            linearLayout.setGravity(16);
            linearLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060825));
            C337470D4s.LJI(linearLayout, true, 17.0f, 17.0f, 17.0f, 17.0f);
            TextView textView2 = new TextView(context);
            textView2.setText(R.string.__res_0x7f11277c);
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white));
            textView2.setTextSize(15.0f);
            linearLayout.addView(textView2);
            ImageView imageView2 = new ImageView(context);
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(DimensUtilKt.getDp(12), DimensUtilKt.getDp(12));
            marginLayoutParams.leftMargin = DimensUtilKt.getDp(2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, marginLayoutParams);
            imageView2.setBackgroundResource(R.drawable.__res_0x7f082159);
            linearLayout.addView(imageView2);
            this.d = linearLayout;
            addView(linearLayout);
            if (interfaceC291580BOf != null) {
                interfaceC291580BOf.doEventTrack("gallery_viewer_module_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("module_name", "product_detail_entrance")));
            }
        }
    }
}
