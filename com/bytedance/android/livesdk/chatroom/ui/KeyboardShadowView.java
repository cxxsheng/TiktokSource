package com.bytedance.android.livesdk.chatroom.ui;

import X.C0XNL;
import X.InterfaceC1585580rFp;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes27.dex */
public class KeyboardShadowView extends View {
    public Activity a;
    public boolean b;
    public boolean c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;

    public void setCallback(InterfaceC1585580rFp interfaceC1585580rFp) {
    }

    public void setIsAnchor(boolean z) {
        this.g = z;
    }

    public void setIsPortrait(boolean z) {
        this.f = z;
    }

    public void setShowStatusBar(boolean z) {
        this.c = z;
    }

    public void setActivity(Activity activity) {
        this.a = activity;
        this.b = DigHoleScreenUtil.LIZIZ(activity, this.f, this.g);
        this.d = UIUtils.getStatusBarHeight(activity);
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: X.0M0w
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                if (accessibilityNodeInfoCompat == null) {
                    return;
                }
                accessibilityNodeInfoCompat.setContentDescription("关闭");
                accessibilityNodeInfoCompat.setClassName(Button.class.getName());
            }
        });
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.KeyboardShadowView", "com_bytedance_android_livesdk_chatroom_ui_KeyboardShadowView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Window window;
        Dialog dialog;
        if (!this.e) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (this.a != null) {
            if (this.c || this.b) {
                motionEvent.offsetLocation(0.0f, this.d);
            }
            Fragment fragmentFindFragmentByTag = ((FragmentActivity) this.a).getSupportFragmentManager().findFragmentByTag("AbsInteractionFragment");
            if (fragmentFindFragmentByTag == null) {
                return this.a.dispatchTouchEvent(motionEvent);
            }
            boolean zSuperDispatchTouchEvent = false;
            if ((fragmentFindFragmentByTag instanceof DialogFragment) && (dialog = ((DialogFragment) fragmentFindFragmentByTag).getDialog()) != null) {
                window = dialog.getWindow();
                if (window != null) {
                    zSuperDispatchTouchEvent = window.superDispatchTouchEvent(motionEvent);
                }
            } else {
                window = null;
            }
            if (window == this.a.getWindow()) {
                return zSuperDispatchTouchEvent;
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public KeyboardShadowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = true;
    }
}
