package X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.voavhs.head.CommonFindSameElement;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Cdc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C322370Cdc extends FrameLayout implements InterfaceC320350CaM {
    public static final C2222908ga p = new C2222908ga();
    public final C320340CaL a;
    public final InterfaceC321930Ccu b;
    public final InterfaceC322420Cdh c;
    public final LinearLayout d;
    public final LinearLayout e;
    public final View f;
    public final View g;
    public final List<C322400Cdf> h;
    public TextView i;
    public TextView j;
    public String k;
    public final List<String> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1456m;
    public int n;
    public String o;

    @Override // X.InterfaceC320350CaM
    public final void LIZ(boolean z) {
    }

    @Override // X.InterfaceC320350CaM
    public final void LIZJ(List<String> titleTags, List<C321160Cbf> originTags, List<String> tabTypes) {
        Intrinsics.checkNotNullParameter(titleTags, "titleTags");
        Intrinsics.checkNotNullParameter(originTags, "originTags");
        Intrinsics.checkNotNullParameter(tabTypes, "tabTypes");
    }

    @Override // X.InterfaceC320350CaM
    public CommonFindSameElement getFindSameElement() {
        return null;
    }

    public final InterfaceC321930Ccu getLogAction() {
        return this.b;
    }

    public final C320340CaL getTabLogicInterceptor() {
        return this.a;
    }

    @Override // X.InterfaceC320350CaM
    public final void LJFF(boolean z) {
        C0DU9.LJII(this, z);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea5.ind1.AnchorV4FoldableTabIndicator", "com_bytedance_android_shopping_anchorv4_voavhs_head_indicator_AnchorV4FoldableTabIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(final int i, String str, boolean z) {
        C322400Cdf next;
        final View view;
        C322400Cdf c322400Cdf = (C322400Cdf) CollectionsKt___CollectionsKt.getOrNull(this.h, i);
        final View view2 = null;
        if (c322400Cdf != null) {
            boolean z2 = c322400Cdf.LIZLLL;
            boolean z3 = c322400Cdf.LJ;
            InterfaceC322420Cdh interfaceC322420Cdh = this.c;
            if (interfaceC322420Cdh != null) {
                interfaceC322420Cdh.LIZIZ(i, z2, z3, z, str, c322400Cdf.LIZJ);
            }
            c322400Cdf.LIZLLL = false;
        } else {
            c322400Cdf = null;
        }
        Iterator<C322400Cdf> it = this.h.iterator();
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
        C322400Cdf c322400Cdf3 = (C322400Cdf) CollectionsKt___CollectionsKt.getOrNull(this.h, i);
        if (c322400Cdf3 != null && (view = c322400Cdf3.LIZ) != null) {
            if (z) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.08SX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final C322370Cdc c322370Cdc = this.a;
                        View view3 = c322370Cdc.f;
                        final int i2 = i;
                        final View view4 = view;
                        TimonTransmit.android_view_View_post(view3, new Runnable() { // from class: X.08SW
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ViewGroup.MarginLayoutParams marginLayoutParams;
                                View view5 = c322370Cdc.f;
                                View view6 = view4;
                                ViewGroup.LayoutParams layoutParams = view5.getLayoutParams();
                                layoutParams.width = view6.getWidth();
                                layoutParams.height = view6.getHeight();
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, layoutParams);
                                if (i2 > 0) {
                                    View view7 = c322370Cdc.f;
                                    View view8 = view4;
                                    ViewGroup.LayoutParams layoutParams2 = view7.getLayoutParams();
                                    if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                                        marginLayoutParams.leftMargin = view8.getLeft();
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view7, marginLayoutParams);
                                    }
                                }
                            }
                        });
                    }
                });
            } else if (view2 != null) {
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.08SV
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator animation) {
                        ViewGroup.MarginLayoutParams marginLayoutParams;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        Object animatedValue = animation.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue = ((Float) animatedValue).floatValue();
                        View view3 = this.a.f;
                        View view4 = view2;
                        View view5 = view;
                        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            marginLayoutParams.leftMargin = (int) (view4.getLeft() + ((view5.getLeft() - view4.getLeft()) * fFloatValue));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, marginLayoutParams);
                        }
                        View view6 = this.a.f;
                        View view7 = view2;
                        View view8 = view;
                        ViewGroup.LayoutParams layoutParams2 = view6.getLayoutParams();
                        layoutParams2.width = (int) (view7.getWidth() + ((view8.getWidth() - view7.getWidth()) * fFloatValue));
                        layoutParams2.height = C357840Dtj.LIZIZ(20);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, layoutParams2);
                    }
                });
                duration.start();
            }
            for (C322400Cdf c322400Cdf4 : this.h) {
                c322400Cdf4.LIZ.setSelected(Intrinsics.areEqual(c322400Cdf, c322400Cdf4));
            }
        }
    }

    @Override // X.InterfaceC320350CaM
    public final void LIZIZ(int i, Integer num, String str, boolean z) {
        boolean z2;
        String str2;
        String strLJ;
        TextView textView;
        TextView textView2;
        int i2 = -1;
        if (num != null) {
            LIZLLL(num.intValue(), str, z);
            if (this.n != num.intValue()) {
                i2 = this.n;
            }
            this.n = num.intValue();
        }
        this.o = str;
        List<String> list = this.l;
        ArrayList arrayList = new ArrayList();
        for (String str3 : list) {
            if (Intrinsics.areEqual(str3, ((ArrayList) this.l).get(i))) {
                arrayList.add(str3);
            }
        }
        int size = arrayList.size();
        if (size > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        String strLJ2 = "";
        if (this.f1456m) {
            str2 = "";
        } else {
            str2 = (String) ((ArrayList) this.l).get(i);
        }
        int iIndexOf = ((ArrayList) this.l).indexOf(str2);
        if (iIndexOf < 0) {
            iIndexOf = 0;
        }
        int i3 = i - iIndexOf;
        TextView textView3 = this.i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        if (!z2) {
            strLJ = "";
        } else {
            strLJ = C333640Cvn.LJ(R.string.__res_0x7f118350, Integer.valueOf(i3 + 1), Integer.valueOf(size));
        }
        sb.append(strLJ);
        textView3.setText(StringBuilderCache.release(sb));
        if (i <= ((ArrayList) this.l).lastIndexOf(this.k)) {
            TextView textView4 = this.j;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.k);
            sb2.append(C333640Cvn.LJ(R.string.__res_0x7f118350, Integer.valueOf(i + 1), Integer.valueOf(size)));
            textView4.setText(StringBuilderCache.release(sb2));
        }
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(ViewKt.getChildren(this.e), i2);
        String str4 = null;
        if ((orNull instanceof TextView) && (textView2 = (TextView) orNull) != null) {
            C322400Cdf c322400Cdf = (C322400Cdf) CollectionsKt___CollectionsKt.getOrNull(this.h, i2);
            if (c322400Cdf != null) {
                str4 = c322400Cdf.LIZIZ;
            }
            textView2.setText(str4);
        }
        Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(ViewKt.getChildren(this.e), this.n);
        if ((orNull2 instanceof TextView) && (textView = (TextView) orNull2) != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str2);
            if (z2) {
                strLJ2 = C333640Cvn.LJ(R.string.__res_0x7f118350, Integer.valueOf(i3 + 1), Integer.valueOf(size));
            }
            sb3.append(strLJ2);
            textView.setText(StringBuilderCache.release(sb3));
        }
        CharSequence text = this.i.getText();
        if (text != null && text.length() != 0) {
            this.i.setVisibility(0);
        } else {
            this.i.setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C322370Cdc(Context context, C320340CaL c320340CaL, InterfaceC321930Ccu interfaceC321930Ccu, boolean z, C321840Ccl c321840Ccl) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = c320340CaL;
        this.b = interfaceC321930Ccu;
        this.c = c321840Ccl;
        this.h = new ArrayList();
        this.i = new TextView(context);
        this.j = new TextView(context);
        this.k = "";
        this.l = new ArrayList();
        this.n = -1;
        this.o = "";
        new ArrayList();
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d3402, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kkh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kkg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        LinearLayout linearLayout2 = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.e = linearLayout2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kky);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        linearLayout2.setVisibility(8);
        linearLayout.setVisibility(0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kki);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
        layoutParams.height = C357840Dtj.LIZIZ(20);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, layoutParams);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundDrawable(ResUtilKt.getDrawable(R.drawable.__res_0x7f081105));
        ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams();
        layoutParams2.height = C357840Dtj.LIZIZ(20);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, layoutParams2);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setBackgroundDrawable(ResUtilKt.getDrawable(R.drawable.__res_0x7f080439));
        if (z) {
            linearLayout.setVisibility(8);
            linearLayout2.setVisibility(0);
        }
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Cdg
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                C322370Cdc c322370Cdc = this.a;
                c322370Cdc.LIZLLL(c322370Cdc.n, c322370Cdc.o, true);
            }
        });
    }
}
