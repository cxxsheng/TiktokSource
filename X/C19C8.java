package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.ss.android.ugc.aweme.ad.feed.feedback.AdHintPersonalRecommendService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19C8, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19C8 extends AbstractC1506330pC0 {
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
    public C19C8(ContextProviderFactory cpf) {
        super(cpf);
        Intrinsics.checkNotNullParameter(cpf, "cpf");
        this.a = "switchPersAds";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        boolean z = true;
        if (params.optInt("on", -1) != 1) {
            z = false;
        }
        C1792730wdw.LIZ.onNext(Boolean.valueOf(z));
        AdHintPersonalRecommendService.LJ().LIZJ(z);
        if (params.optInt("on", -1) == 0) {
            SplashAdServices.getSplashAdService().LJIJJ();
        }
    }
}
