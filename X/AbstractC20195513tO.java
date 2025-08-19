package X;

import Y.ACallableS427S0100000_40;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.listen.v2.presenter.control.list.localadd.LocalAddPlayingListCacheManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13tO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC20195513tO extends BaseDataFlowViewModel<C20140813kZ, C554370Lhw<C20140813kZ>> implements InterfaceC1351820lAn {
    public final Set<C20140813kZ> u;
    public final MutableLiveData<List<C20140813kZ>> v;
    public final BaseDataFlowViewModel.EnableReserveStatusSet w;

    @Override // X.InterfaceC1351820lAn
    public final void ux0(List<? extends Aweme> cache) {
        Intrinsics.checkNotNullParameter(cache, "cache");
        this.v.postValue(C20193913t8.LIZIZ(0, cache, false));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC20195513tO(C554320Lhr config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        this.u = new LinkedHashSet();
        this.v = new MutableLiveData<>();
        this.w = new BaseDataFlowViewModel.EnableReserveStatusSet();
    }

    public final C20140813kZ Fl1(C20140813kZ c20140813kZ) {
        return (C20140813kZ) CollectionsKt___CollectionsKt.getOrNull(nl1(), CollectionsKt___CollectionsKt.indexOf((List<? extends C20140813kZ>) nl1(), c20140813kZ) + 1);
    }

    public final void Hl1(C20140813kZ item) {
        Intrinsics.checkNotNullParameter(item, "item");
        LocalAddPlayingListCacheManager.LIZIZ(item.getAweme());
        this.u.add(item);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void rl1(HashMap<String, Object> map) {
        if (Intrinsics.areEqual(BaseDataFlowViewModel.this.s.getValue(), Boolean.TRUE)) {
            super.sl1(map);
        } else {
            super.rl1(map);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void sl1(HashMap<String, Object> map) {
        if (Intrinsics.areEqual(BaseDataFlowViewModel.this.s.getValue(), Boolean.TRUE)) {
            super.rl1(map);
        } else {
            super.sl1(map);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void Cl1(List<C20140813kZ> list) {
        if (list != null) {
            list.removeAll(this.u);
            if (list != null && !list.isEmpty()) {
                if (Intrinsics.areEqual(BaseDataFlowViewModel.this.s.getValue(), Boolean.TRUE)) {
                    CollectionsKt___CollectionsJvmKt.reverse(list);
                    C554370Lhw<C20140813kZ> value = ol1().getValue();
                    if (value != null) {
                        value.LIZIZ(new C554400Lhz(((ArrayList) nl1()).size(), list), "flow_load_more_upwards");
                    }
                } else {
                    C554370Lhw<C20140813kZ> value2 = ol1().getValue();
                    if (value2 != null) {
                        value2.LIZIZ(new C554400Lhz(0, list), "flow_load_more_upwards");
                    }
                }
                tl1();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void zl1(List<C20140813kZ> list) {
        if (list != null) {
            list.removeAll(this.u);
            if (list != null && !list.isEmpty()) {
                if (Intrinsics.areEqual(BaseDataFlowViewModel.this.s.getValue(), Boolean.TRUE)) {
                    CollectionsKt___CollectionsJvmKt.reverse(list);
                    C554370Lhw<C20140813kZ> value = ol1().getValue();
                    if (value != null) {
                        value.LIZIZ(new C554400Lhz(0, list), "flow_load_more_downwards");
                    }
                } else {
                    C554370Lhw<C20140813kZ> value2 = ol1().getValue();
                    if (value2 != null) {
                        value2.LIZIZ(new C554400Lhz(((ArrayList) nl1()).size(), list), "flow_load_more_downwards");
                    }
                }
                tl1();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
    public final void Gl1(List<? extends C20140813kZ> list, boolean z, boolean z2) {
        Aweme awemeById;
        C20140813kZ c20140813kZLIZ;
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        if (list != null) {
            arrayList2.addAll(list);
        }
        if (this.a.LJ) {
            List<C20138913kG> list2 = LocalAddPlayingListCacheManager.LIZIZ;
            ArrayList arrayList3 = new ArrayList();
            Iterator it = ((ArrayList) list2).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (!((C20138913kG) next).LIZIZ) {
                    arrayList3.add(next);
                }
            }
            if (arrayList3.isEmpty()) {
                ?? EmptyList = CollectionsKt__CollectionsKt.emptyList();
                arrayList = EmptyList;
                if (EmptyList == 0) {
                    ((ArrayList) LocalAddPlayingListCacheManager.LIZLLL).add(this);
                } else {
                    arrayList2.addAll(arrayList);
                }
            } else {
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    C20138913kG c20138913kG = (C20138913kG) it2.next();
                    IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                    if (iAwemeServiceLJIJI != null && (awemeById = iAwemeServiceLJIJI.getAwemeById(c20138913kG.LIZ)) != null && (c20140813kZLIZ = C20193913t8.LIZ(awemeById, 0, false, 7)) != null) {
                        arrayList4.add(c20140813kZLIZ);
                    }
                }
                int size = arrayList4.size();
                arrayList = arrayList4;
                if (size < arrayList3.size()) {
                    if (!LocalAddPlayingListCacheManager.LJ) {
                        LocalAddPlayingListCacheManager.LJ = true;
                        Task.callInBackground(new ACallableS427S0100000_40(arrayList3, 11));
                    }
                    ((ArrayList) LocalAddPlayingListCacheManager.LIZLLL).add(this);
                }
                arrayList2.addAll(arrayList);
            }
        }
        if (!arrayList2.isEmpty()) {
            Dl1(arrayList2, z, z2);
        }
    }
}
