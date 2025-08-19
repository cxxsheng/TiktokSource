package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qnT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1568000qnT extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "showNativeInfoArea";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        int i;
        Fragment fragmentLIZLLL;
        C1673830tYA<Integer> c1673830tYA;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        int iOptInt = params.optInt("animation_type", 0);
        if (iOptInt != 1) {
            i = 2;
            if (iOptInt == 2) {
                i = 6;
            }
        } else {
            i = 4;
        }
        C1567810qnA c1567810qnA = this.LIZ;
        if (c1567810qnA != null && (fragmentLIZLLL = c1567810qnA.LIZLLL()) != null) {
            AdFeedUIControlVM adFeedUIControlVMLIZ = AdFeedUIControlVM.Companion.LIZ(fragmentLIZLLL);
            if (adFeedUIControlVMLIZ != null && (c1673830tYA = adFeedUIControlVMLIZ.a) != null) {
                c1673830tYA.postValue(Integer.valueOf(i));
            }
            iReturn.onSuccess(null);
            return;
        }
        iReturn.onFailed(0, "loki context data is null");
    }
}
