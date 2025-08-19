package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qnj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1568160qnj extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "diggUser";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        Fragment fragmentLIZLLL;
        C1673830tYA<String> c1673830tYA;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        C1567810qnA c1567810qnA = this.LIZ;
        if (c1567810qnA != null && (fragmentLIZLLL = c1567810qnA.LIZLLL()) != null) {
            AdFeedUIControlVM adFeedUIControlVMLIZ = AdFeedUIControlVM.Companion.LIZ(fragmentLIZLLL);
            if (adFeedUIControlVMLIZ != null && (c1673830tYA = adFeedUIControlVMLIZ.l) != null) {
                c1673830tYA.setValue("");
            }
            iReturn.onSuccess(null);
            return;
        }
        iReturn.onFailed(0, "loki context data is null");
    }
}
