package X;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.ultra.danmaku.monitor.IDanmakuLog;
import com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XB8, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XB8 extends SurfaceView implements View.OnAttachStateChangeListener {
    public C0XB9 a;
    public Function1<? super Canvas, Unit> b;
    public Integer c;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public final Function1<Canvas, Unit> getBackgroundRenderer() {
        return this.b;
    }

    public final C0XB9 getLayoutCallback() {
        return this.a;
    }

    @Override // android.view.View
    public int getVisibility() {
        if (!isAttachedToWindow()) {
            Integer num = this.c;
            if (num != null) {
                return num.intValue();
            }
            return super.getVisibility();
        }
        return super.getVisibility();
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
        if (logger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAttachedToWindow:visibility=");
            sb.append(getVisibility());
            sb.append(",surfaceView=");
            sb.append(this);
            IDanmakuLog.DefaultImpls.v$default(logger, "danmaku_surface", StringBuilderCache.release(sb), null, 4, null);
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
        if (logger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDetachedFromWindow:visibility=");
            sb.append(getVisibility());
            sb.append(",surfaceView=");
            sb.append(this);
            IDanmakuLog.DefaultImpls.v$default(logger, "danmaku_surface", StringBuilderCache.release(sb), null, 4, null);
        }
    }

    public final void setBackgroundRenderer(Function1<? super Canvas, Unit> function1) {
        this.b = function1;
    }

    public final void setLayoutCallback(C0XB9 c0xb9) {
        this.a = c0xb9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XB8(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        addOnAttachStateChangeListener(this);
        setWillNotDraw(false);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Integer num = this.c;
        if (num != null) {
            super.setVisibility(num.intValue());
            this.c = null;
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public void setVisibility(int i) {
        if (!isAttachedToWindow()) {
            this.c = Integer.valueOf(i);
        } else {
            super.setVisibility(i);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
        if (logger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDraw:visibility=");
            sb.append(getVisibility());
            sb.append(",surfaceView=");
            sb.append(this);
            IDanmakuLog.DefaultImpls.v$default(logger, "danmaku_surface", StringBuilderCache.release(sb), null, 4, null);
        }
        Function1<? super Canvas, Unit> function1 = this.b;
        if (function1 != null) {
            function1.invoke(canvas);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ul.asy.DanmakuUltraSurfaceView", "com_ss_android_ugc_aweme_feed_danmaku_ultra_async_DanmakuUltraSurfaceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setWillNotDraw(boolean z) {
        super.setWillNotDraw(z);
        IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
        if (logger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setWillNotDraw:willNotDraw=");
            sb.append(z);
            sb.append(",surfaceView=");
            sb.append(this);
            IDanmakuLog.DefaultImpls.v$default(logger, "danmaku_surface", StringBuilderCache.release(sb), null, 4, null);
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View changedView, int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
        if (logger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onVisibilityChanged:changedView=");
            sb.append(changedView);
            sb.append(",visibility=");
            sb.append(i);
            sb.append(",surfaceView=");
            sb.append(this);
            IDanmakuLog.DefaultImpls.v$default(logger, "danmaku_surface", StringBuilderCache.release(sb), null, 4, null);
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C0XB9 c0xb9 = this.a;
        if (c0xb9 != null) {
            c0xb9.LIZ();
        }
    }
}
