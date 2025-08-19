package X;

import android.text.TextUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BUI, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BUI extends AbstractC1620380s9x<Integer> implements Observer<KVData> {
    public final DataCenter b;
    public int c;

    @Override // X.AbstractC1620380s9x
    public final String LIZIZ() {
        return "live_screen_orientation";
    }

    @Override // X.AbstractC1620380s9x
    public final void LIZLLL() {
        this.b.observe("data_is_portrait", this);
    }

    @Override // X.AbstractC1620380s9x
    public final void LJ() {
        this.b.removeObserver("data_is_portrait", this);
    }

    @Override // X.AbstractC1620380s9x
    public final Integer LIZ() {
        int i = !((Boolean) this.b.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue() ? 1 : 0;
        this.c = i;
        return Integer.valueOf(i);
    }

    public C0BUI(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = dataCenter;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null && !TextUtils.isEmpty(kVData.getKey()) && TextUtils.equals(kVData.getKey(), "data_is_portrait")) {
            Boolean bool = Boolean.TRUE;
            int i = !Intrinsics.areEqual(kVData.getData(bool), bool) ? 1 : 0;
            if (i != this.c) {
                this.c = i;
                LJFF(Integer.valueOf(i));
            }
        }
    }
}
