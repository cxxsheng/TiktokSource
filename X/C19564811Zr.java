package X;

import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Zr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19564811Zr {
    public static InterfaceC1282104tE LIZ;
    public static InterfaceC1282204tF LIZIZ;
    public static final String LIZJ = C19564811Zr.class.getSimpleName();

    public static void LIZ(int i, int i2, int i3, C11XA c11xa, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("pause_optimise_type", "reserve_wifi");
            jSONObject.putOpt("pause_optimise_action", str);
            jSONObject.putOpt("download_percent", Integer.valueOf(i));
            jSONObject.putOpt("download_current_bytes", Integer.valueOf(i2));
            jSONObject.putOpt("download_total_bytes", Integer.valueOf(i3));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.rev15", "senres15wifcan1use", "org/json/JSONException", ProfileManager.VERSION);
            C11W1.LJFF(LIZJ, "sendReserveWifiCancelUserEvent", "在生成JSONObject的过程中发生了异常");
        }
        C19531211Mt.LIZ.getClass();
        AdEventHandler.LJIILLIIL(c11xa, "bdal_cancel_pause_retain_optimise", jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(final X.C11XA r12, com.ss.android.socialbase.downloader.model.DownloadInfo r13, int r14, final X.InterfaceC19563411Zd r15, final boolean r16, boolean r17, final android.content.Context r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19564811Zr.LIZIZ(X.11XA, com.ss.android.socialbase.downloader.model.DownloadInfo, int, X.11Zd, boolean, boolean, android.content.Context):boolean");
    }
}
