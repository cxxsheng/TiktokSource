package X;

import com.ss.android.ugc.aweme.feed.cache.goldhouse.DataManager;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G4M, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G4M<T> implements ObservableOnSubscribe {
    public static final C0G4M<T> LIZ = new C0G4M<>();

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Unit> it) {
        Intrinsics.checkNotNullParameter(it, "it");
        DataManager dataManager = DataManager.LIZ;
        DataManager.LJFF = 0;
        DataManager.LJFF(false, true);
        it.onNext(Unit.INSTANCE);
    }
}
