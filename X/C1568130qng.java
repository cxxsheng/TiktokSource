package X;

import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qng, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1568130qng extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "dislike_and_delete_video";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        boolean z;
        Aweme awemeLIZIZ;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("item_id");
        Intrinsics.checkNotNull(strOptString);
        if (strOptString.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1567810qnA c1567810qnA = this.LIZ;
            if (c1567810qnA != null) {
                awemeLIZIZ = c1567810qnA.LIZIZ();
            } else {
                awemeLIZIZ = null;
            }
            EventBusWrapper.post(new DeleteAwemeEvent(awemeLIZIZ, "homepage_hot"));
            iReturn.onSuccess(null);
            return;
        }
        if (strOptString.length() > 0) {
            Aweme aweme = new Aweme();
            aweme.setAid(strOptString);
            EventBusWrapper.post(new DeleteAwemeEvent(aweme, "homepage_hot"));
            iReturn.onSuccess(null);
        }
    }
}
