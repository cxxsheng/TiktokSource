package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0l7E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349610l7E extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1349610l7E(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "adFollowStatusChange";
    }

    @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
    public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strOptString = params.optString("user_id", "");
        int iOptInt = params.optInt("follow_stat", -1);
        Intrinsics.checkNotNull(strOptString);
        if (strOptString.length() != 0 && iOptInt != -1) {
            EventBusWrapper.post(new FollowStatus(strOptString, iOptInt));
            callback.onComplete(new JSONObject());
        }
    }
}
