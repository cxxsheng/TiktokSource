package X;

import Y.AConsumerS95S0100000_7;
import androidx.lifecycle.Observer;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.feed.cardlist.framework.api.InflowCardListApi;
import com.bytedance.android.shopping.feed.cardlist.framework.model.InflowCardListResponse;
import com.bytedance.android.shopping.feed.cardlist.framework.model.InflowListItem;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DOi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C342570DOi implements InterfaceC342610DOm {
    public final InflowCardListResponse a;
    public final Map<String, String> b;
    public final InterfaceC342590DOk c;
    public final C342580DOj d;
    public int e;
    public int f;
    public boolean g;
    public int h;
    public List<? extends Object> i;
    public Disposable j;
    public Observer<List<Object>> k;
    public boolean l;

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
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final boolean LJFF() {
        List<InflowListItem> items;
        List listFilterNotNull;
        InflowCardListResponse inflowCardListResponse = this.a;
        if (inflowCardListResponse == null || (items = inflowCardListResponse.getItems()) == null || (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(items)) == null || !(!listFilterNotNull.isEmpty())) {
            return false;
        }
        return true;
    }

    public final Observable<InflowCardListResponse> LIZLLL() {
        String str;
        Observable<InflowCardListResponse> observableSubscribeOn;
        InflowCardListApi.LIZ.getClass();
        InflowCardListApi inflowCardListApi = C342510DOc.LIZIZ;
        if (inflowCardListApi == null) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(this.f);
        Integer numValueOf2 = Integer.valueOf(this.e);
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(this.d.LIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        if (ECAppInfoService.INSTANCE.isSaas()) {
            str = "7386";
        } else {
            str = null;
        }
        Observable<InflowCardListResponse> observableFetchContentCardRecommendData = inflowCardListApi.fetchContentCardRecommendData(numValueOf, numValueOf2, strJoinToString$default, 39600, str, this.b);
        if (observableFetchContentCardRecommendData == null || (observableSubscribeOn = observableFetchContentCardRecommendData.subscribeOn(Schedulers.io())) == null) {
            return null;
        }
        return observableSubscribeOn.observeOn(AndroidSchedulers.mainThread());
    }

    @Override // X.InterfaceC342610DOm
    public final void LIZIZ(C0DP1 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.k = observer;
        observer.onChanged(this.i);
    }

    @Override // X.InterfaceC342610DOm
    public final void LIZJ(boolean z) {
        if (this.g) {
            return;
        }
        this.g = true;
        Disposable disposableSubscribe = null;
        if (z) {
            if (!this.l) {
                return;
            }
            this.c.onLoadingMore();
            Observable<InflowCardListResponse> observableLIZLLL = LIZLLL();
            if (observableLIZLLL != null) {
                disposableSubscribe = observableLIZLLL.subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 333), 59), new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 334), 59));
            }
            this.j = disposableSubscribe;
            return;
        }
        if (LJFF()) {
            LJ(this.a, new ALambdaS838S0100000_7(this, 554));
            return;
        }
        this.c.LIZ();
        Observable<InflowCardListResponse> observableLIZLLL2 = LIZLLL();
        if (observableLIZLLL2 != null) {
            disposableSubscribe = observableLIZLLL2.subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 335), 59), new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 336), 59));
        }
        this.j = disposableSubscribe;
    }

    public final void LJ(InflowCardListResponse inflowCardListResponse, Function0<Unit> function0) {
        List<InflowListItem> items;
        List<InflowListItem> listFilterNotNull;
        Integer numLIZ;
        this.g = false;
        if (inflowCardListResponse != null && (items = inflowCardListResponse.getItems()) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(items)) != null && !listFilterNotNull.isEmpty()) {
            C342520DOd cursor = inflowCardListResponse.getCursor();
            if (cursor != null && (numLIZ = cursor.LIZ()) != null) {
                this.e = numLIZ.intValue();
            }
            this.f++;
            this.d.LIZ(listFilterNotNull);
            Iterator<T> it = listFilterNotNull.iterator();
            while (it.hasNext()) {
                Map<String, Object> map = ((InflowListItem) it.next()).LJ;
                int i = this.h;
                this.h = i + 1;
                map.put("display_rank", Integer.valueOf(i));
            }
            this.c.onLoadSuccess();
            List<? extends Object> listPlus = CollectionsKt___CollectionsKt.plus((Collection) this.i, (Iterable) listFilterNotNull);
            this.i = listPlus;
            Observer<List<Object>> observer = this.k;
            if (observer != null) {
                observer.onChanged(listPlus);
                return;
            }
            return;
        }
        function0.invoke();
    }

    public C342570DOi(C342740DOz host, InflowCardListResponse inflowCardListResponse, Map map, InterfaceC342590DOk loadListener) {
        int iIntValue;
        int i;
        C342520DOd cursor;
        Integer numLIZ;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(loadListener, "loadListener");
        this.a = inflowCardListResponse;
        this.b = map;
        this.c = loadListener;
        this.d = new C342580DOj();
        if (LJFF() && inflowCardListResponse != null && (cursor = inflowCardListResponse.getCursor()) != null && (numLIZ = cursor.LIZ()) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        this.e = iIntValue;
        if (LJFF()) {
            i = 2;
        } else {
            i = 1;
        }
        this.f = i;
        this.h = 1;
        this.i = new ArrayList();
        this.l = true;
    }
}
