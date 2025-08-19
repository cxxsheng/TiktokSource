package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.transition.ChangeBounds;
import androidx.transition.TransitionManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.07dw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1951707dw extends FrameLayout implements InterfaceC1031370cpw, InterfaceC1552440qON {
    public static final /* synthetic */ int d = 0;
    public Map<Integer, View> a;
    public Function0<Unit> b;
    public C1951807dx c;

    @Override // X.InterfaceC1552440qON
    public final void LIZ() {
        Function0<Unit> function0 = this.b;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // X.InterfaceC1552440qON
    public final void LIZJ() {
        setVisibility(0);
    }

    @Override // X.InterfaceC1552440qON
    public final void LIZLLL() {
        setVisibility(4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1951707dw(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.c = new C1951807dx(0);
    }

    public final View LJ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.bul.vie3.CenterSheetLayout", "com_bytedance_android_ec_core_bullet_views_CenterSheetLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJFF(boolean z) {
        C1951907dy c1951907dy;
        FrameLayout.LayoutParams layoutParams;
        C1951807dx c1951807dx = this.c;
        if (z) {
            c1951907dy = c1951807dx.LIZ;
        } else {
            c1951907dy = c1951807dx.LIZIZ;
        }
        View viewLJ = LJ(R.id.e3x);
        ViewGroup.LayoutParams layoutParams2 = LJ(R.id.e3x).getLayoutParams();
        FrameLayout.LayoutParams layoutParams3 = null;
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            String str = c1951907dy.LIZ;
            int iHashCode = str.hashCode();
            if (iHashCode != -1383228885) {
                if (iHashCode != -1364013995) {
                    if (iHashCode == 115029 && str.equals("top")) {
                        layoutParams.gravity = 49;
                        layoutParams.topMargin = c1951907dy.LIZIZ;
                    }
                } else if (str.equals("center")) {
                    layoutParams.gravity = 17;
                    layoutParams.bottomMargin = 0;
                    layoutParams.topMargin = 0;
                }
            } else if (str.equals("bottom")) {
                layoutParams.gravity = 81;
                layoutParams.bottomMargin = c1951907dy.LIZIZ;
            }
            layoutParams3 = layoutParams;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJ, layoutParams3);
    }

    @Override // X.InterfaceC1031370cpw
    public final void LIZIZ(final int i, final boolean z) {
        TimonTransmit.android_view_View_post(this, new Runnable(z, i) { // from class: X.0tSJ
            public CallbackRunnable _d_p;
            public final /* synthetic */ boolean b;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJFF(this.b);
                TransitionManager.beginDelayedTransition((ViewGroup) this.a.LJ(R.id.ey_), new ChangeBounds());
            }
        });
    }
}
