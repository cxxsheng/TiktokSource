package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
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

/* renamed from: X.0BOg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C291590BOg extends RelativeLayout implements IIndicatorView {
    public final LinearLayout a;
    public final HorizontalScrollView b;
    public final LinearLayout c;
    public final ImageView d;
    public final List<C0BO9> e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public int j;
    public List<String> k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1391m;

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView
    public final void onDataChanged(TransitionPagerAdapter<?> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public final void onTransitionChanged(int i, float f) {
    }

    public final int getCurrentPos() {
        return this.l;
    }

    public final List<String> getData() {
        return this.k;
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView
    public final void onPageSelected(int i) {
        setCurrentPos(i);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public final void onTransitionBegin(int i) {
        if (i != 0 && i != 2 && i != 3) {
            return;
        }
        setVisibility(8);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public final void onTransitionEnd(int i) {
        List<String> list;
        if ((i != 0 && i != 1) || (list = this.k) == null || list.isEmpty()) {
            return;
        }
        setVisibility(0);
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.gallery2.op.ScrollTitleIndicator", "com_bytedance_android_ec_core_gallery2_opt_ScrollTitleIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setCurrentPos(int i) {
        this.l = i;
        if (this.f1391m) {
            final C0BO9 c0bo9 = (C0BO9) CollectionsKt___CollectionsKt.getOrNull(this.e, i);
            if (c0bo9 != null) {
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0BOh
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C291590BOg c291590BOg = this.a;
                        c291590BOg.LIZIZ(0.0f, c291590BOg.getCurrentPos(), 0);
                        if (this.a.getCurrentPos() > 0) {
                            ViewGroup.LayoutParams layoutParams = this.a.c.getLayoutParams();
                            C291590BOg c291590BOg2 = this.a;
                            C0BO9 c0bo92 = c0bo9;
                            layoutParams.width = c291590BOg2.LIZ(c0bo92.getWidth(), c291590BOg2.getCurrentPos());
                            layoutParams.height = c0bo92.getHeight() + (c291590BOg2.i * 2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.c, layoutParams);
                        }
                    }
                });
            }
            this.f1391m = false;
        }
        this.c.setVisibility(0);
        if (this.l == 0) {
            this.c.setBackgroundResource(R.drawable.__res_0x7f081ae6);
            this.d.setVisibility(8);
        } else {
            this.c.setBackgroundResource(R.drawable.__res_0x7f081ae5);
            this.d.setVisibility(0);
        }
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            ((C0BO9) it.next()).setCheckPos(this.l);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C291590BOg(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new ArrayList();
        this.f = DimensUtilKt.getDp(40);
        this.g = DimensUtilKt.getDp(40);
        int dp = DimensUtilKt.getDp(16);
        this.h = dp;
        this.i = DimensUtilKt.getDp(10);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = DimensUtilKt.getDp(34);
        layoutParams.gravity = 80;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        setMinimumHeight(DimensUtilKt.getDp(120));
        LinearLayout linearLayout = new LinearLayout(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams2);
        linearLayout.setPadding(dp, 0, dp, 0);
        linearLayout.setBackgroundResource(R.drawable.__res_0x7f081ae5);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(DimensUtilKt.getDp(16), DimensUtilKt.getDp(16));
        layoutParams3.gravity = 8388627;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams3);
        imageView.setBackgroundResource(R.drawable.__res_0x7f081ae7);
        this.d = imageView;
        linearLayout.addView(imageView);
        linearLayout.setVisibility(8);
        this.c = linearLayout;
        addView(linearLayout);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams4.addRule(13);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(horizontalScrollView, layoutParams4);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setPadding(0, DimensUtilKt.getDp(8), 0, DimensUtilKt.getDp(8));
        this.b = horizontalScrollView;
        LinearLayout linearLayout2 = new LinearLayout(context);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        linearLayout2.setGravity(17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, marginLayoutParams);
        this.a = linearLayout2;
        linearLayout2.setOrientation(0);
        horizontalScrollView.addView(linearLayout2);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(horizontalScrollView, new View.OnTouchListener() { // from class: X.0BOj
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        addView(horizontalScrollView);
        this.f1391m = true;
    }

    public final void setData(List<String> list) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        this.k = list;
        this.j = UIUtils.getScreenWidth(getContext());
        List<String> list2 = this.k;
        if (list2 != null && !list2.isEmpty()) {
            setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.a);
            LinearLayout linearLayout = this.a;
            FrameLayout frameLayout = new FrameLayout(getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new RelativeLayout.LayoutParams(this.j / 2, 0));
            linearLayout.addView(frameLayout);
            List<String> list3 = this.k;
            if (list3 != null) {
                int i = 0;
                for (Object obj : list3) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    String title = (String) obj;
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    final C0BO9 c0bo9 = new C0BO9(context, null, 0);
                    Intrinsics.checkNotNullParameter(title, "title");
                    c0bo9.a = i;
                    c0bo9.setText(title);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(c0bo9.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0BOi
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() {
                            if (c0bo9.getLineCount() > 3) {
                                c0bo9.setTextSize(11.0f);
                            } else {
                                c0bo9.setTextSize(14.0f);
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(c0bo9.getViewTreeObserver(), this);
                        }
                    });
                    ViewGroup.LayoutParams layoutParams = c0bo9.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.leftMargin = DimensUtilKt.getDp(Integer.valueOf(this.f));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0bo9, marginLayoutParams);
                    }
                    this.a.addView(c0bo9);
                    ((ArrayList) this.e).add(c0bo9);
                    i = i2;
                }
            }
            LinearLayout linearLayout2 = this.a;
            FrameLayout frameLayout2 = new FrameLayout(getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, new RelativeLayout.LayoutParams(this.j / 2, 0));
            linearLayout2.addView(frameLayout2);
            return;
        }
        setVisibility(8);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView
    public final void onAttach(int i, TransitionPagerAdapter<?> transitionPagerAdapter) {
        IIndicatorView.DefaultImpls.onAttach(this, i, transitionPagerAdapter);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView
    public final void onDetach(int i, TransitionPagerAdapter<?> transitionPagerAdapter) {
        IIndicatorView.DefaultImpls.onDetach(this, i, transitionPagerAdapter);
    }

    public final int LIZ(int i, int i2) {
        int i3;
        if (i2 == 0) {
            i3 = this.h * 2;
        } else {
            i += this.g;
            i3 = this.h;
        }
        return i + i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(float r14, int r15, int r16) {
        /*
            Method dump skipped, instructions count: 589
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C291590BOg.LIZIZ(float, int, int):void");
    }
}
