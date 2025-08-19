package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Atd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281340Atd {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC1631540sRx LIZ(boolean z) {
        if (z) {
            Integer value = new SettingKey<Integer>() { // from class: X.04TY
            }.getValue();
            if (value != null && value.intValue() == 2) {
                return new InterfaceC1631540sRx<T>() { // from class: X.0aak
                    public static final C1637620sbl a;

                    static {
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "IoToUiAsyncTransformer_<clinit>");
                        a = new C1637620sbl(transmitHandler, true);
                    }

                    @Override // X.InterfaceC1631300sRZ
                    public final Completable LIZ(Completable completable) {
                        return completable.subscribeOn(Schedulers.io()).observeOn(a);
                    }

                    @Override // X.InterfaceC1632150sSw
                    public final Flowable LIZIZ(Flowable flowable) {
                        return flowable.subscribeOn(Schedulers.io()).observeOn(a);
                    }

                    @Override // X.InterfaceC1632170sSy
                    public final MaybeSource<T> LIZJ(Maybe<T> maybe) {
                        return maybe.subscribeOn(Schedulers.io()).observeOn(a);
                    }

                    @Override // io.reactivex.SingleTransformer
                    public final SingleSource<T> apply(Single<T> single) {
                        return single.subscribeOn(Schedulers.io()).observeOn(a);
                    }

                    @Override // io.reactivex.ObservableTransformer
                    public final ObservableSource<T> apply(Observable<T> observable) {
                        return observable.subscribeOn(Schedulers.io()).observeOn(a);
                    }
                };
            }
            Integer value2 = new SettingKey<Integer>() { // from class: X.04TY
            }.getValue();
            if (value2 != null && value2.intValue() == 3) {
                return new C945060aaj();
            }
        }
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        C945080aal c945080aal = new C945080aal();
        Intrinsics.checkNotNull(c945080aal);
        return c945080aal;
    }
}
