package X;

import android.content.Context;
import android.graphics.PointF;
import android.os.Message;
import android.view.MotionEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18dK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21369918dK extends AbstractC21370518dQ {
    public boolean LJ;
    public final C21369818dJ LJFF;
    public final PointF LJI;
    public final PointF LJII;
    public final C0IOF LJIIIIZZ;
    public final C0IOE LJIIIZ;

    public final void LIZJ() {
        C21369818dJ c21369818dJ = this.LJFF;
        c21369818dJ.LIZIZ = 0.0f;
        c21369818dJ.LIZ.set(0.0f, 0.0f);
        if (this.LIZJ.LIZLLL > 0) {
            QmiHandler.removeMessages2(this.LJIIIZ, 1);
        }
    }

    public final void LIZIZ(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        this.LJFF.onTouchEvent(ev);
        this.LJII.set(ev.getX(), ev.getY());
        int action = ev.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 3) {
                    LIZJ();
                    return;
                }
                return;
            }
            InterfaceC21373018dp interfaceC21373018dp = this.LIZIZ;
            PointF pointF = this.LJII;
            if (interfaceC21373018dp.LIZ(pointF.x, pointF.y)) {
                InterfaceC21372918do interfaceC21372918do = this.LIZLLL;
                PointF pointF2 = new PointF();
                C21371418dZ.LIZ(pointF2, this.LJI);
                interfaceC21372918do.LIZ(pointF2, true);
                LIZJ();
                return;
            }
            SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
            SplashAdLogger.aLogI$default(splashAdLogger, "SplashAdClickStrategy", "up不在点击区域内", 0L, 4, null);
            if (!this.LJ) {
                SplashAdLogger.aLogI$default(splashAdLogger, "SplashAdClickStrategy", "down也不在点击区域内，返回触发失败", 0L, 4, null);
                InterfaceC21372918do interfaceC21372918do2 = this.LIZLLL;
                PointF pointF3 = new PointF();
                C21371418dZ.LIZ(pointF3, this.LJI);
                interfaceC21372918do2.LIZ(pointF3, false);
                LIZJ();
                return;
            }
            boolean zLIZ = LIZ(this.LJI, this.LJII, this.LJFF.LIZIZ, this.LIZJ);
            InterfaceC21372918do interfaceC21372918do3 = this.LIZLLL;
            PointF pointF4 = new PointF();
            C21371418dZ.LIZ(pointF4, this.LJI);
            interfaceC21372918do3.LIZ(pointF4, zLIZ);
            LIZJ();
            return;
        }
        this.LJI.set(ev.getX(), ev.getY());
        if (!this.LIZIZ.LIZ(ev.getX(), ev.getY())) {
            return;
        }
        this.LJ = true;
        if (this.LIZJ.LIZLLL <= 0) {
            return;
        }
        SplashAdLogger.aLogI$default(SplashAdLogger.SHOW, "SplashAdClickStrategy", "handleTimeLimit", 0L, 4, null);
        this.LJIIIZ.sendEmptyMessageDelayed(1, this.LIZJ.LIZLLL);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21369918dK(Context context, InterfaceC21373018dp clickArea, final C21355518b0 sensitivityInfo, final InterfaceC21372918do callback) {
        super(context, clickArea, sensitivityInfo, callback);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(sensitivityInfo, "sensitivityInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJFF = new C21369818dJ();
        this.LJI = new PointF();
        this.LJII = new PointF();
        this.LJIIIIZZ = new C0IOF() { // from class: X.18dL
            @Override // X.C0IOF
            public final void handleMsg(Message message) {
                C21369918dK this$0 = this.a;
                C21355518b0 sensitivityInfo2 = sensitivityInfo;
                InterfaceC21372918do callback2 = callback;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(sensitivityInfo2, "$sensitivityInfo");
                Intrinsics.checkNotNullParameter(callback2, "$callback");
                if (message.what == 1) {
                    boolean zLIZ = this$0.LIZ(this$0.LJI, this$0.LJII, this$0.LJFF.LIZIZ, sensitivityInfo2);
                    PointF pointF = new PointF();
                    C21371418dZ.LIZ(pointF, this$0.LJI);
                    callback2.LIZ(pointF, zLIZ);
                    C21369818dJ c21369818dJ = this$0.LJFF;
                    c21369818dJ.LIZIZ = 0.0f;
                    c21369818dJ.LIZ.set(0.0f, 0.0f);
                }
            }
        };
        C0IOE c0ioe = new C0IOE(this.LJIIIIZZ);
        QmiHandler.setName2(c0ioe, "SplashAdClickStrategy_<init>_mHandler");
        this.LJIIIZ = c0ioe;
    }

    public final boolean LIZ(PointF pointF, PointF pointF2, float f, C21355518b0 c21355518b0) {
        if (f >= C0X7D.LJ(this.LIZ, c21355518b0.LIZJ)) {
            SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("实际轨迹距离");
            sb.append(f);
            sb.append(" >= ");
            sb.append(c21355518b0.LIZJ);
            SplashAdLogger.aLogI$default(splashAdLogger, "checkDistanceValid", StringBuilderCache.release(sb), 0L, 4, null);
            return false;
        }
        double d = 2;
        double dSqrt = Math.sqrt(((float) Math.pow(pointF.x - pointF2.x, d)) + ((float) Math.pow(pointF.y - pointF2.y, d)));
        if (dSqrt >= C0X7D.LJ(this.LIZ, c21355518b0.LIZIZ)) {
            SplashAdLogger splashAdLogger2 = SplashAdLogger.SHOW;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("实际直线距离");
            sb2.append(dSqrt);
            sb2.append(" >= ");
            sb2.append(c21355518b0.LIZIZ);
            SplashAdLogger.aLogI$default(splashAdLogger2, "checkDistanceValid", StringBuilderCache.release(sb2), 0L, 4, null);
            return false;
        }
        return true;
    }
}
