package X;

import com.bytedance.ies.xbridge.network.bridge.XRequestMethod;
import com.bytedance.ies.xbridge.network.model.XRequestMethodParamModel;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0KZX, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KZX implements XRequestMethod.IRequestInterceptor {
    @Override // com.bytedance.ies.xbridge.network.bridge.XRequestMethod.IRequestInterceptor
    public final void intercept(XRequestMethodParamModel xRequestMethodParamModel) throws JSONException {
        String strAddCommonParams = LuckyCatConfigManager.getInstance().addCommonParams(xRequestMethodParamModel.getUrl(), true);
        Intrinsics.checkExpressionValueIsNotNull(strAddCommonParams, "LuckyCatConfigManager.ge…           true\n        )");
        xRequestMethodParamModel.setUrl(strAddCommonParams);
    }
}
