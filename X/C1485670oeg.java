package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;

/* renamed from: X.0oeg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1485670oeg extends BaseStatefulMethod<C1485680oeh, Object> {
    public Disposable a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C1485680oeh c1485680oeh, CallContext callContext) {
        C1485680oeh c1485680oeh2 = c1485680oeh;
        Activity activityLIZ = C1295704vQ.LIZ(callContext.getContext());
        final boolean z = true;
        if (c1485680oeh2.LJI != 1) {
            z = false;
        }
        if (activityLIZ == null) {
            finishWithFailure();
        }
        if (((IUserService) ServiceManager.getService(IUserService.class)).user().isLogin()) {
            if (z) {
                finishWithResult(new C1485700oej(0));
                return;
            } else {
                finishWithSuccess();
                return;
            }
        }
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(c1485680oeh2.LJII)) {
            bundle.putString("themeId", c1485680oeh2.LJII);
        }
        if (!TextUtils.isEmpty(c1485680oeh2.LJIIIIZZ)) {
            bundle.putString("loginDesc", c1485680oeh2.LJIIIIZZ);
        }
        String str = c1485680oeh2.LIZLLL;
        InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.getService(IUserService.class)).user();
        Context context = callContext.getContext();
        MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
        String strLJJIII = c1485680oeh2.LIZ;
        if (strLJJIII == null) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a566);
        }
        builder.setMsg(strLJJIII);
        builder.setImageUrl(c1485680oeh2.LIZIZ);
        builder.setFromType(c1485680oeh2.LIZJ);
        builder.setSource(str);
        builder.setEnterFrom(c1485680oeh2.LJ);
        builder.setActionType(c1485680oeh2.LJFF);
        builder.getClass();
        builder.setBundle(bundle);
        interfaceC1485280oe3User.login(context, builder.build()).subscribe(new Observer<IBaseUser>() { // from class: X.0oei
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable disposable) {
                this.b.a = disposable;
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable th) {
                if (z) {
                    this.b.finishWithResult(new C1485700oej(2));
                } else {
                    this.b.finishWithFailure(th);
                }
            }

            @Override // io.reactivex.Observer
            public final void onNext(IBaseUser iBaseUser) {
                if (z) {
                    this.b.finishWithResult(new C1485700oej(1));
                } else {
                    this.b.finishWithSuccess();
                }
            }
        });
    }
}
