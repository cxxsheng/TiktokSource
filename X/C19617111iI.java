package X;

import Y.AConsumerS107S0100000_20;
import Y.AConsumerS191S0000000_39;
import com.bytedance.android.gamecp.business.api.GamePromoteApi;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS87S0201000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11iI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19617111iI {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, String[] path, CompositeDisposable compositeDisposable, C827200WQh listener, Function0 function0) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Observable<AbstractC19782212Lh<C2545009rR>> imageXToken = ((GamePromoteApi) C12CK.LIZ().LIZIZ(GamePromoteApi.class)).getImageXToken();
        AConsumerS191S0000000_39 aConsumerS191S0000000_39 = C19613911hm.LIZ;
        compositeDisposable.add(imageXToken.compose(new C1631580sS1()).doFinally(new Action() { // from class: X.11iJ
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS87S0201000_39(i, path, listener, 1), 4), new AConsumerS107S0100000_20((Function1) new ALambdaS923S0100000_39(function0, (Function0<Unit>) 285), 4)));
    }
}
