package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qnR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1567980qnR extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "hideNativeInfoArea";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        Fragment fragmentLIZLLL;
        Fragment fragmentLIZLLL2;
        C1673830tYA<Integer> c1673830tYA;
        C1572910qvO c1572910qvO;
        QArchLiveData<Object> qArchLiveData;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        C1567810qnA c1567810qnA = this.LIZ;
        if (c1567810qnA != null) {
            fragmentLIZLLL = c1567810qnA.LIZLLL();
        } else {
            fragmentLIZLLL = null;
        }
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragmentLIZLLL, null, true);
        if (viewModelProviderLIZ != null && (c1572910qvO = (C1572910qvO) viewModelProviderLIZ.get(C1572910qvO.class)) != null && (qArchLiveData = c1572910qvO.s) != null) {
            qArchLiveData.setValue(null);
        }
        int iOptInt = params.optInt("animation_type", 0);
        int i = 1;
        if (iOptInt != 1) {
            if (iOptInt == 2) {
                i = 5;
            }
        } else {
            i = 3;
        }
        C1567810qnA c1567810qnA2 = this.LIZ;
        if (c1567810qnA2 != null && (fragmentLIZLLL2 = c1567810qnA2.LIZLLL()) != null) {
            AdFeedUIControlVM adFeedUIControlVMLIZ = AdFeedUIControlVM.Companion.LIZ(fragmentLIZLLL2);
            if (adFeedUIControlVMLIZ != null && (c1673830tYA = adFeedUIControlVMLIZ.a) != null) {
                c1673830tYA.postValue(Integer.valueOf(i));
            }
            iReturn.onSuccess(null);
            return;
        }
        iReturn.onFailed(0, "loki context data is null");
    }
}
