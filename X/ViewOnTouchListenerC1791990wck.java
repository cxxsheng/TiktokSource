package X;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.sonic.canvas.SonicView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0wck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class ViewOnTouchListenerC1791990wck implements InterfaceC1792040wcp, View.OnTouchListener {
    public Surface a;
    public Handler b;
    public long c;
    public final /* synthetic */ SonicView d;
    public final /* synthetic */ boolean e;

    @Override // X.InterfaceC1792040wcp
    public final synchronized void LIZ(InterfaceC1792010wcm holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.a = null;
        long j = this.c;
        if (j != 0) {
            this.d.nativeSurfaceDestroyed(j);
        }
    }

    @Override // X.InterfaceC1792040wcp
    public final synchronized void LIZJ(InterfaceC1792010wcm holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Surface surface = holder.getSurface();
        if (surface != null) {
            long j = this.c;
            if (j != 0) {
                this.d.nativeSurfaceCreated(j, surface);
            }
        } else {
            surface = null;
        }
        this.a = surface;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        if (motionEvent.getAction() == 0 && this.e) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
        }
        synchronized (this) {
            if (this.c != 0) {
                int actionIndex = motionEvent.getActionIndex();
                if (actionIndex >= 5) {
                    return true;
                }
                int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(motionEvent.getPointerCount(), 5);
                ByteBuffer touchData = ByteBuffer.allocateDirect(iCoerceAtMost * 20).order(ByteOrder.nativeOrder());
                float rawX = motionEvent.getRawX() - motionEvent.getX();
                float rawY = motionEvent.getRawY() - motionEvent.getY();
                for (int i = 0; i < iCoerceAtMost; i++) {
                    touchData.putInt(motionEvent.getPointerId(i));
                    float x = motionEvent.getX(i);
                    float y = motionEvent.getY(i);
                    touchData.putFloat(x);
                    touchData.putFloat(y);
                    touchData.putFloat(x + rawX);
                    touchData.putFloat(y + rawY);
                }
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 3) {
                    for (int i2 = iCoerceAtMost - 1; i2 >= 0; i2--) {
                        Intrinsics.checkNotNullExpressionValue(touchData, "touchData");
                        LIZLLL(actionMasked, iCoerceAtMost, i2, touchData);
                    }
                } else {
                    Intrinsics.checkNotNullExpressionValue(touchData, "touchData");
                    LIZLLL(actionMasked, iCoerceAtMost, actionIndex, touchData);
                }
            }
            return true;
        }
    }

    @Override // X.InterfaceC1792040wcp
    public final synchronized void LIZIZ(InterfaceC1792010wcm holder, int i, int i2) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        long j = this.c;
        if (j != 0) {
            this.d.nativeSurfaceChanged(j, i, i2);
        }
    }

    public ViewOnTouchListenerC1791990wck(SonicView sonicView, boolean z, InterfaceC1792010wcm interfaceC1792010wcm) {
        this.d = sonicView;
        this.e = z;
        this.a = interfaceC1792010wcm.getSurface();
        interfaceC1792010wcm.LIZ(this);
        if (z) {
            View view = sonicView.getView();
            Intrinsics.checkNotNull(view);
            view.setClickable(true);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(sonicView.getView(), this);
        }
    }

    public final void LIZLLL(final int i, final int i2, final int i3, final ByteBuffer byteBuffer) {
        Handler handler = this.b;
        if (handler != null) {
            handler.post(new Runnable() { // from class: X.0wcl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewOnTouchListenerC1791990wck viewOnTouchListenerC1791990wck = this.a;
                    viewOnTouchListenerC1791990wck.d.nativeOnTouch(viewOnTouchListenerC1791990wck.c, i, i2, i3, byteBuffer);
                }
            });
        } else {
            this.d.nativeOnTouch(this.c, i, i2, i3, byteBuffer);
        }
    }
}
