package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qnN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1567940qnN extends BaseBridgeMethod {
    public final String a;

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1567940qnN(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "showNativeInfoArea";
    }

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
    public final void handle(JSONObject params, BaseBridgeMethod.IReturn iReturn) {
        boolean z;
        int i;
        Fragment fragmentLIZLLL;
        C1673830tYA<Integer> c1673830tYA;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        C1567870qnG c1567870qnG = (C1567870qnG) getContextProviderFactory().provideInstance(C1567870qnG.class);
        if (c1567870qnG != null && c1567870qnG.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1569040qp9 c1569040qp9 = (C1569040qp9) getContextProviderFactory().provideInstance(C1569040qp9.class);
            int iOptInt = params.optInt("animation_type", 0);
            if (iOptInt != 1) {
                i = 2;
                if (iOptInt == 2) {
                    i = 6;
                }
            } else {
                i = 4;
            }
            if (c1569040qp9 != null && (fragmentLIZLLL = c1569040qp9.LIZLLL()) != null) {
                AdFeedUIControlVM adFeedUIControlVMLIZ = AdFeedUIControlVM.Companion.LIZ(fragmentLIZLLL);
                if (adFeedUIControlVMLIZ != null && (c1673830tYA = adFeedUIControlVMLIZ.a) != null) {
                    c1673830tYA.postValue(Integer.valueOf(i));
                }
                iReturn.onSuccess(null);
                return;
            }
            iReturn.onFailed(0, "loki context data is null");
            return;
        }
        InterfaceC1567970qnQ interfaceC1567970qnQ = (InterfaceC1567970qnQ) getContextProviderFactory().provideInstance(InterfaceC1567970qnQ.class);
        if (interfaceC1567970qnQ != null) {
            interfaceC1567970qnQ.onReceiverEvent();
            iReturn.onSuccess(null);
        } else {
            iReturn.onFailed(0, "no receiver");
        }
    }
}
