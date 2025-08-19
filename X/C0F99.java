package X;

import Y.AObjectS0S0200100_8;
import Y.AObjectS299S0100000_8;
import Y.AObjectS490S0100000_8;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.ab.CommonSubscribeOptimizeConfig;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.CommonSubscribeRequestApi$subscribeManage$$inlined$kmpNetworkGet$default$1;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.CommonSubscribeChangeObserverManager;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.CommonSubscribeManager;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.SubScribeManagerPageEnterParam;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.SubscribeChannelType;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.ServiceAccount;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.Subcategory;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeChannel;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeManageResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* renamed from: X.0F99, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F99 extends C388510F5a {
    public final SubScribeManagerPageEnterParam b;
    public final String c;
    public final String d;
    public final ParcelableSnapshotMutableState e;
    public final MutableStateFlow<SubscribeManageResponse> f;
    public final StateFlow<SubscribeManageResponse> g;
    public final Map<String, AnonymousClass0974<String>> h;
    public final List<C388740F5x> i;
    public Deferred j;
    public final Lazy k;

    public final void cl1() {
        this.e.setValue(Boolean.FALSE);
    }

    @Override // X.C388510F5a, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Deferred deferred = this.j;
        if (deferred != null) {
            Job.DefaultImpls.cancel$default((Job) deferred, (CancellationException) null, 1, (Object) null);
        }
        CommonSubscribeChangeObserverManager commonSubscribeChangeObserverManager = CommonSubscribeChangeObserverManager.LIZ;
        C0F9D c0f9d = (C0F9D) this.k.getValue();
        commonSubscribeChangeObserverManager.getClass();
        CommonSubscribeChangeObserverManager.LIZJ(c0f9d);
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [X.0F9G] */
    @Override // X.C388510F5a
    public final void Yk1() {
        super.Yk1();
        if (CommonSubscribeManager.LIZIZ(false) && ((Boolean) C384800Ew7.LIZ.getValue()).booleanValue()) {
            if (this.b.LIZ != null) {
                if (!C971180bGr.LIZIZ.hasLogin()) {
                    CoroutineScope coroutineScope = C0F81.LIZ;
                    C0F81.LIZ(this.c, "onInterceptRoute isLogin: false", false);
                    C921103c6.LIZIZ.back();
                    C971150bGo.LIZIZ.LJ(new C971080bGh(), new InterfaceC971240bGx() { // from class: X.0F8w
                        @Override // X.InterfaceC971240bGx
                        public final void onResult(boolean z) {
                            C389490F8u.LIZIZ(this.LIZ.b.LIZ);
                        }
                    });
                } else {
                    Lazy lazy = C0F9T.LIZ;
                    ?? r10 = new InterfaceC389700F9p<SubscribeManageResponse>() { // from class: X.0F9G
                        @Override // X.InterfaceC389700F9p
                        public final void onFailure(Throwable th) {
                            this.LIZ.cl1();
                        }

                        @Override // X.InterfaceC389700F9p
                        public final void onSuccess(SubscribeManageResponse subscribeManageResponse) {
                            List<ServiceAccount> list;
                            List<ServiceAccount> list2;
                            SubscribeManageResponse subscribeManageResponse2 = subscribeManageResponse;
                            if (subscribeManageResponse2 == null || (((list = subscribeManageResponse2.LIZLLL) == null || list.isEmpty()) && ((list2 = subscribeManageResponse2.LJ) == null || list2.isEmpty()))) {
                                this.LIZ.cl1();
                                return;
                            }
                            C0F99 c0f99 = this.LIZ;
                            c0f99.f.setValue(subscribeManageResponse2);
                            List<ServiceAccount> list3 = subscribeManageResponse2.LIZLLL;
                            if (list3 != null) {
                                for (ServiceAccount serviceAccount : list3) {
                                    Map<String, AnonymousClass0974<String>> map = c0f99.h;
                                    String str = serviceAccount.LIZ;
                                    String strZk1 = C0F99.Zk1(serviceAccount);
                                    C388910F6o.LJIILIIL();
                                    map.put(str, C388910F6o.LJ(strZk1, C385960Exz.LIZ));
                                }
                            }
                            List<ServiceAccount> list4 = subscribeManageResponse2.LJ;
                            if (list4 != null) {
                                for (ServiceAccount serviceAccount2 : list4) {
                                    Map<String, AnonymousClass0974<String>> map2 = c0f99.h;
                                    String str2 = serviceAccount2.LIZ;
                                    String strZk12 = C0F99.Zk1(serviceAccount2);
                                    C388910F6o.LJIILIIL();
                                    map2.put(str2, C388910F6o.LJ(strZk12, C385960Exz.LIZ));
                                }
                            }
                            c0f99.bl1("平台通知消息", subscribeManageResponse2.LIZLLL);
                            c0f99.bl1("第三方通知消息", subscribeManageResponse2.LJ);
                            c0f99.cl1();
                        }
                    };
                    Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    long jLIZIZ = C1F8P.LIZ().LIZIZ();
                    C0F9U c0f9u = (C0F9U) C0F9T.LIZ.getValue();
                    AObjectS0S0200100_8 aObjectS0S0200100_8 = new AObjectS0S0200100_8(booleanRef, jLIZIZ, r10, 0);
                    AObjectS0S0200100_8 aObjectS0S0200100_82 = new AObjectS0S0200100_8(booleanRef, jLIZIZ, r10, 1);
                    c0f9u.getClass();
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) c0f9u.LIZ.getValue(), null, null, new CommonSubscribeRequestApi$subscribeManage$$inlined$kmpNetworkGet$default$1(null, "https://aweme.snssdk.com/aweme/v1/common/subscribe/manage/", objectRef, null, aObjectS0S0200100_8, aObjectS0S0200100_82, null), 3, null);
                    deferredAsync$default.invokeOnCompletion(new AObjectS299S0100000_8(objectRef, 14));
                    this.j = deferredAsync$default;
                    CommonSubscribeChangeObserverManager commonSubscribeChangeObserverManager = CommonSubscribeChangeObserverManager.LIZ;
                    C0F9D c0f9d = (C0F9D) this.k.getValue();
                    commonSubscribeChangeObserverManager.getClass();
                    CommonSubscribeChangeObserverManager.LIZ(c0f9d);
                    return;
                }
            } else {
                CoroutineScope coroutineScope2 = C0F81.LIZ;
                C0F81.LIZ(this.c, "onInterceptRoute isDataAvailable: false", false);
            }
        } else {
            CoroutineScope coroutineScope3 = C0F81.LIZ;
            C0F81.LIZ(this.c, "onInterceptRoute enableManagePage: false", false);
        }
        cl1();
    }

    public final String al1(ServiceAccount serviceAccount) {
        String str;
        Intrinsics.checkNotNullParameter(serviceAccount, "serviceAccount");
        AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) ((LinkedHashMap) this.h).get(serviceAccount.LIZ);
        if (anonymousClass0974 == null || (str = (String) anonymousClass0974.getValue()) == null) {
            return Zk1(serviceAccount);
        }
        return str;
    }

    public C0F99(SubScribeManagerPageEnterParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.b = param;
        this.c = "CommonSubscribeManageViewModel";
        this.d = "notice_manage_page";
        Boolean bool = Boolean.TRUE;
        C388910F6o.LJIILIIL();
        this.e = C388910F6o.LJ(bool, C385960Exz.LIZ);
        MutableStateFlow<SubscribeManageResponse> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.f = MutableStateFlow;
        this.g = FlowKt.asStateFlow(MutableStateFlow);
        this.h = new LinkedHashMap();
        this.i = new ArrayList();
        this.k = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 45));
    }

    public static String Zk1(ServiceAccount serviceAccount) {
        ArrayList<Subcategory> arrayList;
        SubscribeChannel subscribeChannel;
        if (C389380F8j.LJ(serviceAccount)) {
            if (((CommonSubscribeOptimizeConfig.Config) CommonSubscribeOptimizeConfig.LIZIZ.getValue()).LIZ && (arrayList = serviceAccount.LIZLLL) != null && !arrayList.isEmpty()) {
                Iterator<Subcategory> it = arrayList.iterator();
                while (it.hasNext()) {
                    Subcategory next = it.next();
                    ArrayList<SubscribeChannel> arrayList2 = next.LJFF;
                    if (arrayList2 != null && arrayList2.size() == 1) {
                        ArrayList<SubscribeChannel> arrayList3 = next.LJFF;
                        String str = null;
                        if (arrayList3 != null) {
                            subscribeChannel = (SubscribeChannel) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList3);
                            if (subscribeChannel != null) {
                                str = subscribeChannel.LIZ;
                            }
                        } else {
                            subscribeChannel = null;
                        }
                        if (!Intrinsics.areEqual(str, SubscribeChannelType.CARD.getValue()) || C389380F8j.LJI(subscribeChannel)) {
                        }
                    }
                }
                return "不接收";
            }
            ArrayList<Subcategory> arrayList4 = serviceAccount.LIZLLL;
            if (arrayList4 != null && !arrayList4.isEmpty()) {
                Iterator<Subcategory> it2 = arrayList4.iterator();
                while (it2.hasNext()) {
                    if (!C389380F8j.LJFF(it2.next())) {
                        return "部分接收";
                    }
                }
            }
            if (C389380F8j.LJIIIIZZ(serviceAccount)) {
                return "免打扰";
            }
            return "接收";
        }
        return "不接收";
    }

    public final void bl1(String str, List<ServiceAccount> list) {
        boolean z;
        boolean z2;
        if (list != null && !list.isEmpty()) {
            ((ArrayList) this.i).add(new C388740F5x(str, null, false, false, 30));
            int size = list.size();
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ServiceAccount serviceAccount = (ServiceAccount) obj;
                List<C388740F5x> list2 = this.i;
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i >= size - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ((ArrayList) list2).add(new C388740F5x(null, serviceAccount, z, z2, 17));
                i = i2;
            }
        }
    }
}
