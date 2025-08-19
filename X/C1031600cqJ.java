package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cqJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1031600cqJ extends AbstractC1506330pC0 {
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
    public C1031600cqJ(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "getAnchorExtraData";
        this.b = IBridgeMethod.Access.PUBLIC;
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        String extra;
        AnchorInfo anchorInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        C1340550ksc c1340550ksc = C1340550ksc.LIZ;
        c1340550ksc.getClass();
        if (C1340550ksc.LIZIZ == null) {
            iReturn.onFailed(0, "current aweme == null");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 1);
        c1340550ksc.getClass();
        Aweme aweme = C1340550ksc.LIZIZ;
        if (aweme == null || (anchorInfo = aweme.getAnchorInfo()) == null || (extra = anchorInfo.getExtra()) == null) {
            extra = "";
        }
        jSONObject.put("data", extra);
        iReturn.onRawSuccess(jSONObject);
    }
}
