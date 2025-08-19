package X;

import android.content.Context;
import com.bytedance.ies.android.base.runtime.depend.IUserDepend;
import com.bytedance.sdk.xbridge.cn.storage.utils.UserDomainNativeProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qh5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1564040qh5 extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "x.setUserDomainStorageItem";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        String userId;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Context contextLIZLLL = LIZLLL();
        if (contextLIZLLL == null) {
            iReturn.onFailed(0, "context is null");
            return;
        }
        String strOptString = params.optString("key");
        Object objOpt = params.opt("data");
        long jOptLong = params.optLong("expiredTime");
        IUserDepend iUserDepend = C1544500qBZ.LJIIJ;
        if (iUserDepend != null && iUserDepend.hasLogin()) {
            IUserDepend iUserDepend2 = C1544500qBZ.LJIIJ;
            if (iUserDepend2 != null && (userId = iUserDepend2.getUserId()) != null && userId.length() != 0) {
                if (strOptString != null && strOptString.length() != 0) {
                    if (UserDomainNativeProviderFactory.providerUserDomainNativeStorage(contextLIZLLL).setUserDomainStorageItem(userId, strOptString, objOpt, Long.valueOf(jOptLong), "x.setUserDomainStorageItem", "feed_loki")) {
                        iReturn.onSuccess("success");
                        return;
                    } else {
                        iReturn.onFailed(0, "Write failed for unknown reasons. Check data type First.");
                        return;
                    }
                }
                iReturn.onFailed(0, "key is null or empty");
                return;
            }
            iReturn.onFailed(0, "The user ID cannot be empty or null");
            return;
        }
        iReturn.onFailed(0, "The user is not logged in");
    }
}
