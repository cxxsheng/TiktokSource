package X;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.06ll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1745406ll extends FrameLayout implements InterfaceC1302690jtY {
    @Override // X.InterfaceC1302690jtY
    public final void LJI() {
    }

    @Override // X.InterfaceC1302690jtY
    public final void LLILZIL(boolean z) {
    }

    @Override // X.InterfaceC1302690jtY
    public final void destroy() {
    }

    @Override // X.InterfaceC1302690jtY
    public String getDynamicViewTag() {
        return "";
    }

    @Override // X.InterfaceC1302690jtY
    public View getView() {
        return this;
    }

    @Override // X.InterfaceC1302690jtY
    public final void sendEvent(String eventName, JSONObject params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC1302690jtY
    public Uri getTabUri() {
        Uri EMPTY = Uri.EMPTY;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        return EMPTY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1745406ll(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mul.v.ViewGroupRenderView", "com_ss_android_ugc_aweme_multitab_view_ViewGroupRenderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
