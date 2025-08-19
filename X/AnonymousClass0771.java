package X;

import android.text.TextUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0771, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0771 extends BaseStatefulMethod<JSONObject, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, CallContext context) {
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String string = JSONObjectProtectorUtils.getString(params, "key");
        if (!TextUtils.isEmpty(string)) {
            RxBus.LIZJ().LIZ(new AnonymousClass0770(string));
        }
        finishWithSuccess();
    }
}
