package X;

import Y.ACallableS106S0200000_8;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EnU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379450EnU {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("table_load, ");
        sb.append(str);
        C379350EnK.LIZIZ(StringBuilderCache.release(sb));
    }

    public static Observable LIZ(UCTable uCTable) {
        InterfaceC379550Ene<?, ?> storage = uCTable.getStorage();
        InterfaceC379560Enf<M> interfaceC379560EnfLJFF = storage.LJFF();
        if (uCTable.getConfig().LIZ && uCTable.hasSync()) {
            if (interfaceC379560EnfLJFF.isLoaded()) {
                Observable observableJust = Observable.just(Boolean.TRUE);
                Intrinsics.checkNotNull(observableJust);
                return observableJust;
            }
            Observable observableSubscribeOn = Observable.fromCallable(new ACallableS106S0200000_8(storage, interfaceC379560EnfLJFF, 8)).subscribeOn(Schedulers.io());
            Intrinsics.checkNotNull(observableSubscribeOn);
            return observableSubscribeOn;
        }
        Observable observableJust2 = Observable.just(Boolean.FALSE);
        Intrinsics.checkNotNull(observableJust2);
        return observableJust2;
    }
}
