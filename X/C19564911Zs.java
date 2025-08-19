package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.activity.TTDelegateActivity;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.xiaomi.clientreport.data.Config;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Zs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19564911Zs implements C11ZA {
    public static C19566211a5 LIZ;
    public static InterfaceC1282204tF LIZIZ;

    public final void LIZIZ(int i, int i2, int i3, C11XA c11xa, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("pause_optimise_type", "download_percent_cancel");
            jSONObject.putOpt("pause_optimise_action", str);
            jSONObject.putOpt("download_percent", Integer.valueOf(i));
            jSONObject.putOpt("download_current_bytes", Integer.valueOf(i2));
            jSONObject.putOpt("download_total_bytes", Integer.valueOf(i3));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.pau1.can14", "senpaucan1opt11e", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C19531211Mt.LIZ.getClass();
        AdEventHandler.LJIILJJIL(0, c11xa, "pause_cancel_optimise", jSONObject);
        AdEventHandler.LJIILLIIL(c11xa, "bdal_cancel_pause_retain_optimise", jSONObject);
    }

    /* JADX WARN: Type inference failed for: r14v0, types: [X.11a5] */
    @Override // X.C11ZA
    public final boolean LIZ(final C11XA c11xa, int i, final InterfaceC19563411Zd interfaceC19563411Zd, boolean z, final Context context, DownloadInfo downloadInfo) {
        JSONObject jSONObjectLJIIIZ;
        boolean z2;
        String str;
        JSONObject jSONObjectLJIIIZ2;
        if (c11xa == null) {
            return false;
        }
        C19567811aL c19567811aL = C19565611Zz.LIZ;
        C11PA c11pa = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
        if (!c11xa.LJJLI ? c11xa.LIZ.LIZJ ? ((c11pa == null || c11pa.getTTDownloaderAdSettings().optInt("cancel_pause_optimise_download_percent_retain_switch", 0) != 1) && C11X4.LJIILIIL(c11xa).optInt("cancel_pause_optimise_download_percent_retain_switch", 0) != 1) || !c11xa.LIZJ.LJIIIZ : (jSONObjectLJIIIZ = C11X4.LJIIIZ()) == null || jSONObjectLJIIIZ.optInt("cancel_pause_optimise_download_percent_retain_switch", 0) != 1 : (jSONObjectLJIIIZ2 = C11X4.LJIIIZ()) == null ? C11X4.LJIILIIL(c11xa).optInt("cancel_pause_optimise_download_percent_retain_switch", 0) != 1 : jSONObjectLJIIIZ2.optInt("cancel_pause_optimise_download_percent_retain_switch", 0) != 1) {
            return false;
        }
        long curBytes = downloadInfo.getCurBytes();
        long totalBytes = downloadInfo.getTotalBytes();
        if (curBytes <= 0 || totalBytes <= 0) {
            return false;
        }
        final int iLIZJ = C11YT.LIZJ(downloadInfo.getId(), (int) ((100 * curBytes) / totalBytes), totalBytes);
        final int i2 = (int) (curBytes / Config.DEFAULT_MAX_FILE_LENGTH);
        int iOptInt = 50;
        if (!c11xa.LIZ.LIZJ) {
            JSONObject jSONObjectLJIIIZ3 = C11X4.LJIIIZ();
            if (jSONObjectLJIIIZ3 != null) {
                iOptInt = jSONObjectLJIIIZ3.optInt("cancel_pause_optimise_download_percent_value", 50);
            }
        } else {
            iOptInt = C11X4.LJIILIIL(c11xa).optInt("cancel_pause_optimise_download_percent_value", 50);
        }
        if (iLIZJ > iOptInt) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZ = new InterfaceC1282104tE() { // from class: X.11a5
            @Override // X.InterfaceC1282104tE
            public final void cancel() throws JSONException {
                C19564911Zs.LIZ = null;
                this.LJFF.LIZIZ(iLIZJ, i2, i2, c11xa, "cancel");
                interfaceC19563411Zd.LIZ(c11xa);
            }

            @Override // X.InterfaceC1282104tE
            public final void confirm() throws JSONException {
                C19564911Zs.LIZ = null;
                this.LJFF.LIZIZ(iLIZJ, i2, i2, c11xa, "confirm");
            }
        };
        long jLIZIZ = C11YT.LIZIZ(c11xa.LJFF, curBytes, totalBytes);
        String strLJIIZILJ = C11ZL.LJIIZILJ(jLIZIZ);
        C11ZL.LJIIZILJ(totalBytes);
        if (z2) {
            str = String.format("该任务已下载%s，仅需%s即可下载完成，是否继续？", strLJIIZILJ, C11ZL.LJIIZILJ(totalBytes - jLIZIZ));
        } else {
            str = String.format("该任务已下载%s，即将下载完成，是否继续下载？", strLJIIZILJ);
        }
        LIZIZ = new InterfaceC1282204tF() { // from class: X.11ZW
            @Override // X.InterfaceC1282204tF
            public final void delete() throws JSONException {
                C19564911Zs c19564911Zs = this.LIZ;
                Context context2 = context;
                C11XA c11xa2 = c11xa;
                int i3 = iLIZJ;
                int i4 = i2;
                int i5 = i2;
                c19564911Zs.getClass();
                C19564911Zs.LIZ = null;
                InterfaceC1282204tF interfaceC1282204tF = C19561011Yf.LIZ().LIZIZ;
                if (interfaceC1282204tF != null) {
                    interfaceC1282204tF.delete();
                } else {
                    C19567811aL c19567811aL2 = C19565611Zz.LIZ;
                    InterfaceC19562711Yw interfaceC19562711Yw = (InterfaceC19562711Yw) C19565611Zz.LIZIZ(InterfaceC19562711Yw.class);
                    if (interfaceC19562711Yw != null) {
                        interfaceC19562711Yw.LIZ(context2, c11xa2.LIZ, c11xa2.LIZJ, c11xa2.LIZIZ);
                    }
                }
                c19564911Zs.LIZIZ(i3, i4, i5, c11xa2, "delete");
            }
        };
        String strOptString = C11X4.LJIILIIL(c11xa).optString("cancel_pause_optimise_new_button_text");
        C11PA c11pa2 = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
        if (TextUtils.isEmpty(strOptString)) {
            strOptString = "管理";
            if (c11pa2 != null) {
                strOptString = c11pa2.getTTDownloaderAdSettings().optString("cancel_pause_optimise_new_button_text", "管理");
            }
        }
        TTDelegateActivity.LIZLLL(c11xa, 20, str, "继续", "暂停", strOptString, z, context);
        c11xa.LJJLIIIIJ++;
        return true;
    }
}
