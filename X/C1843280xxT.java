package X;

import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.incentive_chat.api.services.ActivityType;
import com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xxT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1843280xxT extends SearchShareListViewModel {

    /* renamed from: O, reason: collision with root package name */
    public final ArrayList<String> f3815O = new ArrayList<>();
    public final ArrayList<String> P = new ArrayList<>();
    public boolean Q = true;
    public boolean R = true;
    public final HashMap<String, Integer> S = new HashMap<>();

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel, X.AbstractC1842920xwt
    public final void refresh() {
        if (this.Q) {
            this.Q = false;
            InterfaceC1843410xxg interfaceC1843410xxg = this.f10857t;
            if (interfaceC1843410xxg != null) {
                interfaceC1843410xxg.LJJI();
            }
        }
        super.refresh();
    }

    public C1843280xxT() {
        for (Map.Entry<String, ChatRelation> entry : C1855070yGU.LIZIZ.LJI().LJIJ(ActivityType.Private, 2).entrySet()) {
            int relationStatus = entry.getValue().getRelationStatus();
            if (relationStatus != 1) {
                if (relationStatus == 2) {
                    this.P.add(entry.getKey());
                }
            } else {
                this.f3815O.add(entry.getKey());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel, X.InterfaceC1845330y0m
    public final void onLoadError(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        if (this.R) {
            this.R = false;
            InterfaceC1843410xxg interfaceC1843410xxg = this.f10857t;
            if (interfaceC1843410xxg != null) {
                interfaceC1843410xxg.LJIJI(PlatformAbility.LIZIZ.getRelation().LJJIZ(0, false, false));
                return;
            }
        }
        super.onLoadError(t2);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel
    public final List<IMContact> vl1(List<IMContact> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (IMContact iMContact : list) {
            if (CollectionsKt___CollectionsKt.contains(this.P, C1748520vUd.LIZLLL(iMContact))) {
                arrayList3.add(iMContact);
            } else {
                arrayList2.add(iMContact);
            }
        }
        arrayList.addAll(arrayList2);
        arrayList.addAll(arrayList3);
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel, X.InterfaceC1845330y0m
    public final void CO(final List<IMContact> list, final boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (this.R) {
            this.R = false;
            InterfaceC1843410xxg interfaceC1843410xxg = this.f10857t;
            if (interfaceC1843410xxg != null) {
                this.u = new Runnable() { // from class: X.0xxF
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.CO(list, z);
                    }
                };
                interfaceC1843410xxg.LJIJI(PlatformAbility.LIZIZ.getRelation().LJJIZ(list.size(), true, z));
                return;
            }
        }
        super.CO(list, z);
    }
}
