package X;

import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import java.util.HashMap;

/* renamed from: X.0LQm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC546970LQm<DATA> implements InterfaceC546920LQh<DATA>, InterfaceC547080LQx<DATA> {
    public final HashMap<String, MaterialSelectedState> a = new HashMap<>();
    public final HashMap<String, MaterialSelectedState> b = new HashMap<>();

    @Override // X.InterfaceC546920LQh
    public final boolean LIZ(DATA data) {
        return !C546930LQi.LIZ(this, data).isSelected();
    }

    @Override // X.InterfaceC546920LQh
    public final boolean LIZIZ(DATA data) {
        return C546930LQi.LIZ(this, data).isSelected();
    }

    @Override // X.InterfaceC546920LQh
    public final MaterialSelectedState LIZJ(DATA data) {
        HashMap<String, MaterialSelectedState> map;
        C547030LQs c547030LQs = (C547030LQs) this;
        if (c547030LQs.nz0(data)) {
            map = this.b;
        } else {
            map = this.a;
        }
        String strN71 = c547030LQs.n71(data);
        MaterialSelectedState materialSelectedState = MaterialSelectedState.NON_SELECTED;
        map.put(strN71, materialSelectedState);
        return materialSelectedState;
    }

    @Override // X.InterfaceC546920LQh
    public final MaterialSelectedState LIZLLL(DATA data) {
        HashMap<String, MaterialSelectedState> map;
        C547030LQs c547030LQs = (C547030LQs) this;
        if (c547030LQs.nz0(data)) {
            map = this.b;
        } else {
            map = this.a;
        }
        String strN71 = c547030LQs.n71(data);
        MaterialSelectedState materialSelectedState = MaterialSelectedState.SELECTED;
        map.put(strN71, materialSelectedState);
        return materialSelectedState;
    }

    @Override // X.InterfaceC546920LQh
    public final MaterialSelectedState LJ(DATA data) {
        HashMap<String, MaterialSelectedState> map;
        C547030LQs c547030LQs = (C547030LQs) this;
        if (c547030LQs.nz0(data)) {
            map = this.b;
        } else {
            map = this.a;
        }
        return map.get(c547030LQs.n71(data));
    }
}
