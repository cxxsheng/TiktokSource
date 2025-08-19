package X;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.search.vos.constant.TouchModeEnum;
import com.ss.android.ugc.aweme.search.vos.constant.VosSignalEnum;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gXZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1173740gXZ extends AbstractViewOnTouchListenerC1173960gXv {
    public boolean i;
    public final /* synthetic */ C1173530gXE j;

    public C1173740gXZ(C1173530gXE c1173530gXE) {
        this.j = c1173530gXE;
    }

    public final boolean LIZ(MotionEvent motionEvent) {
        if (motionEvent.getX() >= this.j.getLeft() && motionEvent.getX() <= this.j.getRight() && motionEvent.getY() >= this.j.getTop() && motionEvent.getY() <= this.j.getBottom()) {
            return true;
        }
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v, MotionEvent event) {
        boolean z;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action != 1 && action != 6) {
                return false;
            }
            boolean zLIZ = LIZ(event);
            if (this.j.getVosViewModel().a && this.i) {
                if (this.c && zLIZ) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.h;
                    QmiHandler.removeCallbacks2(this.j.getHandler(), this.j.getOpenVosPanelRunnable());
                    if (0 <= jCurrentTimeMillis && jCurrentTimeMillis <= this.j.getPressInterval()) {
                        this.j.getVosViewModel().Zk1(TouchModeEnum.CLICK);
                        C1174090gY8.LIZ(this.j.getVosViewModel().h, VosSignalEnum.CLICK_ENTRANCE);
                        this.j.getComponent().LJII(null, false);
                    } else {
                        this.j.getOpenVosPanelRunnable().run();
                        C1174090gY8.LIZ(this.j.getVosViewModel().h, VosSignalEnum.TOUCH_FINISH);
                    }
                } else {
                    QmiHandler.removeCallbacks2(this.j.getHandler(), this.j.getOpenVosPanelRunnable());
                    C1174090gY8.LIZ(this.j.getVosViewModel().h, VosSignalEnum.TOUCH_UP);
                }
            }
            this.b = System.currentTimeMillis();
            this.f = 0.0f;
            this.g = 0.0f;
            return zLIZ;
        }
        this.f = event.getRawX();
        this.g = event.getRawY();
        if (LIZ(event)) {
            if (this.j.getComponent().LIZJ(null, false)) {
                if (Math.abs(System.currentTimeMillis() - this.b) > this.a) {
                    z = true;
                } else {
                    z = false;
                }
                this.c = z;
                if (z) {
                    this.i = true;
                    this.j.getComponent().LJIILJJIL = this.i;
                    C1174090gY8.LIZ(this.j.getVosViewModel().h, VosSignalEnum.TOUCH_DOWN);
                    this.h = System.currentTimeMillis();
                    this.j.getHandler().postDelayed(this.j.getOpenVosPanelRunnable(), this.j.getPressInterval());
                    return true;
                }
            }
            this.i = false;
            this.j.getComponent().LJIILJJIL = this.i;
            return true;
        }
        this.i = false;
        this.j.getComponent().LJIILJJIL = this.i;
        return false;
    }
}
