package X;

import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.verify.VerifyInputCodeFragment;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V0A, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V0A implements MaybeOnSubscribe<C810080VjP> {
    public final BaseAccountFlowFragment LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Scene LIZLLL;
    public final Step LJ;
    public final Map<String, String> LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0V0B] */
    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<C810080VjP> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        BDAccountDelegate.createBDAccountApi(this.LIZ.getContext()).LJJJJIZL(this.LIZIZ, this.LIZJ, this.LJFF, new C0V0C() { // from class: X.0V0B
            @Override // X.AbstractC794050Uye
            /* renamed from: LJII */
            public final void LJFF(C0V19<C798940VFp> c0v19) {
                T t2;
                if (c0v19 != null && (t2 = c0v19.LIZ) != 0 && t2.LIZLLL != null) {
                    emitter.onSuccess(C0V2W.LIZ(c0v19.LIZ.LIZLLL));
                } else {
                    MaybeEmitter<C810080VjP> maybeEmitter = emitter;
                    C793500Uxl c793500Uxl = NetworkException.Companion;
                    C0V0A c0v0a = this;
                    Scene scene = c0v0a.LIZLLL;
                    Step step = c0v0a.LJ;
                    c793500Uxl.getClass();
                    maybeEmitter.onError(C793500Uxl.LIZ(scene, step));
                }
                emitter.onComplete();
            }

            @Override // X.AbstractC794050Uye
            /* renamed from: LJI */
            public final void LIZLLL(C0V19<C798940VFp> c0v19, int i) {
                String str;
                MaybeEmitter<C810080VjP> maybeEmitter = emitter;
                if (c0v19 != null) {
                    str = c0v19.errorMsg;
                } else {
                    str = null;
                }
                C0V0A c0v0a = this;
                maybeEmitter.onError(new NetworkException(i, str, c0v0a.LIZLLL, c0v0a.LJ, C0V5I.LIZJ(c0v19), c0v19));
            }
        });
    }

    public C0V0A(VerifyInputCodeFragment fragment, Scene scene, Step step, String phoneNumber, String codes, Map map) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(codes, "codes");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        this.LIZ = fragment;
        this.LIZIZ = phoneNumber;
        this.LIZJ = codes;
        this.LIZLLL = scene;
        this.LJ = step;
        this.LJFF = map;
    }
}
