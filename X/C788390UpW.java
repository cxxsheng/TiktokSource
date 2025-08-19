package X;

import O.O;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCPTrackService;
import com.bytedance.android.livesdk.gamecp.business.GPAccessGeckoResultType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0UpW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C788390UpW {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(GPAccessGeckoResultType gPAccessGeckoResultType, String str) {
        IGameCPTrackService iGameCPTrackServiceLLLILZ;
        IHostGameCP iHostGameCP = (IHostGameCP) ServiceManager.getService(IHostGameCP.class);
        if (iHostGameCP != null && (iGameCPTrackServiceLLLILZ = iHostGameCP.LLLILZ()) != null) {
            iGameCPTrackServiceLLLILZ.sendLog("dygame_tech_gecko_access_result", MapsKt__MapsKt.mapOf(TuplesKt.to("gecko_access_result", gPAccessGeckoResultType.getValue()), TuplesKt.to("gecko_resource_path", str)));
        }
    }

    public static void LIZ(C1540640q5L c1540640q5L, List list) {
        if (list != null && (!list.isEmpty())) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                try {
                    c1540640q5L.LIZIZ(str);
                    LIZIZ(GPAccessGeckoResultType.SUCCESS, str);
                    new StringBuilder();
                    ALogger.i("GPGeckoHelper", O.C("succeed to find GameCP gecko Resource, relative path: ", str));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.g.bu.gpg", "acc2gecres2", "java/lang/Throwable", ProfileManager.VERSION);
                    LIZIZ(GPAccessGeckoResultType.FAIL, str);
                    String message = th.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    ALogger.e("GPGeckoHelper", O.C("fail to find GameCP gecko Resource, resource, relative path: ", str, ", error msg: ", message));
                }
            }
        }
    }
}
