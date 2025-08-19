package X;

import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.user.api.IUserServiceV2;
import com.bytedance.android.live.user.api.UserSetting;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS24S2200000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0mx6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1420210mx6 extends BaseStatefulMethod<JSONObject, JSONObject> {
    public Disposable a;
    public boolean b;
    public final C1420200mx5 c = new InterfaceC808780VhJ() { // from class: X.0mx5
        @Override // X.InterfaceC808780VhJ
        public final void LIZ() {
            C1420210mx6 c1420210mx6 = this.LIZ;
            if (!c1420210mx6.b) {
                c1420210mx6.finishWithFailure();
            }
        }

        @Override // X.InterfaceC808780VhJ
        public final void LIZIZ() {
            C1420210mx6 c1420210mx6 = this.LIZ;
            if (!c1420210mx6.b) {
                c1420210mx6.finishWithFailure();
            }
        }

        @Override // X.InterfaceC808780VhJ
        public final void onAuthorized() throws JSONException {
            C1420210mx6 c1420210mx6 = this.LIZ;
            if (!c1420210mx6.b) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status_code", 1);
                c1420210mx6.finishWithResult(jSONObject);
            }
        }
    };

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = true;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, CallContext context) {
        Single<? extends IBaseUser> singleUpdateCurrentUser;
        Single<? extends IBaseUser> singleObserveOn;
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strOptString = params.optString("type", MiPushMessage.KEY_CONTENT);
        String strOptString2 = params.optString(MiPushMessage.KEY_CONTENT, "");
        Intrinsics.checkNotNull(strOptString2);
        if (strOptString2.length() == 0) {
            finishWithFailure();
            return;
        }
        Disposable disposableSubscribe = null;
        if (UserSetting.LIZIZ()) {
            IUserServiceV2 iUserServiceV2 = (IUserServiceV2) ServiceManager.getService(IUserServiceV2.class);
            if (iUserServiceV2 != null) {
                singleUpdateCurrentUser = iUserServiceV2.updateCurrentUser(null, "VcdAuthorizeMethod");
            }
            this.a = disposableSubscribe;
        }
        singleUpdateCurrentUser = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().updateCurrentUser();
        if (singleUpdateCurrentUser != null && (singleObserveOn = singleUpdateCurrentUser.observeOn(AndroidSchedulers.mainThread())) != null) {
            disposableSubscribe = singleObserveOn.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS24S2200000_30(strOptString, this, context, strOptString2, 3), 530), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1149), 530));
        }
        this.a = disposableSubscribe;
    }
}
