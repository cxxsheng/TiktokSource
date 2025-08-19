package X;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.map.ng.LynxMapMarker;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.utils.LynxUIHelper;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import defpackage.v2;

/* renamed from: X.0zZ9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1905080zZ9 extends AndroidView {
    public LynxMapMarker a;

    public C1905080zZ9(Context context) {
        super(context);
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ly.map.ng.LynxMapMarkerView", "com_bytedance_lynx_map_ng_LynxMapMarkerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.a.recognizeGesturere();
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            float x = motionEvent.getX() + this.a.getMarkerLeft();
            float y = motionEvent.getY() + this.a.getMarkerTop();
            LynxBaseUI mapUI = this.a.getMapUI();
            if (mapUI != null) {
                PointF pointFConvertPointFromUIToRootUI = LynxUIHelper.convertPointFromUIToRootUI(mapUI, new PointF(x, y));
                motionEventObtain.setLocation(pointFConvertPointFromUIToRootUI.x, pointFConvertPointFromUIToRootUI.y);
            }
            motionEventObtain.setAction(1);
            this.a.onTouchUp(motionEventObtain);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(this.a.getMarkerWidth(), this.a.getMarkerHeight());
        this.mDrawChildHook.performMeasureChildrenUI();
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).setClipChildren(false);
        }
        this.a.setMarkerLayoutParams(i, i2, i3, i4);
        this.mDrawChildHook.performLayoutChildrenUI();
    }
}
