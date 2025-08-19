package X;

import Y.AComparatorS55S0000000_1;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bcT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984580bcT implements InterfaceC984800bcp {
    public final C982690bZQ a;
    public final List<InterfaceC984800bcp> b;
    public final C984880bcx c;

    @Override // X.InterfaceC984800bcp
    public final InterfaceC985210bdU LJIJI() {
        return this.c;
    }

    @Override // X.InterfaceC984800bcp
    public final void LIZ() {
        Iterator<InterfaceC984800bcp> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    @Override // X.InterfaceC984800bcp
    public final void LIZJ() {
        Iterator<InterfaceC984800bcp> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().LIZJ();
        }
    }

    @Override // X.InterfaceC984800bcp
    public final void LJJJJLL() {
        Iterator<InterfaceC984800bcp> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().LJJJJLL();
        }
    }

    @Override // X.InterfaceC984800bcp
    public final void onDestroy() {
        Iterator<InterfaceC984800bcp> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
    }

    @Override // X.InterfaceC984800bcp
    public final void onPause() {
        Iterator<InterfaceC984800bcp> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onPause();
        }
    }

    @Override // X.InterfaceC984800bcp
    public final void onResume() {
        Iterator<InterfaceC984800bcp> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onResume();
        }
    }

    @Override // X.InterfaceC984800bcp
    public final void LJI(C973470bKY data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC984800bcp
    public final void LJJJJZI(C973470bKY data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public final void LIZIZ(InterfaceC984800bcp component) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.b.add(component);
    }

    @Override // X.InterfaceC984800bcp
    public final void LIZLLL(NearbyC2FeedData<?> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC984800bcp) it.next()).LIZLLL(data);
        }
    }

    @Override // X.InterfaceC984800bcp
    public final void LJJIJLIJ(boolean z) {
        Iterator<InterfaceC984800bcp> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().LJJIJLIJ(z);
        }
    }

    @Override // X.InterfaceC984800bcp
    public final void LJJJJI(NearbyC2FeedData<?> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator<InterfaceC984800bcp> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().LJJJJI(data);
        }
    }

    @Override // X.InterfaceC984800bcp
    public final void LJJJJJL(boolean z) {
        Iterator<InterfaceC984800bcp> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().LJJJJJL(z);
        }
    }

    public C984580bcT(C982690bZQ feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.a = feedContext;
        this.b = new ArrayList();
        this.c = new C984880bcx(this);
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_bizmodule_c2feed_multitab_component_root_IGrouponFeedComponentFactory = MonsterSingleTon.com_ss_android_ugc_aweme_bizmodule_c2feed_multitab_component_root_IGrouponFeedComponentFactory(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_bizmodule_c2feed_multitab_component_root_IGrouponFeedComponentFactory, "getServices(...)");
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(setCom_ss_android_ugc_aweme_bizmodule_c2feed_multitab_component_root_IGrouponFeedComponentFactory, new AComparatorS55S0000000_1(42));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSortedWith) {
            if (((IGrouponFeedComponentFactory) obj).LIZIZ(this.a)) {
                arrayList.add(obj);
            }
        }
        List listSortedWith2 = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS55S0000000_1(43));
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith2, 10));
        Iterator it = listSortedWith2.iterator();
        while (it.hasNext()) {
            arrayList2.add(((IGrouponFeedComponentFactory) it.next()).LIZ(this.a));
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            LIZIZ((InterfaceC984800bcp) it2.next());
        }
    }
}
