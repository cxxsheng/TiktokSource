package X;

import Y.AOSubscribeS363S0200000_14;
import Y.AOSubscribeS3S3100000_14;
import com.bytedance.android.ec.window.base.db.WindowDatabase;
import io.reactivex.Observable;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nqr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C610860Nqr {
    public static final C610860Nqr LIZ = new C610860Nqr();

    public static Observable LIZ(C619770OCm item) {
        Intrinsics.checkNotNullParameter(item, "item");
        WindowDatabase windowDatabaseLIZ = C614570Nwq.LIZ.LIZ();
        if (windowDatabaseLIZ != null) {
            Observable observableCreate = Observable.create(new AOSubscribeS363S0200000_14(windowDatabaseLIZ, item, 0));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            return observableCreate;
        }
        Observable observableJust = Observable.just(-1L);
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        return observableJust;
    }

    public static Observable LIZJ(C619770OCm item) {
        Intrinsics.checkNotNullParameter(item, "item");
        WindowDatabase windowDatabaseLIZ = C614570Nwq.LIZ.LIZ();
        if (windowDatabaseLIZ != null) {
            Observable observableCreate = Observable.create(new AOSubscribeS363S0200000_14(windowDatabaseLIZ, item, 1));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            return observableCreate;
        }
        Observable observableJust = Observable.just(-1);
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        return observableJust;
    }

    public static Observable LIZIZ(String componentName, String userId, String time) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(time, "time");
        WindowDatabase windowDatabaseLIZ = C614570Nwq.LIZ.LIZ();
        if (windowDatabaseLIZ != null) {
            Observable observableCreate = Observable.create(new AOSubscribeS3S3100000_14(windowDatabaseLIZ, componentName, userId, time, 0));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            return observableCreate;
        }
        Observable observableJust = Observable.just(CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        return observableJust;
    }
}
