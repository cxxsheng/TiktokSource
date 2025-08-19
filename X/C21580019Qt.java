package X;

import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.experiment.FeedBarRelatedSearchExp;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.19Qt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21580019Qt {
    public final HandlerC21580119Qu LIZ;
    public final int LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public float LJ;
    public boolean LJFF;
    public long LJI;
    public long LJII;
    public int LJIIIIZZ;

    public C21580019Qt(InterfaceC21580219Qv listener, TransmitHandler transmitHandler) {
        HandlerC21580119Qu handlerC21580119Qu;
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ = ViewConfiguration.getTouchSlop();
        if (transmitHandler != null) {
            HandlerC21580119Qu handlerC21580119Qu2 = new HandlerC21580119Qu(listener, transmitHandler);
            QmiHandler.setName2(handlerC21580119Qu2, "SearchTouchEventDetector_<init>");
            handlerC21580119Qu = handlerC21580119Qu2;
        } else {
            HandlerC21580119Qu handlerC21580119Qu3 = new HandlerC21580119Qu(listener);
            QmiHandler.setName2(handlerC21580119Qu3, "SearchTouchEventDetector_<init>");
            handlerC21580119Qu = handlerC21580119Qu3;
        }
        this.LIZ = handlerC21580119Qu;
    }

    public final void LIZ(MotionEvent ev, Long l, int i) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        boolean z = false;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        this.LJFF = false;
                        QmiHandler.removeMessages2(this.LIZ, 1);
                        return;
                    }
                    return;
                }
                float x = this.LIZLLL - ev.getX();
                float y = this.LJ - ev.getY();
                if (i == 0) {
                    i = this.LIZIZ;
                }
                if (RangesKt___RangesKt.coerceAtLeast(Math.abs(x), Math.abs(y)) > i) {
                    z = true;
                }
                this.LJFF = z;
                if (!z) {
                    return;
                }
                QmiHandler.removeMessages2(this.LIZ, 1);
                return;
            }
            if (((Boolean) FeedBarRelatedSearchExp.LJIIJ.getValue()).booleanValue() && !this.LJFF) {
                this.LIZ.r.LIZ();
            }
            this.LJFF = false;
            QmiHandler.removeMessages2(this.LIZ, 1);
            this.LJII = System.currentTimeMillis() - this.LJI;
            this.LJIIIIZZ = Math.abs((int) (this.LIZJ - ev.getX()));
            return;
        }
        this.LJFF = false;
        float x2 = ev.getX();
        this.LIZJ = x2;
        this.LIZLLL = x2;
        this.LJ = ev.getY();
        if (((Boolean) FeedBarRelatedSearchExp.LJIIIZ.getValue()).booleanValue() && l != null) {
            long jLongValue = l.longValue();
            if (jLongValue != 0) {
                this.LIZ.sendEmptyMessageDelayed(1, jLongValue);
            }
        }
        this.LJI = System.currentTimeMillis();
    }
}
