package X;

import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.UtilsKt;
import com.bytedance.android.live.browser.jsbridge.state.StateObserver;
import com.bytedance.android.live.browser.jsbridge.state.StateObservingService;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0n7r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1426880n7r extends BaseStatelessMethod<C1426840n7n, String> {
    public StateObservingService a;

    public C1426880n7r() {
        BrowserServiceImpl.Companion.getClass();
        C1426870n7q c1426870n7qLIZ = ((C1455140nrR) BrowserServiceImpl.diComponent).LIZ();
        c1426870n7qLIZ.LIZ.LJI.get();
        this.a = c1426870n7qLIZ.LIZ.LJII.get();
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final String invoke(C1426840n7n c1426840n7n, CallContext callContext) {
        C1426840n7n param = c1426840n7n;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        C1428770nAu c1428770nAu = StateObserver.LJII;
        StateObservingService stateObservingService = this.a;
        if (stateObservingService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateObservingService");
            stateObservingService = null;
        }
        JSONArray jSONArray = new JSONArray();
        List<String> listLIZ = param.LIZ();
        if (listLIZ != null) {
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
        }
        return UtilsKt.LIZJ(StateObserver.Companion.LIZ(stateObservingService, jSONArray));
    }
}
