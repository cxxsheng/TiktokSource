package X;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.friends.model.TokenShareDialogParams;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.116H, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C116H extends AbstractC1506330pC0 {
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
    public C116H(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "douyinTokenShare";
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            try {
                Context context = getContext();
                if (params.has("tipText") && params.has("enterFrom") && params.has("channelType")) {
                    String strOptString = params.optString("enterFrom");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    String strOptString2 = params.optString("tipText");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    TokenShareDialogParams tokenShareDialogParams = new TokenShareDialogParams(strOptString, strOptString2, params.optInt("channelType"), false, -1, null, null);
                    CallScope callScope2 = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope2.getHasMatched()) {
                        CallResult callResult2 = callScope2.getCallResult();
                        tokenShareDialogParams.setNeedMobShow(true);
                        callResult2.value = Unit.INSTANCE;
                    }
                    callScope2.getCallResult();
                    C19453610x1 c19453610x1 = C19453610x1.LIZIZ;
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                    c19453610x1.inviteFriends((Activity) context, tokenShareDialogParams);
                } else {
                    iReturn.onFailed(0, "no params found");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inv.bul.inv15", "int1h", "java/lang/Exception", ProfileManager.VERSION);
                iReturn.onFailed(0, e.getMessage());
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
