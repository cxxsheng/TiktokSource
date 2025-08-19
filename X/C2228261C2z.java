package X;

import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import java.util.WeakHashMap;

/* renamed from: X.1C2z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2228261C2z implements InterfaceC1809550x54 {
    public final WeakHashMap<Integer, BdpRequest> LIZ = new WeakHashMap<>();

    public final BdpRequest LIZ(int i) {
        return this.LIZ.remove(Integer.valueOf(i));
    }
}
