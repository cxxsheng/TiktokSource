package X;

import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;

/* renamed from: X.06f9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1704406f9 {
    @JvmStatic
    public static ReplayDataContext LIZ() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(ReplayDataContext.class);
        if (!(c1627510sLSLJFF instanceof ReplayDataContext)) {
            c1627510sLSLJFF = null;
        }
        return (ReplayDataContext) c1627510sLSLJFF;
    }

    @JvmStatic
    public static ReplayDataContext LIZIZ(DataCenter dataCenter) {
        C1627510sLS c1627510sLS = null;
        if (dataCenter == null) {
            return null;
        }
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(dataCenter);
        if (c1627510sLSLJFF instanceof ReplayDataContext) {
            c1627510sLS = c1627510sLSLJFF;
        }
        return (ReplayDataContext) c1627510sLS;
    }
}
