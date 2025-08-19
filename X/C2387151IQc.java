package X;

import Y.AConsumerS150S0300000_52;
import android.util.Pair;
import com.bytedance.android.xrsdk.api.callback.INetworkStateChangeCallback;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1IQc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2387151IQc extends AbstractC2387241IQl {
    public final Map<String, Disposable> LIZ = new HashMap();
    public final List<Pair<String, InterfaceC2387311IQs>> LIZIZ = new LinkedList();
    public boolean LIZJ = true;

    @Override // X.AbstractC2387241IQl
    public final int LIZIZ() {
        return 8;
    }

    public C2387151IQc() {
        XQContextImpl.LJIIIIZZ().LIZ(new INetworkStateChangeCallback() { // from class: X.1IQj
            @Override // com.bytedance.android.xrsdk.api.callback.INetworkStateChangeCallback
            public final void LIZ(INetworkStateChangeCallback.NetworkType networkType) {
                boolean z;
                if (networkType != INetworkStateChangeCallback.NetworkType.MOBILE && networkType != INetworkStateChangeCallback.NetworkType.WIFI) {
                    z = false;
                } else {
                    z = true;
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                if (this.a.LIZJ != boolValueOf.booleanValue()) {
                    this.a.LIZJ = boolValueOf.booleanValue();
                    if (boolValueOf.booleanValue()) {
                        Iterator<Pair<String, InterfaceC2387311IQs>> it = this.a.LIZIZ.iterator();
                        while (it.hasNext()) {
                            InterfaceC2387311IQs interfaceC2387311IQs = (InterfaceC2387311IQs) it.next().second;
                            this.a.getClass();
                            interfaceC2387311IQs.retry(8);
                            it.remove();
                        }
                    }
                }
            }
        });
    }

    @Override // X.AbstractC2387241IQl
    public final void LJ(String str) {
        Disposable disposable = (Disposable) ((HashMap) this.LIZ).get(str);
        if (disposable != null) {
            disposable.dispose();
        }
        Iterator<Pair<String, InterfaceC2387311IQs>> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            if (((String) it.next().first).equals(str)) {
                it.remove();
                return;
            }
        }
    }

    @Override // X.AbstractC2387241IQl
    public final void LIZJ(AbstractC2387201IQh abstractC2387201IQh, C2387261IQn c2387261IQn) {
        if (LIZLLL(c2387261IQn.LIZ.getRetryReasons())) {
            if (this.LIZJ) {
                ((HashMap) this.LIZ).put(c2387261IQn.LIZ.getIdentifier(), Flowable.LJIJJ(c2387261IQn.LIZ.getBaseBackoffDuration() * (c2387261IQn.LIZIZ + 1), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).LJJIJ(new AConsumerS150S0300000_52(this, c2387261IQn, abstractC2387201IQh, 2)));
                return;
            }
            ((LinkedList) this.LIZIZ).add(new Pair(c2387261IQn.LIZ.getIdentifier(), abstractC2387201IQh));
        }
    }
}
