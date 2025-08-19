package com.byted.cast.sdk.view;

import X.C0XNL;
import android.content.Context;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.byted.cast.sdk.RTCMediaKind;
import com.byted.cast.sdk.RTCVideoRender;
import com.byted.cast.sdk.view.IRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import defpackage.v2;

/* loaded from: classes30.dex */
public class RTCSurfaceView extends GLSurfaceView implements IRenderView {
    public AsyncContext _async_context;
    public GestureDetector mGestureDetector;
    public MeasureHelper mMeasureHelper;
    public String mMirrorId;
    public RTCVideoRender mVideoRender;

    @Override // com.byted.cast.sdk.view.IRenderView
    public void addRenderCallback(IRenderView.IRenderCallback iRenderCallback) {
    }

    @Override // com.byted.cast.sdk.view.IRenderView
    public View getView() {
        return this;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_byted_cast_sdk_view_RTCSurfaceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.byted.cast.sdk.view.IRenderView
    public void removeRenderCallback(IRenderView.IRenderCallback iRenderCallback) {
    }

    @Override // com.byted.cast.sdk.view.IRenderView
    public void setVideoRotation(int i) {
    }

    public RTCVideoRender getRender() {
        return this.mVideoRender;
    }

    public boolean clearSource() {
        return this.mVideoRender.clearSource();
    }

    public RTCMediaKind getMediaKind() {
        return this.mVideoRender.getMediaKind();
    }

    public String getUserId() {
        return this.mVideoRender.getUserId();
    }

    public boolean isSetSource() {
        return this.mVideoRender.isSetSource();
    }

    public boolean isSubscribed() {
        return this.mVideoRender.isSubscribed();
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return true;
    }

    public boolean subscribe() {
        return this.mVideoRender.subscribe();
    }

    public boolean unsubscribe() {
        return this.mVideoRender.unsubscribe();
    }

    private void init() {
        this.mVideoRender = new RTCVideoRender(this, this.mMirrorId);
        this.mMeasureHelper = new MeasureHelper(this);
        setRenderer(this.mVideoRender);
        setRenderMode(0);
    }

    @Override // com.byted.cast.sdk.view.IRenderView
    public void setAspectRatio(int i) {
        this.mMeasureHelper.setAspectRatio(i);
        requestLayout();
    }

    public void setOnGestureListener(GestureDetector.OnGestureListener onGestureListener) {
        if (onGestureListener == null) {
            return;
        }
        this.mGestureDetector = new GestureDetector(getContext(), onGestureListener);
    }

    public boolean com_byted_cast_sdk_view_RTCSurfaceView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        GestureDetector gestureDetector = this.mGestureDetector;
        if (gestureDetector != null) {
            gestureDetector.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 1) {
            performClick();
        }
        return super.onTouchEvent(motionEvent);
    }

    public RTCSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public RTCSurfaceView(Context context, String str) {
        super(context);
        this.mMirrorId = str;
        init();
    }

    @Override // com.byted.cast.sdk.view.IRenderView
    public void setVideoSampleAspectRatio(int i, int i2) {
        if (i > 0 && i2 > 0) {
            this.mMeasureHelper.setVideoSampleAspectRatio(i, i2);
            requestLayout();
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i, int i2) {
        this.mMeasureHelper.doMeasure(i, i2);
        setMeasuredDimension(this.mMeasureHelper.getMeasuredWidth(), this.mMeasureHelper.getMeasuredHeight());
    }

    @Override // com.byted.cast.sdk.view.IRenderView
    public void setVideoSize(int i, int i2) {
        if (i > 0 && i2 > 0) {
            this.mMeasureHelper.setVideoSize(i, i2);
            getHolder().setFixedSize(i, i2);
            requestLayout();
        }
    }

    public static boolean com_byted_cast_sdk_view_RTCSurfaceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(RTCSurfaceView rTCSurfaceView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(rTCSurfaceView.com_byted_cast_sdk_view_RTCSurfaceView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, rTCSurfaceView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public boolean setSource(String str, RTCMediaKind rTCMediaKind, RTCVideoRender.StatusListener statusListener) {
        return this.mVideoRender.setSource(str, rTCMediaKind, statusListener);
    }
}
