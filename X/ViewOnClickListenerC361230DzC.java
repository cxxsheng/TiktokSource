package X;

import android.content.Context;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.widget.roundcorner.SlcRoundFrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.buynow.utils.ViewUtilsKt;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DzC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class ViewOnClickListenerC361230DzC extends SlcRoundFrameLayout implements View.OnClickListener {
    public boolean c;
    public int d;
    public int e;
    public int f;
    public String g;
    public String h;
    public String i;
    public String j;
    public final View k;
    public final ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f1528m;
    public final EditText n;
    public long o;
    public boolean p;
    public boolean q;
    public C361250DzE r;

    public final String getChangeQuantityEvent() {
        return this.j;
    }

    public final String getMaxLimitToast() {
        return this.h;
    }

    public final int getMaxQuantity() {
        return this.f;
    }

    public final String getMinLimitToast() {
        return this.g;
    }

    public final int getMinQuantity() {
        return this.e;
    }

    public final String getProductId() {
        return this.i;
    }

    public final int getQuantity() {
        return this.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        C361240DzD c361240DzD;
        View view;
        C361250DzE c361250DzE = this.r;
        if (c361250DzE != null && (c361240DzD = c361250DzE.LIZJ) != null && (view = c361240DzD.LIZ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), c361240DzD.LJFF);
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C361240DzD c361240DzD;
        View view;
        C361250DzE c361250DzE = this.r;
        if (c361250DzE != null && (c361240DzD = c361250DzE.LIZJ) != null && (view = c361240DzD.LIZ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(view.getViewTreeObserver(), c361240DzD.LJFF);
        }
        super.onDetachedFromWindow();
    }

    public final void setActive(boolean z) {
        this.c = z;
    }

    public final void setMaxQuantity(int i) {
        this.f = i;
    }

    public final void setMinQuantity(int i) {
        this.e = i;
    }

    public final void setQuantity(int i) {
        this.d = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return super.dispatchHoverEvent(motionEvent);
    }

    public final void setChangeQuantityEvent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.j = str;
    }

    public final void setMaxLimitToast(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.h = str;
    }

    public final void setMinLimitToast(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.g = str;
    }

    public final void setProductId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.i = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC361230DzC.class.getName());
            LIZIZ(this, view);
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.widget.roundcorner.SlcRoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.buy.sl.counter.BuyNowCounterView", "com_bytedance_android_shopping_buynow_slice_counter_BuyNowCounterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC361230DzC(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = 1;
        this.e = 1;
        this.f = 1;
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
        this.p = true;
        this.q = true;
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d05f1, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ph1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cg4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.l = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hx8);
        final EditText editText = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0DtP
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                if (z) {
                    EditText editText2 = editText;
                    if (editText2 == null) {
                        C355360Dpj.LIZ = null;
                    } else {
                        C355360Dpj.LIZ = new WeakReference<>(editText2);
                    }
                    C355360Dpj.LIZIZ = true;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "apply(...)");
        this.n = editText;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cjc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.f1528m = imageView2;
        imageView2.setImageResource(R.drawable.__res_0x7f080edf);
        imageView.setImageResource(R.drawable.__res_0x7f080edd);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, this);
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0DzF
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView v, int i, KeyEvent keyEvent) {
                Intrinsics.checkNotNullParameter(v, "v");
                if (i != 6) {
                    return false;
                }
                v.clearFocus();
                ViewUtilsKt.LIZ(v);
                this.a.LIZJ(C0DZ4.LJFF(v.getText().toString(), 0));
                return true;
            }
        });
        C355360Dpj.LIZJ = new ALambdaS891S0100000_7(this, 279);
    }

    public final void LIZJ(int i) {
        if (i < this.e) {
            if (C337620D5h.LIZJ(this.g)) {
                ECToast eCToast = ECToast.INSTANCE;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ECToast.showToast$default(eCToast, context, this.g, 0, null, 8, null);
            }
            this.n.setText(String.valueOf(this.e));
            i = this.e;
        } else if (i > this.f) {
            if (C337620D5h.LIZJ(this.h)) {
                ECToast eCToast2 = ECToast.INSTANCE;
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                ECToast.showToast$default(eCToast2, context2, this.h, 0, null, 8, null);
            }
            this.n.setText(String.valueOf(this.f));
            i = this.f;
        } else {
            this.n.setText(String.valueOf(i));
        }
        if (i == this.d) {
            return;
        }
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("quantity", Integer.valueOf(i)));
        ISlcViewManager slcViewManager = SlcViewExtensionsKt.getSlcViewManager(this);
        if (slcViewManager != null) {
            slcViewManager.getTemplateContext().dispatchAction(new SlcCommonAction(this.j, mapMapOf), this, slcViewManager.getDataCtx(), null);
        }
    }

    public static void LIZIZ(ViewOnClickListenerC361230DzC viewOnClickListenerC361230DzC, View v) {
        viewOnClickListenerC361230DzC.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = jUptimeMillis - viewOnClickListenerC361230DzC.o;
        viewOnClickListenerC361230DzC.o = jUptimeMillis;
        if (j > 0) {
            int id = v.getId();
            if (id == R.id.cg4) {
                viewOnClickListenerC361230DzC.n.clearFocus();
                ViewUtilsKt.LIZ(viewOnClickListenerC361230DzC.n);
                viewOnClickListenerC361230DzC.LIZJ(viewOnClickListenerC361230DzC.d - 1);
            } else if (id == R.id.cjc) {
                viewOnClickListenerC361230DzC.n.clearFocus();
                ViewUtilsKt.LIZ(viewOnClickListenerC361230DzC.n);
                viewOnClickListenerC361230DzC.LIZJ(viewOnClickListenerC361230DzC.d + 1);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC361230DzC.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.buy.sl.counter.BuyNowCounterView", "com_bytedance_android_shopping_buynow_slice_counter_BuyNowCounterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
