package X;

import android.content.Context;
import com.bytedance.android.ec.hybrid.list.ECHybridListAdapter;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.entity.ECShopHeadInfoBlock;
import com.bytedance.android.shopping.store.home.preload.resource.PageType;
import com.bytedance.android.shopping.store.hybrid.StoreTabConfig;
import com.bytedance.android.shopping.store.hybrid.entity.ECStorePreloadInfoResponse;
import com.bytedance.android.shopping.store.lifecycle.ECStorePerfMonitor;
import com.bytedance.android.shopping.store.lifecycle.StorePreloadLifecycle;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0NWn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C599500NWn implements InterfaceC599510NWo {
    public final String LIZ;
    public final List<InterfaceC599510NWo> LIZIZ;
    public final ECStorePerfMonitor LIZJ;
    public final StorePreloadLifecycle LIZLLL;

    @Override // X.InterfaceC599510NWo
    public final void LIZJ() {
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZJ();
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LIZLLL() {
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL();
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJII() {
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJII();
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIIIZZ() {
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIIIIZZ();
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIJ() {
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIIJ();
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIILL() {
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIILL();
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIZILJ() {
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIIZILJ();
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIJJ() {
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIJJ();
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJI() {
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJJI();
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJII() {
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJJII();
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIIJZLJL() {
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJJIIJZLJL();
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJ() {
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJJIJ();
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJIIJIL() {
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJJIJIIJIL();
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIL() {
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJJIL();
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJ() {
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJJJ();
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJJ() {
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJJJJ();
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void onPause() {
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onPause();
        }
    }

    public final void LJJJJJ(InterfaceC599510NWo lifeCycle) {
        Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
        ((ArrayList) this.LIZIZ).add(lifeCycle);
    }

    @Override // X.InterfaceC599510NWo
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(context);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJ(StoreTabConfig tabConfig) {
        Intrinsics.checkNotNullParameter(tabConfig, "tabConfig");
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC599510NWo) it.next()).LJ(tabConfig);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIIZ(Context preContext) {
        Intrinsics.checkNotNullParameter(preContext, "preContext");
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIIIZ(preContext);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIJJI(ECShopHeadInfoBlock response) {
        Intrinsics.checkNotNullParameter(response, "response");
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIIJJI(response);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIILJJIL(StoreTabConfig storeTabConfig) {
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIILJJIL(storeTabConfig);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIILLIIL(StoreTabConfig storeTabConfig) {
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIILLIIL(storeTabConfig);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIJ(ECStorePreloadInfoResponse preloadInfo) {
        Intrinsics.checkNotNullParameter(preloadInfo, "preloadInfo");
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIJ(preloadInfo);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIJI(ECStoreParam storeParam) {
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC599510NWo) it.next()).LJIJI(storeParam);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIL(C0NY9 item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC599510NWo) it.next()).LJIL(item);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIFFI(StoreTabConfig storeTabConfig) {
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJJIFFI(storeTabConfig);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIII(ECStorePreloadInfoResponse preloadInfo) {
        Intrinsics.checkNotNullParameter(preloadInfo, "preloadInfo");
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJJIII(preloadInfo);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIIJ(StoreTabConfig storeTabConfig) {
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJJIIJ(storeTabConfig);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIIZ(StoreTabConfig storeTabConfig) {
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJJIIZ(storeTabConfig);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJI(StoreTabConfig storeTabConfig) {
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJJJI(storeTabConfig);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJJI(ECStoreParam storeParam) {
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJJJJI(storeParam);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJJIZL(StoreTabConfig storeTabConfig) {
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJJJJIZL(storeTabConfig);
        }
    }

    public C599500NWn(String entranceClassName) {
        Intrinsics.checkNotNullParameter(entranceClassName, "entranceClassName");
        this.LIZ = entranceClassName;
        this.LIZIZ = new ArrayList();
        ECStorePerfMonitor eCStorePerfMonitor = new ECStorePerfMonitor(entranceClassName);
        this.LIZJ = eCStorePerfMonitor;
        StorePreloadLifecycle storePreloadLifecycle = new StorePreloadLifecycle();
        this.LIZLLL = storePreloadLifecycle;
        LJJJJJ(eCStorePerfMonitor);
        LJJJJJ(storePreloadLifecycle);
    }

    @Override // X.InterfaceC599510NWo
    public final void LIZIZ(int i, int i2) {
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(i, i2);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJFF(C598120NRf c598120NRf, long j) {
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJFF(c598120NRf, j);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJI(Throwable th, CommerceBaseResponse commerceBaseResponse) {
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJI(th, commerceBaseResponse);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJ(int i, ECHybridListAdapter listAdapter) {
        Intrinsics.checkNotNullParameter(listAdapter, "listAdapter");
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC599510NWo) it.next()).LJJ(i, listAdapter);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIIZI(int i, int i2) {
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJJIIZI(i, i2);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIILIIL(Context context, ECStoreParam storeParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC599510NWo) it.next()).LJIILIIL(context, storeParam);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIZ(StoreTabConfig tabConfig, Map<String, Object> metaInfo) {
        Intrinsics.checkNotNullParameter(tabConfig, "tabConfig");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJJIZ(tabConfig, metaInfo);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIL(StoreTabConfig storeTabConfig, JSONObject filterParams, String str) {
        Intrinsics.checkNotNullParameter(filterParams, "filterParams");
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIIL(storeTabConfig, filterParams, str);
        }
    }

    @Override // X.InterfaceC599510NWo
    public void onBizEvent(String eventName, Map<String, ? extends Object> map, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onBizEvent(eventName, map, jSONObject);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIJJLI(ECStoreViewModel viewModel, ECStoreParam storeParam, int i) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIJJLI(viewModel, storeParam, i);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJIIJI(ECStoreParam storeParam, C0NXQ infoData, CommerceBaseResponse response) {
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Intrinsics.checkNotNullParameter(infoData, "infoData");
        Intrinsics.checkNotNullParameter(response, "response");
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC599510NWo) it.next()).LJJIJIIJI(storeParam, infoData, response);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJIL(ECStoreParam storeParam, C598100NRd tabData, CommerceBaseResponse response) {
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Intrinsics.checkNotNullParameter(tabData, "tabData");
        Intrinsics.checkNotNullParameter(response, "response");
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC599510NWo) it.next()).LJJJIL(storeParam, tabData, response);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJIL(Context context, ECStoreParam storeParam, JSONObject jSONObject, PageType pageType) {
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC599510NWo) it.next()).LJJIJIL(context, storeParam, jSONObject, pageType);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJLIJ(ECStoreViewModel viewModel, StoreTabConfig storeTabConfig, ECStoreParam storeParam, JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC599510NWo) it.next()).LJJIJLIJ(viewModel, storeTabConfig, storeParam, jSONObject, jSONObject2, z);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJL(StoreTabConfig storeTabConfig, int i, int i2, Integer num, Integer num2, String str, String str2, String str3) {
        Iterator<InterfaceC599510NWo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJJIJL(storeTabConfig, i, i2, num, num2, str, str2, str3);
        }
    }
}
