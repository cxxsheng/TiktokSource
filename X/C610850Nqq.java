package X;

import Y.AOSubscribeS363S0200000_14;
import com.bytedance.android.ec.window.base.db.WindowDatabase;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nqq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C610850Nqq {
    public static final C610850Nqq LIZ = new C610850Nqq();

    public static Observable LIZ(C610890Nqu item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (C606980Nkb.LIZ()) {
            item = new C610890Nqu(item.LIZ, "", item.LIZJ);
        }
        WindowDatabase windowDatabaseLIZ = C614570Nwq.LIZ.LIZ();
        if (windowDatabaseLIZ != null) {
            Observable observableCreate = Observable.create(new AOSubscribeS363S0200000_14(windowDatabaseLIZ, item, 5));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            return observableCreate;
        }
        Observable observableJust = Observable.just(-1L);
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        return observableJust;
    }
}
