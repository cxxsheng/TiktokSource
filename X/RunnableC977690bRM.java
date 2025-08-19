package X;

import com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2PageControlComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0bRM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC977690bRM implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ NearbyC2PageControlComponent b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public RunnableC977690bRM(boolean z, NearbyC2PageControlComponent nearbyC2PageControlComponent, int i, int i2) {
        this.a = z;
        this.b = nearbyC2PageControlComponent;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            InterfaceC980900bWX interfaceC980900bWXQy = this.b.b.Qy();
            if (interfaceC980900bWXQy != null) {
                interfaceC980900bWXQy.CE(this.c, this.d);
                return;
            }
            return;
        }
        InterfaceC980900bWX interfaceC980900bWXQy2 = this.b.b.Qy();
        if (interfaceC980900bWXQy2 == null) {
            return;
        }
        interfaceC980900bWXQy2.Fb(this.d);
    }
}
