package X;

import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0WeC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class RunnableC832330WeC implements Runnable {
    public CallbackRunnable _d_p;
    public final TransmitHandler a;
    public float b;
    public float c;
    public long d;
    public final /* synthetic */ AbstractC832320WeB e;

    @Override // java.lang.Runnable
    public final void run() {
        float x;
        float y;
        if (this.e.getRootView() != null && this.e.getRootView().getParent() != null) {
            ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                x = this.e.getX() - marginLayoutParams.leftMargin;
                y = this.e.getY() - marginLayoutParams.topMargin;
            } else {
                x = this.e.getX();
                y = this.e.getY();
            }
            if (Math.abs(this.b - x) < 0.01d && Math.abs(this.c - y) < 0.01d) {
                return;
            }
            float fMin = Math.min(1.0f, (System.currentTimeMillis() - this.d) / 400.0f);
            float f = (this.b - x) * fMin;
            float f2 = (this.c - y) * fMin;
            AbstractC832320WeB abstractC832320WeB = this.e;
            abstractC832320WeB.setX(abstractC832320WeB.getX() + f);
            abstractC832320WeB.setY(abstractC832320WeB.getY() + f2);
            if (fMin < 1.0f) {
                this.a.post(this);
            }
        }
    }

    public RunnableC832330WeC(C832360WeF c832360WeF) {
        this.e = c832360WeF;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FlowerFloatView$MoveAnimator_<init>_handler");
        this.a = transmitHandler;
    }
}
