package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GyH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class ViewOnTouchListenerC2353821GyH extends RecyclerView implements View.OnTouchListener {
    public InterfaceC2353891GyO a;
    public C2353851GyK b;
    public C2353841GyJ c;
    public C2353831GyI d;
    public final C2353881GyN e;
    public final ViewOnTouchListenerC2353821GyH f;
    public final boolean g;
    public int h;
    public int i;

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.f, this);
        this.f.setOverScrollMode(2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.f, null);
        this.f.setOverScrollMode(0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pay.OverScrollRecyclerView", "com_ss_android_ugc_aweme_shortvideo_payment_OverScrollRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int actionMasked = ev.getActionMasked();
        if (actionMasked == 0) {
            this.h = (int) ev.getX();
            this.i = (int) ev.getY();
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (actionMasked == 2) {
            if (Math.abs(((int) ev.getX()) - this.h) < Math.abs(((int) ev.getY()) - this.i)) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v, MotionEvent event) {
        InterfaceC2353891GyO interfaceC2353891GyO;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.g) {
            return false;
        }
        int action = event.getAction();
        if (action != 1) {
            if (action != 2 || (interfaceC2353891GyO = this.a) == null) {
                return false;
            }
            return interfaceC2353891GyO.LIZ(event);
        }
        InterfaceC2353891GyO interfaceC2353891GyO2 = this.a;
        if (interfaceC2353891GyO2 == null) {
            return false;
        }
        return interfaceC2353891GyO2.LIZIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1GyK, X.1GyO] */
    public ViewOnTouchListenerC2353821GyH(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new C2353881GyN();
        this.f = this;
        this.g = true;
        this.d = new C2353831GyI(this);
        this.c = new C2353841GyJ(this);
        ?? r0 = new InterfaceC2353891GyO() { // from class: X.1GyK
            public final C2353871GyM a = new C2353871GyM();

            @Override // X.InterfaceC2353891GyO
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.InterfaceC2353891GyO
            public final boolean LIZ(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                ViewOnTouchListenerC2353821GyH viewOnTouchListenerC2353821GyH = this.b;
                if (!viewOnTouchListenerC2353821GyH.LJIJJLI(viewOnTouchListenerC2353821GyH.f, this.a, event)) {
                    return false;
                }
                if (((!this.b.f.canScrollHorizontally(-1)) && this.a.LIZJ) || ((!this.b.f.canScrollHorizontally(1)) && !this.a.LIZJ)) {
                    this.b.getParent().requestDisallowInterceptTouchEvent(true);
                    this.b.e.LIZ = event.getPointerId(0);
                    ViewOnTouchListenerC2353821GyH viewOnTouchListenerC2353821GyH2 = this.b;
                    C2353881GyN c2353881GyN = viewOnTouchListenerC2353821GyH2.e;
                    C2353871GyM c2353871GyM = this.a;
                    c2353881GyN.LIZIZ = c2353871GyM.LIZ;
                    c2353881GyN.LIZJ = c2353871GyM.LIZJ;
                    viewOnTouchListenerC2353821GyH2.a = viewOnTouchListenerC2353821GyH2.c;
                    C2353841GyJ c2353841GyJ = this.b.c;
                    if (c2353841GyJ != null) {
                        c2353841GyJ.LIZ(event);
                        return true;
                    }
                }
                return false;
            }
        };
        this.b = r0;
        this.a = r0;
    }

    public final boolean LJIJJLI(ViewOnTouchListenerC2353821GyH viewOnTouchListenerC2353821GyH, C2353871GyM c2353871GyM, MotionEvent motionEvent) {
        boolean z = false;
        if (motionEvent.getHistorySize() == 0) {
            return false;
        }
        float y = motionEvent.getY(0) - motionEvent.getHistoricalY(0, 0);
        float x = motionEvent.getX(0) - motionEvent.getHistoricalX(0, 0);
        if (Math.abs(x) < Math.abs(y)) {
            if (this.a instanceof C2353851GyK) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            return false;
        }
        c2353871GyM.LIZ = viewOnTouchListenerC2353821GyH.getTranslationX();
        c2353871GyM.LIZIZ = x;
        if (x > 0.0f) {
            z = true;
        }
        c2353871GyM.LIZJ = z;
        return true;
    }
}
