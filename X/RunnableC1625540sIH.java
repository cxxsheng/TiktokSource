package X;

import com.bytedance.android.live.messagewindow.framework.process.card.PkPs;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.TuplesKt;

/* renamed from: X.0sIH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1625540sIH implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ PkPs a;

    public RunnableC1625540sIH(PkPs pkPs) {
        this.a = pkPs;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1625800sIh c1625800sIhLJJLIIIJILLIZJL;
        InterfaceC1625280sHr interfaceC1625280sHr;
        InterfaceC1623900sFd interfaceC1623900sFdMonitor;
        Object second;
        InterfaceC1625850sIm<C1625800sIh> interfaceC1625850sIm = this.a.LIZ;
        if (interfaceC1625850sIm != null && (c1625800sIhLJJLIIIJILLIZJL = interfaceC1625850sIm.LJJLIIIJILLIZJL()) != null && (interfaceC1625280sHr = c1625800sIhLJJLIIIJILLIZJL.LIZ) != null && (interfaceC1623900sFdMonitor = interfaceC1625280sHr.monitor()) != null) {
            PkPs pkPs = this.a;
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZJ("PkPs runnable run");
            int i = 0;
            Pair[] pairArr = {TuplesKt.to("task", String.valueOf(pkPs.LJI)), TuplesKt.to("skipProcessNext", Boolean.valueOf(pkPs.LJII))};
            do {
                Pair pair = pairArr[i];
                if (pair != null && (second = pair.getSecond()) != null) {
                    cardAlogParamsBuilder.LIZ(second, (String) pair.getFirst());
                }
                i++;
            } while (i < 2);
            interfaceC1623900sFdMonitor.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        PkPs pkPs2 = this.a;
        if (!pkPs2.LJII) {
            pkPs2.LJ();
            PkPs pkPs3 = this.a;
            pkPs3.LJII = true;
            pkPs3.LJI = null;
            Disposable disposable = pkPs3.LJFF;
            if (disposable != null) {
                disposable.dispose();
            }
        }
    }
}
