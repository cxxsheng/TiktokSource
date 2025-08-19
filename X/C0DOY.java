package X;

import Y.AConsumerS95S0100000_7;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.feed.cardlist.framework.api.InflowCardListApi;
import com.bytedance.android.shopping.feed.cardlist.framework.model.InflowCardListResponse;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS78S0110000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DOY, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DOY implements InterfaceC342610DOm {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f1513m = 0;
    public final InterfaceC1392405Qh a;
    public final C0DE8 b;
    public final String c;
    public Observer<List<Object>> d;
    public int e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public final Lazy j;
    public Disposable k;
    public List<? extends Object> l;

    @Override // X.C0DOW
    public final void onInit() {
    }

    @Override // X.C0DOW
    public final void onLoad() {
    }

    @Override // X.C0DOW
    public final void onUnload() {
    }

    @Override // X.C0DOW
    public final void onDestroy() {
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
        this.k = null;
    }

    @Override // X.InterfaceC342610DOm
    public final void LIZIZ(C0DP1 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.d = observer;
        observer.onChanged(this.l);
    }

    @Override // X.InterfaceC342610DOm
    public final void LIZJ(boolean z) {
        ProductFeedViewModel productFeedViewModel;
        MutableLiveData<AnchorV3Param> mutableLiveData;
        AnchorV3Param value;
        String strOptString;
        Observable<InflowCardListResponse> observableFetchRecommendData;
        Observable<InflowCardListResponse> observableSubscribeOn;
        Observable<InflowCardListResponse> observableObserveOn;
        ProductFeedViewModel productFeedViewModel2;
        MutableLiveData<AnchorV3Param> mutableLiveData2;
        AnchorV3Param value2;
        String entranceInfo;
        JSONObject jSONObjectOrNull;
        if (this.h) {
            return;
        }
        if (!z) {
            this.a.u7(false);
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(((C342580DOj) this.j.getValue()).LIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        C0DE8 c0de8 = this.b;
        Disposable disposableSubscribe = null;
        if (c0de8 != null && (productFeedViewModel = c0de8.LJIJ) != null && (mutableLiveData = productFeedViewModel.c) != null && (value = mutableLiveData.getValue()) != null) {
            String productId = value.getProductId();
            String str = "";
            if (productId == null) {
                productId = "";
            }
            int i = this.f;
            this.f = i + 1;
            String strLJ = C0DAK.LJ(value.getRequestParam().getMetaParam());
            if (strLJ != null) {
                str = strLJ;
            }
            C0D2M c0d2m = new C0D2M(productId, Integer.valueOf(i), "product_flow_page", String.valueOf(this.e), strJoinToString$default, value.getAuthorId(), str, value.getVideoId());
            C0DE8 c0de82 = this.b;
            if (c0de82 != null && (productFeedViewModel2 = c0de82.LJIJ) != null && (mutableLiveData2 = productFeedViewModel2.c) != null && (value2 = mutableLiveData2.getValue()) != null && (entranceInfo = value2.getEntranceInfo()) != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo)) != null) {
                strOptString = jSONObjectOrNull.optString("ecom_scene_id");
            } else {
                strOptString = null;
            }
            this.h = true;
            InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(this.c);
            if (interfaceC338530D8u != null) {
                interfaceC338530D8u.LIZ("request_start");
            }
            InflowCardListApi.LIZ.getClass();
            InflowCardListApi inflowCardListApi = C342510DOc.LIZIZ;
            if (inflowCardListApi != null && (observableFetchRecommendData = inflowCardListApi.fetchRecommendData(c0d2m, strOptString, "immersive_product_flow_page", null)) != null && (observableSubscribeOn = observableFetchRecommendData.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                disposableSubscribe = observableObserveOn.subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS78S0110000_7(this, z, 3), 58), new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 325), 58));
            }
            this.k = disposableSubscribe;
        }
    }

    public C0DOY(C342740DOz host, C0DE8 c0de8, String monitorName) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(monitorName, "monitorName");
        this.a = host;
        this.b = c0de8;
        this.c = monitorName;
        this.f = 1;
        this.i = true;
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(370));
        ArrayList arrayList = new ArrayList();
        if (c0de8 != null) {
            arrayList.add(c0de8);
        }
        arrayList.add(new C339860DDx(true));
        this.l = arrayList;
    }
}
