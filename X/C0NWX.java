package X;

import android.content.Context;
import android.os.Looper;
import android.os.MessageQueue;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.ECHybridListAdapter;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.store.utils.taskmanager.ECTaskManager;
import com.bytedance.android.ec.store.utils.taskmanager.TaskPriority;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.entity.ECShopHeadInfoBlock;
import com.bytedance.android.shopping.store.home.preload.resource.PageType;
import com.bytedance.android.shopping.store.hybrid.StoreTabConfig;
import com.bytedance.android.shopping.store.hybrid.entity.ECStorePreloadInfoResponse;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0NWX, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NWX implements InterfaceC599510NWo {
    public final long LIZ;
    public final TransmitHandler LIZIZ;

    @Override // X.InterfaceC599510NWo
    public final void LIZIZ(int i, int i2) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LIZJ() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJFF(C598120NRf c598120NRf, long j) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJI(Throwable th, CommerceBaseResponse commerceBaseResponse) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJII() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIIIZZ() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIJ() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIILJJIL(StoreTabConfig storeTabConfig) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIILL() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIILLIIL(StoreTabConfig storeTabConfig) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIZILJ() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIJJ() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJI() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIFFI(StoreTabConfig storeTabConfig) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJII() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIIJ(StoreTabConfig storeTabConfig) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIIZ(StoreTabConfig storeTabConfig) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIIZI(int i, int i2) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJ() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJIIJIL() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJL(StoreTabConfig storeTabConfig, int i, int i2, Integer num, Integer num2, String str, String str2, String str3) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIL() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJ() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJI(StoreTabConfig storeTabConfig) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJJ() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJJIZL(StoreTabConfig storeTabConfig) {
    }

    @Override // X.InterfaceC599510NWo
    public final void onPause() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIIJZLJL() {
        this.LIZIZ.postDelayed(new Runnable() { // from class: X.0NWY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
                C0NRZ.LIZ().LIZLLL(this.a.LIZ, TaskPriority.DO_EVERYTHING);
            }
        }, 1500L);
    }

    @Override // X.InterfaceC599510NWo
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJ(StoreTabConfig tabConfig) {
        Intrinsics.checkNotNullParameter(tabConfig, "tabConfig");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIIZ(Context preContext) {
        Intrinsics.checkNotNullParameter(preContext, "preContext");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIJJI(ECShopHeadInfoBlock response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIJ(ECStorePreloadInfoResponse preloadInfo) {
        Intrinsics.checkNotNullParameter(preloadInfo, "preloadInfo");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIJI(ECStoreParam storeParam) {
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIL(C0NY9 item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIII(ECStorePreloadInfoResponse preloadInfo) {
        Intrinsics.checkNotNullParameter(preloadInfo, "preloadInfo");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJJI(ECStoreParam storeParam) {
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
    }

    public C0NWX(long j) {
        this.LIZ = j;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "StorePriorityTaskLifecycle_<init>_uiHandler");
        this.LIZIZ = transmitHandler;
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIILIIL(Context context, ECStoreParam eCStoreParam) {
        C0NWV.LJIIIZ(context, eCStoreParam);
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIZ(StoreTabConfig storeTabConfig, Map<String, Object> map) {
        C0NWV.LIZIZ(storeTabConfig, map);
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJ(int i, ECHybridListAdapter listAdapter) {
        Intrinsics.checkNotNullParameter(listAdapter, "listAdapter");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJIIJI(ECStoreParam eCStoreParam, C0NXQ c0nxq, CommerceBaseResponse commerceBaseResponse) {
        C0NWV.LIZLLL(eCStoreParam, c0nxq, commerceBaseResponse);
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJIL(ECStoreParam eCStoreParam, C598100NRd c598100NRd, CommerceBaseResponse commerceBaseResponse) {
        C0NWV.LJIIJ(eCStoreParam, c598100NRd, commerceBaseResponse);
    }

    @Override // X.InterfaceC599510NWo
    public void onBizEvent(String str, Map<String, ? extends Object> map, JSONObject jSONObject) {
        C0NWV.onBizEvent(this, str, map, jSONObject);
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIL(StoreTabConfig storeTabConfig, JSONObject filterParams, String str) {
        Intrinsics.checkNotNullParameter(filterParams, "filterParams");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIJJLI(ECStoreViewModel viewModel, ECStoreParam storeParam, int i) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        C0NWV.LJFF(viewModel, storeParam);
        Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
        ECTaskManager eCTaskManagerLIZ = C0NRZ.LIZ();
        long j = this.LIZ;
        C2079707ya c2079707ya = (C2079707ya) ((LinkedHashMap) eCTaskManagerLIZ.LIZ).get(Long.valueOf(j));
        if (c2079707ya != null) {
            ((LinkedHashMap) c2079707ya.LIZ).clear();
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJIL(Context context, ECStoreParam eCStoreParam, JSONObject jSONObject, PageType pageType) {
        C0NWV.LJI(eCStoreParam, pageType);
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJLIJ(ECStoreViewModel viewModel, StoreTabConfig storeTabConfig, ECStoreParam storeParam, JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        C0NWV.LJII(viewModel, storeParam);
        this.LIZIZ.post(new Runnable() { // from class: X.0NWZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
                C0NRZ.LIZ().LIZLLL(this.a.LIZ, TaskPriority.AFTER_FIRST_SCREEN);
            }
        });
        Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.0NWa
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
                C0NRZ.LIZ().LIZLLL(this.LIZ.LIZ, TaskPriority.AFTER_FIRST_SCREEN_IDLE);
                return false;
            }
        });
    }
}
