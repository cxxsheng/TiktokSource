package X;

import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import kotlin.jvm.internal.ALambdaS259S0300000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0xoI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1837590xoI extends AbstractC1565830qjy {
    public static final /* synthetic */ int b = 0;
    public long a;

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "openChatRoom";
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1837590xoI(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1565830qjy
    public final void LIZIZ(JSONObject params, C1565820qjx iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        this.a = System.currentTimeMillis();
        String strOptString = params.optString("uid");
        String strOptString2 = params.optString("enter_from");
        if (TextUtils.isEmpty(strOptString)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 0);
            jSONObject.put("data", "userId is null");
            iReturn.onRawSuccess(jSONObject);
            C553401yz.LIZ(1, "openChatRoom", System.currentTimeMillis() - this.a, String.valueOf(params), String.valueOf(jSONObject), null);
            return;
        }
        IMInternalProxy.get().getConversationService().LJJI(strOptString2, strOptString, new ALambdaS259S0300000_36(iReturn, this, params, 3));
    }
}
