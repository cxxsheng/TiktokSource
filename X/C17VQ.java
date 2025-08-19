package X;

import Y.AFunctionS475S0100000_43;
import Y.AObjectS332S0100000_43;
import android.content.Context;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.google.gson.annotations.SerializedName;
import io.reactivex.Observable;
import io.reactivex.Single;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17VQ, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17VQ implements C07VH, InterfaceC1486810ogW, C17VT {
    public final C17PT a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1486810ogW
    public final String getCurrentUserId() {
        return this.a.getCurrentUserId();
    }

    @Override // X.InterfaceC1486810ogW
    public final boolean isLogin() {
        return this.a.isLogin();
    }

    @Override // X.InterfaceC1486810ogW
    public final IBaseUser getCurrentUser() {
        IBaseUser currentUser = this.a.getCurrentUser();
        Intrinsics.checkNotNull(currentUser);
        return currentUser;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.17Vd, java.lang.Object] */
    @Override // X.C17VT
    public final Single<C21081817Vd> getCurrentUserSingle() {
        ?? r1 = new Object() { // from class: X.17Vd

            @SerializedName("user")
            public IBaseUser LIZ;

            public final void LIZ(IBaseUser iBaseUser) {
                this.LIZ = iBaseUser;
            }
        };
        r1.LIZ(getCurrentUser());
        Single<C21081817Vd> singleJust = Single.just(r1);
        Intrinsics.checkNotNullExpressionValue(singleJust, "just(...)");
        return singleJust;
    }

    @Override // X.C17VT
    public final Observable<C17VZ> observeCurrentUserInfo() {
        C17VZ c17vz = new C17VZ();
        c17vz.LIZIZ(getCurrentUserId());
        String secUid = getCurrentUser().getSecUid();
        if (secUid == null) {
            secUid = "";
        }
        c17vz.LIZ(secUid);
        Observable<C17VZ> observableMerge = Observable.merge(Observable.just(c17vz), this.a.observeCurrentUser().map(new AFunctionS475S0100000_43((Object) new AObjectS332S0100000_43(this, 232), 72)));
        Intrinsics.checkNotNullExpressionValue(observableMerge, "merge(...)");
        return observableMerge;
    }

    public C17VQ(C17PT revUserService) {
        Intrinsics.checkNotNullParameter(revUserService, "revUserService");
        this.a = revUserService;
    }

    @Override // X.InterfaceC1486810ogW
    public final Single<IBaseUser> m0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C17PT c17pt = this.a;
        Single<IBaseUser> singleSingleOrError = c17pt.rh1(context, c17pt.UT()).take(1L).singleOrError();
        Intrinsics.checkNotNullExpressionValue(singleSingleOrError, "singleOrError(...)");
        return singleSingleOrError;
    }

    @Override // X.InterfaceC1486810ogW
    public final Single<IBaseUser> i1(Context context, Function1<? super InterfaceC1487800oi7, Unit> builderContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(builderContext, "builderContext");
        C17PT c17pt = this.a;
        C20963016tt c20963016ttUT = c17pt.UT();
        builderContext.invoke(c20963016ttUT);
        Single<IBaseUser> singleSingleOrError = c17pt.rh1(context, c20963016ttUT).take(1L).singleOrError();
        Intrinsics.checkNotNullExpressionValue(singleSingleOrError, "singleOrError(...)");
        return singleSingleOrError;
    }
}
