package X;

import Y.AComparatorS55S0000000_1;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils;
import com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory;
import com.bytedance.locallife.aweme.groupon.experiment.NearbyComponentInitOptSetting;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0biT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C988300biT implements InterfaceC988370bia {
    public final List<InterfaceC988370bia> a;

    @Override // X.InterfaceC988370bia
    public final void onCreate() {
        Iterator<InterfaceC988370bia> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onCreate();
        }
    }

    @Override // X.InterfaceC988370bia
    public final void onDestroy() {
        Iterator<InterfaceC988370bia> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
    }

    @Override // X.InterfaceC988370bia
    public final void onDestroyView() {
        Iterator<InterfaceC988370bia> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onDestroyView();
        }
    }

    @Override // X.InterfaceC988370bia
    public final void onPause() {
        Iterator<InterfaceC988370bia> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPause();
        }
    }

    @Override // X.InterfaceC988370bia
    public final void onResume() {
        Iterator<InterfaceC988370bia> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onResume();
        }
    }

    @Override // X.InterfaceC988370bia
    public final void onStart() {
        Iterator<InterfaceC988370bia> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onStart();
        }
    }

    @Override // X.InterfaceC988370bia
    public final void onStop() {
        Iterator<InterfaceC988370bia> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onStop();
        }
    }

    @Override // X.InterfaceC988370bia
    public final void LIZ(C987560bhH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<InterfaceC988370bia> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LIZ(event);
        }
    }

    @Override // X.InterfaceC988370bia
    public final void LIZIZ(C981220bX3 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            ((InterfaceC988370bia) it.next()).LIZIZ(params);
        }
    }

    @Override // X.InterfaceC988370bia
    public final void LIZJ(C981220bX3 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            ((InterfaceC988370bia) it.next()).LIZJ(params);
        }
    }

    @Override // X.InterfaceC989880bl1
    public final void LJI(View view) {
        Iterator<InterfaceC988370bia> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LJI(view);
        }
    }

    @Override // X.InterfaceC988370bia
    public final void handlePageResume(boolean z) {
        Iterator<InterfaceC988370bia> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().handlePageResume(z);
        }
    }

    @Override // X.InterfaceC988370bia
    public final void handlePageStop(boolean z) {
        Iterator<InterfaceC988370bia> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().handlePageStop(z);
        }
    }

    @Override // X.InterfaceC988370bia
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        Iterator<InterfaceC988370bia> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().handlePauseP(c1690660tzJ);
        }
    }

    @Override // X.InterfaceC988370bia
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        Iterator<InterfaceC988370bia> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().handleResumeP(c1690660tzJ);
        }
    }

    @Override // X.InterfaceC988370bia
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        Iterator<InterfaceC988370bia> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onConfigurationChanged(newConfig);
        }
    }

    public C988300biT(C981140bWv contextAdapter) {
        Intrinsics.checkNotNullParameter(contextAdapter, "contextAdapter");
        this.a = new ArrayList();
        NearbyExtensionUtils nearbyExtensionUtils = NearbyExtensionUtils.LIZ;
        NearbyPageType pageType = contextAdapter.getPageType();
        nearbyExtensionUtils.getClass();
        if (NearbyExtensionUtils.LJIILJJIL(pageType) || !((Boolean) NearbyComponentInitOptSetting.LIZ.getValue()).booleanValue()) {
            ServiceManager.get();
            Set setCom_bytedance_locallife_aweme_groupon_container_impl_components_INearbyC2ComponentFactory = MonsterSingleTon.com_bytedance_locallife_aweme_groupon_container_impl_components_INearbyC2ComponentFactory(true);
            Intrinsics.checkNotNullExpressionValue(setCom_bytedance_locallife_aweme_groupon_container_impl_components_INearbyC2ComponentFactory, "getServices(...)");
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(setCom_bytedance_locallife_aweme_groupon_container_impl_components_INearbyC2ComponentFactory, new AComparatorS55S0000000_1(7));
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSortedWith) {
                if (((INearbyC2ComponentFactory) obj).LIZIZ(contextAdapter)) {
                    arrayList.add(obj);
                }
            }
            List listSortedWith2 = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS55S0000000_1(8));
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith2, 10));
            Iterator it = listSortedWith2.iterator();
            while (it.hasNext()) {
                arrayList2.add(((INearbyC2ComponentFactory) it.next()).LIZ(contextAdapter, contextAdapter));
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Object component = it2.next();
                Intrinsics.checkNotNullParameter(component, "component");
                ((ArrayList) this.a).add(component);
            }
        }
    }

    @Override // X.InterfaceC988370bia
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Iterator<InterfaceC988370bia> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onViewCreated(view, bundle);
        }
    }

    @Override // X.InterfaceC988370bia
    public final void onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Iterator<InterfaceC988370bia> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onCreateView(inflater, viewGroup, bundle);
        }
    }
}
