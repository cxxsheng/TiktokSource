package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qnO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1567950qnO extends BaseBridgeMethod {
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
    public C1567950qnO(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "hideNativeInfoArea";
    }

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
    public final void handle(JSONObject params, BaseBridgeMethod.IReturn iReturn) {
        boolean z;
        Fragment fragmentLIZLLL;
        Fragment fragmentLIZLLL2;
        C1673830tYA<Integer> c1673830tYA;
        C1572910qvO c1572910qvO;
        QArchLiveData<Object> qArchLiveData;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        C1567870qnG c1567870qnG = (C1567870qnG) getContextProviderFactory().provideInstance(C1567870qnG.class);
        int i = 1;
        if (c1567870qnG != null && c1567870qnG.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1569040qp9 c1569040qp9 = (C1569040qp9) getContextProviderFactory().provideInstance(C1569040qp9.class);
            if (c1569040qp9 != null) {
                fragmentLIZLLL = c1569040qp9.LIZLLL();
            } else {
                fragmentLIZLLL = null;
            }
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragmentLIZLLL, null, true);
            if (viewModelProviderLIZ != null && (c1572910qvO = (C1572910qvO) viewModelProviderLIZ.get(C1572910qvO.class)) != null && (qArchLiveData = c1572910qvO.s) != null) {
                qArchLiveData.setValue(null);
            }
            int iOptInt = params.optInt("animation_type", 0);
            if (iOptInt != 1) {
                if (iOptInt == 2) {
                    i = 5;
                }
            } else {
                i = 3;
            }
            if (c1569040qp9 != null && (fragmentLIZLLL2 = c1569040qp9.LIZLLL()) != null) {
                AdFeedUIControlVM adFeedUIControlVMLIZ = AdFeedUIControlVM.Companion.LIZ(fragmentLIZLLL2);
                if (adFeedUIControlVMLIZ != null && (c1673830tYA = adFeedUIControlVMLIZ.a) != null) {
                    c1673830tYA.postValue(Integer.valueOf(i));
                }
                iReturn.onSuccess(null);
                return;
            }
            iReturn.onFailed(0, "loki context data is null");
            return;
        }
        InterfaceC1567960qnP interfaceC1567960qnP = (InterfaceC1567960qnP) getContextProviderFactory().provideInstance(InterfaceC1567960qnP.class);
        if (interfaceC1567960qnP != null) {
            interfaceC1567960qnP.onReceiverEvent();
            iReturn.onSuccess(null);
        } else {
            iReturn.onFailed(0, "no receiver");
        }
    }
}
