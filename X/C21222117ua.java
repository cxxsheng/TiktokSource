package X;

import com.bytedance.revenue.platform.api.core.rx.BehaviorObservableImpl;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.subjects.BehaviorSubject;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17ua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21222117ua implements InterfaceC1651060sxR, C07VH {
    public final C21222317uc a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C21222117ua(C21222317uc giftExtraDataStore) {
        Intrinsics.checkNotNullParameter(giftExtraDataStore, "giftExtraDataStore");
        this.a = giftExtraDataStore;
    }

    @Override // X.InterfaceC1651060sxR
    public final Single<C1651080sxT> updateGiftExtraInfoById(List<Long> giftIds) {
        Intrinsics.checkNotNullParameter(giftIds, "giftIds");
        Single<C1651080sxT> singleCreate = Single.create(new SingleOnSubscribe<C1651080sxT>() { // from class: X.0sxU
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<C1651080sxT> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                emitter.onSuccess(new C1651080sxT());
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(source)");
        return singleCreate;
    }

    @Override // X.InterfaceC1651060sxR
    public final Observable<C1651100sxV> observeGiftExtraInfoById(long j, String str, String str2) {
        Map<Long, BehaviorSubject<C1651100sxV>> map = this.a.c;
        Long lValueOf = Long.valueOf(j);
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object objCreateDefault = linkedHashMap.get(lValueOf);
        if (objCreateDefault == null) {
            objCreateDefault = BehaviorSubject.createDefault(new C1651100sxV());
            Intrinsics.checkNotNullExpressionValue(objCreateDefault, "createDefault(value)");
            linkedHashMap.put(lValueOf, objCreateDefault);
        }
        return new BehaviorObservableImpl((Observable) objCreateDefault);
    }
}
