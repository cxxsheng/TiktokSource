package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0UzL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C794480UzL implements MaybeOnSubscribe<C795050V0q> {
    public final BaseAccountFlowFragment LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final String LJI;
    public final boolean LJII;

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<C795050V0q> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        BDAccountDelegate.createBDAccountApi(this.LIZ.getContext()).LJFF(this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, new AbstractC794490UzM() { // from class: X.0UzK
            @Override // X.AbstractC795540V2n
            public final void LJFF(BaseApiResponse baseApiResponse) {
                if (baseApiResponse != null) {
                    emitter.onSuccess(baseApiResponse);
                } else {
                    emitter.onError(new NetworkException(-1, "no data", Scene.MODIFY_PHONE, Step.MODIFY_MOBILE_VERIFY_CODE, null, baseApiResponse));
                }
                emitter.onComplete();
            }

            @Override // X.AbstractC795540V2n
            public final void LIZLLL(BaseApiResponse baseApiResponse, int i) {
                String str;
                JSONObject jSONObject;
                int i2;
                MobClickHelper.onEvent(AppContextManager.INSTANCE.getApplicationContext(), "toast_show", "psd_error", C800460VLl.LIZLLL(), 0L);
                MaybeEmitter<C795050V0q> maybeEmitter = emitter;
                String str2 = null;
                if (baseApiResponse != null) {
                    str = baseApiResponse.errorMsg;
                } else {
                    str = null;
                }
                Scene scene = Scene.MODIFY_PHONE;
                Step step = Step.MODIFY_MOBILE_VERIFY_CODE;
                if (baseApiResponse == null || (jSONObject = baseApiResponse.result) == null) {
                    jSONObject = new JSONObject();
                }
                maybeEmitter.onError(new NetworkException(i, str, scene, step, jSONObject, baseApiResponse));
                C794480UzL c794480UzL = this;
                if (c794480UzL.LJII) {
                    String str3 = c794480UzL.LJI;
                    if (baseApiResponse != null) {
                        i2 = baseApiResponse.mDetailErrorCode;
                    } else {
                        i2 = -1;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("RequestValidateSMSCodeTransformer Error:");
                    if (baseApiResponse != null) {
                        str2 = baseApiResponse.mDetailErrorMsg;
                    }
                    sb.append(str2);
                    C0VHP.LJII(1, i2, str3, StringBuilderCache.release(sb));
                }
                emitter.onComplete();
            }
        });
    }

    public C794480UzL(C0V4D fragment, String code, int i, boolean z, int i2, String shark_ticket, String enterFrom, boolean z2) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(shark_ticket, "shark_ticket");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = fragment;
        this.LIZIZ = code;
        this.LIZJ = i;
        this.LIZLLL = z;
        this.LJ = i2;
        this.LJFF = shark_ticket;
        this.LJI = enterFrom;
        this.LJII = z2;
    }
}
