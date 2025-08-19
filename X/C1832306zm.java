package X;

import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;

/* renamed from: X.06zm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1832306zm implements InterfaceC1675206aR, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1675206aR
    public final NextLiveData<Boolean> LIZ(DataCenter dataCenter) {
        C0ZNJ c0znj;
        if (dataCenter == null || (c0znj = (C0ZNJ) dataCenter.get("zygote_event_hub", (String) null)) == null) {
            return null;
        }
        return c0znj.LJJIII;
    }

    @Override // X.InterfaceC1675206aR
    public final NextLiveData<Boolean> LIZIZ(DataCenter dataCenter) {
        C0ZNJ c0znj;
        if (dataCenter == null || (c0znj = (C0ZNJ) dataCenter.get("zygote_event_hub", (String) null)) == null) {
            return null;
        }
        return c0znj.LJ;
    }

    @Override // X.InterfaceC1675206aR
    public final NextLiveData<Boolean> LIZJ(DataCenter dataCenter) {
        C0ZNJ c0znj;
        if (dataCenter == null || (c0znj = (C0ZNJ) dataCenter.get("zygote_event_hub", (String) null)) == null) {
            return null;
        }
        return c0znj.LJJIJIL;
    }
}
