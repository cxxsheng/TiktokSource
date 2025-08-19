package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GResourceDownloadFinishInfo;
import com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GResourceDownloadInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.11Oq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19536111Oq implements C11PT {
    public final Map<Integer, InterfaceC19536711Ow> LIZ = new ConcurrentHashMap();
    public final /* synthetic */ C19536211Or LIZIZ;

    @Override // X.InterfaceC19536711Ow
    public final void LIZJ(C11PW c11pw) {
    }

    public C19536111Oq(C19536211Or c19536211Or) {
        this.LIZIZ = c19536211Or;
    }

    @Override // X.InterfaceC19536711Ow
    public final void LJFF(boolean z) {
        C11LO.LIZ("GFileDownloader", "onIdle");
        Iterator it = ((ConcurrentHashMap) this.LIZ).entrySet().iterator();
        while (it.hasNext()) {
            InterfaceC19536711Ow interfaceC19536711Ow = (InterfaceC19536711Ow) ((Map.Entry) it.next()).getValue();
            if (interfaceC19536711Ow != null) {
                interfaceC19536711Ow.LJFF(z);
            }
        }
    }

    @Override // X.InterfaceC19536711Ow
    public final void LJIIIIZZ(C11PW c11pw) {
        C11LO.LIZ("GFileDownloader", "onDownloadFinished start");
        if (c11pw == null) {
            C11LO.LIZ("GFileDownloader", "onDownloadFinished downloadShortInfo 为空");
            C19536211Or c19536211Or = this.LIZIZ;
            Map<Integer, InterfaceC19536711Ow> map = this.LIZ;
            c19536211Or.getClass();
            C19536211Or.LJIILJJIL(map, null, -3);
            return;
        }
        if (c11pw.LJIIJJI == null) {
            C11LO.LIZ("GFileDownloader", "onDownloadFinished downloadShortInfo.extra 为空");
            C19536211Or c19536211Or2 = this.LIZIZ;
            Map<Integer, InterfaceC19536711Ow> map2 = this.LIZ;
            c19536211Or2.getClass();
            C19536211Or.LJIILJJIL(map2, c11pw, -3);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDownloadFinished downloadShortInfo.extra = ");
        sb.append(c11pw.LJIIJJI);
        C11LO.LIZ("GFileDownloader", StringBuilderCache.release(sb));
        this.LIZIZ.LJIILL(this.LIZ, c11pw);
    }

    @Override // X.C11PT
    public final void onWaitingDownloadCompleteHandler(DownloadInfo downloadInfo) {
        C11LO.LIZ("GFileDownloader", "onWaitingDownloadCompleteHandler start");
        if (downloadInfo == null) {
            C11LO.LIZ("GFileDownloader", "onWaitingDownloadCompleteHandler downloadInfo 为空");
            C19536211Or.LJIILJJIL(this.LIZ, null, -3);
            return;
        }
        C11LO.LIZ("GFileDownloader", O.C("onWaitingDownloadCompleteHandler downloadInfo = ", downloadInfo.toDetailString()));
        try {
            int downloadProcess = downloadInfo.getDownloadProcess();
            String targetFilePath = downloadInfo.getTargetFilePath();
            C11PW c11pw = new C11PW();
            c11pw.LJ = targetFilePath;
            c11pw.LJIIIIZZ = downloadProcess;
            c11pw.LJFF = 0;
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("game_name", downloadInfo.getTitle());
            jSONObject.putOpt("file_name", downloadInfo.getName());
            c11pw.LJIIJJI = jSONObject;
            this.LIZIZ.LJIILL(this.LIZ, c11pw);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.gameresource.pre1.GameFileDownloader$FileDownloadStatusChangeListener", "onWaitingDownloadCompleteHandler", "java/lang/Throwable", ProfileManager.VERSION);
            C11LO.LIZIZ("GFileDownloader", "onWaitingDownloadCompleteHandler exception = ", th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0099, code lost:
    
        if ((r1 instanceof java.lang.Boolean) == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x009b, code lost:
    
        r1 = (java.lang.Boolean) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009d, code lost:
    
        if (r1 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a3, code lost:
    
        if (r1.booleanValue() != false) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b9 A[EDGE_INSN: B:35:0x00b9->B:30:0x00b9 BREAK  A[LOOP:0: B:17:0x007b->B:37:?]] */
    @Override // X.InterfaceC19536711Ow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C11PW r9) {
        /*
            r8 = this;
            java.lang.String r3 = "GFileDownloader"
            java.lang.String r0 = "onDownloadFailed start"
            X.C11LO.LIZ(r3, r0)
            r2 = 0
            r7 = -1
            if (r9 != 0) goto L1b
            java.lang.String r0 = "onDownloadFailed downloadShortInfo is null"
            X.C11LO.LIZ(r3, r0)
            X.11Or r1 = r8.LIZIZ
            java.util.Map<java.lang.Integer, X.11Ow> r0 = r8.LIZ
            r1.getClass()
            X.C19536211Or.LJIILJJIL(r0, r2, r7)
            return
        L1b:
            org.json.JSONObject r0 = r9.LJIIJJI
            if (r0 != 0) goto L2f
            java.lang.String r0 = "onDownloadFailed downloadShortInfo.extra is null"
            X.C11LO.LIZ(r3, r0)
            X.11Or r1 = r8.LIZIZ
            java.util.Map<java.lang.Integer, X.11Ow> r0 = r8.LIZ
            r1.getClass()
            X.C19536211Or.LJIILJJIL(r0, r9, r7)
            return
        L2f:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onDownloadFailed downloadShortInfo.extra = "
            r1.append(r0)
            org.json.JSONObject r0 = r9.LJIIJJI
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C11LO.LIZ(r3, r0)
            org.json.JSONObject r1 = r9.LJIIJJI
            java.lang.String r0 = "md5"
            java.lang.String r6 = r1.optString(r0)
            X.11Or r1 = r8.LIZIZ
            org.json.JSONObject r0 = r9.LJIIJJI
            int r0 = r1.LJIIIZ(r0)
            r5 = 1
            if (r0 != r7) goto Lb9
            android.content.Context r2 = X.C11NV.LIZ()
            java.lang.String r1 = "sp_game_res_download_failed_flag"
            r0 = 0
            android.content.SharedPreferences r1 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.getSharedPreferences(r2, r1, r0)
            if (r6 == 0) goto Lb9
            int r0 = r6.length()
            if (r0 == 0) goto Lb9
            java.util.Map r1 = r1.getAll()     // Catch: java.lang.Throwable -> La6
            java.lang.String r0 = "getAll(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> La6
            java.util.Set r0 = r1.entrySet()     // Catch: java.lang.Throwable -> La6
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> La6
        L7b:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> La6
            if (r0 == 0) goto Lb9
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> La6
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> La6
            java.lang.Object r0 = r1.getKey()     // Catch: java.lang.Throwable -> La6
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> La6
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> La6
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)     // Catch: java.lang.Throwable -> La6
            if (r0 == 0) goto L7b
            boolean r0 = r1 instanceof java.lang.Boolean     // Catch: java.lang.Throwable -> La6
            if (r0 == 0) goto Lb9
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Throwable -> La6
            if (r1 == 0) goto Lb9
            boolean r0 = r1.booleanValue()     // Catch: java.lang.Throwable -> La6
            if (r0 != 0) goto Lcb
            goto Lb9
        La6:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.g.bu.orderdownload.ord.ut.gam71"
            java.lang.String r0 = "gdowfaifla"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r1 = "GameRecordSpUtils"
            java.lang.String r0 = "getDownloadFailedFlag exception "
            X.C11LO.LIZIZ(r1, r0, r4)
        Lb9:
            org.json.JSONObject r0 = r9.LJIIJJI
            java.lang.String r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
            int r1 = r9.LJFF
            java.lang.String r0 = "pre_download_failed"
            X.C11P0.LIZ(r1, r0, r2)
            org.json.JSONObject r0 = r9.LJIIJJI
            X.C11NI.LIZJ(r0, r5)
        Lcb:
            X.11Or r0 = r8.LIZIZ
            java.util.Map<java.lang.Integer, X.11Ow> r2 = r8.LIZ
            int r1 = r9.LJFF
            r0.getClass()
            int r0 = X.C19536211Or.LJIIL(r9)
            X.C19536211Or.LJIJ(r1, r0, r2)
            X.11Or r0 = r8.LIZIZ
            r0.LJJI(r6, r7, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19536111Oq.LIZIZ(X.11PW):void");
    }

    @Override // X.InterfaceC19536711Ow
    public final void LIZ(C11UM c11um) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDownloadStart start downloadModel = ");
        sb.append(c11um);
        C11LO.LIZ("GFileDownloader", StringBuilderCache.release(sb));
        Iterator it = ((ConcurrentHashMap) this.LIZ).entrySet().iterator();
        while (it.hasNext()) {
            InterfaceC19536711Ow interfaceC19536711Ow = (InterfaceC19536711Ow) ((Map.Entry) it.next()).getValue();
            if (interfaceC19536711Ow != null) {
                interfaceC19536711Ow.LIZ(new C11P8().LIZ);
            }
        }
        C11P0.LIZ(0, "pre_click_start_res", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c11um.getExtra()));
        JSONObject extra = c11um.getExtra();
        if (extra != null) {
            C19536211Or c19536211Or = this.LIZIZ;
            String strOptString = extra.optString("download_url");
            String strOptString2 = extra.optString("md5");
            long jOptLong = extra.optLong("size");
            String strOptString3 = extra.optString("pkg");
            String strOptString4 = extra.optString("save_path");
            String strOptString5 = extra.optString("game_id");
            String strOptString6 = extra.optString("user_id");
            int iOptInt = extra.optInt("type");
            String strOptString7 = extra.optString(Constants.PACKAGE_NAME);
            String strOptString8 = extra.optString("game_name");
            boolean zOptBoolean = extra.optBoolean("only_wifi");
            int iOptInt2 = extra.optInt("token");
            String strOptString9 = extra.optString("start_toast");
            c19536211Or.getClass();
            GResourceDownloadFinishInfo gResourceDownloadFinishInfo = new GResourceDownloadFinishInfo(iOptInt, strOptString4, strOptString5, 0, new GResourceDownloadInfo(strOptString2, Long.valueOf(jOptLong), strOptString3, strOptString, null, strOptString9), strOptString7, strOptString8, zOptBoolean, iOptInt2, strOptString6);
            ((ConcurrentHashMap) c19536211Or.LIZLLL).put(strOptString2, gResourceDownloadFinishInfo);
            C11NI.LIZLLL(strOptString2, C19536211Or.LJI(gResourceDownloadFinishInfo));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("game_");
            sb2.append(strOptString5);
            sb2.append("_");
            sb2.append(strOptString6);
            String strRelease = StringBuilderCache.release(sb2);
            KevaSpAopHook.getSharedPreferences(C11NV.LIZ(), "sp_game_res_md5", 0).edit().putString(strOptString, strOptString2).apply();
            KevaSpAopHook.getSharedPreferences(C11NV.LIZ(), "sp_game_res_download", 0).edit().putBoolean(strRelease, true).apply();
        }
    }

    @Override // X.InterfaceC19536711Ow
    public final void LJI(C11PW c11pw, int i) {
        C11LO.LIZ("GFileDownloader", "onDownloadActive start");
        if (c11pw == null) {
            C11LO.LIZ("GFileDownloader", "onDownloadActive downloadShortInfo is null");
            C19536211Or c19536211Or = this.LIZIZ;
            Map<Integer, InterfaceC19536711Ow> map = this.LIZ;
            c19536211Or.getClass();
            C19536211Or.LJIILJJIL(map, null, 4);
            return;
        }
        if (c11pw.LJIIJJI == null) {
            C11LO.LIZ("GFileDownloader", "onDownloadActive downloadShortInfo.extra is null");
            C19536211Or c19536211Or2 = this.LIZIZ;
            Map<Integer, InterfaceC19536711Ow> map2 = this.LIZ;
            c19536211Or2.getClass();
            C19536211Or.LJIILJJIL(map2, c11pw, 4);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDownloadActive downloadShortInfo.extra = ");
        sb.append(c11pw.LJIIJJI);
        C11LO.LIZ("GFileDownloader", StringBuilderCache.release(sb));
        C19536211Or c19536211Or3 = this.LIZIZ;
        Map<Integer, InterfaceC19536711Ow> map3 = this.LIZ;
        c19536211Or3.getClass();
        C19536211Or.LJIILJJIL(map3, c11pw, 4);
        this.LIZIZ.LJJI(c11pw.LJIIJJI.optString("md5"), 4, c11pw);
    }

    @Override // X.InterfaceC19536711Ow
    public final void LJ(C11PW c11pw, int i) {
        C11LO.LIZ("GFileDownloader", "onDownloadPaused start");
        if (c11pw == null) {
            C11LO.LIZ("GFileDownloader", "onDownloadPaused downloadShortInfo is null");
            C19536211Or c19536211Or = this.LIZIZ;
            Map<Integer, InterfaceC19536711Ow> map = this.LIZ;
            c19536211Or.getClass();
            C19536211Or.LJIILJJIL(map, null, -2);
            return;
        }
        JSONObject jSONObject = c11pw.LJIIJJI;
        if (jSONObject == null) {
            C11LO.LIZ("GFileDownloader", "onDownloadPaused downloadShortInfo.extra is null");
            C19536211Or c19536211Or2 = this.LIZIZ;
            Map<Integer, InterfaceC19536711Ow> map2 = this.LIZ;
            c19536211Or2.getClass();
            C19536211Or.LJIILJJIL(map2, c11pw, -2);
            return;
        }
        int iLJIIIZ = this.LIZIZ.LJIIIZ(jSONObject);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDownloadPaused downloadShortInfo.extra = ");
        sb.append(c11pw.LJIIJJI);
        sb.append(", downloadStatus = ");
        sb.append(iLJIIIZ);
        C11LO.LIZ("GFileDownloader", StringBuilderCache.release(sb));
        if (iLJIIIZ == -3) {
            C11LO.LIZ("GFileDownloader", "onDownloadPaused 本地保存的状态为完成 回调下载完成");
            C19536211Or c19536211Or3 = this.LIZIZ;
            Map<Integer, InterfaceC19536711Ow> map3 = this.LIZ;
            c19536211Or3.getClass();
            C19536211Or.LJIILJJIL(map3, c11pw, -3);
            return;
        }
        C19536211Or c19536211Or4 = this.LIZIZ;
        Map<Integer, InterfaceC19536711Ow> map4 = this.LIZ;
        c19536211Or4.getClass();
        C19536211Or.LJIILJJIL(map4, c11pw, -2);
        if (iLJIIIZ != -2) {
            C11P0.LIZ(0, "pre_click_pause", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c11pw.LJIIJJI));
        }
        this.LIZIZ.LJJI(c11pw.LJIIJJI.optString("md5"), -2, c11pw);
    }
}
