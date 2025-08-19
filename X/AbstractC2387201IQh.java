package X;

import Y.AActionS610S0100000_52;
import Y.AConsumerS139S0100000_52;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.LinkedHashMap;
import java.util.LinkedList;

/* renamed from: X.1IQh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2387201IQh implements InterfaceC2387311IQs {
    public final String LIZ;

    public AbstractC2387201IQh(String str) {
        this.LIZ = str;
    }

    public final void LIZ(int i, boolean z) {
        C2387261IQn c2387261IQn = (C2387261IQn) ((LinkedHashMap) C1GLX.LIZ.LIZ).get(this.LIZ);
        if (c2387261IQn != null) {
            if (z) {
                c2387261IQn.LIZIZ++;
                ((LinkedList) C18BK.LIZ).remove(this.LIZ);
            }
            if (c2387261IQn.LIZIZ <= c2387261IQn.LIZ.getMaxRetryTimes()) {
                C2387251IQm c2387251IQm = (C2387251IQm) this;
                Flowable flowableLIZ = c2387251IQm.LIZIZ.LIZ();
                flowableLIZ.getClass();
                C1630750sQg c1630750sQg = new C1630750sQg(flowableLIZ);
                RxJavaPlugins.onAssembly(c1630750sQg);
                c1630750sQg.observeOn(AndroidSchedulers.mainThread()).doOnDispose(new AActionS610S0100000_52(c2387251IQm, 4)).subscribe(new AConsumerS139S0100000_52(c2387251IQm, 28));
            }
        }
    }
}
