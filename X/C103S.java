package X;

import Y.AConsumerS125S0100000_38;
import com.ss.android.ugc.aweme.friends.model.FriendSearchHint;
import com.ss.android.ugc.aweme.relation.mate.MateDataServiceImpl;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.103S, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C103S implements C10YD {
    public static final C103S LIZ = new C103S();

    @Override // X.C10YD
    public final C382720Esl LIZ() {
        return C382650Ese.LIZ(new InterfaceC382750Eso<C103Q, C103O>() { // from class: X.103P
            @Override // X.InterfaceC382750Eso
            public final String getDataTag() {
                return "mate_state";
            }

            @Override // X.InterfaceC382750Eso
            public final Disposable LIZ(C382760Esp c382760Esp, C382730Esm observer) {
                C103Q config = (C103Q) c382760Esp;
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(observer, "observer");
                Lazy lazy = MateDataServiceImpl.LIZ;
                return MateDataServiceImpl.LIZIZ(config, new ALambdaS511S0200000_38(config, (C103Q) observer, (Function1<? super C103O, Unit>) 161));
            }
        }, false);
    }

    @Override // X.C10YD
    public final C382720Esl LIZIZ() {
        return C382650Ese.LIZ(new InterfaceC382750Eso<C103X, C103V>() { // from class: X.103R
            @Override // X.InterfaceC382750Eso
            public final String getDataTag() {
                return "friend_state";
            }

            @Override // X.InterfaceC382750Eso
            public final Disposable LIZ(C382760Esp config, C382730Esm observer) {
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(observer, "observer");
                Disposable disposableSubscribe = C103T.LIZ.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(observer, (Function1<? super FriendSearchHint, Unit>) 919), 145), new AConsumerS125S0100000_38((Function1) AFLambdaS383S0000000_25.get$arr$(533), 145));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                return disposableSubscribe;
            }
        }, false);
    }

    @Override // X.C10YD
    public final void LIZJ(String str, boolean z) {
        PublishSubject<C103U> publishSubject = C103T.LIZ;
        if (str == null) {
            str = "";
        }
        C103T.LIZ.onNext(new C103U(str, z));
    }
}
