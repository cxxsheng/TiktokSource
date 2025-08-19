package X;

import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import java.util.HashMap;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0LQo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC546990LQo<DATA> implements InterfaceC546920LQh<DATA>, InterfaceC547080LQx<DATA> {
    public final HashMap<String, Integer> a = new HashMap<>();
    public final HashMap<String, Integer> b = new HashMap<>();

    @Override // X.InterfaceC546920LQh
    public final boolean LIZ(DATA data) {
        return true;
    }

    @Override // X.InterfaceC546920LQh
    public final boolean LIZIZ(DATA data) {
        return C546930LQi.LIZ(this, data).isSelected();
    }

    @Override // X.InterfaceC546920LQh
    public final MaterialSelectedState LIZJ(DATA data) {
        HashMap<String, Integer> map;
        C547020LQr c547020LQr = (C547020LQr) this;
        if (c547020LQr.nz0(data)) {
            map = this.a;
        } else {
            map = this.b;
        }
        Integer num = map.get(c547020LQr.n71(data));
        if (num != null) {
            int iIntValue = num.intValue();
            int iCoerceIn = RangesKt___RangesKt.coerceIn(iIntValue - 1, 0, iIntValue);
            map.put(c547020LQr.n71(data), Integer.valueOf(iCoerceIn));
            if (iCoerceIn > 0) {
                return MaterialSelectedState.SELECTED;
            }
            return MaterialSelectedState.NON_SELECTED;
        }
        return MaterialSelectedState.NON_SELECTED;
    }

    @Override // X.InterfaceC546920LQh
    public final MaterialSelectedState LIZLLL(DATA data) {
        HashMap<String, Integer> map;
        int iIntValue;
        C547020LQr c547020LQr = (C547020LQr) this;
        if (c547020LQr.nz0(data)) {
            map = this.a;
        } else {
            map = this.b;
        }
        Integer num = map.get(c547020LQr.n71(data));
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        map.put(c547020LQr.n71(data), Integer.valueOf(iIntValue + 1));
        return MaterialSelectedState.SELECTED;
    }

    @Override // X.InterfaceC546920LQh
    public final MaterialSelectedState LJ(DATA data) {
        HashMap<String, Integer> map;
        C547020LQr c547020LQr = (C547020LQr) this;
        if (c547020LQr.nz0(data)) {
            map = this.a;
        } else {
            map = this.b;
        }
        Integer num = map.get(c547020LQr.n71(data));
        if (num != null) {
            if (num.intValue() > 0) {
                return MaterialSelectedState.SELECTED;
            }
            return MaterialSelectedState.NON_SELECTED;
        }
        return null;
    }
}
