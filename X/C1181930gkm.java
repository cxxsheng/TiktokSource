package X;

import Y.AConsumerS113S0100000_26;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.repo.IMallSearchAPi;
import com.ss.android.ugc.aweme.search.common.repo.SearchRepo;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gkm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1181930gkm extends C1183440gnD implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int c = 0;
    public Disposable b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onFragmentDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onFragmentDestroy() {
        clearDisposable();
    }

    public C1181930gkm() {
        super(0);
    }

    @Override // X.C1183440gnD
    public final void clearDisposable() {
        Disposable disposable = this.b;
        if (disposable != null && !disposable.isDisposed()) {
            Disposable disposable2 = this.b;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.b = null;
        }
    }

    public final void Yk1(ECSearchParam eCSearchParam, Function1 callback) {
        String enterFrom;
        String enterFrom2;
        Observable<C1181960gkp> observableError;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Map<String, C1181970gkq> map = C1181950gko.LIZ;
        if (eCSearchParam == null || (enterFrom = eCSearchParam.getEnterFrom()) == null) {
            enterFrom = "";
        }
        Object obj = ((LinkedHashMap) map).get(enterFrom);
        if (obj != null) {
            callback.invoke(obj);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", "a1128.b4421");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestEcomTool enterFrom = ");
        if (eCSearchParam != null) {
            enterFrom2 = eCSearchParam.getEnterFrom();
        } else {
            enterFrom2 = null;
        }
        sb.append(enterFrom2);
        Logger.d("EcomToolDebug", StringBuilderCache.release(sb));
        IMallSearchAPi iMallSearchAPi = SearchRepo.LIZLLL;
        if (iMallSearchAPi == null || (observableError = iMallSearchAPi.searchEcomToolObservable(linkedHashMap)) == null) {
            observableError = Observable.error(new Throwable("network error"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        }
        this.b = RxExtKt.LIZ(observableError).subscribe(new AConsumerS113S0100000_26(new ALambdaS499S0200000_26(eCSearchParam, (ECSearchParam) callback, (Function1<? super C1181970gkq, Unit>) 77), 33), new AConsumerS113S0100000_26(AFLambdaS383S0000000_25.get$arr$(521), 33));
    }
}
