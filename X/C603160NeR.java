package X;

import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.HybridContainerClass;
import com.bytedance.android.shopping.store.tabkit.TabKitAbilityConfig;
import com.bytedance.android.shopping.store.tabkit.TabKitHybridTabFragment;
import com.bytedance.android.shopping.store.tabkit.brandmall.TabKitApi;
import com.bytedance.android.shopping.store.tabkit.debug.TabKitDebugger;
import com.bytedance.android.shopping.store.tabkit.router.TabKitRouterParams;
import io.reactivex.Observable;
import java.io.Serializable;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NeR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C603160NeR extends AbstractC603120NeN {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f1872m = 0;
    public InterfaceC604450NgW l;

    @Override // X.AbstractC603120NeN, X.AbstractC603220NeX, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/store/tabkit/DefaultTabKitFragment";
    }

    @Override // X.AbstractC603120NeN, X.AbstractC603220NeX, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "DefaultTabKitFragment";
    }

    @Override // X.AbstractC603120NeN, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        TabKitDebugger.LIZJ(CollectionsKt__CollectionsJVMKt.listOf(this.l), this.c);
    }

    @Override // X.AbstractC603120NeN
    public final Observable<C603490Ney> vV() {
        TabKitRouterParams tabKitRouterParamsHl1;
        String apiUrl;
        C603250Nea c603250Nea = this.c;
        TabKitRouterParams tabKitRouterParamsHl12 = null;
        if (c603250Nea == null || (tabKitRouterParamsHl1 = c603250Nea.hl1()) == null || (apiUrl = tabKitRouterParamsHl1.getApiUrl()) == null) {
            return null;
        }
        TabKitApi.LIZ.getClass();
        TabKitApi tabKitApi = C603170NeS.LIZIZ;
        if (tabKitApi == null) {
            return null;
        }
        C603250Nea c603250Nea2 = this.c;
        if (c603250Nea2 != null) {
            tabKitRouterParamsHl12 = c603250Nea2.hl1();
        }
        return tabKitApi.fetchCustomTab(apiUrl, C603180NeT.LIZ(tabKitRouterParamsHl12));
    }

    @Override // X.AbstractC603220NeX, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        TabKitRouterParams tabKitRouterParams;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Bundle arguments = getArguments();
        Serializable serializable = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("tabkit_router_params");
        }
        if (!(serializable instanceof TabKitRouterParams) || (tabKitRouterParams = (TabKitRouterParams) serializable) == null) {
            tabKitRouterParams = new TabKitRouterParams();
        }
        if (new TabKitAbilityConfig(tabKitRouterParams).LIZIZ("btm_custom_page")) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            btmSDK.getDepend().registerHybridContainer(new HybridContainerClass(TabKitHybridTabFragment.class, ""));
            btmSDK.getDepend().registerHybridContainer(new HybridContainerClass(C603350Nek.class, ""));
            return;
        }
        BtmSDK.INSTANCE.getDepend().registerHybridContainer(new HybridContainerClass(C603160NeR.class, ""));
    }

    @Override // X.AbstractC603120NeN, X.AbstractC603220NeX, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C603250Nea c603250Nea;
        C603250Nea c603250Nea2;
        MutableLiveData<Integer> mutableLiveData;
        TabKitRouterParams tabKitRouterParamsHl1;
        ViewGroup viewGroup;
        TabKitRouterParams tabKitRouterParamsHl12;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C603250Nea c603250Nea3 = this.c;
        ViewGroup viewGroup2 = null;
        if ((c603250Nea3 == null || (tabKitRouterParamsHl12 = c603250Nea3.hl1()) == null || tabKitRouterParamsHl12.getAnchorUrl() == null) && (((c603250Nea = this.c) == null || (tabKitRouterParamsHl1 = c603250Nea.hl1()) == null || tabKitRouterParamsHl1.getApiUrl() == null) && (c603250Nea2 = this.c) != null && (mutableLiveData = c603250Nea2.h) != null)) {
            mutableLiveData.setValue(0);
        }
        boolean z = view instanceof ViewGroup;
        if (z) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        TabKitDebugger.LJ(viewGroup);
        C603250Nea c603250Nea4 = this.c;
        if (z) {
            viewGroup2 = (ViewGroup) view;
        }
        this.l = TabKitDebugger.LJFF(c603250Nea4, viewGroup2);
    }

    @Override // X.AbstractC603220NeX, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        TabKitAbilityConfig tabKitAbilityConfigCl1;
        C603250Nea c603250Nea;
        MutableLiveData<C598070NRa> mutableLiveData;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C603250Nea c603250Nea2 = this.c;
        if (c603250Nea2 != null && (tabKitAbilityConfigCl1 = c603250Nea2.cl1()) != null && tabKitAbilityConfigCl1.LIZIZ("btm_custom_page") && (c603250Nea = this.c) != null && (mutableLiveData = c603250Nea.k) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new AObjectS152S0100000_14(this, 264));
        }
        return super.onCreateView(inflater, viewGroup, bundle);
    }
}
