package X;

import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.live_ad.utils.LiveAdUtilsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qo4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1568370qo4 extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "feed_double_click";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        Fragment fragmentLIZLLL;
        C1673830tYA<MotionEvent> c1673830tYA;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        C1567810qnA c1567810qnA = this.LIZ;
        if (c1567810qnA != null && (fragmentLIZLLL = c1567810qnA.LIZLLL()) != null && params.has("x") && params.has("y")) {
            MotionEvent motionEventObtain = MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, LiveAdUtilsKt.LIZJ(fragmentLIZLLL.getContext(), (float) params.optDouble("x")), LiveAdUtilsKt.LIZJ(fragmentLIZLLL.getContext(), (float) params.optDouble("y")), 0);
            AdFeedUIControlVM adFeedUIControlVMLIZ = AdFeedUIControlVM.Companion.LIZ(fragmentLIZLLL);
            if (adFeedUIControlVMLIZ != null && (c1673830tYA = adFeedUIControlVMLIZ.j) != null) {
                c1673830tYA.postValue(motionEventObtain);
            }
            iReturn.onSuccess(null);
            return;
        }
        iReturn.onFailed(0, "loki context data is null");
    }
}
