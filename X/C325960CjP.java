package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.helper.SlcTemplateViewHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CjP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C325960CjP extends FrameLayout {
    public final Lazy a;
    public ISlice b;
    public final Map<String, C325980CjR> c;
    public InterfaceC325990CjS d;
    public boolean e;
    public boolean f;

    public final boolean getDisableTouchEvent() {
        return this.f;
    }

    private final SlcTemplateViewHelper getSlcHelper() {
        return (SlcTemplateViewHelper) this.a.getValue();
    }

    public final void LIZLLL() {
        if (!this.e && getSlcHelper().LJ && getChildCount() != 0) {
            this.e = true;
            InterfaceC325990CjS interfaceC325990CjS = this.d;
            if (interfaceC325990CjS != null) {
                interfaceC325990CjS.LIZ();
            }
        }
    }

    public final void setDisableTouchEvent(boolean z) {
        this.f = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.f) {
            return false;
        }
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C325960CjP(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 413));
        this.c = new LinkedHashMap();
    }

    public final View LIZIZ(String str) {
        SlcContext slcContext;
        View viewFindViewBySliceKey = null;
        if (str == null || !getSlcHelper().LJ || getChildCount() == 0) {
            return null;
        }
        C325980CjR c325980CjR = (C325980CjR) ((LinkedHashMap) this.c).get(str);
        if (c325980CjR == null) {
            SlcTemplateViewHelper slcHelper = getSlcHelper();
            slcHelper.getClass();
            View view = slcHelper.LIZLLL;
            if (view != null && (slcContext = slcHelper.LIZIZ) != null) {
                viewFindViewBySliceKey = slcContext.findViewBySliceKey(view, str);
            }
            c325980CjR = new C325980CjR(viewFindViewBySliceKey);
            this.c.put(str, c325980CjR);
        }
        return c325980CjR.LIZ;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.top48.AnchorV4TopNavView", "com_bytedance_android_shopping_anchorv4_topnav_AnchorV4TopNavView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(SlcContext slcContext, C327340Cld c327340Cld) {
        if (slcContext == null) {
            return;
        }
        getSlcHelper().LIZLLL(slcContext);
        this.d = c327340Cld;
    }

    public final void LIZ(ISlice iSlice, Map<String, ? extends Object> map) {
        if (iSlice == null) {
            return;
        }
        this.b = iSlice;
        getSlcHelper().LIZIZ(iSlice, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("native", map)), null);
        if (getChildCount() == 0) {
            SlcTemplateViewHelper slcHelper = getSlcHelper();
            View view = slcHelper.LIZLLL;
            if (view != null) {
                if (Intrinsics.areEqual(view.getParent(), slcHelper.LIZJ)) {
                    C0DU9.LIZ(view);
                }
                addView(view, new FrameLayout.LayoutParams(-1, -2));
            }
            if (!this.e && getSlcHelper().LJ && getChildCount() != 0) {
                this.e = true;
                InterfaceC325990CjS interfaceC325990CjS = this.d;
                if (interfaceC325990CjS != null) {
                    interfaceC325990CjS.LIZ();
                }
            }
        }
    }
}
