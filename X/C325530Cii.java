package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.HorizontalScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.scroll.SlcScrollElementView;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.commerce.base.view.ViewKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Cii, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C325530Cii extends SlcScrollElementView {
    public float g;
    public int h;
    public boolean i;
    public Map<String, ? extends Object> j;
    public View k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public float f1466m;

    public final View getCallJumpView() {
        String key;
        if (this.k == null && getChildCount() > 0) {
            for (View view : ViewKt.getChildren(ViewKt.getChildren(this).get(0))) {
                ISlcViewManager slcViewManager = SlcViewExtensionsKt.getSlcViewManager(view);
                if (slcViewManager != null) {
                    key = slcViewManager.getKey();
                } else {
                    key = null;
                }
                if (Intrinsics.areEqual(key, "iesec_pdp_shop_recommend_v2_show_more")) {
                    this.k = view;
                }
            }
        }
        return this.k;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C325530Cii(Context context) {
        super(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
        setOverScrollMode(2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -1));
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Cij
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String key;
                if (this.a.getChildCount() > 0) {
                    List<View> children = ViewKt.getChildren(ViewKt.getChildren(this.a).get(0));
                    C325530Cii c325530Cii = this.a;
                    for (View view : children) {
                        ISlcViewManager slcViewManager = SlcViewExtensionsKt.getSlcViewManager(view);
                        if (slcViewManager != null) {
                            key = slcViewManager.getKey();
                        } else {
                            key = null;
                        }
                        if (Intrinsics.areEqual(key, "iesec_pdp_shop_recommend_v2_show_more")) {
                            c325530Cii.k = view;
                        }
                        c325530Cii.l += view.getWidth();
                    }
                }
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        HorizontalScrollView horizontalScrollView;
        ViewParent parent;
        HorizontalScrollView horizontalScrollView2;
        ViewParent parent2;
        HorizontalScrollView horizontalScrollView3;
        ViewParent parent3;
        HorizontalScrollView horizontalScrollView4;
        ViewParent parent4;
        HorizontalScrollView horizontalScrollView5;
        ViewParent parent5;
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        ViewParent parent6 = null;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    int width = getChildAt(0).getWidth() - getWidth();
                    int scrollX = getScrollX();
                    if ((1 <= scrollX && scrollX < width) || ((getScrollX() == 0 && ev.getX() - this.f1466m < 0.0f) || (getScrollX() >= width && ev.getX() - this.f1466m > 0.0f))) {
                        ViewParent parent7 = getParent();
                        if (parent7 != null && (parent5 = parent7.getParent()) != null) {
                            parent6 = parent5.getParent();
                        }
                        if ((parent6 instanceof C325490Cie) && (horizontalScrollView5 = (HorizontalScrollView) parent6) != null) {
                            horizontalScrollView5.requestDisallowInterceptTouchEvent(true);
                        }
                    } else {
                        ViewParent parent8 = getParent();
                        if (parent8 != null && (parent4 = parent8.getParent()) != null) {
                            parent6 = parent4.getParent();
                        }
                        if ((parent6 instanceof C325490Cie) && (horizontalScrollView4 = (HorizontalScrollView) parent6) != null) {
                            horizontalScrollView4.requestDisallowInterceptTouchEvent(false);
                        }
                    }
                }
            } else if (getScrollX() >= getChildAt(0).getWidth() - getWidth()) {
                ViewParent parent9 = getParent();
                if (parent9 != null && (parent3 = parent9.getParent()) != null) {
                    parent6 = parent3.getParent();
                }
                if ((parent6 instanceof C325490Cie) && (horizontalScrollView3 = (HorizontalScrollView) parent6) != null) {
                    horizontalScrollView3.requestDisallowInterceptTouchEvent(false);
                }
            } else {
                ViewParent parent10 = getParent();
                if (parent10 != null && (parent2 = parent10.getParent()) != null) {
                    parent6 = parent2.getParent();
                }
                if ((parent6 instanceof C325490Cie) && (horizontalScrollView2 = (HorizontalScrollView) parent6) != null) {
                    horizontalScrollView2.requestDisallowInterceptTouchEvent(true);
                }
            }
        } else {
            this.f1466m = ev.getX();
            ViewParent parent11 = getParent();
            if (parent11 != null && (parent = parent11.getParent()) != null) {
                parent6 = parent.getParent();
            }
            if ((parent6 instanceof C325490Cie) && (horizontalScrollView = (HorizontalScrollView) parent6) != null) {
                horizontalScrollView.requestDisallowInterceptTouchEvent(true);
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0089  */
    @Override // com.bytedance.android.ecom.arch.slice.render.elements.scroll.SlcScrollElementView, android.widget.HorizontalScrollView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            if (r7 != 0) goto L11
            boolean r0 = super.onTouchEvent(r7)
        L6:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto Lad
            boolean r5 = r0.booleanValue()
            goto L8e
        L11:
            int r1 = r7.getAction()
            r4 = 0
            r3 = 0
            r2 = 1
            if (r1 == r2) goto L89
            r0 = 2
            if (r1 == r0) goto L25
            r0 = 6
            if (r1 == r0) goto L89
        L20:
            boolean r0 = super.onTouchEvent(r7)
            goto L6
        L25:
            float r1 = r6.g
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 == 0) goto L35
            float r0 = r7.getX()
            float r1 = r1 - r0
            int r1 = (int) r1
            if (r1 >= 0) goto L65
            r6.h = r3
        L35:
            float r0 = r7.getX()
            r6.g = r0
            boolean r0 = r6.i
            if (r0 != 0) goto L20
            r6.i = r2
            com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager r0 = com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt.getSlcViewManager(r6)
            if (r0 == 0) goto L20
            com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext r3 = r0.getTemplateContext()
            if (r3 == 0) goto L20
            com.bytedance.android.ecom.arch.slice.action.SlcCommonAction r2 = new com.bytedance.android.ecom.arch.slice.action.SlcCommonAction
            java.lang.String r1 = "slide_params"
            java.util.Map<java.lang.String, ? extends java.lang.Object> r0 = r6.j
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r0)
            java.lang.String r0 = "PDPRecommendGoodsScrollEvent"
            r2.<init>(r0, r1)
            r0 = 0
            r3.dispatchAction(r2, r6, r0, r0)
            goto L20
        L65:
            if (r1 <= 0) goto L72
            boolean r0 = r6.canScrollHorizontally(r1)
            if (r0 != 0) goto L72
            int r0 = r6.h
            int r0 = r0 + r1
            r6.h = r0
        L72:
            int r1 = r6.h
            r0 = 200(0xc8, float:2.8E-43)
            if (r1 <= r0) goto L35
            android.view.View r1 = r6.getCallJumpView()
            if (r1 == 0) goto L86
            X.0Cik r0 = new X.0Cik
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
        L86:
            r6.h = r3
            goto L35
        L89:
            r6.g = r4
            r6.i = r3
            goto L20
        L8e:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> La0
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> La0
            if (r0 == 0) goto Lac
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> La0
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> La0
            if (r0 == 0) goto Lac
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> La0
            return r5
        La0:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.sl.ele.customscroll.PdpCustomScrollView"
            java.lang.String r0 = "com_bytedance_android_shopping_slice_elements_customscroll_PdpCustomScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lac:
            return r5
        Lad:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C325530Cii.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
