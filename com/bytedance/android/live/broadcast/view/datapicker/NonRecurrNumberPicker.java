package com.bytedance.android.live.broadcast.view.datapicker;

import X.C0X40;
import X.C0XNL;
import X.C846870X3y;
import X.C846880X3z;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes14.dex */
public class NonRecurrNumberPicker extends C846870X3y {
    public int H0;

    @Override // X.C846870X3y
    public final void LIZJ() {
        this.H0 = this.i.length / 2;
        int i = 0;
        while (true) {
            C846880X3z[] c846880X3zArr = this.i;
            if (i < c846880X3zArr.length) {
                c846880X3zArr[i] = new C846880X3z((this.y - 3) + i, this.j + (this.M * i));
                i++;
            } else {
                return;
            }
        }
    }

    @Override // X.C846870X3y, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.v.datapicker.NonRecurrNumberPicker", "com_bytedance_android_live_broadcast_view_datapicker_NonRecurrNumberPicker_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C846870X3y
    public final void LIZIZ(int i) {
        C0X40 c0x40;
        int i2 = this.i[this.H0].LIZIZ;
        int i3 = i2 + i;
        int i4 = this.b / 2;
        int i5 = this.y;
        int i6 = this.M;
        if (i3 > (i5 * i6) + i4 || i3 < i4 - (((this.x.length - 1) - i5) * i6)) {
            i = i4 - i2;
        }
        int i7 = 0;
        while (true) {
            C846880X3z[] c846880X3zArr = this.i;
            if (i7 < c846880X3zArr.length) {
                C846880X3z c846880X3z = c846880X3zArr[i7];
                int i8 = c846880X3z.LIZIZ + i;
                c846880X3z.LIZIZ = i8;
                int i9 = this.k;
                int i10 = this.M;
                if (i8 >= i9 + i10) {
                    int i11 = this.R + 2;
                    c846880X3z.LIZIZ = i8 - (i11 * i10);
                    c846880X3z.LIZ -= i11;
                }
                int i12 = c846880X3z.LIZIZ;
                if (i12 <= this.j - i10) {
                    int i13 = this.R + 2;
                    c846880X3z.LIZIZ = i12 + (i10 * i13);
                    c846880X3z.LIZ += i13;
                }
                if (Math.abs(c846880X3z.LIZIZ - (this.b / 2)) < this.M / 4) {
                    int i14 = this.q;
                    int i15 = this.i[i7].LIZ;
                    if (i15 >= 0) {
                        int[] iArr = this.x;
                        if (i15 < iArr.length) {
                            this.H0 = i7;
                            this.y = i15;
                            this.q = iArr[i15];
                        }
                    }
                    int i16 = this.q;
                    if (i14 != i16 && (c0x40 = this.P) != null) {
                        ((DatePicker) c0x40).E1(this, i16);
                    }
                }
                i7++;
            } else {
                return;
            }
        }
    }

    public NonRecurrNumberPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
