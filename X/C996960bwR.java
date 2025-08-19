package X;

import com.bytedance.nita.api.AbsNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.api.TtlType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedLiveOptExp;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0bwR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C996960bwR extends AbsNitaView {
    @Override // com.bytedance.nita.api.INitaView
    public final int theme() {
        return 0;
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final String viewTag() {
        return "FeedCardNitaView";
    }

    @Override // com.bytedance.nita.api.INitaView
    public final NitaSchdulerType schdulerType() {
        return NitaSchdulerType.AT_ONCE;
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final TtlType ttlType() {
        return TtlType.ACTIVITY_DESTORY;
    }

    @Override // com.bytedance.nita.api.INitaView
    public final int[] layoutResIds() {
        ArrayList arrayList = new ArrayList();
        if (NearbyC2FeedLiveOptExp.LIZ()) {
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d2690));
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d2690));
        }
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d26a3));
        arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d2753));
        if (NearbyC2FeedLiveOptExp.LIZ()) {
            arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d2683));
        }
        return CollectionsKt___CollectionsKt.toIntArray(arrayList);
    }
}
