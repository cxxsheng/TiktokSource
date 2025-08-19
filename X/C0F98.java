package X;

import Y.AObjectS0S1200100_8;
import Y.AObjectS299S0100000_8;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.CommonSubscribeRequestApi$subscribeManageDetail$$inlined$kmpNetworkGet$default$1;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.CommonSubscribeManager;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.SubScribeManagerDetailPageEnterParam;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.BaseResponse;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.PermissionControl;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.ServiceAccount;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.Subcategory;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubcategorySubscribeInfo;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeChannel;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeManageDetailResponse;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeSetRequest;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeStatus;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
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

/* renamed from: X.0F98, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F98 extends C388510F5a {
    public final SubScribeManagerDetailPageEnterParam b;
    public final String c;
    public final MutableStateFlow<ServiceAccount> d;
    public final MutableStateFlow<ServiceAccount> e;
    public final MutableStateFlow<ServiceAccount> f;
    public final StateFlow<ServiceAccount> g;
    public final Map<String, C388660F5p> h;
    public final ParcelableSnapshotMutableState i;
    public final ParcelableSnapshotMutableState j;
    public final ParcelableSnapshotMutableState k;
    public final ParcelableSnapshotMutableState l;

    /* renamed from: m, reason: collision with root package name */
    public final String f1538m;
    public final String n;
    public Deferred o;
    public int p;
    public boolean q;

    public final void dl1() {
        this.i.setValue(Boolean.FALSE);
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [X.0F9N] */
    @Override // X.C388510F5a
    public final void Yk1() {
        super.Yk1();
        if (!CommonSubscribeManager.LIZIZ(false)) {
            CoroutineScope coroutineScope = C0F81.LIZ;
            C0F81.LIZ(this.c, "onInterceptRoute enableService: false", false);
        } else {
            SubScribeManagerDetailPageEnterParam subScribeManagerDetailPageEnterParam = this.b;
            if (subScribeManagerDetailPageEnterParam.LIZIZ != null && subScribeManagerDetailPageEnterParam.LIZJ != null) {
                if (!C971180bGr.LIZIZ.hasLogin()) {
                    CoroutineScope coroutineScope2 = C0F81.LIZ;
                    C0F81.LIZ(this.c, "onInterceptRoute isLogin: false", false);
                    C921103c6.LIZIZ.back();
                    C971150bGo.LIZIZ.LJ(new C971080bGh(), new InterfaceC971240bGx() { // from class: X.0F8x
                        @Override // X.InterfaceC971240bGx
                        public final void onResult(boolean z) {
                            C389490F8u.LIZ(this.LIZ.b);
                        }
                    });
                } else {
                    SubScribeManagerDetailPageEnterParam subScribeManagerDetailPageEnterParam2 = this.b;
                    ServiceAccount serviceAccount = subScribeManagerDetailPageEnterParam2.LIZ;
                    if (serviceAccount != null) {
                        bl1(serviceAccount);
                        return;
                    }
                    String str = subScribeManagerDetailPageEnterParam2.LIZJ;
                    if (str == null) {
                        dl1();
                        return;
                    }
                    Lazy lazy = C0F9T.LIZ;
                    ?? r10 = new InterfaceC389700F9p<SubscribeManageDetailResponse>() { // from class: X.0F9N
                        @Override // X.InterfaceC389700F9p
                        public final void onFailure(Throwable th) {
                            this.LIZ.dl1();
                        }

                        @Override // X.InterfaceC389700F9p
                        public final void onSuccess(SubscribeManageDetailResponse subscribeManageDetailResponse) {
                            ServiceAccount serviceAccount2;
                            SubscribeManageDetailResponse subscribeManageDetailResponse2 = subscribeManageDetailResponse;
                            if (subscribeManageDetailResponse2 != null && (serviceAccount2 = subscribeManageDetailResponse2.LIZLLL) != null) {
                                this.LIZ.bl1(serviceAccount2);
                            } else {
                                this.LIZ.dl1();
                            }
                        }
                    };
                    Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    long jLIZIZ = C1F8P.LIZ().LIZIZ();
                    C0F9U c0f9u = (C0F9U) C0F9T.LIZ.getValue();
                    AObjectS0S1200100_8 aObjectS0S1200100_8 = new AObjectS0S1200100_8(jLIZIZ, (C0F9N) r10, str, booleanRef, 5);
                    AObjectS0S1200100_8 aObjectS0S1200100_82 = new AObjectS0S1200100_8(jLIZIZ, (C0F9N) r10, str, booleanRef, 0);
                    c0f9u.getClass();
                    HashMap map = new HashMap();
                    map.put("service_account_id", str);
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) c0f9u.LIZ.getValue(), null, null, new CommonSubscribeRequestApi$subscribeManageDetail$$inlined$kmpNetworkGet$default$1(map, "https://aweme.snssdk.com/aweme/v1/common/subscribe/manage/detail/", objectRef, null, aObjectS0S1200100_8, aObjectS0S1200100_82, null), 3, null);
                    deferredAsync$default.invokeOnCompletion(new AObjectS299S0100000_8(objectRef, 14));
                    this.o = deferredAsync$default;
                    return;
                }
            } else {
                CoroutineScope coroutineScope3 = C0F81.LIZ;
                C0F81.LIZ(this.c, "onInterceptRoute isDataAvailable: false", false);
            }
        }
        dl1();
    }

    public final void gl1() {
        ServiceAccount value;
        PermissionControl permissionControl;
        Subcategory next;
        SubscribeChannel next2;
        if (this.p > 0 || !this.q || (value = this.f.getValue()) == null) {
            return;
        }
        ServiceAccount value2 = this.d.getValue();
        if (value2 != null) {
            value.LIZ = value2.LIZ;
            value.LIZIZ = value2.LIZIZ;
            value.LIZJ = value2.LIZJ;
            ArrayList<Subcategory> arrayList = value2.LIZLLL;
            if (arrayList != null) {
                Iterator<Subcategory> it = arrayList.iterator();
                while (it.hasNext()) {
                    Subcategory next3 = it.next();
                    ArrayList<Subcategory> arrayList2 = value.LIZLLL;
                    if (arrayList2 != null) {
                        Iterator<Subcategory> it2 = arrayList2.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                if (Intrinsics.areEqual(next.LIZ, next3.LIZ)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        Subcategory subcategory = next;
                        if (subcategory != null && next3 != null) {
                            subcategory.LIZ = next3.LIZ;
                            subcategory.LIZIZ = next3.LIZIZ;
                            subcategory.LIZJ = next3.LIZJ;
                            subcategory.LIZLLL = next3.LIZLLL;
                            subcategory.LJ = next3.LJ;
                            ArrayList<SubscribeChannel> arrayList3 = next3.LJFF;
                            if (arrayList3 != null) {
                                Iterator<SubscribeChannel> it3 = arrayList3.iterator();
                                while (it3.hasNext()) {
                                    SubscribeChannel next4 = it3.next();
                                    ArrayList<SubscribeChannel> arrayList4 = subcategory.LJFF;
                                    if (arrayList4 != null) {
                                        Iterator<SubscribeChannel> it4 = arrayList4.iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                next2 = it4.next();
                                                if (Intrinsics.areEqual(next2.LIZ, next4.LIZ)) {
                                                    break;
                                                }
                                            } else {
                                                next2 = null;
                                                break;
                                            }
                                        }
                                        SubscribeChannel subscribeChannel = next2;
                                        if (subscribeChannel != null && next4 != null) {
                                            subscribeChannel.LIZ = next4.LIZ;
                                            subscribeChannel.LIZIZ = next4.LIZIZ;
                                            subscribeChannel.LIZJ = next4.LIZJ;
                                            subscribeChannel.LIZLLL = next4.LIZLLL;
                                            subscribeChannel.LJ = next4.LJ;
                                        }
                                    }
                                }
                            }
                            subcategory.LJI = next3.LJI;
                            subcategory.LJII = next3.LJII;
                            subcategory.LJIIIIZZ = next3.LJIIIIZZ;
                            subcategory.LJIIIZ = next3.LJIIIZ;
                            subcategory.LJIIJ = next3.LJIIJ;
                        }
                    }
                }
            }
            PermissionControl permissionControl2 = value.LJ;
            if (permissionControl2 != null && (permissionControl = value2.LJ) != null) {
                permissionControl2.LIZ = permissionControl.LIZ;
                permissionControl2.LIZIZ = permissionControl.LIZIZ;
                permissionControl2.LIZJ = permissionControl.LIZJ;
                permissionControl2.LIZLLL = permissionControl.LIZLLL;
                permissionControl2.LJ = permissionControl.LJ;
                permissionControl2.LJFF = permissionControl.LJFF;
            }
            value.LJFF = value2.LJFF;
            value.LJI = value2.LJI;
            value.LJII = value2.LJII;
            value.LJIIIIZZ = value2.LJIIIIZZ;
        }
        this.k.setValue(Boolean.valueOf(C389380F8j.LJ(value)));
        this.l.setValue(Boolean.valueOf(C389380F8j.LJIIIIZZ(value)));
        ArrayList<Subcategory> arrayList5 = value.LIZLLL;
        if (arrayList5 != null) {
            Iterator<Subcategory> it5 = arrayList5.iterator();
            while (it5.hasNext()) {
                Subcategory next5 = it5.next();
                C388660F5p c388660F5p = (C388660F5p) ((LinkedHashMap) this.h).get(next5.LIZ);
                if (c388660F5p != null) {
                    c388660F5p.LIZ.setValue(Zk1(next5));
                    c388660F5p.LIZIZ.setValue(Boolean.valueOf(el1(next5)));
                }
                hl1(next5);
            }
        }
    }

    @Override // X.C388510F5a, androidx.lifecycle.ViewModel
    public final void onCleared() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Subcategory subcategory;
        SubscribeChannel subscribeChannel;
        Object obj5;
        Object obj6;
        ArrayList<SubscribeChannel> arrayList;
        SubscribeChannel next;
        Subcategory next2;
        super.onCleared();
        Deferred deferred = this.o;
        Subcategory subcategory2 = null;
        if (deferred != null) {
            Job.DefaultImpls.cancel$default((Job) deferred, (CancellationException) null, 1, (Object) null);
        }
        ServiceAccount value = this.e.getValue();
        ServiceAccount value2 = this.f.getValue();
        if (value != null && value2 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str = this.f1538m;
            if (C389380F8j.LJ(value2)) {
                obj = "confirm";
            } else {
                obj = "cancel";
            }
            linkedHashMap.put(str, obj);
            String str2 = this.n;
            if (C389380F8j.LJIIIIZZ(value2)) {
                obj2 = "confirm";
            } else {
                obj2 = "cancel";
            }
            linkedHashMap.put(str2, obj2);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            String str3 = this.f1538m;
            if (C389380F8j.LJ(value2) == C389380F8j.LJ(value)) {
                obj3 = "hold";
            } else {
                obj3 = "change";
            }
            linkedHashMap2.put(str3, obj3);
            String str4 = this.n;
            if (C389380F8j.LJIIIIZZ(value2) == C389380F8j.LJIIIIZZ(value)) {
                obj4 = "hold";
            } else {
                obj4 = "change";
            }
            linkedHashMap2.put(str4, obj4);
            ArrayList<Subcategory> arrayList2 = value2.LIZLLL;
            if (arrayList2 != null) {
                Iterator<Subcategory> it = arrayList2.iterator();
                while (it.hasNext()) {
                    Subcategory next3 = it.next();
                    ArrayList<Subcategory> arrayList3 = value.LIZLLL;
                    if (arrayList3 != null) {
                        Iterator<Subcategory> it2 = arrayList3.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next2 = it2.next();
                                if (Intrinsics.areEqual(next2.LIZ, next3.LIZ)) {
                                    break;
                                }
                            } else {
                                next2 = subcategory2;
                                break;
                            }
                        }
                        subcategory = next2;
                    } else {
                        subcategory = subcategory2;
                    }
                    ArrayList<SubscribeChannel> arrayList4 = next3.LJFF;
                    if (arrayList4 != null) {
                        Iterator<SubscribeChannel> it3 = arrayList4.iterator();
                        while (it3.hasNext()) {
                            SubscribeChannel next4 = it3.next();
                            if (subcategory != null && (arrayList = subcategory.LJFF) != null) {
                                Iterator<SubscribeChannel> it4 = arrayList.iterator();
                                while (true) {
                                    if (it4.hasNext()) {
                                        next = it4.next();
                                        if (Intrinsics.areEqual(next.LIZ, next4.LIZ)) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                subscribeChannel = next;
                            } else {
                                subscribeChannel = null;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(next3.LIZ);
                            sb.append('_');
                            sb.append(next4.LIZ);
                            String strRelease = StringBuilderCache.release(sb);
                            if (C389380F8j.LJI(next4)) {
                                obj5 = "confirm";
                            } else {
                                obj5 = "cancel";
                            }
                            linkedHashMap.put(strRelease, obj5);
                            if (C389380F8j.LJI(next4) == C389380F8j.LJI(subscribeChannel)) {
                                obj6 = "hold";
                            } else {
                                obj6 = "change";
                            }
                            linkedHashMap2.put(strRelease, obj6);
                        }
                    }
                    subcategory2 = null;
                }
            }
            String str5 = this.b.LIZIZ;
            String str6 = value2.LIZ;
            String str7 = value2.LIZIZ;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            C389380F8j.LIZIZ("notice_id", str6, linkedHashMap3);
            C389380F8j.LIZIZ("notice_name", str7, linkedHashMap3);
            C389380F8j.LIZIZ("enter_from", str5, linkedHashMap3);
            C389380F8j.LIZJ("click_target_status", linkedHashMap3, linkedHashMap);
            C389380F8j.LIZJ("is_click_target_change", linkedHashMap3, linkedHashMap2);
            C384760Ew3.LIZIZ.onEvent("notice_msg_setting_click", linkedHashMap3);
        }
    }

    public static String Zk1(Subcategory subcategory) {
        Intrinsics.checkNotNullParameter(subcategory, "subcategory");
        if (C389380F8j.LJFF(subcategory)) {
            return "接收";
        }
        return "不接收";
    }

    public static boolean el1(Subcategory subcategory) {
        ArrayList<SubscribeChannel> arrayList = subcategory.LJFF;
        if (arrayList == null || arrayList.size() <= 1 || !C389380F8j.LJFF(subcategory)) {
            return false;
        }
        return true;
    }

    public final void fl1(final SubscribeSetRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (this.p <= 0) {
            this.p = 0;
            this.q = false;
        }
        this.p++;
        C0F9T.LIZ(request, new InterfaceC389700F9p<BaseResponse>() { // from class: X.0F9C
            @Override // X.InterfaceC389700F9p
            public final void onFailure(Throwable th) {
                C0F98 c0f98 = this.LIZ;
                c0f98.p--;
                c0f98.q = true;
                c0f98.gl1();
                C2219741BnV.LIZJ(new C784560UjL("网络错误，请重试", 30));
            }

            @Override // X.InterfaceC389700F9p
            public final void onSuccess(BaseResponse baseResponse) {
                Subcategory next;
                ArrayList<SubscribeChannel> arrayList;
                BaseResponse baseResponse2 = baseResponse;
                C0F98 c0f98 = this.LIZ;
                c0f98.p--;
                if (baseResponse2 != null && baseResponse2.LIZ == 0) {
                    SubscribeSetRequest subscribeSetRequest = request;
                    ServiceAccount value = c0f98.d.getValue();
                    if (value != null && Intrinsics.areEqual(subscribeSetRequest.LIZ, value.LIZ)) {
                        Integer num = subscribeSetRequest.LIZIZ;
                        if (num != null) {
                            int iIntValue = num.intValue();
                            PermissionControl permissionControl = value.LJ;
                            if (permissionControl != null) {
                                permissionControl.LJ = iIntValue;
                            }
                        }
                        Integer num2 = subscribeSetRequest.LIZJ;
                        if (num2 != null) {
                            int iIntValue2 = num2.intValue();
                            PermissionControl permissionControl2 = value.LJ;
                            if (permissionControl2 != null) {
                                permissionControl2.LJFF = iIntValue2;
                            }
                        }
                        List<SubcategorySubscribeInfo> list = subscribeSetRequest.LIZLLL;
                        if (list != null) {
                            for (SubcategorySubscribeInfo subcategorySubscribeInfo : list) {
                                ArrayList<Subcategory> arrayList2 = value.LIZLLL;
                                SubscribeChannel subscribeChannel = null;
                                if (arrayList2 != null) {
                                    Iterator<Subcategory> it = arrayList2.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            next = it.next();
                                            if (Intrinsics.areEqual(subcategorySubscribeInfo.LIZ, next.LIZ)) {
                                                break;
                                            }
                                        } else {
                                            next = null;
                                            break;
                                        }
                                    }
                                    Subcategory subcategory = next;
                                    if (subcategory != null && (arrayList = subcategory.LJFF) != null) {
                                        Iterator<SubscribeChannel> it2 = arrayList.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                break;
                                            }
                                            SubscribeChannel next2 = it2.next();
                                            if (Intrinsics.areEqual(subcategorySubscribeInfo.LIZJ, next2.LIZ)) {
                                                subscribeChannel = next2;
                                                break;
                                            }
                                        }
                                        SubscribeChannel subscribeChannel2 = subscribeChannel;
                                        if (subscribeChannel2 != null) {
                                            subscribeChannel2.LIZLLL = subcategorySubscribeInfo.LIZLLL;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    c0f98.gl1();
                    return;
                }
                c0f98.q = true;
                c0f98.gl1();
                C2219741BnV.LIZJ(new C784560UjL("网络错误，请重试", 30));
            }
        });
    }

    public C0F98(SubScribeManagerDetailPageEnterParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.b = param;
        this.c = "CommonSubscribeManageDetailViewModel";
        this.d = StateFlowKt.MutableStateFlow(null);
        this.e = StateFlowKt.MutableStateFlow(null);
        MutableStateFlow<ServiceAccount> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.f = MutableStateFlow;
        this.g = FlowKt.asStateFlow(MutableStateFlow);
        this.h = new LinkedHashMap();
        Boolean bool = Boolean.TRUE;
        C388910F6o.LJIILIIL();
        this.i = C388910F6o.LJ(bool, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.j = C388910F6o.LJ(bool, C385960Exz.LIZ);
        Boolean bool2 = Boolean.FALSE;
        C388910F6o.LJIILIIL();
        this.k = C388910F6o.LJ(bool2, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.l = C388910F6o.LJ(bool2, C385960Exz.LIZ);
        this.f1538m = "接收通知消息";
        this.n = "免打扰";
    }

    public final void cl1(C0F9L c0f9l) {
        ServiceAccount value = this.f.getValue();
        if (value == null) {
            return;
        }
        C388660F5p c388660F5p = (C388660F5p) ((LinkedHashMap) this.h).get(c0f9l.LIZ.LIZ);
        if (c388660F5p != null) {
            c388660F5p.LIZ.setValue(Zk1(c0f9l.LIZ));
            c388660F5p.LIZIZ.setValue(Boolean.valueOf(el1(c0f9l.LIZ)));
            hl1(c0f9l.LIZ);
        }
        fl1(new SubscribeSetRequest((Integer) null, (Integer) null, value.LIZ, c0f9l.LIZIZ, 6));
    }

    public final void bl1(ServiceAccount serviceAccount) {
        boolean z;
        boolean z2;
        Pair pair;
        this.f.setValue(serviceAccount);
        this.d.setValue(serviceAccount.clone());
        this.e.setValue(serviceAccount.clone());
        PermissionControl permissionControl = serviceAccount.LJ;
        if (permissionControl != null && permissionControl.LIZ) {
            z = true;
        } else {
            z = false;
        }
        this.j.setValue(Boolean.valueOf(z));
        this.k.setValue(Boolean.valueOf(C389380F8j.LJ(serviceAccount)));
        this.l.setValue(Boolean.valueOf(C389380F8j.LJIIIIZZ(serviceAccount)));
        ArrayList<Subcategory> arrayList = serviceAccount.LIZLLL;
        if (arrayList != null) {
            Iterator<Subcategory> it = arrayList.iterator();
            while (it.hasNext()) {
                Subcategory next = it.next();
                ArrayList<SubscribeChannel> arrayList2 = next.LJFF;
                if (arrayList2 != null && arrayList2.size() > 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Map<String, C388660F5p> map = this.h;
                String str = next.LIZ;
                String strZk1 = Zk1(next);
                C388910F6o.LJIILIIL();
                ParcelableSnapshotMutableState parcelableSnapshotMutableStateLJ = C388910F6o.LJ(strZk1, C385960Exz.LIZ);
                Boolean boolValueOf = Boolean.valueOf(el1(next));
                C388910F6o.LJIILIIL();
                ParcelableSnapshotMutableState parcelableSnapshotMutableStateLJ2 = C388910F6o.LJ(boolValueOf, C385960Exz.LIZ);
                if (z2) {
                    pair = new Pair(al1(next, 0), al1(next, 1));
                } else {
                    pair = null;
                }
                map.put(str, new C388660F5p(parcelableSnapshotMutableStateLJ, parcelableSnapshotMutableStateLJ2, pair));
                hl1(next);
            }
        }
        dl1();
    }

    public final void hl1(Subcategory subcategory) {
        Pair<C388670F5q, C388670F5q> pair;
        AnonymousClass0974<Boolean> anonymousClass0974;
        AnonymousClass0974<Boolean> anonymousClass09742;
        AnonymousClass0974<Boolean> anonymousClass09743;
        AnonymousClass0974<Boolean> anonymousClass09744;
        ArrayList<SubscribeChannel> arrayList = subcategory.LJFF;
        if (arrayList == null) {
            return;
        }
        C388660F5p c388660F5p = (C388660F5p) ((LinkedHashMap) this.h).get(subcategory.LIZ);
        if (c388660F5p != null && (pair = c388660F5p.LIZJ) != null) {
            C388670F5q first = pair.getFirst();
            C388670F5q second = pair.getSecond();
            if (first != null && (anonymousClass09744 = first.LIZJ) != null) {
                anonymousClass09744.setValue(Boolean.valueOf(C389380F8j.LJI((SubscribeChannel) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0))));
            }
            if (second != null && (anonymousClass09743 = second.LIZJ) != null) {
                anonymousClass09743.setValue(Boolean.valueOf(C389380F8j.LJI((SubscribeChannel) CollectionsKt___CollectionsKt.getOrNull(arrayList, 1))));
            }
            if (subcategory.LJ) {
                if (second != null && (anonymousClass09742 = second.LIZJ) != null && anonymousClass09742.getValue().booleanValue()) {
                    if (first != null) {
                        AnonymousClass0974<Boolean> anonymousClass09745 = first.LIZLLL;
                        if (anonymousClass09745 != null) {
                            anonymousClass09745.setValue(Boolean.FALSE);
                        }
                        AnonymousClass0974<Boolean> anonymousClass09746 = first.LIZJ;
                        if (anonymousClass09746 != null) {
                            anonymousClass09746.setValue(Boolean.TRUE);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (first == null || (anonymousClass0974 = first.LIZLLL) == null) {
                    return;
                }
                anonymousClass0974.setValue(Boolean.TRUE);
            }
        }
    }

    public final C388670F5q al1(final Subcategory subcategory, final int i) {
        SubscribeChannel subscribeChannel;
        ArrayList<SubscribeChannel> arrayList = subcategory.LJFF;
        if (arrayList != null && (subscribeChannel = (SubscribeChannel) CollectionsKt___CollectionsKt.getOrNull(arrayList, i)) != null) {
            String str = subscribeChannel.LIZJ;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = subscribeChannel.LIZIZ;
            if (str3 != null) {
                str2 = str3;
            }
            Boolean boolValueOf = Boolean.valueOf(C389380F8j.LJI(subscribeChannel));
            C388910F6o.LJIILIIL();
            ParcelableSnapshotMutableState parcelableSnapshotMutableStateLJ = C388910F6o.LJ(boolValueOf, C385960Exz.LIZ);
            Boolean bool = Boolean.TRUE;
            C388910F6o.LJIILIIL();
            return new C388670F5q(str, str2, parcelableSnapshotMutableStateLJ, C388910F6o.LJ(bool, C385960Exz.LIZ), new Function0() { // from class: X.0F9H
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    SubscribeStatus subscribeStatus;
                    SubscribeChannel subscribeChannel2;
                    C0F98 c0f98 = this.a;
                    Subcategory subcategory2 = subcategory;
                    int i2 = i;
                    c0f98.getClass();
                    ArrayList<SubscribeChannel> arrayList2 = subcategory2.LJFF;
                    if (arrayList2 != null) {
                        SubscribeChannel subscribeChannel3 = arrayList2.get(i2);
                        Intrinsics.checkNotNullExpressionValue(subscribeChannel3, "get(...)");
                        SubscribeChannel subscribeChannel4 = subscribeChannel3;
                        if (C389380F8j.LJI(subscribeChannel4)) {
                            subscribeStatus = SubscribeStatus.UN_SUB;
                        } else {
                            subscribeStatus = SubscribeStatus.SUB;
                        }
                        subscribeChannel4.LIZLLL = subscribeStatus.getValue();
                        if (subcategory2.LJ && i2 == 1 && C389380F8j.LJII(Integer.valueOf(subscribeStatus.getValue())) && (subscribeChannel2 = (SubscribeChannel) CollectionsKt___CollectionsKt.getOrNull(arrayList2, 0)) != null) {
                            subscribeChannel2.LIZLLL = subscribeStatus.getValue();
                        }
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(new SubcategorySubscribeInfo(subcategory2.LIZ, subcategory2.LIZIZ, subscribeChannel4.LIZ, subscribeChannel4.LIZLLL));
                        c0f98.cl1(new C0F9L(subcategory2, arrayList3));
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        return null;
    }
}
