package X;

import com.bytedance.android.livesdk.chatroom.VSDataContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;

/* renamed from: X.05y3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1566805y3 {
    @JvmStatic
    public static VSDataContext LIZ() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(VSDataContext.class);
        if (!(c1627510sLSLJFF instanceof VSDataContext)) {
            c1627510sLSLJFF = null;
        }
        VSDataContext vSDataContext = (VSDataContext) c1627510sLSLJFF;
        if (vSDataContext == null) {
            C1566805y3 c1566805y3 = VSDataContext.f6253m;
        }
        return vSDataContext;
    }

    @JvmStatic
    public static VSDataContext LIZIZ(DataCenter dataCenter) {
        C1627510sLS c1627510sLS = null;
        if (dataCenter == null) {
            return null;
        }
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(dataCenter);
        if (c1627510sLSLJFF instanceof VSDataContext) {
            c1627510sLS = c1627510sLSLJFF;
        }
        VSDataContext vSDataContext = (VSDataContext) c1627510sLS;
        if (vSDataContext == null) {
            C1566805y3 c1566805y3 = VSDataContext.f6253m;
        }
        return vSDataContext;
    }
}
