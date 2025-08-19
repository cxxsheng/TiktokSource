package X;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.qmi.handler.base.QmiHandler;

/* renamed from: X.0J5H, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J5H implements View.OnTouchListener {
    public final float a;
    public final long b;
    public final C0J5J c = new C0J5J();
    public final C0J5J d = new C0J5J();
    public final C0J5I e;
    public final BdpHandler f;
    public InterfaceC489980J3h g;
    public boolean h;

    public final void LIZ() {
        C0J5I c0j5i = this.e;
        if (c0j5i.b) {
            QmiHandler.removeCallbacks2(this.f, c0j5i);
            this.e.b = false;
        }
        C0J5I c0j5i2 = this.e;
        c0j5i2.d = false;
        c0j5i2.a = false;
    }

    public C0J5H(View view) {
        BdpHandler bdpHandler = new BdpHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(bdpHandler, "LongPressHandler_<init>_mHandler");
        this.f = bdpHandler;
        this.h = true;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, this);
        this.e = new C0J5I(view.getContext());
        this.a = ViewConfiguration.get(view.getContext()).getScaledEdgeSlop();
        this.b = ViewConfiguration.getLongPressTimeout();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        InterfaceC489980J3h interfaceC489980J3h;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    LIZ();
                } else {
                    this.h = false;
                    this.d.LIZ = motionEvent.getRawX();
                    this.d.LIZIZ = motionEvent.getRawY();
                    if (this.e.a) {
                        InterfaceC489980J3h interfaceC489980J3h2 = this.g;
                        if (interfaceC489980J3h2 != null) {
                            C489970J3g c489970J3g = (C489970J3g) interfaceC489980J3h2;
                            float rawX = motionEvent.getRawX();
                            float rawY = motionEvent.getRawY();
                            int i = (int) (rawX - c489970J3g.LIZ);
                            int i2 = (int) (rawY - c489970J3g.LIZIZ);
                            c489970J3g.LIZ = rawX;
                            c489970J3g.LIZIZ = rawY;
                            float x = c489970J3g.LIZLLL.mVConsoleBtn.getX();
                            float y = c489970J3g.LIZLLL.mVConsoleBtn.getY();
                            int width = c489970J3g.LIZLLL.mVConsoleBtn.getWidth();
                            int height = c489970J3g.LIZLLL.mVConsoleBtn.getHeight();
                            float f = i;
                            if (width + x + f <= c489970J3g.LIZJ.getWidth() && x + f >= 0.0f) {
                                c489970J3g.LIZLLL.mVConsoleBtn.setTranslationX(c489970J3g.LIZLLL.mVConsoleBtn.getTranslationX() + f);
                            }
                            float f2 = i2;
                            if (height + y + f2 <= c489970J3g.LIZJ.getHeight() && y + f2 >= 0.0f) {
                                c489970J3g.LIZLLL.mVConsoleBtn.setTranslationY(c489970J3g.LIZLLL.mVConsoleBtn.getTranslationY() + f2);
                            }
                            return true;
                        }
                    } else {
                        C0J5J c0j5j = this.c;
                        C0J5J c0j5j2 = this.d;
                        if (Math.sqrt(Math.pow(c0j5j.LIZ - c0j5j2.LIZ, 2.0d) + Math.pow(c0j5j.LIZIZ - c0j5j2.LIZIZ, 2.0d)) > this.a) {
                            LIZ();
                            return false;
                        }
                        this.h = true;
                        return false;
                    }
                }
            } else {
                if (this.h && !this.e.a && (interfaceC489980J3h = this.g) != null) {
                    ((C489970J3g) interfaceC489980J3h).LIZLLL.mVConsoleBtn.performClick();
                }
                LIZ();
                this.h = true;
                return false;
            }
        } else {
            this.c.LIZ = motionEvent.getRawX();
            this.c.LIZIZ = motionEvent.getRawY();
            C0J5I c0j5i = this.e;
            if (!c0j5i.b) {
                c0j5i.a = false;
                c0j5i.d = true;
                this.f.postDelayed(c0j5i, this.b);
                this.e.b = true;
            }
            InterfaceC489980J3h interfaceC489980J3h3 = this.g;
            if (interfaceC489980J3h3 != null) {
                C489970J3g c489970J3g2 = (C489970J3g) interfaceC489980J3h3;
                c489970J3g2.LIZ = motionEvent.getRawX();
                c489970J3g2.LIZIZ = motionEvent.getRawY();
                return true;
            }
        }
        return false;
    }
}
