package com.bytedance.android.ec.host.api.ui.xelement;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public abstract class IECLiveBoxView extends FrameLayout {
    public volatile boolean sharePlayer;

    public boolean com_bytedance_android_ec_host_api_ui_xelement_IECLiveBoxView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public abstract void destroy();

    public abstract void enterDetail(Map<String, ? extends Object> map);

    public abstract void handleObjectfit(String str);

    public abstract void handlePoster(boolean z);

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_ec_host_api_ui_xelement_IECLiveBoxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public abstract boolean playing();

    public abstract void releasePlayerClient(String str);

    public abstract void setLiveData(String str);

    public abstract void setMute(boolean z);

    public abstract void setPoster(String str);

    public abstract void setRoomID(String str);

    public abstract void setStreamData(String str);

    public abstract void setVolume(float f);

    public abstract void stopPlayerClient(String str);

    public abstract void stream(Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2);

    public abstract void switchResolution(String str);

    public final boolean getSharePlayer() {
        return this.sharePlayer;
    }

    public final void setSharePlayer(boolean z) {
        this.sharePlayer = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IECLiveBoxView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IECLiveBoxView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_bytedance_android_ec_host_api_ui_xelement_IECLiveBoxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(IECLiveBoxView iECLiveBoxView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(iECLiveBoxView.com_bytedance_android_ec_host_api_ui_xelement_IECLiveBoxView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, iECLiveBoxView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.hos.api.ui.xe.IECLiveBoxView", "com_bytedance_android_ec_host_api_ui_xelement_IECLiveBoxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IECLiveBoxView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ void handlePoster$default(IECLiveBoxView iECLiveBoxView, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            iECLiveBoxView.handlePoster(z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handlePoster");
    }

    public static /* synthetic */ void stopPlayerClient$default(IECLiveBoxView iECLiveBoxView, String str, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                str = null;
            }
            iECLiveBoxView.stopPlayerClient(str);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stopPlayerClient");
    }
}
