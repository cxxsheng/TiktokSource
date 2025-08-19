package X;

import android.content.Context;
import android.view.VelocityTracker;
import android.view.animation.LinearInterpolator;
import android.widget.OverScroller;
import com.bytedance.dux.picker.OnWheelChangedListener;
import com.bytedance.dux.picker.WheelView;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CTT, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CTT extends OverScroller {
    public final WheelView LIZ;
    public int LIZIZ;
    public float LIZJ;
    public boolean LIZLLL;
    public VelocityTracker LJ;
    public OnWheelChangedListener LJFF;
    public int LJI;

    public final int LIZIZ() {
        int i;
        int itemHeightPx = this.LIZ.getItemHeightPx();
        int itemSize = this.LIZ.getItemSize();
        if (itemSize == 0) {
            return -1;
        }
        int i2 = this.LIZIZ;
        if (i2 < 0) {
            i = (i2 - (itemHeightPx / 2)) / itemHeightPx;
        } else {
            i = (i2 + (itemHeightPx / 2)) / itemHeightPx;
        }
        int i3 = i % itemSize;
        if (!this.LIZ.p && i >= itemSize) {
            i3 = itemSize - 1;
        }
        if (i3 < 0) {
            return i3 + itemSize;
        }
        return i3;
    }

    public final void LIZJ() {
        OnWheelChangedListener onWheelChangedListener;
        int itemHeightPx = this.LIZ.getItemHeightPx();
        int i = this.LIZIZ % itemHeightPx;
        if (i == 0 && (onWheelChangedListener = this.LJFF) != null) {
            onWheelChangedListener.onStopped(this.LJI);
        }
        if (i > 0 && i < itemHeightPx / 2) {
            this.LIZLLL = true;
            startScroll(0, this.LIZIZ, 0, -i, CameraPositionSearchWaitTime.DEFAULT);
            this.LIZ.invalidate();
            return;
        }
        if (i >= itemHeightPx / 2) {
            this.LIZLLL = true;
            startScroll(0, this.LIZIZ, 0, itemHeightPx - i, CameraPositionSearchWaitTime.DEFAULT);
            this.LIZ.invalidate();
        } else if (i < 0 && i > (-itemHeightPx) / 2) {
            this.LIZLLL = true;
            startScroll(0, this.LIZIZ, 0, -i, CameraPositionSearchWaitTime.DEFAULT);
            this.LIZ.invalidate();
        } else {
            int i2 = -itemHeightPx;
            if (i > i2 / 2) {
                return;
            }
            this.LIZLLL = true;
            startScroll(0, this.LIZIZ, 0, i2 - i, CameraPositionSearchWaitTime.DEFAULT);
            this.LIZ.invalidate();
        }
    }

    public final void LIZ(int i) {
        this.LIZIZ += i;
        if (!this.LIZ.p) {
            int itemSize = (r1.getItemSize() - 1) * this.LIZ.getItemHeightPx();
            int itemHeightPx = (int) (this.LIZ.getItemHeightPx() * 0.4d);
            int i2 = this.LIZIZ;
            int i3 = -itemHeightPx;
            if (i2 < i3) {
                this.LIZIZ = i3;
            } else {
                int i4 = itemSize + itemHeightPx;
                if (i2 > i4) {
                    this.LIZIZ = i4;
                }
            }
        }
        int i5 = this.LJI;
        int iLIZIZ = LIZIZ();
        if (i5 != iLIZIZ) {
            this.LJI = iLIZIZ;
            this.LIZ.performHapticFeedback(1, 2);
            OnWheelChangedListener onWheelChangedListener = this.LJFF;
            if (onWheelChangedListener != null) {
                onWheelChangedListener.onChanged(i5, iLIZIZ);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1CTT(Context context, WheelView mWheelView) {
        super(context, new LinearInterpolator());
        Intrinsics.checkNotNullParameter(mWheelView, "mWheelView");
        this.LIZ = mWheelView;
        this.LJI = -1;
    }

    public final void LIZLLL(int i, boolean z) {
        int itemHeightPx = i * this.LIZ.getItemHeightPx();
        int i2 = this.LIZIZ;
        int i3 = itemHeightPx - i2;
        if (i3 == 0) {
            return;
        }
        if (z) {
            this.LIZLLL = true;
            startScroll(0, i2, 0, i3, CameraPositionSearchWaitTime.DEFAULT);
            this.LIZ.invalidate();
        } else {
            LIZ(i3);
            this.LIZ.invalidate();
        }
    }
}
