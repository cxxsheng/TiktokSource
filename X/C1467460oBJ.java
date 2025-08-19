package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.xplay.XplayLog;
import com.bytedance.android.live.broadcastgame.xplay.littlewindow.LittleWindowLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oBJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1467460oBJ extends FrameLayout {
    public final InterfaceC651700PaX a;
    public final C1467470oBK b;
    public final C1464610o6i c;
    public final C1464420o6P d;
    public LittleWindowLayout e;
    public InterfaceC1467510oBO f;

    public final void LIZ() {
        if (this.e == null) {
            return;
        }
        XplayLog.LIZJ("LittleWindowLayer", "destroy cast little window");
        LittleWindowLayout littleWindowLayout = this.e;
        if (littleWindowLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, littleWindowLayout);
        }
        this.e = null;
        InterfaceC1467510oBO interfaceC1467510oBO = this.f;
        if (interfaceC1467510oBO != null) {
            interfaceC1467510oBO.onDestroyView();
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.xpl.lit6.LittleWindowLayer", "com_bytedance_android_live_broadcastgame_xplay_littlewindow_LittleWindowLayer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(boolean z) {
        if (z) {
            XplayLog.LIZJ("LittleWindowLayer", "open capture");
            LittleWindowLayout littleWindowLayout = this.e;
            if (littleWindowLayout != null) {
                littleWindowLayout.setVisibility(0);
            }
            C1467470oBK c1467470oBK = this.b;
            ((InterfaceC1162304Zu) c1467470oBK.e.LIZ(c1467470oBK, C1467470oBK.i[3])).setValue(Boolean.FALSE);
            LittleWindowLayout littleWindowLayout2 = this.e;
            if (littleWindowLayout2 != null) {
                littleWindowLayout2.LIZLLL();
                return;
            }
            return;
        }
        XplayLog.LIZJ("LittleWindowLayer", "close capture");
        LittleWindowLayout littleWindowLayout3 = this.e;
        if (littleWindowLayout3 != null) {
            littleWindowLayout3.setVisibility(8);
        }
        C1467470oBK c1467470oBK2 = this.b;
        ((InterfaceC1162304Zu) c1467470oBK2.e.LIZ(c1467470oBK2, C1467470oBK.i[3])).setValue(Boolean.TRUE);
        LittleWindowLayout littleWindowLayout4 = this.e;
        if (littleWindowLayout4 == null) {
            return;
        }
        littleWindowLayout4.LIZLLL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1467460oBJ(Context context, InterfaceC651700PaX inst, C1467470oBK littleWindowContext, C1464610o6i newEnv, C1464420o6P xplayLogService) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inst, "inst");
        Intrinsics.checkNotNullParameter(littleWindowContext, "littleWindowContext");
        Intrinsics.checkNotNullParameter(newEnv, "newEnv");
        Intrinsics.checkNotNullParameter(xplayLogService, "xplayLogService");
        this.a = inst;
        this.b = littleWindowContext;
        this.c = newEnv;
        this.d = xplayLogService;
    }
}
