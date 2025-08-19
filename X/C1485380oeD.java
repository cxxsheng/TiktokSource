package X;

import com.bytedance.android.livesdk.user.AbsParams;
import com.bytedance.android.livesdk.user.UnFollowParams;
import com.bytedance.android.livesdk.user.UserCenter;
import io.reactivex.ObservableEmitter;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;

/* renamed from: X.0oeD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1485380oeD implements InterfaceC20609915e2 {
    public final /* synthetic */ AbsParams LIZ;
    public final /* synthetic */ UnFollowParams LIZIZ;
    public final /* synthetic */ ObservableEmitter LIZJ;
    public final /* synthetic */ UserCenter LIZLLL;

    @Override // X.InterfaceC20609915e2
    public final void onConfirm() {
        if (C636350Oqs.LIZ()) {
            UserCenter userCenter = this.LIZLLL;
            AbsParams absParams = this.LIZ;
            String str = absParams.LIZ;
            UnFollowParams unFollowParams = this.LIZIZ;
            userCenter.LJIIJJI(0, str, unFollowParams.roomId, absParams.secUserId, absParams.extraParams, unFollowParams.LIZIZ).subscribe(new Observer<C1485210odw>() { // from class: X.0oeG
                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable disposable) {
                }

                @Override // io.reactivex.Observer
                public final void onComplete() {
                    this.a.LIZJ.onComplete();
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable th) {
                    this.a.LIZJ.onError(th);
                }

                @Override // io.reactivex.Observer
                public final void onNext(C1485210odw c1485210odw) {
                    this.a.LIZJ.onNext(c1485210odw);
                    this.a.LIZJ.onComplete();
                }
            });
            return;
        }
        UserCenter userCenter2 = this.LIZLLL;
        AbsParams absParams2 = this.LIZ;
        String str2 = absParams2.LIZ;
        UnFollowParams unFollowParams2 = this.LIZIZ;
        userCenter2.LJ(0, str2, absParams2.secUserId, unFollowParams2.roomId, unFollowParams2.LIZIZ).subscribe(new Observer<C1485210odw>() { // from class: X.0oeH
            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable disposable) {
            }

            @Override // io.reactivex.Observer
            public final void onComplete() {
                this.a.LIZJ.onComplete();
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable th) {
                this.a.LIZJ.onError(th);
            }

            @Override // io.reactivex.Observer
            public final void onNext(C1485210odw c1485210odw) {
                this.a.LIZJ.onNext(c1485210odw);
                this.a.LIZJ.onComplete();
            }
        });
    }

    public C1485380oeD(AbsParams absParams, UnFollowParams unFollowParams, UserCenter userCenter, ObservableEmitter observableEmitter) {
        this.LIZLLL = userCenter;
        this.LIZ = absParams;
        this.LIZIZ = unFollowParams;
        this.LIZJ = observableEmitter;
    }
}
