package com.byted.cast.sdk.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.byted.cast.sdk.view.IRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes30.dex */
public class SurfaceRenderView extends SurfaceView implements IRenderView {
    public ContextManager.CastContext mCastContext;
    public CastLogger mLogger;
    public MeasureHelper mMeasureHelper;
    public SurfaceCallback mSurfaceCallback;

    public static void android_view_SurfaceHolder_fork_by_transmit_addCallback(SurfaceHolder surfaceHolder, SurfaceHolder.Callback callback) {
        if (callback != null) {
            CallbackContextCarrier.captureAndSet(callback);
        }
        surfaceHolder.addCallback(callback);
    }

    public boolean com_byted_cast_sdk_view_SurfaceRenderView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.byted.cast.sdk.view.IRenderView
    public View getView() {
        return this;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_byted_cast_sdk_view_SurfaceRenderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.byted.cast.sdk.view.IRenderView
    public void setVideoRotation(int i) {
    }

    public static final class InternalSurfaceHolder implements IRenderView.ISurfaceHolder {
        public SurfaceHolder mSurfaceHolder;
        public SurfaceRenderView mSurfaceView;

        @Override // com.byted.cast.sdk.view.IRenderView.ISurfaceHolder
        public SurfaceTexture getSurfaceTexture() {
            return null;
        }

        @Override // com.byted.cast.sdk.view.IRenderView.ISurfaceHolder
        public IRenderView getRenderView() {
            return this.mSurfaceView;
        }

        @Override // com.byted.cast.sdk.view.IRenderView.ISurfaceHolder
        public SurfaceHolder getSurfaceHolder() {
            return this.mSurfaceHolder;
        }

        @Override // com.byted.cast.sdk.view.IRenderView.ISurfaceHolder
        public Surface openSurface() {
            SurfaceHolder surfaceHolder = this.mSurfaceHolder;
            if (surfaceHolder == null) {
                return null;
            }
            return surfaceHolder.getSurface();
        }

        public InternalSurfaceHolder(SurfaceRenderView surfaceRenderView, SurfaceHolder surfaceHolder) {
            this.mSurfaceView = surfaceRenderView;
            this.mSurfaceHolder = surfaceHolder;
        }
    }

    @Override // com.byted.cast.sdk.view.IRenderView
    public void addRenderCallback(IRenderView.IRenderCallback iRenderCallback) {
        this.mSurfaceCallback.addRenderCallback(iRenderCallback);
    }

    @Override // com.byted.cast.sdk.view.IRenderView
    public void removeRenderCallback(IRenderView.IRenderCallback iRenderCallback) {
        this.mSurfaceCallback.removeRenderCallback(iRenderCallback);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(SurfaceRenderView.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(SurfaceRenderView.class.getName());
    }

    @Override // com.byted.cast.sdk.view.IRenderView
    public void setAspectRatio(int i) {
        this.mMeasureHelper.setAspectRatio(i);
        requestLayout();
    }

    public static final class SurfaceCallback implements SurfaceHolder.Callback {
        public AsyncContext _async_context;
        public ContextManager.CastContext mCastContext;
        public int mFormat;
        public int mHeight;
        public boolean mIsFormatChanged;
        public CastLogger mLogger;
        public Map<IRenderView.IRenderCallback, Object> mRenderCallbackMap = new ConcurrentHashMap();
        public SurfaceHolder mSurfaceHolder;
        public WeakReference<SurfaceRenderView> mWeakSurfaceView;
        public int mWidth;

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_byted_cast_sdk_view_SurfaceRenderView$SurfaceCallback_fork_by_transmit_surfaceCreated(surfaceHolder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public void removeRenderCallback(IRenderView.IRenderCallback iRenderCallback) {
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeRenderCallback:");
            sb.append(iRenderCallback);
            castLogger.i("SurfaceRenderView", StringBuilderCache.release(sb));
            this.mRenderCallbackMap.remove(iRenderCallback);
        }

        public void addRenderCallback(IRenderView.IRenderCallback iRenderCallback) {
            InternalSurfaceHolder internalSurfaceHolder;
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addRenderCallback:");
            sb.append(this.mSurfaceHolder);
            castLogger.i("SurfaceRenderView", StringBuilderCache.release(sb));
            this.mRenderCallbackMap.put(iRenderCallback, iRenderCallback);
            if (this.mSurfaceHolder != null) {
                internalSurfaceHolder = new InternalSurfaceHolder(this.mWeakSurfaceView.get(), this.mSurfaceHolder);
                iRenderCallback.onSurfaceCreated(internalSurfaceHolder, this.mWidth, this.mHeight);
                CastLogger castLogger2 = this.mLogger;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onSurfaceCreated:");
                sb2.append(this.mSurfaceHolder);
                castLogger2.i("SurfaceRenderView", StringBuilderCache.release(sb2));
            } else {
                internalSurfaceHolder = null;
            }
            if (this.mIsFormatChanged) {
                if (internalSurfaceHolder == null) {
                    internalSurfaceHolder = new InternalSurfaceHolder(this.mWeakSurfaceView.get(), this.mSurfaceHolder);
                }
                iRenderCallback.onSurfaceChanged(internalSurfaceHolder, this.mFormat, this.mWidth, this.mHeight);
            }
        }

        public void com_byted_cast_sdk_view_SurfaceRenderView$SurfaceCallback_fork_by_transmit_surfaceCreated(SurfaceHolder surfaceHolder) {
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("surfaceCreated:");
            sb.append(surfaceHolder);
            castLogger.i("SurfaceRenderView", StringBuilderCache.release(sb));
            this.mSurfaceHolder = surfaceHolder;
            this.mIsFormatChanged = false;
            this.mFormat = 0;
            this.mWidth = 0;
            this.mHeight = 0;
            InternalSurfaceHolder internalSurfaceHolder = new InternalSurfaceHolder(this.mWeakSurfaceView.get(), this.mSurfaceHolder);
            Iterator<IRenderView.IRenderCallback> it = this.mRenderCallbackMap.keySet().iterator();
            while (it.hasNext()) {
                it.next().onSurfaceCreated(internalSurfaceHolder, 0, 0);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("surfaceDestroyed:");
            sb.append(surfaceHolder);
            castLogger.i("SurfaceRenderView", StringBuilderCache.release(sb));
            this.mSurfaceHolder = null;
            this.mIsFormatChanged = false;
            this.mFormat = 0;
            this.mWidth = 0;
            this.mHeight = 0;
            InternalSurfaceHolder internalSurfaceHolder = new InternalSurfaceHolder(this.mWeakSurfaceView.get(), this.mSurfaceHolder);
            Iterator<IRenderView.IRenderCallback> it = this.mRenderCallbackMap.keySet().iterator();
            while (it.hasNext()) {
                it.next().onSurfaceDestroyed(internalSurfaceHolder);
            }
        }

        public SurfaceCallback(SurfaceRenderView surfaceRenderView, ContextManager.CastContext castContext) {
            this.mCastContext = castContext;
            this.mLogger = ContextManager.getLogger(castContext);
            this.mWeakSurfaceView = new WeakReference<>(surfaceRenderView);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("surfaceChanged:");
            sb.append(surfaceHolder);
            castLogger.i("SurfaceRenderView", StringBuilderCache.release(sb));
            this.mSurfaceHolder = surfaceHolder;
            this.mIsFormatChanged = true;
            this.mFormat = i;
            this.mWidth = i2;
            this.mHeight = i3;
            InternalSurfaceHolder internalSurfaceHolder = new InternalSurfaceHolder(this.mWeakSurfaceView.get(), this.mSurfaceHolder);
            Iterator<IRenderView.IRenderCallback> it = this.mRenderCallbackMap.keySet().iterator();
            while (it.hasNext()) {
                it.next().onSurfaceChanged(internalSurfaceHolder, i, i2, i3);
            }
        }
    }

    private void initView(Context context) {
        this.mMeasureHelper = new MeasureHelper(this);
        this.mSurfaceCallback = new SurfaceCallback(this, this.mCastContext);
        android_view_SurfaceHolder_fork_by_transmit_addCallback(getHolder(), this.mSurfaceCallback);
        getHolder().setType(0);
    }

    public SurfaceRenderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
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

    public SurfaceRenderView(Context context, ContextManager.CastContext castContext) {
        super(context);
        this.mCastContext = castContext;
        this.mLogger = ContextManager.getLogger(castContext);
        initView(context);
    }

    public static boolean com_byted_cast_sdk_view_SurfaceRenderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SurfaceRenderView surfaceRenderView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(surfaceRenderView.com_byted_cast_sdk_view_SurfaceRenderView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, surfaceRenderView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public SurfaceRenderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView(context);
    }

    public SurfaceRenderView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        initView(context);
    }
}
