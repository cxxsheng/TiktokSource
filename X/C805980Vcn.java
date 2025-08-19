package X;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.user.password.UserPasswordSetStatusManager;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Vcn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C805980Vcn extends BaseCommonJavaMethod {
    public final WeakReference<Context> a;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C805980Vcn(WeakReference<Context> contextWrf, IESJsBridge bridge) {
        super(bridge);
        Intrinsics.checkNotNullParameter(contextWrf, "contextWrf");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        this.a = contextWrf;
    }

    public final void LJIIIIZZ(BaseCommonJavaMethod.IReturn iReturn, int i) throws JSONException {
        if (iReturn != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", i);
            iReturn.onRawSuccess(jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, final BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
        if (UserPasswordSetStatusManager.LIZIZ()) {
            LJIIIIZZ(iReturn, 0);
            return;
        }
        if (AccountProxyService.userService().isLogin()) {
            Context context = this.a.get();
            if (context != null) {
                Activity activityByContext = AhaUtil.Companion.activity().getActivityByContext(context);
                ((C800490VLo) AccountProxyService.passwordService()).LIZ(activityByContext, null, new IAccountService.OnLoginAndLogoutResult() { // from class: X.0Vco
                    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                    public final void onResult(int i, int i2, Object obj) throws JSONException {
                        C805980Vcn c805980Vcn = this.a;
                        BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                        c805980Vcn.getClass();
                        if (i == 8 && i2 == 1) {
                            c805980Vcn.LJIIIIZZ(iReturn2, 1);
                        } else {
                            c805980Vcn.LJIIIIZZ(iReturn2, -1);
                        }
                    }
                });
                return;
            }
            LJIIIIZZ(iReturn, -1);
            return;
        }
        LJIIIIZZ(iReturn, -1);
    }
}
