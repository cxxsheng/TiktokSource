package X;

import com.ss.android.ugc.aweme.global.config.settings.pojo.IESSettingsProxy;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.14YS, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14YS {
    public final Object LIZ = new Object();
    public final CopyOnWriteArrayList<C14YV> LIZIZ = new CopyOnWriteArrayList<>();
    public IESSettingsProxy LIZJ;

    public C14YS() {
        LIZ();
    }

    public final void LIZ() {
        synchronized (this.LIZ) {
            this.LIZJ = new IESSettingsProxy();
            Iterator<C14YV> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                C14YV next = it.next();
                next.change(this.LIZJ);
                if (next instanceof C14YT) {
                    this.LIZIZ.remove(next);
                }
            }
        }
    }

    public final void LIZIZ(final C14YV c14yv, boolean z) {
        synchronized (this.LIZ) {
            CopyOnWriteArrayList<C14YV> copyOnWriteArrayList = this.LIZIZ;
            if (z) {
                c14yv = new C14YV(c14yv) { // from class: X.14YT
                    public final C14YV LIZ;

                    {
                        this.LIZ = c14yv;
                    }

                    @Override // X.C14YV
                    public final void change(IESSettingsProxy iESSettingsProxy) {
                        C14YV c14yv2 = this.LIZ;
                        if (c14yv2 != null) {
                            c14yv2.change(iESSettingsProxy);
                        }
                    }
                };
            }
            copyOnWriteArrayList.add(c14yv);
        }
    }
}
