package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.business.recommend.RecommendSwitchManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18NP, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18NP extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "getNeedPersonalRecommendStatus";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18NP(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        int i;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            RecommendSwitchManager.LIZLLL.getClass();
            C18NV.LIZ().getClass();
            boolean zLIZ = RecommendSwitchManager.LIZ();
            CrashlyticsWrapper.log(3, "setNeedPersonalRecommendStatus", "value = " + zLIZ);
            if (zLIZ) {
                i = 1;
            } else {
                i = 0;
            }
            iReturn.onSuccess(Integer.valueOf(i));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.rec2.get105", "h", "java/lang/Exception", ProfileManager.VERSION);
            iReturn.onFailed(-1, e.getMessage());
        }
    }
}
