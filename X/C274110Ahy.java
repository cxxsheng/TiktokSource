package X;

import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Ahy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C274110Ahy implements InterfaceC912780Zkf {
    public long a;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ C271440Adf d;

    @Override // X.InterfaceC912780Zkf
    public final void LIZJ(Object obj, String str) {
        AbstractC272200Aet abstractC272200Aet;
        TransmitHandler transmitHandler;
        if (this.b.contains(str) && System.currentTimeMillis() - this.a > this.c && (abstractC272200Aet = this.d.P2) != null && abstractC272200Aet.LJJIIJ() != null) {
            C271440Adf c271440Adf = this.d;
            if (c271440Adf.v2 != null && (transmitHandler = c271440Adf.x5) != null) {
                transmitHandler.post(new Runnable() { // from class: X.0Ahz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC272200Aet abstractC272200Aet2 = this.a.d.P2;
                        if (abstractC272200Aet2 != null && abstractC272200Aet2.LJJIIJ() != null) {
                            C274110Ahy c274110Ahy = this.a;
                            if (c274110Ahy.d.v2 != null) {
                                c274110Ahy.a = System.currentTimeMillis();
                                synchronized (this.a.d.P2.LJJIIJ()) {
                                    int currentItem = this.a.d.v2.getCurrentItem() + 2;
                                    while (this.a.d.P2.LJJIIJ().size() > currentItem) {
                                        AbstractC272200Aet abstractC272200Aet3 = this.a.d.P2;
                                        abstractC272200Aet3.LJJIZ(abstractC272200Aet3.LJJIIJ().get(currentItem).getRoomId());
                                    }
                                }
                            }
                        }
                    }
                });
            }
        }
    }

    public C274110Ahy(C271440Adf c271440Adf, String str, int i) {
        this.d = c271440Adf;
        this.b = str;
        this.c = i;
    }
}
