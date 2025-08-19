package X;

import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.android.gamecp.host_api.HostProxy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11Uk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19551111Uk {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String label, String str, JSONObject jSONObject) {
        C11XA c11xaLJIIJ;
        Intrinsics.checkNotNullParameter(label, "label");
        if (HostProxy.getHostService().getHostDownloadService().LJFF() && (c11xaLJIIJ = C11MF.LIZ.LJIIJ(str)) != null) {
            C19531211Mt.LIZ.getClass();
            AdEventHandler.LJIIJJI(null, label, jSONObject, c11xaLJIIJ);
            return true;
        }
        return false;
    }
}
