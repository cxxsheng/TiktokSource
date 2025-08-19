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
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Vcr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C806020Vcr extends BaseCommonJavaMethod {
    public final WeakReference<Context> a;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C806020Vcr(WeakReference<Context> contextWrf, IESJsBridge bridge) {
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
        if (!AccountProxyService.userService().isLogin()) {
            LJIIIIZZ(iReturn, -1);
            return;
        }
        if (AccountProxyService.userService().getCurUser().isPhoneBinded()) {
            Context context = this.a.get();
            if (context != null) {
                Activity activityByContext = AhaUtil.Companion.activity().getActivityByContext(context);
                ((C0VMG) AccountProxyService.bindService()).LJIIIZ(activityByContext, "h5", null, new IAccountService.OnLoginAndLogoutResult() { // from class: X.0Vd2
                    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                    public final void onResult(int i, int i2, Object obj) throws JSONException {
                        C806020Vcr c806020Vcr = this.a;
                        BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                        c806020Vcr.getClass();
                        if (i == 7 && i2 == 1) {
                            c806020Vcr.LJIIIIZZ(iReturn2, 1);
                        } else {
                            c806020Vcr.LJIIIIZZ(iReturn2, -1);
                        }
                    }
                });
                return;
            }
            LJIIIIZZ(iReturn, -1);
            return;
        }
        LJIIIIZZ(iReturn, 2);
    }
}
