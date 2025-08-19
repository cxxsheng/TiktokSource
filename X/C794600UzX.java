package X;

import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UzX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C794600UzX implements MaybeOnSubscribe<C0V3I> {
    public final BaseAccountFlowFragment LIZ;
    public final String LIZIZ;

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<C0V3I> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        BDAccountDelegate.createBDAccountApi(this.LIZ.getContext()).LJJJJI(this.LIZIZ, new AbstractC794590UzW() { // from class: X.0UzY
            @Override // X.AbstractC795540V2n
            public final void LJFF(BaseApiResponse baseApiResponse) {
                if (baseApiResponse != null) {
                    emitter.onSuccess(baseApiResponse);
                } else {
                    emitter.onError(new NetworkException(-1, "no data", Scene.MODIFY_PASSWORD, Step.UPDATE_PASSWORD_PASSWORD, null, baseApiResponse));
                }
            }

            @Override // X.AbstractC795540V2n
            public final void LIZLLL(BaseApiResponse baseApiResponse, int i) {
                String str;
                MaybeEmitter<C0V3I> maybeEmitter = emitter;
                if (baseApiResponse == null || (str = baseApiResponse.errorMsg) == null) {
                    str = "";
                }
                maybeEmitter.onError(new NetworkException(i, str, Scene.MODIFY_PASSWORD, Step.UPDATE_PASSWORD_PASSWORD, null, baseApiResponse));
            }
        });
    }

    public C794600UzX(BaseAccountFlowFragment fragment, String password) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(password, "password");
        this.LIZ = fragment;
        this.LIZIZ = password;
    }
}
