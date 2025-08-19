package X;

import Y.ACListenerS5S0201000_7;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Cdd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C322380Cdd extends FrameLayout {
    public final InterfaceC322420Cdh a;
    public final String b;
    public final List<C322400Cdf> c;
    public final LinearLayout d;
    public final View e;
    public final View f;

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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea5.ind1.AnchorV4TabIndicator", "com_bytedance_android_shopping_anchorv4_voavhs_head_indicator_AnchorV4TabIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(List<String> indicatorTags, List<String> tabTypes) {
        int color;
        float f;
        float f2;
        int i;
        Intrinsics.checkNotNullParameter(indicatorTags, "indicatorTags");
        Intrinsics.checkNotNullParameter(tabTypes, "tabTypes");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.d);
        ((ArrayList) this.c).clear();
        int i2 = 0;
        for (Object obj : indicatorTags) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            TextView textView = new TextView(context);
            int[] iArr = new int[2];
            iArr[0] = -16777216;
            C322150CdG.LIZ.getClass();
            if (C322150CdG.LIZIZ()) {
                String str2 = this.b;
                if (str2 != null && !Intrinsics.areEqual(str2, "#FFF6F6F9")) {
                    color = ResUtilKt.getColor(R.color.__res_0x7f061971);
                } else {
                    color = ResUtilKt.getColor(R.color.__res_0x7f06196d);
                }
            } else {
                color = -1;
            }
            iArr[1] = color;
            ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{android.R.attr.state_selected}, new int[0]}, iArr);
            Context context2 = textView.getContext();
            float f3 = 10.0f;
            if (C322150CdG.LIZIZ()) {
                f = 8.0f;
            } else {
                f = 10.0f;
            }
            int iDip2Px = (int) UIUtils.dip2Px(context2, f);
            Context context3 = textView.getContext();
            if (C322150CdG.LIZIZ()) {
                f2 = 2.0f;
            } else {
                f2 = 2.5f;
            }
            int iDip2Px2 = (int) UIUtils.dip2Px(context3, f2);
            if (!C322150CdG.LIZ()) {
                f3 = 12.0f;
            }
            textView.setTextSize(f3);
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            textView.setTextColor(colorStateList);
            textView.setPadding(iDip2Px, iDip2Px2, iDip2Px, iDip2Px2);
            textView.setText(str);
            textView.setGravity(17);
            C322400Cdf c322400Cdf = new C322400Cdf(textView, str, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS5S0201000_7(i2, this, c322400Cdf, 7));
            LinearLayout linearLayout = this.d;
            if (C322150CdG.LIZIZ()) {
                i = 20;
            } else {
                i = 24;
            }
            linearLayout.addView(textView, new FrameLayout.LayoutParams(-2, C357840Dtj.LIZIZ(Integer.valueOf(i))));
            ((ArrayList) this.c).add(c322400Cdf);
            i2 = i3;
        }
        LIZ(0, (String) CollectionsKt___CollectionsKt.getOrNull(tabTypes, 0), true);
    }

    public final void LIZ(final int i, String str, boolean z) {
        C322400Cdf next;
        final View view;
        C322400Cdf c322400Cdf = (C322400Cdf) CollectionsKt___CollectionsKt.getOrNull(this.c, i);
        final View view2 = null;
        if (c322400Cdf != null) {
            boolean z2 = c322400Cdf.LIZLLL;
            boolean z3 = c322400Cdf.LJ;
            InterfaceC322420Cdh interfaceC322420Cdh = this.a;
            if (interfaceC322420Cdh != null) {
                interfaceC322420Cdh.LIZIZ(i, z2, z3, z, str, null);
            }
            c322400Cdf.LIZLLL = false;
        } else {
            c322400Cdf = null;
        }
        Iterator<C322400Cdf> it = this.c.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.LIZ.isSelected()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C322400Cdf c322400Cdf2 = next;
        if (c322400Cdf2 != null) {
            view2 = c322400Cdf2.LIZ;
        }
        C322400Cdf c322400Cdf3 = (C322400Cdf) CollectionsKt___CollectionsKt.getOrNull(this.c, i);
        if (c322400Cdf3 == null || (view = c322400Cdf3.LIZ) == null || Intrinsics.areEqual(view2, view)) {
            return;
        }
        if (z) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Cbl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final C322380Cdd c322380Cdd = this.a;
                    View view3 = c322380Cdd.e;
                    final int i2 = i;
                    final View view4 = view;
                    TimonTransmit.android_view_View_post(view3, new Runnable() { // from class: X.0Cd1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int iLIZIZ;
                            int iLIZIZ2;
                            ViewGroup.MarginLayoutParams marginLayoutParams;
                            View view5 = c322380Cdd.e;
                            View view6 = view4;
                            ViewGroup.LayoutParams layoutParams = view5.getLayoutParams();
                            layoutParams.width = view6.getWidth();
                            int height = view6.getHeight();
                            C322150CdG.LIZ.getClass();
                            if (C322150CdG.LIZIZ()) {
                                iLIZIZ = C357840Dtj.LIZIZ(2);
                            } else {
                                iLIZIZ = C357840Dtj.LIZIZ(0);
                            }
                            layoutParams.height = height - iLIZIZ;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, layoutParams);
                            if (i2 > 0) {
                                int left = view4.getLeft();
                                if (C322150CdG.LIZIZ()) {
                                    iLIZIZ2 = C357840Dtj.LIZIZ(1);
                                } else {
                                    iLIZIZ2 = C357840Dtj.LIZIZ(0);
                                }
                                int i3 = left + iLIZIZ2;
                                View view7 = c322380Cdd.e;
                                ViewGroup.LayoutParams layoutParams2 = view7.getLayoutParams();
                                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                                    marginLayoutParams.leftMargin = i3;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view7, marginLayoutParams);
                                }
                            }
                        }
                    });
                }
            });
        } else if (view2 != null) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0Cde
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator animation) {
                    int i2;
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Object animatedValue = animation.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    float fFloatValue = ((Float) animatedValue).floatValue();
                    View view3 = this.a.e;
                    View view4 = view2;
                    View view5 = view;
                    ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.leftMargin = (int) (view4.getLeft() + ((view5.getLeft() - view4.getLeft()) * fFloatValue));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, marginLayoutParams);
                    }
                    View view6 = this.a.e;
                    View view7 = view2;
                    View view8 = view;
                    ViewGroup.LayoutParams layoutParams2 = view6.getLayoutParams();
                    layoutParams2.width = (int) (view7.getWidth() + ((view8.getWidth() - view7.getWidth()) * fFloatValue));
                    C322150CdG.LIZ.getClass();
                    if (C322150CdG.LIZIZ()) {
                        i2 = 20;
                    } else {
                        i2 = 24;
                    }
                    layoutParams2.height = C357840Dtj.LIZIZ(Integer.valueOf(i2));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, layoutParams2);
                }
            });
            duration.start();
        }
        for (C322400Cdf c322400Cdf4 : this.c) {
            c322400Cdf4.LIZ.setSelected(Intrinsics.areEqual(c322400Cdf, c322400Cdf4));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C322380Cdd(Context context, InterfaceC322420Cdh interfaceC322420Cdh, String str, int i) {
        Drawable drawable;
        int i2;
        Drawable drawable2;
        super(context, null, 0);
        interfaceC322420Cdh = (i & 8) != 0 ? null : interfaceC322420Cdh;
        str = (i & 16) != 0 ? null : str;
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = interfaceC322420Cdh;
        this.b = str;
        this.c = new ArrayList();
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d3402, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kky);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kkg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.d = linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kki);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        C322150CdG.LIZ.getClass();
        if (C322150CdG.LIZ()) {
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            layoutParams.height = C357840Dtj.LIZIZ(20);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            layoutParams2.height = C357840Dtj.LIZIZ(20);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
            if (C322150CdG.LIZIZ()) {
                if (str != null && !Intrinsics.areEqual(str, "#FFF6F6F9")) {
                    drawable = ResUtilKt.getDrawable(R.drawable.__res_0x7f081103);
                } else {
                    drawable = ResUtilKt.getDrawable(R.drawable.__res_0x7f081104);
                }
            } else {
                drawable = ResUtilKt.getDrawable(R.drawable.__res_0x7f081105);
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundDrawable(drawable);
            ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
            if (C322150CdG.LIZIZ()) {
                i2 = 18;
            } else {
                i2 = 24;
            }
            layoutParams3.height = C357840Dtj.LIZIZ(Integer.valueOf(i2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, layoutParams3);
            if (C322150CdG.LIZIZ()) {
                drawable2 = ResUtilKt.getDrawable(R.drawable.__res_0x7f08042b);
            } else {
                drawable2 = ResUtilKt.getDrawable(R.drawable.__res_0x7f080439);
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundDrawable(drawable2);
        }
    }
}
