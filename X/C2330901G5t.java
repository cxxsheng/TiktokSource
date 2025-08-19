package X;

import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.ecg.EcgNetWorkStreamHelper;
import com.ss.android.ugc.aweme.ecg.EcgServiceApi;
import com.ss.android.ugc.aweme.ecg.EnableEcg;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G5t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2330901G5t {
    public static void LIZ() {
        if (!EnableEcg.LIZ()) {
            return;
        }
        C1G68 c1g68 = C2330881G5r.LIZLLL;
        C1G6F c1g6f = new C1G6F() { // from class: X.1G5u
            @Override // X.C1G6F
            public final void i(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                ToolsLogUtil.i(C0RLE.LIZIZ, tag, msg);
            }
        };
        c1g68.getClass();
        C2330881G5r.LIZIZ = c1g6f;
        C2330881G5r.LIZJ = new InterfaceC2330861G5p() { // from class: X.0U7r
            public final Map<String, String> LIZ = new LinkedHashMap();

            @Override // X.InterfaceC2330861G5p
            public final Map<String, String> LIZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC2330861G5p
            public final String getCreationId() {
                String creationId;
                InterfaceC771390U7q interfaceC771390U7q = C717940RzB.LIZ;
                if (interfaceC771390U7q == null || (creationId = interfaceC771390U7q.getCreationId()) == null) {
                    return "";
                }
                return creationId;
            }

            @Override // X.InterfaceC2330861G5p
            public final String getAppId() {
                Lazy<EcgServiceApi> lazy = EcgNetWorkStreamHelper.LIZ;
                return String.valueOf(((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZ());
            }

            @Override // X.InterfaceC2330861G5p
            public final String getDeviceId() {
                C2268221DjV.LIZ().getApplicationService().getClass();
                String serverDeviceId = TeaAgent.getServerDeviceId();
                Intrinsics.checkNotNullExpressionValue(serverDeviceId, "getDeviceId(...)");
                return serverDeviceId;
            }
        };
    }
}
