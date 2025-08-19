package com.bytedance.android.live.room.navi.userinfo.flipper;

import X.C0XNL;
import X.C2280111E6k;
import X.C2280121E6l;
import X.InterfaceC2280191E6s;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.live.room.navi.userinfo.flipper.core.BaseTabFlipper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class UserInfoFlipperLayout extends BaseTabFlipper {
    public final InterfaceC2280191E6s getTabFlipSynchronizer() {
        return null;
    }

    public final void setTabFlipSynchronizer(InterfaceC2280191E6s interfaceC2280191E6s) {
    }

    @Override // com.bytedance.android.live.room.navi.userinfo.flipper.core.BaseTabFlipper
    public final void LIZJ() {
        View view;
        C2280111E6k c2280111E6kLIZ;
        WeakReference<View> displayView = getDisplayView();
        if (displayView != null) {
            view = displayView.get();
        } else {
            view = null;
        }
        getAdapter();
        setExpectAdapterCount(0);
        if (view == null || (c2280111E6kLIZ = C2280121E6l.LIZ(view)) == null || c2280111E6kLIZ.LIZIZ == null || c2280111E6kLIZ.LIZ == null) {
            return;
        }
        LIZIZ();
        setDisplayView(null);
        setCurShowPos(-1);
        LIZ();
        LJ();
    }

    @Override // com.bytedance.android.live.room.navi.userinfo.flipper.core.BaseTabFlipper, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.r.nav.use7.fli.UserInfoFlipperLayout", "com_bytedance_android_live_room_navi_userinfo_flipper_UserInfoFlipperLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserInfoFlipperLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
