package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06RI, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06RI extends FrameLayout implements InterfaceC362140E1p {
    @Override // X.InterfaceC362140E1p
    public final boolean LIZ() {
        return true;
    }

    @Override // X.InterfaceC362140E1p
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.InterfaceC362140E1p
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.InterfaceC362140E1p
    public int getGULVerticalOffset() {
        return 0;
    }

    @Override // X.InterfaceC362140E1p
    public View getView() {
        return this;
    }

    @Override // X.InterfaceC362140E1p
    public final void hide(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    @Override // X.InterfaceC362140E1p
    public final boolean isLoading() {
        return false;
    }

    @Override // X.InterfaceC362140E1p
    public final void release() {
    }

    @Override // android.view.View, X.InterfaceC362140E1p
    public final void scrollBy(int i, int i2) {
    }

    @Override // X.InterfaceC362140E1p
    public final void scrollToTop() {
    }

    @Override // X.InterfaceC362140E1p
    public void setGULHeight(int i) {
    }

    @Override // X.InterfaceC362140E1p
    public final void show() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C06RI(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC362140E1p
    public final void LIZIZ(Function0<Unit> disposableCallback) {
        Intrinsics.checkNotNullParameter(disposableCallback, "disposableCallback");
        disposableCallback.invoke();
    }

    @Override // X.InterfaceC362140E1p
    public final void LJ(Function0<Unit> disposableCallback) {
        Intrinsics.checkNotNullParameter(disposableCallback, "disposableCallback");
        disposableCallback.invoke();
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.com.wid.gul.EmptyGULView", "com_bytedance_android_shopping_orderlist_common_widgets_gul_EmptyGULView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
