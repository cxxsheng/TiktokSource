package X;

import Y.AConsumerS96S0100000_8;
import Y.AFunctionS442S0100000_8;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.pineapple.RPServiceHelperKt;
import com.ss.android.ugc.aweme.socialrelation.relation.friend.SRFriendHelper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Esd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C382640Esd implements InterfaceC382780Esr<Integer> {
    public final String LIZ;

    @Override // X.InterfaceC382780Esr
    public final Integer value() {
        C194804113f c194804113f = new C194804113f("mate_count", "read_memory", this.LIZ);
        Lazy lazy = SRFriendHelper.LIZ;
        int iLIZ = SRFriendHelper.LIZ(this.LIZ);
        c194804113f.LIZ(true);
        return Integer.valueOf(iLIZ);
    }

    public C382640Esd(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
    }

    @Override // X.InterfaceC382780Esr
    public final InterfaceC19305910Yc LIZ(LifecycleOwner lifecycleOwner, Function1<? super Integer, Unit> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        return C382650Ese.LIZ(new InterfaceC382750Eso<C382660Esf, Integer>() { // from class: X.0Esk
            @Override // X.InterfaceC382750Eso
            public final String getDataTag() {
                return "mate_count";
            }

            @Override // X.InterfaceC382750Eso
            public final Disposable LIZ(C382760Esp config, final C382730Esm observer2) {
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(observer2, "observer");
                Disposable disposableSubscribe = C381700Er7.LIZIZ.LJIIIZ().LJIIJJI().subscribeOn(Schedulers.io()).map(new AFunctionS442S0100000_8((Function1) AFLambdaS360S0000000_8.get$arr$(307), 13)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS96S0100000_8(new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.socialrelation.relation.mate.MateCountObservable$observe$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        Integer num2 = num;
                        Function1<Integer, Unit> function1 = observer2;
                        Intrinsics.checkNotNull(num2);
                        function1.invoke(num2);
                        return Unit.INSTANCE;
                    }
                }, 37), new AConsumerS96S0100000_8(AFLambdaS360S0000000_8.get$arr$(308), 37));
                Intrinsics.checkNotNull(disposableSubscribe);
                RPServiceHelperKt.LIZ(disposableSubscribe, config.LIZIZ);
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "also(...)");
                return disposableSubscribe;
            }
        }, true).LIZ(new C382660Esf(lifecycleOwner, this.LIZ), observer);
    }
}
