package X;

import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Zq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19564711Zq implements C11ZA {
    public static C19566111a4 LIZ;
    public static InterfaceC1282204tF LIZIZ;

    public final void LIZIZ(int i, int i2, int i3, C11XA c11xa, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("pause_optimise_type", "apk_size_cancel");
            jSONObject.putOpt("pause_optimise_action", str);
            jSONObject.putOpt("download_percent", Integer.valueOf(i));
            jSONObject.putOpt("download_current_bytes", Integer.valueOf(i2));
            jSONObject.putOpt("download_total_bytes", Integer.valueOf(i3));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.pau1.can13", "senpaucan1opt11e", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C19531211Mt.LIZ.getClass();
        AdEventHandler.LJIILJJIL(0, c11xa, "pause_cancel_optimise", jSONObject);
        AdEventHandler.LJIILLIIL(c11xa, "bdal_cancel_pause_retain_optimise", jSONObject);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001e, code lost:
    
        r8 = X.C11YT.LIZIZ(r25.getId(), r25.getCurBytes(), r25.getTotalBytes());
        r2 = r25.getTotalBytes();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
    
        if (r8 <= 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
    
        if (r2 <= 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        r5 = 100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        if (r20.LIZ.LIZJ != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0046, code lost:
    
        r0 = X.C11X4.LJIIIZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
    
        if (r0 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
    
        r5 = r0.optInt("cancel_pause_optimise_apk_size", 100);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0057, code lost:
    
        if (r2 > ((r5 * 1024) * 1024)) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0059, code lost:
    
        r14 = X.C11YT.LIZJ(r25.getId(), (int) ((100 * r8) / r2), r2);
        r0 = (int) (r8 / com.xiaomi.clientreport.data.Config.DEFAULT_MAX_FILE_LENGTH);
        X.C19564711Zq.LIZ = new X.C19566111a4(r19, r14, r0, r0, r20, r22);
        r12 = java.lang.String.format("该下载任务仅需%s，即将下载完成，是否继续下载？", X.C11ZL.LJIIZILJ(r2 - r8));
        X.C19564711Zq.LIZIZ = new X.C11ZV(r19, r24, r20, r14, r0, r0);
        r0 = X.C19565611Zz.LIZ;
        r3 = (X.C11PA) X.C19565611Zz.LIZIZ(X.C11PA.class);
        r15 = X.C11X4.LJIILIIL(r20).optString("cancel_pause_optimise_new_button_text");
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b3, code lost:
    
        if (android.text.TextUtils.isEmpty(r15) == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b5, code lost:
    
        r15 = "管理";
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b7, code lost:
    
        if (r3 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b9, code lost:
    
        r15 = r3.getTTDownloaderAdSettings().optString("cancel_pause_optimise_new_button_text", "管理");
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c1, code lost:
    
        com.bytedance.android.gamecp.download.activity.TTDelegateActivity.LIZLLL(r20, 21, r12, "继续", "暂停", r15, r23, r24);
        r20.LJJJLZIJ = true;
        r20.LJJLIIIIJ++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d4, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d5, code lost:
    
        r5 = X.C11X4.LJIILIIL(r20).optInt("cancel_pause_optimise_apk_size", 100);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0127, code lost:
    
        return false;
     */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.11a4] */
    @Override // X.C11ZA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(final X.C11XA r20, int r21, final X.InterfaceC19563411Zd r22, boolean r23, final android.content.Context r24, com.ss.android.socialbase.downloader.model.DownloadInfo r25) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19564711Zq.LIZ(X.11XA, int, X.11Zd, boolean, android.content.Context, com.ss.android.socialbase.downloader.model.DownloadInfo):boolean");
    }
}
