package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BNq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208151BNq extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public final C2208161BNr a = new InterfaceC2208141BNp() { // from class: X.1BNr
        @Override // X.InterfaceC2208141BNp
        public final boolean hasNext() {
            return false;
        }

        @Override // X.InterfaceC2208141BNp
        public final Observable<Aweme> next() {
            Observable<Aweme> observableError = Observable.error(new IllegalStateException());
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
    };
}
