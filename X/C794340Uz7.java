package X;

import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.verify.VerifyPhonePasswordFragment;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Uz7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C794340Uz7 implements MaybeOnSubscribe<C810030VjK> {
    public final BaseAccountFlowFragment LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Scene LJ;
    public final Step LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Uz5] */
    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<C810030VjK> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        BDAccountDelegate.createBDAccountApi(this.LIZ.getContext()).LJJII(this.LIZIZ, this.LIZJ, this.LIZLLL, new AbstractC794330Uz6() { // from class: X.0Uz5
            @Override // X.AbstractC794050Uye
            /* renamed from: LJII */
            public final void LJFF(C0V19<C798870VFi> c0v19) {
                T t2;
                JSONObject jSONObject = null;
                if (c0v19 != null && (t2 = c0v19.LIZ) != 0 && t2.LIZLLL != null) {
                    MaybeEmitter<C810030VjK> maybeEmitter = emitter;
                    T t3 = c0v19.LIZ;
                    if (t3 != 0) {
                        jSONObject = t3.LIZLLL;
                    }
                    maybeEmitter.onSuccess(C0V2W.LIZ(jSONObject));
                } else {
                    MaybeEmitter<C810030VjK> maybeEmitter2 = emitter;
                    C793500Uxl c793500Uxl = NetworkException.Companion;
                    C794340Uz7 c794340Uz7 = this;
                    Scene scene = c794340Uz7.LJ;
                    Step step = c794340Uz7.LJFF;
                    c793500Uxl.getClass();
                    maybeEmitter2.onError(C793500Uxl.LIZ(scene, step));
                }
                emitter.onComplete();
            }

            @Override // X.AbstractC794050Uye
            /* renamed from: LJI */
            public final void LIZLLL(C0V19<C798870VFi> c0v19, int i) {
                String str;
                MaybeEmitter<C810030VjK> maybeEmitter = emitter;
                if (c0v19 != null) {
                    str = c0v19.errorMsg;
                } else {
                    str = null;
                }
                C794340Uz7 c794340Uz7 = this;
                maybeEmitter.onError(new NetworkException(i, str, c794340Uz7.LJ, c794340Uz7.LJFF, C0V5I.LIZJ(c0v19), c0v19));
            }
        });
    }

    public C794340Uz7(VerifyPhonePasswordFragment fragment, String phoneNumber, String password, String str, Scene scene, Step step) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        this.LIZ = fragment;
        this.LIZIZ = phoneNumber;
        this.LIZJ = password;
        this.LIZLLL = str;
        this.LJ = scene;
        this.LJFF = step;
    }
}
