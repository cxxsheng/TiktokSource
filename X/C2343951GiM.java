package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.media.LynxMediaEngineBaseView;
import com.bytedance.lynx.media.playable.IVideoEnginePlayable;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.base.LLog;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GiM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2343951GiM extends LynxMediaEngineBaseView {
    public float[] c;
    public boolean d;
    public volatile boolean e;
    public InterfaceC2343931GiK f;

    @Override // com.bytedance.lynx.media.LynxMediaEngineBaseView
    public final boolean LIZLLL() {
        return this.d;
    }

    @Override // com.bytedance.lynx.media.LynxMediaEngineBaseView
    public final void LJFF() {
        this.d = false;
        this.f = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.e) {
            IVideoEnginePlayable mediaView = getMediaView();
            if (mediaView != null) {
                mediaView.LJII(this.f);
            }
            this.f = null;
            this.d = true;
            this.e = false;
            LLog.i("LynxVideoEnginePlayableWrapperView", "unset pendingPrepare");
        }
    }

    public final void setBorderRadius(float[] fArr) {
        this.c = fArr;
        invalidate();
    }

    public C2343951GiM(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context);
    }

    @Override // com.bytedance.lynx.media.LynxMediaEngineBaseView
    public final void LIZJ(InterfaceC2343931GiK interfaceC2343931GiK) {
        if (ViewCompat.isAttachedToWindow(this)) {
            IVideoEnginePlayable mediaView = getMediaView();
            if (mediaView != null) {
                LLog.i("LynxVideoEnginePlayableWrapperView", "invoke prepare");
                mediaView.LJII(interfaceC2343931GiK);
                this.d = true;
                return;
            }
            return;
        }
        this.e = true;
        this.f = interfaceC2343931GiK;
        LLog.i("LynxVideoEnginePlayableWrapperView", "set pendingPrepare");
    }

    @Override // com.bytedance.lynx.media.LynxMediaEngineBaseView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ly.med.LynxVideoEngineView", "com_bytedance_lynx_media_LynxVideoEngineView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (canvas != null && this.c != null) {
            canvas.saveLayer(new RectF(0.0f, 0.0f, getWidth(), getHeight()), null, 31);
            Path path = new Path();
            RectF rectF = new RectF(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
            float[] fArr = this.c;
            Intrinsics.checkNotNull(fArr);
            path.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.clipPath(path);
            super.draw(canvas);
            canvas.restore();
            return;
        }
        super.draw(canvas);
    }

    @Override // com.bytedance.lynx.media.LynxMediaEngineBaseView
    public void setPlayParams(Map<String, ? extends Object> params) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params.get("player-type");
        if (!(obj instanceof String) || obj == null) {
            obj = "default";
        }
        ConcurrentHashMap<String, InterfaceC21688219nZ> concurrentHashMap = C21688019nX.LIZ;
        InterfaceC21688219nZ interfaceC21688219nZ = C21688019nX.LIZ.get(obj);
        if (interfaceC21688219nZ == null) {
            LLog.e("LynxVideoEnginePlayableWrapperView", "mediaView playerType not found");
            return;
        }
        interfaceC21688219nZ.LIZ();
        C2343961GiN c2343961GiN = C2343961GiN.LIZ;
        IVideoEnginePlayable mediaView = getMediaView();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        setMediaView(c2343961GiN.LIZ(context));
        if (getMediaView() == null) {
            if (mediaView != null) {
                mediaView.destroy();
            }
            LLog.e("LynxVideoEnginePlayableWrapperView", "mediaView invalid playableInstance");
            return;
        }
        IVideoEnginePlayable mediaView2 = getMediaView();
        if (mediaView2 != null) {
            mediaView2.initialize();
            mediaView2.LJIIL(this);
            LLog.i("LynxVideoEnginePlayableWrapperView", "mediaView trigger initialize");
        }
        IVideoEnginePlayable mediaView3 = getMediaView();
        if (mediaView3 != null) {
            mediaView3.LJFF(params);
        }
        Object obj2 = params.get("auto_prepare");
        if ((obj2 instanceof Boolean) && (bool = (Boolean) obj2) != null && bool.booleanValue()) {
            if (ViewCompat.isAttachedToWindow(this)) {
                IVideoEnginePlayable mediaView4 = getMediaView();
                if (mediaView4 != null) {
                    mediaView4.LJII(null);
                }
                this.d = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Trigger prepare for mediaView ");
                sb.append(getMediaView());
                LLog.i("LynxVideoEnginePlayableWrapperView", StringBuilderCache.release(sb));
            } else {
                this.e = true;
            }
        }
        if (mediaView != null) {
            mediaView.destroy();
        }
    }
}
