package X;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2PartlyRefreshResponse;
import com.ss.android.ugc.aweme.bizmodule.c2feed.viewmodel.NearbyC2PartlyRefreshViewModel;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bTQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978970bTQ extends AbstractC982700bZR implements InterfaceC977860bRd {
    @Override // X.InterfaceC977860bRd
    public final void LJIJ(NearbyC2PartlyRefreshResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC977860bRd
    public final void LJJIII() {
    }

    @Override // X.InterfaceC977860bRd
    public final boolean LJJIJIIJIL() {
        return false;
    }

    @Override // X.InterfaceC977860bRd
    public final List<NearbyC2CardData> LJIIL() {
        return this.a.LJIILL;
    }

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void LJJJJLL() {
        NearbyC2PartlyRefreshViewModel nearbyC2PartlyRefreshViewModelLIZ = C976300bP7.LIZ(this.a.LIZJ.getFragment());
        if (nearbyC2PartlyRefreshViewModelLIZ != null) {
            nearbyC2PartlyRefreshViewModelLIZ.c.put(Integer.valueOf(this.a.LJI), this);
        }
    }

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void onDestroy() {
        NearbyC2PartlyRefreshViewModel nearbyC2PartlyRefreshViewModelLIZ = C976300bP7.LIZ(this.a.LIZJ.getFragment());
        if (nearbyC2PartlyRefreshViewModelLIZ != null) {
            nearbyC2PartlyRefreshViewModelLIZ.c.remove(Integer.valueOf(this.a.LJI));
        }
    }

    @Override // X.InterfaceC977860bRd
    public final void LJJJIL() {
        InterfaceC983250baK interfaceC983250baK;
        InterfaceC983730bb6 interfaceC983730bb6O4;
        Pair<Integer, Integer> pairRi;
        C2Feed c2Feed;
        RecyclerView recyclerView;
        C982690bZQ c982690bZQ = this.a;
        RecyclerView.Adapter adapter = null;
        if (c982690bZQ != null && (c2Feed = c982690bZQ.LJIILJJIL) != null && (recyclerView = c2Feed.getRecyclerView()) != null) {
            adapter = recyclerView.getAdapter();
        }
        if ((adapter instanceof C992230boo) && (interfaceC983250baK = this.a.LJIILIIL) != null && (interfaceC983730bb6O4 = interfaceC983250baK.o4()) != null && (pairRi = interfaceC983730bb6O4.Ri()) != null && pairRi.getFirst().intValue() <= pairRi.getSecond().intValue()) {
            adapter.notifyItemRangeChanged(pairRi.getFirst().intValue(), (pairRi.getSecond().intValue() - pairRi.getFirst().intValue()) + 1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C978970bTQ(C982690bZQ feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // X.InterfaceC977860bRd
    public final String LJIILJJIL(List<String> list) {
        List<NearbyC2CardData> list2 = this.a.LJIILL;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (true ^ TextUtils.isEmpty(((NearbyC2CardData) obj).getFeedCardUpdateReq())) {
                arrayList.add(obj);
            }
        }
        boolean z = false;
        if (C1748690vUu.LIZIZ(list)) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                NearbyC2CardData nearbyC2CardData = (NearbyC2CardData) next;
                if (list != null && CollectionsKt___CollectionsKt.contains(list, nearbyC2CardData.getUniqueId())) {
                    arrayList2.add(next);
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder("[");
        int size = arrayList.size();
        Iterator it2 = arrayList.iterator();
        int i = 0;
        while (it2.hasNext()) {
            Object next2 = it2.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String feedCardUpdateReq = ((NearbyC2CardData) next2).getFeedCardUpdateReq();
            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(feedCardUpdateReq)) {
                sb.append(FormatExtensionKtKt.toJSONString(feedCardUpdateReq));
                if (i != size - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                z = true;
            }
            i = i2;
        }
        if (!z) {
            return null;
        }
        sb.append("]");
        return sb.toString();
    }
}
