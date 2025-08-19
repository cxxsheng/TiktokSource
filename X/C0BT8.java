package X;

import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BT8, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BT8 extends AbstractC1620380s9x<Integer> implements Observer<KVData> {
    public final DataCenter b;

    @Override // X.AbstractC1620380s9x
    public final String LIZIZ() {
        return "live_room_pk_status";
    }

    @Override // X.AbstractC1620380s9x
    public final void LIZLLL() {
        this.b.observe("data_link_state", this);
    }

    @Override // X.AbstractC1620380s9x
    public final void LJ() {
        this.b.removeObserver(this);
    }

    @Override // X.AbstractC1620380s9x
    public final Integer LIZ() {
        return Integer.valueOf(LJI(this.b));
    }

    public C0BT8(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = dataCenter;
    }

    public static int LJI(DataCenter dataCenter) {
        Integer num = (Integer) dataCenter.get("data_link_state", (String) 0);
        Intrinsics.checkNotNull(num);
        if (!C270180Abd.LIZ(num.intValue(), 4) && !C270180Abd.LIZ(num.intValue(), 64)) {
            return 0;
        }
        return 1;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 872172481 && key.equals("data_link_state")) {
            LJFF(Integer.valueOf(LJI(this.b)));
        }
    }
}
