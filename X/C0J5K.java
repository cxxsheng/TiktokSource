package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.util.ActivityUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import t.TimonTransmit;

/* renamed from: X.0J5K, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J5K extends C0J50 {
    public final C0J5N A;
    public int z;

    public C0J5M getKeyboardLayoutListener() {
        return null;
    }

    public void setKeyboardLayoutListener(C0J5M c0j5m) {
    }

    public int getKeyboardHeight() {
        return this.z;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 8) {
            this.z = 0;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0J5N] */
    public C0J5K(Context context) {
        super(context);
        this.A = new Runnable() { // from class: X.0J5N
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Activity activityIfNecessary = ActivityUtil.getActivityIfNecessary(this.a.getContext());
                if (activityIfNecessary == null) {
                    return;
                }
                Rect rect = new Rect();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activityIfNecessary.getWindow()), rect);
                int iLJI = C496360JRv.LJI(this.a.getContext()) - rect.bottom;
                Math.abs(iLJI);
                this.a.z = iLJI;
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0J5L
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                C0J5K c0j5k = this.a;
                TimonTransmit.android_view_View_postDelayed(c0j5k, c0j5k.A, 100L);
            }
        });
    }

    @Override // X.C0J50, X.C0J3X, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.v.ke.KeyboardLayout", "com_minigame_merge_miniapp_view_keyboard_KeyboardLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
