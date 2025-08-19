package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.ss.android.excitingvideo.sdk.IBannerCloseListener;
import defpackage.v2;

/* renamed from: X.1Box, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2220641Box extends View {
    public void setBannerCloseListener(IBannerCloseListener iBannerCloseListener) {
    }

    public InterfaceC2220661Boz getAdEventListener() {
        return new InterfaceC2220661Boz() { // from class: X.1Boy
        };
    }

    public C2220641Box(Context context) {
        super(context);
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
}
