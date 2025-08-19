package X;

import android.content.Intent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0hZw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1213650hZw extends AbstractC1506330pC0 {
    public final String a;
    public IBridgeMethod.Access b;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final IBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final void setAccess(IBridgeMethod.Access access) {
        Intrinsics.checkNotNullParameter(access, "<set-?>");
        this.b = access;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1213650hZw(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "enterHashtagFeed";
        this.b = IBridgeMethod.Access.PRIVATE;
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("tag_id");
        if (strOptString == null) {
            strOptString = "";
        }
        params.optBoolean("is_commerce");
        Object objOpt = params.opt("log");
        Intrinsics.checkNotNull(objOpt, "null cannot be cast to non-null type org.json.JSONObject");
        JSONObject jSONObject = (JSONObject) objOpt;
        Intent intent = new Intent(getContext(), (Class<?>) DetailActivity.class);
        intent.putExtra("refer", "entertainment");
        intent.putExtra("video_from", "from_challenge");
        intent.putExtra("previous_page", "entertainment");
        intent.putExtra("page_type", "entertainment");
        intent.putExtra("challenge_id", strOptString);
        DetailActivity.U4(getContext(), intent, null);
        C1339250kqW.LJFF(jSONObject.optString("enter_from"), jSONObject.optString("entertainment_id"), jSONObject.optString("type"), jSONObject.optString("order"));
    }
}
