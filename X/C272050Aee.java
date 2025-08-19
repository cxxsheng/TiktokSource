package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Aee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C272050Aee implements InterfaceC912780Zkf {
    public long a;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ C271820AeH d;

    @Override // X.InterfaceC912780Zkf
    public final void LIZJ(Object obj, String str) {
        if (this.b.contains(str) && System.currentTimeMillis() - this.a > this.c && LJ().LIZJ != null && LJ().LIZJ.LJJIIJ() != null && LJ().LJ != null && LJI().LJIJI != null) {
            LJI().LJIJI.post(new Runnable() { // from class: X.0Aef
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (LJ().LIZJ != null && LJ().LIZJ.LJJIIJ() != null && LJ().LJ != null) {
                        this.a.a = System.currentTimeMillis();
                        synchronized (LJ().LIZJ.LJJIIJ()) {
                            int currentItem = LJ().LJ.getCurrentItem() + 2;
                            while (LJ().LIZJ.LJJIIJ().size() > currentItem) {
                                LJ().LIZJ.LJJIZ(LJ().LIZJ.LJJIIJ().get(currentItem).getRoomId());
                            }
                        }
                    }
                }
            });
        }
    }

    public C272050Aee(C271820AeH c271820AeH, String str, int i) {
        this.d = c271820AeH;
        this.b = str;
        this.c = i;
    }
}
