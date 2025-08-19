package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.order.preres.GResourceDownloadFinishInfo;
import com.bytedance.gamecenter.base.order.preres.GResourceDownloadInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.download.DownloadStatusChangeListener2;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.11Op, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19536011Op implements DownloadStatusChangeListener2 {
    public final Map<Integer, InterfaceC19528811Lv> a = new ConcurrentHashMap();
    public final /* synthetic */ C19536311Os b;

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onInstalled(DownloadShortInfo downloadShortInfo) {
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onIdle() {
        Iterator it = ((ConcurrentHashMap) this.a).entrySet().iterator();
        while (it.hasNext()) {
            DownloadStatusChangeListener downloadStatusChangeListener = (DownloadStatusChangeListener) ((Map.Entry) it.next()).getValue();
            if (downloadStatusChangeListener != null) {
                downloadStatusChangeListener.onIdle();
            }
        }
    }

    public C19536011Op(C19536311Os c19536311Os) {
        this.b = c19536311Os;
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) {
        if (downloadShortInfo == null) {
            C19536311Os c19536311Os = this.b;
            Map<Integer, InterfaceC19528811Lv> map = this.a;
            c19536311Os.getClass();
            C19536311Os.LJIIL(map, null, -3);
            return;
        }
        if (downloadShortInfo.extra == null) {
            C19536311Os c19536311Os2 = this.b;
            Map<Integer, InterfaceC19528811Lv> map2 = this.a;
            c19536311Os2.getClass();
            C19536311Os.LJIIL(map2, downloadShortInfo, -3);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDownloadFinished downloadShortInfo.extra = ");
        sb.append(downloadShortInfo.extra);
        StringBuilderCache.release(sb);
        this.b.LJIILIIL(this.a, downloadShortInfo);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener2
    public final void onWaitingDownloadCompleteHandler(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            C19536311Os c19536311Os = this.b;
            Map<Integer, InterfaceC19528811Lv> map = this.a;
            c19536311Os.getClass();
            C19536311Os.LJIIL(map, null, -3);
            return;
        }
        downloadInfo.toDetailString();
        try {
            C19536311Os c19536311Os2 = this.b;
            int downloadProcess = downloadInfo.getDownloadProcess();
            String targetFilePath = downloadInfo.getTargetFilePath();
            c19536311Os2.getClass();
            DownloadShortInfo downloadShortInfo = new DownloadShortInfo();
            downloadShortInfo.fileName = targetFilePath;
            downloadShortInfo.realPercent = downloadProcess;
            downloadShortInfo.failStatus = 0;
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("game_name", downloadInfo.getTitle());
            jSONObject.putOpt("file_name", downloadInfo.getName());
            downloadShortInfo.extra = jSONObject;
            this.b.LJIILIIL(this.a, downloadShortInfo);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gam1.ba.pre1.GFileDownloader$FileDownloadStatusChangeListener", "onWaitingDownloadCompleteHandler", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0084, code lost:
    
        if ((r1 instanceof java.lang.Boolean) == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0086, code lost:
    
        r1 = (java.lang.Boolean) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0088, code lost:
    
        if (r1 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008e, code lost:
    
        if (r1.booleanValue() != false) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009d A[EDGE_INSN: B:35:0x009d->B:30:0x009d BREAK  A[LOOP:0: B:17:0x0066->B:37:?]] */
    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDownloadFailed(com.ss.android.download.api.model.DownloadShortInfo r9) {
        /*
            r8 = this;
            r2 = 0
            r7 = -1
            if (r9 != 0) goto Lf
            X.11Os r1 = r8.b
            java.util.Map<java.lang.Integer, X.11Lv> r0 = r8.a
            r1.getClass()
            X.C19536311Os.LJIIL(r0, r2, r7)
            return
        Lf:
            org.json.JSONObject r0 = r9.extra
            if (r0 != 0) goto L1e
            X.11Os r1 = r8.b
            java.util.Map<java.lang.Integer, X.11Lv> r0 = r8.a
            r1.getClass()
            X.C19536311Os.LJIIL(r0, r9, r7)
            return
        L1e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onDownloadFailed downloadShortInfo.extra = "
            r1.append(r0)
            org.json.JSONObject r0 = r9.extra
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            org.json.JSONObject r1 = r9.extra
            java.lang.String r0 = "md5"
            java.lang.String r6 = r1.optString(r0)
            X.11Os r1 = r8.b
            org.json.JSONObject r0 = r9.extra
            int r0 = r1.LJII(r0)
            r5 = 1
            if (r0 != r7) goto L9d
            android.content.Context r2 = X.C11NB.LIZ()
            java.lang.String r1 = "sp_game_res_download_failed_flag"
            r0 = 0
            android.content.SharedPreferences r1 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.getSharedPreferences(r2, r1, r0)
            if (r6 == 0) goto L9d
            int r0 = r6.length()
            if (r0 == 0) goto L9d
            java.util.Map r1 = r1.getAll()     // Catch: java.lang.Throwable -> L91
            java.lang.String r0 = "getAll(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L91
            java.util.Set r0 = r1.entrySet()     // Catch: java.lang.Throwable -> L91
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L91
        L66:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L91
            if (r0 == 0) goto L9d
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L91
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> L91
            java.lang.Object r0 = r1.getKey()     // Catch: java.lang.Throwable -> L91
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L91
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L91
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)     // Catch: java.lang.Throwable -> L91
            if (r0 == 0) goto L66
            boolean r0 = r1 instanceof java.lang.Boolean     // Catch: java.lang.Throwable -> L91
            if (r0 == 0) goto L9d
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Throwable -> L91
            if (r1 == 0) goto L9d
            boolean r0 = r1.booleanValue()     // Catch: java.lang.Throwable -> L91
            if (r0 != 0) goto Laf
            goto L9d
        L91:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.gam1.ba.ord.gam71"
            java.lang.String r0 = "gdowfaifla"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L9d:
            org.json.JSONObject r0 = r9.extra
            java.lang.String r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
            int r1 = r9.failStatus
            java.lang.String r0 = "pre_download_failed"
            X.C11P1.LIZ(r1, r0, r2)
            org.json.JSONObject r0 = r9.extra
            X.C11NH.LIZJ(r0, r5)
        Laf:
            X.11Os r0 = r8.b
            java.util.Map<java.lang.Integer, X.11Lv> r4 = r8.a
            int r3 = r9.failStatus
            r0.getClass()
            int r2 = X.C19536311Os.LJIIJ(r9)
            com.ss.android.download.api.model.DownloadShortInfo r1 = new com.ss.android.download.api.model.DownloadShortInfo
            r1.<init>()
            java.lang.String r0 = ""
            r1.fileName = r0
            r1.realPercent = r2
            r1.failStatus = r3
            X.C19536311Os.LJIIL(r4, r1, r7)
            X.11Os r0 = r8.b
            r0.LJIJJLI(r6, r7, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19536011Op.onDownloadFailed(com.ss.android.download.api.model.DownloadShortInfo):void");
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) {
        if (downloadShortInfo == null) {
            C19536311Os c19536311Os = this.b;
            Map<Integer, InterfaceC19528811Lv> map = this.a;
            c19536311Os.getClass();
            C19536311Os.LJIIL(map, null, 4);
            return;
        }
        if (downloadShortInfo.extra == null) {
            C19536311Os c19536311Os2 = this.b;
            Map<Integer, InterfaceC19528811Lv> map2 = this.a;
            c19536311Os2.getClass();
            C19536311Os.LJIIL(map2, downloadShortInfo, 4);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDownloadActive downloadShortInfo.extra = ");
        sb.append(downloadShortInfo.extra);
        StringBuilderCache.release(sb);
        C19536311Os c19536311Os3 = this.b;
        Map<Integer, InterfaceC19528811Lv> map3 = this.a;
        c19536311Os3.getClass();
        C19536311Os.LJIIL(map3, downloadShortInfo, 4);
        this.b.LJIJJLI(downloadShortInfo.extra.optString("md5"), 4, downloadShortInfo);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) {
        if (downloadShortInfo == null) {
            C19536311Os c19536311Os = this.b;
            Map<Integer, InterfaceC19528811Lv> map = this.a;
            c19536311Os.getClass();
            C19536311Os.LJIIL(map, null, -2);
            return;
        }
        JSONObject jSONObject = downloadShortInfo.extra;
        if (jSONObject == null) {
            C19536311Os c19536311Os2 = this.b;
            Map<Integer, InterfaceC19528811Lv> map2 = this.a;
            c19536311Os2.getClass();
            C19536311Os.LJIIL(map2, downloadShortInfo, -2);
            return;
        }
        int iLJII = this.b.LJII(jSONObject);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDownloadPaused downloadShortInfo.extra = ");
        sb.append(downloadShortInfo.extra);
        sb.append(", downloadStatus = ");
        sb.append(iLJII);
        StringBuilderCache.release(sb);
        if (iLJII == -3) {
            C19536311Os c19536311Os3 = this.b;
            Map<Integer, InterfaceC19528811Lv> map3 = this.a;
            c19536311Os3.getClass();
            C19536311Os.LJIIL(map3, downloadShortInfo, -3);
            return;
        }
        C19536311Os c19536311Os4 = this.b;
        Map<Integer, InterfaceC19528811Lv> map4 = this.a;
        c19536311Os4.getClass();
        C19536311Os.LJIIL(map4, downloadShortInfo, -2);
        if (iLJII != -2) {
            C11P1.LIZ(0, "pre_click_pause", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(downloadShortInfo.extra));
        }
        this.b.LJIJJLI(downloadShortInfo.extra.optString("md5"), -2, downloadShortInfo);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDownloadStart start downloadModel = ");
        sb.append(downloadModel);
        StringBuilderCache.release(sb);
        Iterator it = ((ConcurrentHashMap) this.a).entrySet().iterator();
        while (it.hasNext()) {
            DownloadStatusChangeListener downloadStatusChangeListener = (DownloadStatusChangeListener) ((Map.Entry) it.next()).getValue();
            if (downloadStatusChangeListener != null) {
                downloadStatusChangeListener.onDownloadStart(new AdDownloadModel.Builder().build(), null);
            }
        }
        C11P1.LIZ(0, "pre_click_start_res", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(downloadModel.getExtra()));
        JSONObject extra = downloadModel.getExtra();
        if (extra != null) {
            C19536311Os c19536311Os = this.b;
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
            c19536311Os.getClass();
            GResourceDownloadFinishInfo gResourceDownloadFinishInfo = new GResourceDownloadFinishInfo(iOptInt, strOptString4, strOptString5, 0, new GResourceDownloadInfo(strOptString2, Long.valueOf(jOptLong), strOptString3, strOptString, null, strOptString9), strOptString7, strOptString8, zOptBoolean, iOptInt2, strOptString6);
            ((ConcurrentHashMap) c19536311Os.LIZLLL).put(strOptString2, gResourceDownloadFinishInfo);
            C11NH.LIZLLL(strOptString2, C19536311Os.LJ(gResourceDownloadFinishInfo));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("game_");
            sb2.append(strOptString5);
            sb2.append("_");
            sb2.append(strOptString6);
            String strRelease = StringBuilderCache.release(sb2);
            KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_game_res_md5", 0).edit().putString(strOptString, strOptString2).apply();
            KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_game_res_download", 0).edit().putBoolean(strRelease, true).apply();
        }
    }
}
