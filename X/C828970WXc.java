package X;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WXc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C828970WXc<T> extends FrameLayout implements InterfaceC828980WXd<T> {
    @Override // X.InterfaceC828980WXd
    public final AbstractC829770Wa4 LLJJJ() {
        AbstractC829770Wa4 abstractC829770Wa4LLJJJ;
        InterfaceC828980WXd<T> realCellView = getRealCellView();
        if (realCellView == null || (abstractC829770Wa4LLJJJ = realCellView.LLJJJ()) == null) {
            return C829780Wa5.LIZ;
        }
        return abstractC829770Wa4LLJJJ;
    }

    @Override // X.InterfaceC828980WXd
    public View getBubbleAnchorView() {
        InterfaceC828980WXd<T> realCellView = getRealCellView();
        if (realCellView != null) {
            return realCellView.getBubbleAnchorView();
        }
        return null;
    }

    private final InterfaceC828980WXd<T> getRealCellView() {
        if (getChildCount() <= 0) {
            return null;
        }
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        if (!(callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof InterfaceC828980WXd)) {
            return null;
        }
        return (InterfaceC828980WXd) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
    }

    @Override // X.InterfaceC828980WXd
    public final boolean LL(String subTitle) {
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        return false;
    }

    @Override // X.InterfaceC828980WXd
    public void setClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC828980WXd<T> realCellView = getRealCellView();
        if (realCellView != null) {
            realCellView.setClickListener(listener);
        }
    }

    @Override // X.InterfaceC828980WXd
    public final void updateData(T t2) {
        InterfaceC828980WXd<T> realCellView = getRealCellView();
        if (realCellView != null) {
            realCellView.updateData(t2);
        }
    }

    @Override // X.InterfaceC828980WXd
    public final void updateDotTip(boolean z) {
        InterfaceC828980WXd<T> realCellView = getRealCellView();
        if (realCellView != null) {
            realCellView.updateDotTip(z);
        }
    }

    @Override // X.InterfaceC828980WXd
    public final void updateSubTitle(String str) {
        InterfaceC828980WXd<T> realCellView = getRealCellView();
        if (realCellView != null) {
            realCellView.updateSubTitle(str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C828970WXc(C849860XFl sideBarContext) {
        super(sideBarContext.LIZ.requireContext(), null, 0);
        Intrinsics.checkNotNullParameter(sideBarContext, "sideBarContext");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.tem2.SingleViewCellViewContainer", "com_ss_android_ugc_aweme_sidebar_templateui_SingleViewCellViewContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC828980WXd
    public final void LJJLIIIJJIZ(Bundle bundle, String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        InterfaceC828980WXd<T> realCellView = getRealCellView();
        if (realCellView != null) {
            realCellView.LJJLIIIJJIZ(bundle, schema);
        }
    }

    @Override // X.InterfaceC828980WXd
    public final void LLI(int i, Integer num) {
        InterfaceC828980WXd<T> realCellView = getRealCellView();
        if (realCellView != null) {
            realCellView.LLI(i, num);
        }
    }
}
