package X;

import Y.AOSubscribeS3S3100000_14;
import com.bytedance.android.ec.store.db.StoreDatabase;
import io.reactivex.Observable;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NdE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C602410NdE {
    public static final C602410NdE LIZ = new C602410NdE();

    public static Observable LIZ(String userId, String secShopId, String date) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secShopId, "secShopId");
        Intrinsics.checkNotNullParameter(date, "date");
        StoreDatabase storeDatabaseLIZ = C614560Nwp.LIZ.LIZ();
        if (storeDatabaseLIZ != null) {
            Observable observableCreate = Observable.create(new AOSubscribeS3S3100000_14(storeDatabaseLIZ, userId, secShopId, date, 1));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            return observableCreate;
        }
        Observable observableJust = Observable.just(CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        return observableJust;
    }
}
