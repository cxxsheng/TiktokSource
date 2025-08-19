package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.password.VerifyPasswordFragment;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.user.password.UserPasswordSetStatusManager;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V0F, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V0F implements MaybeOnSubscribe<C0V19<C0V08>> {
    public final BaseAccountFlowFragment LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Map<String, String> LJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0V0c] */
    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<C0V19<C0V08>> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        BDAccountDelegate.createBDAccountApi(this.LIZ.getContext()).LJIJI(this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, new C0V07() { // from class: X.0V0c
            @Override // X.AbstractC794050Uye
            /* renamed from: LJII */
            public final void LJFF(C0V19<C0V08> c0v19) {
                boolean z = true;
                if (c0v19 != null) {
                    C0VHP.LIZJ(0, c0v19.error);
                    C795650V2y.LIZIZ(new C795640V2x(this.c.LIZ.getEnterFrom(), this.c.LIZ.getEnterMethod(), "", C0V5I.LIZLLL(this.c.LIZ), 0, z));
                    UserPasswordSetStatusManager.LIZJ(true);
                    emitter.onSuccess(c0v19);
                } else {
                    C0VHP.LIZJ(1, -1);
                    String str = "";
                    String strLIZLLL = C0V5I.LIZLLL(this.c.LIZ);
                    C795650V2y.LIZIZ(new C795640V2x(this.c.LIZ.getEnterFrom(), this.c.LIZ.getEnterMethod(), str, strLIZLLL, -1, false));
                    emitter.onError(new NetworkException(-1, "no data", Scene.MODIFY_PASSWORD, Step.UPDATE_PASSWORD_VERIFY, null, c0v19));
                }
                emitter.onComplete();
            }

            @Override // X.AbstractC794050Uye
            /* renamed from: LJI */
            public final void LIZLLL(C0V19<C0V08> c0v19, int i) {
                int i2;
                String str;
                String str2;
                MobClickHelper.onEvent(AppContextManager.INSTANCE.getApplicationContext(), "toast_show", "psd_error", C800460VLl.LIZLLL(), 0L);
                if (c0v19 != null) {
                    i2 = c0v19.mDetailErrorCode;
                } else {
                    i2 = i;
                }
                C0VHP.LIZJ(0, i2);
                String enterFrom = this.c.LIZ.getEnterFrom();
                String enterMethod = this.c.LIZ.getEnterMethod();
                boolean z = false;
                if (c0v19 == null || (str = c0v19.errorMsg) == null) {
                    str = "Unknow error";
                }
                C795650V2y.LIZIZ(new C795640V2x(enterFrom, enterMethod, str, C0V5I.LIZLLL(this.c.LIZ), i, z));
                MaybeEmitter<C0V19<C0V08>> maybeEmitter = emitter;
                if (c0v19 != null) {
                    str2 = c0v19.errorMsg;
                } else {
                    str2 = null;
                }
                maybeEmitter.onError(new NetworkException(i, str2, Scene.MODIFY_PASSWORD, Step.UPDATE_PASSWORD_VERIFY, null, c0v19));
                emitter.onComplete();
            }
        });
    }

    public C0V0F(VerifyPasswordFragment fragment, String code, String password, Map params) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = fragment;
        this.LIZIZ = code;
        this.LIZJ = password;
        this.LIZLLL = "";
        this.LJ = params;
    }
}
