package X;

import android.text.TextUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BTA, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BTA extends AbstractC1620380s9x<Integer> implements Observer<KVData> {
    public final DataCenter b;
    public int c;

    @Override // X.AbstractC1620380s9x
    public final String LIZIZ() {
        return "live_has_first_frame";
    }

    @Override // X.AbstractC1620380s9x
    public final void LIZLLL() {
        this.b.observe("interaction_on_first_frame", this);
    }

    @Override // X.AbstractC1620380s9x
    public final void LJ() {
        this.b.removeObserver("interaction_on_first_frame", this);
    }

    @Override // X.AbstractC1620380s9x
    public final Integer LIZ() {
        int i = !((Boolean) this.b.get("interaction_on_first_frame", (String) Boolean.TRUE)).booleanValue() ? 1 : 0;
        this.c = i;
        return Integer.valueOf(i);
    }

    public C0BTA(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = dataCenter;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        if (kVData != null && !TextUtils.isEmpty(kVData.getKey()) && (key = kVData.getKey()) != null && key.hashCode() == 1922181771 && key.equals("interaction_on_first_frame")) {
            Integer numValueOf = Integer.valueOf(Intrinsics.areEqual(kVData.getData(), Boolean.TRUE) ? 1 : 0);
            if (numValueOf.intValue() != this.c) {
                int iIntValue = numValueOf.intValue();
                this.c = iIntValue;
                LJFF(Integer.valueOf(iIntValue));
            }
        }
    }
}
