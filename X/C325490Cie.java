package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.scroll.SlcScrollElementView;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Cie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C325490Cie extends SlcScrollElementView {
    public int g;
    public int h;
    public int i;
    public long j;
    public Function1<? super Integer, Unit> k;
    public float l;

    public final int getTabCount() {
        return this.h;
    }

    private final int getBaseScrollX() {
        return getScrollX() - this.g;
    }

    public final void LIZIZ() {
        SlcTemplateContext templateContext;
        if (this.i < 0) {
            setPosition(0);
            this.j = System.currentTimeMillis();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.j;
        ISlcViewManager slcViewManager = SlcViewExtensionsKt.getSlcViewManager(this);
        if (slcViewManager != null && (templateContext = slcViewManager.getTemplateContext()) != null) {
            templateContext.dispatchAction(new SlcCommonAction("tracker", MapsKt__MapsKt.mapOf(TuplesKt.to("event_name", "pdp_shop_recommend_tab_duration"), TuplesKt.to("params", MapsKt__MapsKt.mapOf(TuplesKt.to("shop_recommend_tab_index", Integer.valueOf(this.i)), TuplesKt.to("shop_recommend_tab_duration", Long.valueOf(jCurrentTimeMillis)))))), this, null, null);
        }
        this.j = System.currentTimeMillis();
    }

    public final void setTabCount(int i) {
        this.h = i;
    }

    public final void setOnTabChangeListener(Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.k = listener;
    }

    public final void LIZLLL(int i) {
        LIZIZ();
        setPosition(i);
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Cig
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                HorizontalScrollView horizontalScrollView;
                C325490Cie c325490Cie = this.a;
                int width = c325490Cie.getWidth();
                C325490Cie c325490Cie2 = this.a;
                c325490Cie.g = width * c325490Cie2.i;
                c325490Cie2.scrollTo(c325490Cie2.g, 0);
                if (this.a.getChildCount() > 0) {
                    int size = ViewKt.getChildren(ViewKt.getChildren(this.a).get(0)).size();
                    C325490Cie c325490Cie3 = this.a;
                    if (size > c325490Cie3.i) {
                        View view = ViewKt.getChildren(ViewKt.getChildren(ViewKt.getChildren(c325490Cie3).get(0)).get(this.a.i)).get(0);
                        if ((view instanceof C325530Cii) && (horizontalScrollView = (HorizontalScrollView) view) != null) {
                            horizontalScrollView.scrollTo(0, 0);
                        }
                    }
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C325490Cie(Context context) {
        super(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
        setOverScrollMode(2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -1));
        this.i = -1;
    }

    private final void setPosition(int i) {
        this.i = i;
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Cif
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SlcTemplateContext templateContext;
                ISlcViewManager slcViewManager = SlcViewExtensionsKt.getSlcViewManager(this.a);
                if (slcViewManager != null && (templateContext = slcViewManager.getTemplateContext()) != null) {
                    C324500Ch3 c324500Ch3 = C0CXH.LIZLLL;
                    Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("current_tab", Integer.valueOf(this.a.i)));
                    c324500Ch3.getClass();
                    templateContext.dispatchAction(C324500Ch3.LIZ("shop_recommend_tabs", null, mapMapOf), this.a, null, null);
                }
            }
        });
        Function1<? super Integer, Unit> function1 = this.k;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(this.i));
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.scroll.SlcScrollElementView, android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int width = getWidth();
        int action = ev.getAction();
        boolean zOnTouchEvent = true;
        if (action != 1) {
            if (action == 2 && this.l == 0.0f) {
                this.l = ev.getX();
            }
            zOnTouchEvent = super.onTouchEvent(ev);
        } else if (getScrollX() >= getChildAt(0).getWidth() - getWidth() && ev.getX() - this.l < 0.0f) {
            callOnClick();
            this.l = 0.0f;
        } else {
            int baseScrollX = getBaseScrollX();
            if (baseScrollX > width / 4) {
                smoothScrollTo(this.g + width, 0);
                this.g += width;
                LIZIZ();
                int i = this.i;
                LIZJ(i + 1, i);
                setPosition(this.i + 1);
            } else if (baseScrollX > 0) {
                smoothScrollTo(this.g, 0);
            } else {
                int i2 = -width;
                if (baseScrollX > i2 / 4) {
                    smoothScrollTo(this.g, 0);
                } else {
                    smoothScrollTo(i2 + this.g, 0);
                    this.g -= width;
                    final int i3 = this.i - 1;
                    TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Cih
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C325530Cii c325530Cii;
                            if (this.a.getChildCount() > 0 && ViewKt.getChildren(ViewKt.getChildren(this.a).get(0)).size() > i3) {
                                View view = ViewKt.getChildren(ViewKt.getChildren(ViewKt.getChildren(this.a).get(0)).get(i3)).get(0);
                                if ((view instanceof C325530Cii) && (c325530Cii = (C325530Cii) view) != null) {
                                    c325530Cii.scrollTo(c325530Cii.l, 0);
                                }
                            }
                        }
                    });
                    LIZIZ();
                    int i4 = this.i;
                    LIZJ(i4 - 1, i4);
                    setPosition(this.i - 1);
                }
            }
            this.l = 0.0f;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sl.ele.shoprecommend.PdpShopRecScrollView", "com_bytedance_android_shopping_slice_elements_shoprecommend_PdpShopRecScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(int i, int i2) {
        SlcTemplateContext templateContext;
        ISlcViewManager slcViewManager = SlcViewExtensionsKt.getSlcViewManager(this);
        if (slcViewManager != null && (templateContext = slcViewManager.getTemplateContext()) != null) {
            templateContext.dispatchAction(new SlcCommonAction("tracker", MapsKt__MapsKt.mapOf(TuplesKt.to("event_name", "pdp_shop_recommend_tab_slide"), TuplesKt.to("params", MapsKt__MapsKt.mapOf(TuplesKt.to("shop_recommend_tab_index", Integer.valueOf(i)), TuplesKt.to("shop_recommend_last_tab_index", Integer.valueOf(i2)))))), this, null, null);
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.scroll.SlcScrollElementView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        View viewFindViewBySliceKey;
        SlcTemplateContext templateContext;
        SlcRenderContext renderContext;
        SlcTemplateContext templateContext2;
        SlcRenderContext renderContext2;
        super.onScrollChanged(i, i2, i3, i4);
        float f = i;
        ISlcViewManager slcViewManager = SlcViewExtensionsKt.getSlcViewManager(this);
        View viewFindViewBySliceKey2 = null;
        if (slcViewManager != null && (templateContext2 = slcViewManager.getTemplateContext()) != null && (renderContext2 = templateContext2.getRenderContext()) != null) {
            viewFindViewBySliceKey = renderContext2.findViewBySliceKey(this, "iesec_pdp_shop_recommend_bottom_slider_core");
        } else {
            viewFindViewBySliceKey = null;
        }
        ISlcViewManager slcViewManager2 = SlcViewExtensionsKt.getSlcViewManager(this);
        if (slcViewManager2 != null && (templateContext = slcViewManager2.getTemplateContext()) != null && (renderContext = templateContext.getRenderContext()) != null) {
            viewFindViewBySliceKey2 = renderContext.findViewBySliceKey(this, "iesec_pdp_shop_recommend_bottom_slider");
        }
        if (viewFindViewBySliceKey != null && viewFindViewBySliceKey2 != null) {
            viewFindViewBySliceKey.setX((viewFindViewBySliceKey2.getWidth() - viewFindViewBySliceKey.getWidth()) * (f / ((this.h - 1) * getWidth())));
            requestLayout();
        }
    }
}
