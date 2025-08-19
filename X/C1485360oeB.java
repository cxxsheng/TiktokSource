package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.ShadowUser;
import com.bytedance.android.livesdk.user.UserCenter;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import java.util.Map;

/* renamed from: X.0oeB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1485360oeB implements InterfaceC20609715e0 {
    public final /* synthetic */ UserCenter LIZ;

    @Override // X.InterfaceC20609715e0
    public final void LIZ() {
        if (C921510Zyk.LIZ.getValue().LIZIZ()) {
            RxBus.LIZJ().LIZ(new Object() { // from class: X.0a6V
            });
        }
    }

    public C1485360oeB(UserCenter userCenter) {
        this.LIZ = userCenter;
    }

    @Override // X.InterfaceC20609715e0
    public final void LIZIZ(String str, boolean z) throws Throwable {
        String idString;
        final C1484470ock c1484470ockLIZ = C08CE.LIZ(str);
        if (c1484470ockLIZ != null) {
            IUser iUser = this.LIZ.LIZ;
            Map<String, String> map = c1484470ockLIZ.LIZ;
            if (iUser == null || (idString = iUser.getIdString()) == null) {
                idString = "";
            }
            map.put("old_uid", idString);
        }
        if (z) {
            IUser iUserLJIIIZ = this.LIZ.LJIIIZ();
            this.LIZ.LJIILLIIL(iUserLJIIIZ);
            if (c1484470ockLIZ != null) {
                c1484470ockLIZ.LIZIZ(iUserLJIIIZ);
            }
            this.LIZ.updateCurrentUser().subscribe(new SingleObserver<IUser>() { // from class: X.0ocm
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable disposable) {
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable th) {
                    C1484470ock c1484470ock = c1484470ockLIZ;
                    if (c1484470ock != null) {
                        c1484470ock.LIZLLL(th);
                        c1484470ockLIZ.LIZ(false);
                    }
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(IUser iUser2) {
                    IUser iUser3 = iUser2;
                    this.b.LIZ.LJIILLIIL(iUser3);
                    C1484470ock c1484470ock = c1484470ockLIZ;
                    if (c1484470ock != null) {
                        c1484470ock.LIZJ(iUser3);
                        c1484470ockLIZ.LIZ(false);
                    }
                }
            });
            return;
        }
        this.LIZ.LJIILLIIL(new ShadowUser());
        UserCenter userCenter = this.LIZ;
        userCenter.LJII.onNext(new C1485580oeX(IBaseUser.Status.Logout, userCenter.LIZ));
        if (c1484470ockLIZ == null) {
            return;
        }
        c1484470ockLIZ.LIZIZ(this.LIZ.LJIIIZ());
        c1484470ockLIZ.LIZ(false);
    }
}
