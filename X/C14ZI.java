package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.sync.SyncBiz;
import com.bytedance.sync.interfaze.ISyncClient;
import com.bytedance.sync.interfaze.OnDataUpdateListener;
import com.bytedance.sync.v4.notify.MsgNotifierV4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.14ZI, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14ZI {
    public final SyncBiz LIZ;
    public final ISyncClient LIZIZ;
    public final List<OnDataUpdateListener> LIZJ = new ArrayList();
    public final List<C14ZU> LIZLLL = new ArrayList();
    public final C14ZS LJ;

    public final void LIZIZ(List<C14ZU> list) {
        synchronized (this.LIZLLL) {
            ArrayList arrayList = new ArrayList(list);
            synchronized (this.LIZLLL) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C14ZU c14zu = (C14ZU) it.next();
                    if (c14zu != null && !((ArrayList) this.LIZLLL).contains(c14zu)) {
                        ((ArrayList) this.LIZLLL).add(c14zu);
                    }
                }
            }
        }
    }

    public final void LIZ(List<OnDataUpdateListener> list) {
        boolean z;
        C14ZS c14zs;
        synchronized (this.LIZJ) {
            ArrayList arrayList = new ArrayList(list);
            synchronized (this.LIZJ) {
                Iterator it = arrayList.iterator();
                z = false;
                while (it.hasNext()) {
                    OnDataUpdateListener onDataUpdateListener = (OnDataUpdateListener) it.next();
                    if (onDataUpdateListener != null && !((ArrayList) this.LIZJ).contains(onDataUpdateListener)) {
                        ((ArrayList) this.LIZJ).add(onDataUpdateListener);
                        z = true;
                    }
                }
            }
        }
        if (z && (c14zs = this.LJ) != null) {
            long j = this.LIZ.LIZ;
            MsgNotifierV4 msgNotifierV4 = ((C14ZH) c14zs).LJI;
            QmiHandler.removeMessages2(msgNotifierV4.LIZLLL(), 102);
            msgNotifierV4.LIZLLL().sendMessageDelayed(msgNotifierV4.LIZLLL().obtainMessage(102), 50L);
            msgNotifierV4.LJI(0, j, 50L);
        }
    }

    public C14ZI(SyncBiz syncBiz, C14ZW c14zw, C14ZS c14zs) {
        this.LIZ = syncBiz;
        this.LIZIZ = c14zw;
        this.LJ = c14zs;
    }
}
