package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r3p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1578140r3p extends AbstractC1620380s9x<Integer> implements Observer<KVData> {
    public final DataCenter b;

    @Override // X.AbstractC1620380s9x
    public String LIZIZ() {
        return "";
    }

    @Override // X.AbstractC1620380s9x
    public void LIZLLL() {
    }

    @Override // X.AbstractC1620380s9x
    public void LJ() {
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
    public void onChanged(KVData kVData) {
    }

    @Override // X.AbstractC1620380s9x
    /* renamed from: LJI, reason: merged with bridge method [inline-methods] */
    public Integer LIZ() {
        return 0;
    }

    public C1578140r3p(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = dataCenter;
    }

    public final void LJIIIIZZ(int i, String key) {
        IRoom iRoom;
        List<String> strategyFeatWhitelist;
        Intrinsics.checkNotNullParameter(key, "key");
        DataCenter dataCenter = this.b;
        if (dataCenter != null && (iRoom = (IRoom) dataCenter.get("data_room")) != null && (strategyFeatWhitelist = iRoom.getStrategyFeatWhitelist()) != null && strategyFeatWhitelist.contains(key)) {
            LJFF(Integer.valueOf(i));
        }
    }
}
