package X;

import android.util.Pair;
import com.bytedance.android.xrsdk.api.callback.INetworkStateChangeCallback;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.1IQe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2387171IQe extends AbstractC2387241IQl {
    public final List<Pair<String, InterfaceC2387311IQs>> LIZ = new LinkedList();
    public boolean LIZIZ = true;

    @Override // X.AbstractC2387241IQl
    public final int LIZIZ() {
        return 2;
    }

    public C2387171IQe() {
        XQContextImpl.LJIIIIZZ().LIZ(new INetworkStateChangeCallback() { // from class: X.1IQi
            @Override // com.bytedance.android.xrsdk.api.callback.INetworkStateChangeCallback
            public final void LIZ(INetworkStateChangeCallback.NetworkType networkType) {
                boolean z;
                if (networkType != INetworkStateChangeCallback.NetworkType.MOBILE && networkType != INetworkStateChangeCallback.NetworkType.WIFI) {
                    z = false;
                } else {
                    z = true;
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                if (this.a.LIZIZ != boolValueOf.booleanValue()) {
                    this.a.LIZIZ = boolValueOf.booleanValue();
                    if (boolValueOf.booleanValue()) {
                        Iterator<Pair<String, InterfaceC2387311IQs>> it = this.a.LIZ.iterator();
                        while (it.hasNext()) {
                            InterfaceC2387311IQs interfaceC2387311IQs = (InterfaceC2387311IQs) it.next().second;
                            this.a.getClass();
                            interfaceC2387311IQs.retry(2);
                            it.remove();
                        }
                    }
                }
            }
        });
    }

    @Override // X.AbstractC2387241IQl
    public final void LJ(String str) {
        Iterator<Pair<String, InterfaceC2387311IQs>> it = this.LIZ.iterator();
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
            ((LinkedList) this.LIZ).add(Pair.create(c2387261IQn.LIZ.getIdentifier(), abstractC2387201IQh));
        }
    }
}
