package X;

import Y.AOSubscribeS10S2200000_14;
import Y.AOSubscribeS195S0300000_14;
import android.content.Context;
import androidx.room.Room;
import com.ss.android.ugc.aweme.search.common.db.ECSearchHistoryDatabase;
import io.reactivex.Observable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OBM, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OBM {
    public static final C0OBN LIZIZ = new C0OBN();
    public static volatile C0OBM LIZJ;
    public volatile ECSearchHistoryDatabase LIZ;

    public final Observable<Integer> LIZ(C0OBI history) {
        Intrinsics.checkNotNullParameter(history, "history");
        ECSearchHistoryDatabase eCSearchHistoryDatabase = this.LIZ;
        if (eCSearchHistoryDatabase != null) {
            Observable<Integer> observableCreate = Observable.create(new AOSubscribeS195S0300000_14(this, eCSearchHistoryDatabase, history, 4));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            return observableCreate;
        }
        Observable<Integer> observableJust = Observable.just(-1);
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        return observableJust;
    }

    public final synchronized void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.LIZ != null) {
            return;
        }
        this.LIZ = (ECSearchHistoryDatabase) Room.databaseBuilder(context, ECSearchHistoryDatabase.class, "ec_search").build();
    }

    public final Observable<List<C0OBI>> LIZJ(String userId, String sourceId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        ECSearchHistoryDatabase eCSearchHistoryDatabase = this.LIZ;
        if (eCSearchHistoryDatabase != null) {
            Observable<List<C0OBI>> observableCreate = Observable.create(new AOSubscribeS10S2200000_14(this, eCSearchHistoryDatabase, userId, sourceId, 2));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            return observableCreate;
        }
        Observable<List<C0OBI>> observableJust = Observable.just(CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        return observableJust;
    }
}
