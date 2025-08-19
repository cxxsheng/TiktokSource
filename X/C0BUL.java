package X;

import android.text.TextUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BUL, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BUL extends AbstractC1620380s9x<Integer> implements Observer<KVData> {
    public final DataCenter b;

    @Override // X.AbstractC1620380s9x
    public final String LIZIZ() {
        return "live_orientation_changed";
    }

    @Override // X.AbstractC1620380s9x
    public final Integer LIZ() {
        return 0;
    }

    @Override // X.AbstractC1620380s9x
    public final void LIZLLL() {
        this.b.observe("data_screen_change_status", this);
    }

    @Override // X.AbstractC1620380s9x
    public final void LJ() {
        this.b.removeObserver("data_screen_change_status", this);
    }

    public C0BUL(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = dataCenter;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Integer num;
        KVData kVData = (KVData) obj;
        if (kVData != null && !TextUtils.isEmpty(kVData.getKey()) && TextUtils.equals(kVData.getKey(), "data_screen_change_status") && (num = (Integer) kVData.getData(0)) != null && num.intValue() > 0) {
            LJFF(1);
        }
    }
}
