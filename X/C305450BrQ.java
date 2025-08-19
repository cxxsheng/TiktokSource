package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;

/* renamed from: X.0BrQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C305450BrQ extends RelativeLayout {
    public final Rect a;
    public InterfaceC305460BrR b;

    public C305450BrQ(Context context) {
        super(context);
        if (this.a == null) {
            this.a = new Rect();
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
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        Activity activity = (Activity) getContext();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), this.a);
        int height = (activity.getWindowManager().getDefaultDisplay().getHeight() - this.a.top) - size;
        InterfaceC305460BrR interfaceC305460BrR = this.b;
        if (interfaceC305460BrR != null && size != 0) {
            if (height > 100) {
                interfaceC305460BrR.a((Math.abs(this.a.height()) - getPaddingBottom()) - getPaddingTop());
            } else {
                interfaceC305460BrR.a();
            }
        }
        super.onMeasure(i, i2);
    }
}
