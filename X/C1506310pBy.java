package X;

import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pBy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1506310pBy extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "videoPlayControl";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        if (params.isNull("switch")) {
            iReturn.onFailed(0, "has no param [switch].");
            return;
        }
        if (params.optBoolean("switch")) {
            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
        } else {
            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
        }
        iReturn.onSuccess("success");
    }
}
