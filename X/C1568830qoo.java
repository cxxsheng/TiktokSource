package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qoo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1568830qoo extends AbstractC1569050qpA {
    public final String LIZIZ = "anchorClick";

    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        Fragment fragmentLIZLLL;
        C1673550tXi c1673550tXi;
        QArchLiveData<C18DY> qArchLiveData;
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
        if (viewModelProviderLIZ != null && (c1673550tXi = (C1673550tXi) viewModelProviderLIZ.get(C1673550tXi.class)) != null && (qArchLiveData = c1673550tXi.a) != null) {
            qArchLiveData.setValue(new C18DY(params.optString("tag"), params.optString("refer"), params.optJSONObject("ad_extra_data")));
        }
        iReturn.onSuccess("success");
    }
}
