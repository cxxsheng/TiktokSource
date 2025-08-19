package X;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.titlebar.DuxTitleBar;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.0Wqr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C840180Wqr extends DuxTitleBar {
    public int f;
    public int g;
    public int h;
    public int i;

    @Override // com.bytedance.dux.titlebar.DuxTitleBar
    public final void LIZLLL(boolean z) {
    }

    public final View getDivider() {
        return null;
    }

    public final ImageView getEndButton0() {
        return null;
    }

    public final ImageView getEndButton1() {
        return null;
    }

    public final ImageView getStartButton0() {
        return null;
    }

    public final ImageView getStartButton1() {
        return null;
    }

    public final ViewGroup getTitleBarContainer() {
        return null;
    }

    @Override // com.bytedance.dux.titlebar.DuxTitleBar
    public void setDividerLineBackground(int i) {
    }

    public final int getMEnd0Color() {
        return this.h;
    }

    public final int getMEnd1Color() {
        return this.i;
    }

    public final int getMStart0Color() {
        return this.f;
    }

    public final int getMStart1Color() {
        return this.g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ImageView startButton0 = getStartButton0();
        if (startButton0 != null) {
            ViewExtensionsKt.LIZIZ(startButton0, DuxUnitExtensionKt.dp2px(44), DuxUnitExtensionKt.dp2px(44), false);
        }
        ImageView startButton1 = getStartButton1();
        if (startButton1 != null) {
            ViewExtensionsKt.LIZIZ(startButton1, DuxUnitExtensionKt.dp2px(44), DuxUnitExtensionKt.dp2px(44), false);
        }
        ImageView endButton0 = getEndButton0();
        if (endButton0 != null) {
            ViewExtensionsKt.LIZIZ(endButton0, DuxUnitExtensionKt.dp2px(44), DuxUnitExtensionKt.dp2px(44), false);
        }
        ImageView endButton1 = getEndButton1();
        if (endButton1 != null) {
            ViewExtensionsKt.LIZIZ(endButton1, DuxUnitExtensionKt.dp2px(44), DuxUnitExtensionKt.dp2px(44), false);
        }
    }

    public final void setMEnd0Color(int i) {
        this.h = i;
    }

    public final void setMEnd1Color(int i) {
        this.i = i;
    }

    public final void setMStart0Color(int i) {
        this.f = i;
    }

    public final void setMStart1Color(int i) {
        this.g = i;
    }

    @Override // com.bytedance.dux.titlebar.DuxTitleBar, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.tit.DuxCompoundTitleBar", "com_bytedance_dux_titlebar_DuxCompoundTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
