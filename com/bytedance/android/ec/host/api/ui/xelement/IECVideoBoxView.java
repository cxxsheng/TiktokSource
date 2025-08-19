package com.bytedance.android.ec.host.api.ui.xelement;

import X.C0XNL;
import X.C144V;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public abstract class IECVideoBoxView extends RelativeLayout {
    public static final C144V Companion = new Object() { // from class: X.144V
    };

    public boolean com_bytedance_android_ec_host_api_ui_xelement_IECVideoBoxView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public abstract void destroy();

    public abstract void enterDetail(HashMap<String, Object> map);

    public int getDuration() {
        return 0;
    }

    public abstract boolean isPlaying();

    public abstract void onPropsUpdateOnce();

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_ec_host_api_ui_xelement_IECVideoBoxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public abstract void pause();

    public abstract void playReal(Function0<Unit> function0);

    public abstract void seek(int i, boolean z);

    public abstract void setAutoPlay(boolean z);

    public void setBorderRadius(float[] fArr) {
    }

    public abstract void setDeviceChangeAware(boolean z);

    public abstract void setInitTime(int i);

    public void setLogExtra(HashMap<String, Object> logExtra) {
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
    }

    public abstract void setLoop(boolean z);

    public void setLoopCount(int i) {
    }

    public void setLoopEndTime(float f) {
    }

    public void setLoopStartTime(float f) {
    }

    public abstract void setMuted(boolean z);

    public abstract void setObjectFit(String str);

    public abstract void setPoster(String str);

    public abstract void setRate(int i);

    public abstract void setSrc(String str);

    public abstract void setStateChangeReporter(Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2);

    public void setSubTag(String subTag) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
    }

    public void setTag(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    public abstract void setVideoData(String str);

    public void setVideoHeight(int i) {
    }

    public void setVideoWidth(int i) {
    }

    public abstract void setVolume(float f);

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IECVideoBoxView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IECVideoBoxView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_bytedance_android_ec_host_api_ui_xelement_IECVideoBoxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(IECVideoBoxView iECVideoBoxView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(iECVideoBoxView.com_bytedance_android_ec_host_api_ui_xelement_IECVideoBoxView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, iECVideoBoxView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.hos.api.ui.xe.IECVideoBoxView", "com_bytedance_android_ec_host_api_ui_xelement_IECVideoBoxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IECVideoBoxView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void playReal$default(IECVideoBoxView iECVideoBoxView, Function0 function0, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                function0 = null;
            }
            iECVideoBoxView.playReal(function0);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: playReal");
    }
}
