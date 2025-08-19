package com.bytedance.android.live.user.processer;

import X.C07AU;
import X.C1786706sQ;
import X.C651402Zh;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.ALambdaS54S1000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class UserCacheHolder implements C07AU {
    public final C651402Zh LIZ = new C651402Zh();
    public final PublishSubject<IUser> LIZIZ;

    public UserCacheHolder() {
        PublishSubject<IUser> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZIZ = publishSubjectCreate;
    }

    @Override // X.C07AN
    public final Observable<IUser> observeCurrentUser() {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null) {
            iMiddlewareUserCenterUser = iMiddlewareUserService.user();
        } else {
            iMiddlewareUserCenterUser = null;
        }
        Observable<IUser> observableFilter = this.LIZIZ.filter(new C1786706sQ(new ALambdaS887S0100000_3(iMiddlewareUserCenterUser, 149)));
        Intrinsics.checkNotNullExpressionValue(observableFilter, "filter(...)");
        return observableFilter;
    }

    @Override // X.C07AU
    public final void LIZ(IBaseUser iBaseUser) {
        if (iBaseUser != null) {
            if (iBaseUser instanceof IUser) {
                this.LIZIZ.onNext(iBaseUser);
            }
            this.LIZ.put(iBaseUser.getIdString(), iBaseUser);
        }
    }

    @Override // X.C07AN
    public final String getSecUserId(String str) {
        IBaseUserBase iBaseUserBase = (IBaseUserBase) this.LIZ.get(str);
        if (iBaseUserBase != null) {
            return iBaseUserBase.getSecUid();
        }
        return null;
    }

    @Override // X.C07AN
    public final Observable<IUser> observeUser(String str) {
        Observable<IUser> observableFilter = this.LIZIZ.filter(new C1786706sQ(new ALambdaS54S1000000_3(str, 0)));
        Intrinsics.checkNotNullExpressionValue(observableFilter, "filter(...)");
        return observableFilter;
    }
}
