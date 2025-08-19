package X;

import Y.ARunnableS171S0200000_40;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.playereventreporter.VideoInfo;
import com.ss.android.ugc.aweme.video.preload.enginepreloader.EnginePreloader;
import com.ss.android.ugc.playerkit.cache.ICacheManager;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.DataLoaderListener;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.utils.DataLoaderCDNLog;
import com.ss.ttvideoengine.utils.Error;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13Rs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20053713Rs implements DataLoaderListener {
    public final /* synthetic */ EnginePreloader LIZ;

    @Override // com.ss.ttvideoengine.DataLoaderListener
    public final String apiStringForFetchVideoModel(Map<String, String> map, String str, Resolution resolution) {
        return null;
    }

    @Override // com.ss.ttvideoengine.DataLoaderListener
    public final String authStringForFetchVideoModel(String str, Resolution resolution) {
        return null;
    }

    @Override // com.ss.ttvideoengine.DataLoaderListener
    public final void dataLoaderError(String str, int i, Error error) {
    }

    @Override // com.ss.ttvideoengine.DataLoaderListener
    public final void onLogInfoToMonitor(int i, String str, JSONObject jSONObject) {
    }

    @Override // com.ss.ttvideoengine.DataLoaderListener
    public final void onMultiNetworkSwitch(String str, String str2) {
    }

    @Override // com.ss.ttvideoengine.DataLoaderListener
    public final void onNotifyCDNLog(DataLoaderCDNLog dataLoaderCDNLog) {
    }

    @Override // com.ss.ttvideoengine.DataLoaderListener
    public final void onStartComplete() {
        SimRadar.keyScan("EnginePreloader", "MDL onStartComplete", new Object[0]);
        this.LIZ.getClass();
        this.LIZ.LJJIIJ.run();
    }

    public C20053713Rs(EnginePreloader enginePreloader) {
        this.LIZ = enginePreloader;
    }

    @Override // com.ss.ttvideoengine.DataLoaderListener
    public final boolean loadLibrary(String str) {
        return this.LIZ.LJIJJ.getVideoCachePlugin().LIZ(str);
    }

    @Override // com.ss.ttvideoengine.DataLoaderListener
    public final String getCheckSumInfo(String str) {
        SessionManager sessionManager = SessionManager.LJJIIZ;
        sessionManager.getClass();
        if (!TextUtils.isEmpty(str)) {
            return sessionManager.LIZJ.get(str);
        }
        return "";
    }

    @Override // com.ss.ttvideoengine.DataLoaderListener
    public final String getBackupDomain(String str) {
        String backupDomain = this.LIZ.LJIJJ.getNetClient().getBackupDomain(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getBackupDomain, oldDomain = ");
        sb.append(str);
        sb.append(", backupDomain = ");
        sb.append(backupDomain);
        StringBuilderCache.release(sb);
        EnginePreloader.LJLJL();
        if (TextUtils.isEmpty(backupDomain)) {
            DataLoaderListener.CC.$default$getBackupDomain(this, str);
            return str;
        }
        return backupDomain;
    }

    @Override // com.ss.ttvideoengine.DataLoaderListener
    public final HashMap<String, String> getCustomHttpHeaders(String str) {
        Map<String, String> requestHeader;
        if (PlayerSettingCenter.isGetRequestHeaderByNewWay()) {
            Map<String, String> requestHeader2 = this.LIZ.LJIJJ.getRequestHeader(str);
            if (requestHeader2 == null || requestHeader2.isEmpty()) {
                return null;
            }
            return new HashMap<>(requestHeader2);
        }
        if (PlayerSettingCenter.INSTANCE.getPLAY_AUTH_VERIFY_RESTORE_FOR_TEST() || (requestHeader = this.LIZ.LJIJJ.getNetClient().getRequestHeader(str)) == null || requestHeader.isEmpty()) {
            return null;
        }
        return new HashMap<>(requestHeader);
    }

    @Override // com.ss.ttvideoengine.DataLoaderListener
    public final void onTaskProgress(DataLoaderHelper.DataLoaderTaskProgressInfo dataLoaderTaskProgressInfo) {
        ICacheManager.CacheFrom cacheFrom;
        if (dataLoaderTaskProgressInfo != null && dataLoaderTaskProgressInfo.mKey != null) {
            ICacheManager iCacheManagerLIZ = C20044713Og.LIZ();
            String str = dataLoaderTaskProgressInfo.mKey;
            long j = dataLoaderTaskProgressInfo.mMediaSize;
            long j2 = dataLoaderTaskProgressInfo.mCacheSizeFromZero;
            if (dataLoaderTaskProgressInfo.LIZIZ == 1) {
                cacheFrom = ICacheManager.CacheFrom.Play;
            } else {
                cacheFrom = ICacheManager.CacheFrom.Preload;
            }
            iCacheManagerLIZ.LIZ(str, j, j2, cacheFrom);
            C20059413Tx.LJ.post(new ARunnableS171S0200000_40(this, dataLoaderTaskProgressInfo, 3));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007b A[Catch: Exception -> 0x00d8, TryCatch #0 {Exception -> 0x00d8, blocks: (B:18:0x0044, B:20:0x004c, B:24:0x005b, B:26:0x0061, B:28:0x0067, B:30:0x0071, B:32:0x007b, B:34:0x008d, B:36:0x0093, B:38:0x009d, B:40:0x00a7, B:42:0x00af, B:43:0x00b7, B:45:0x00bd, B:47:0x00c9, B:49:0x00d4), top: B:54:0x0044 }] */
    @Override // com.ss.ttvideoengine.DataLoaderListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoadProgress(com.ss.ttvideoengine.DataLoaderHelper.DataLoaderTaskLoadProgress r14) {
        /*
            r13 = this;
            if (r14 != 0) goto L3
            return
        L3:
            java.util.List<X.1Hx9> r2 = r14.LIZJ
            if (r2 == 0) goto Le4
            r1 = r2
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto Le4
            java.util.Iterator r4 = r1.iterator()
        L14:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L3a
            java.lang.Object r0 = r4.next()
            X.1Hx9 r0 = (X.C2378601Hx9) r0
            com.ss.android.ugc.playerkit.cache.ICacheManager r5 = X.C20044713Og.LIZ()
            java.lang.String r6 = r0.LIZ
            long r7 = r0.LIZIZ
            long r9 = r0.LIZIZ()
            int r3 = r14.LIZIZ
            r0 = 1
            if (r3 != r0) goto L37
            com.ss.android.ugc.playerkit.cache.ICacheManager$CacheFrom r11 = com.ss.android.ugc.playerkit.cache.ICacheManager.CacheFrom.Play
        L33:
            r5.LIZ(r6, r7, r9, r11)
            goto L14
        L37:
            com.ss.android.ugc.playerkit.cache.ICacheManager$CacheFrom r11 = com.ss.android.ugc.playerkit.cache.ICacheManager.CacheFrom.Preload
            goto L33
        L3a:
            com.ss.android.ugc.aweme.video.preload.enginepreloader.EnginePreloader r4 = r13.LIZ
            r4.getClass()
            int r3 = r14.LIZIZ
            r0 = 2
            if (r3 != r0) goto Le4
            java.lang.String r12 = r14.LIZ     // Catch: java.lang.Exception -> Ld8
            boolean r0 = android.text.TextUtils.isEmpty(r12)     // Catch: java.lang.Exception -> Ld8
            if (r0 != 0) goto L55
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.13S1> r0 = r4.LJI     // Catch: java.lang.Exception -> Ld8
            java.lang.Object r7 = r0.get(r12)     // Catch: java.lang.Exception -> Ld8
            X.13S1 r7 = (X.C13S1) r7     // Catch: java.lang.Exception -> Ld8
            goto L56
        L55:
            r7 = 0
        L56:
            java.lang.String r6 = "_"
            r5 = 0
            if (r7 != 0) goto La5
            boolean r0 = android.text.TextUtils.isEmpty(r12)     // Catch: java.lang.Exception -> Ld8
            if (r0 != 0) goto L7b
            int r0 = r12.indexOf(r6)     // Catch: java.lang.Exception -> Ld8
            if (r0 <= 0) goto L7b
            java.lang.String r12 = r12.substring(r5, r0)     // Catch: java.lang.Exception -> Ld8
            boolean r0 = android.text.TextUtils.isEmpty(r12)     // Catch: java.lang.Exception -> Ld8
            if (r0 != 0) goto L7b
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.13S1> r0 = r4.LJI     // Catch: java.lang.Exception -> Ld8
            java.lang.Object r7 = r0.get(r12)     // Catch: java.lang.Exception -> Ld8
            X.13S1 r7 = (X.C13S1) r7     // Catch: java.lang.Exception -> Ld8
            if (r7 != 0) goto La5
        L7b:
            java.util.List<X.1Hx9> r0 = r14.LIZJ     // Catch: java.lang.Exception -> Ld8
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Exception -> Ld8
            java.lang.Object r0 = r0.get(r5)     // Catch: java.lang.Exception -> Ld8
            X.1Hx9 r0 = (X.C2378601Hx9) r0     // Catch: java.lang.Exception -> Ld8
            java.lang.String r3 = r0.LIZ     // Catch: java.lang.Exception -> Ld8
            boolean r0 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Exception -> Ld8
            if (r0 != 0) goto Le4
            int r0 = r3.indexOf(r6)     // Catch: java.lang.Exception -> Ld8
            if (r0 <= 0) goto Le4
            java.lang.String r12 = r3.substring(r5, r0)     // Catch: java.lang.Exception -> Ld8
            boolean r0 = android.text.TextUtils.isEmpty(r12)     // Catch: java.lang.Exception -> Ld8
            if (r0 != 0) goto Le4
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.13S1> r0 = r4.LJI     // Catch: java.lang.Exception -> Ld8
            java.lang.Object r7 = r0.get(r12)     // Catch: java.lang.Exception -> Ld8
            X.13S1 r7 = (X.C13S1) r7     // Catch: java.lang.Exception -> Ld8
        La5:
            if (r7 == 0) goto Le4
            boolean r0 = X.C13QW.LIZ(r2)     // Catch: java.lang.Exception -> Ld8
            r5 = 0
            if (r0 != 0) goto Ld0
            java.util.Iterator r4 = r1.iterator()     // Catch: java.lang.Exception -> Ld8
            r8 = 0
            r10 = 0
        Lb7:
            boolean r0 = r4.hasNext()     // Catch: java.lang.Exception -> Ld8
            if (r0 == 0) goto Ld4
            java.lang.Object r3 = r4.next()     // Catch: java.lang.Exception -> Ld8
            X.1Hx9 r3 = (X.C2378601Hx9) r3     // Catch: java.lang.Exception -> Ld8
            long r0 = r3.LIZIZ     // Catch: java.lang.Exception -> Ld8
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 <= 0) goto Lb7
            long r2 = r3.LIZIZ()     // Catch: java.lang.Exception -> Ld8
            long r10 = r10 + r0
            long r8 = r8 + r2
            goto Lb7
        Ld0:
            r10 = 0
            r8 = 0
        Ld4:
            r7.LIZ(r8, r10, r12)     // Catch: java.lang.Exception -> Ld8
            return
        Ld8:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.vi.pre1.eng2.eng4"
            java.lang.String r0 = "hsintapro2"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Le4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20053713Rs.onLoadProgress(com.ss.ttvideoengine.DataLoaderHelper$DataLoaderTaskLoadProgress):void");
    }

    @Override // com.ss.ttvideoengine.DataLoaderListener
    public final void onNotifyCDNLog(JSONObject jSONObject) {
        if (!PlayerSettingCenter.isEnableOddOptpt2().booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onNotifyCDNLog log:");
            sb.append(jSONObject);
            StringBuilderCache.release(sb);
            EnginePreloader.LJLJL();
        }
        if (jSONObject != null) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            if (C20014113Cm.LIZ == null) {
                C20014113Cm.LIZ = new Gson();
            }
            C20117913gs c20117913gs = (C20117913gs) GsonProtectorUtils.fromJson(C20014113Cm.LIZ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C20117913gs.class);
            c20117913gs.LIZ = 1;
            C20117813gr c20117813gr = new C20117813gr(c20117913gs);
            if (!TextUtils.isEmpty(c20117813gr.LIZJ)) {
                String str = this.LIZ.LJIILIIL.get(c20117813gr.LIZJ);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onNotifyCDNLog sourceId:");
                sb2.append(str);
                sb2.append(", key:");
                sb2.append(c20117813gr.LIZJ);
                StringBuilderCache.release(sb2);
                EnginePreloader.LJLJL();
                if (!TextUtils.isEmpty(str)) {
                    VideoInfo videoInfo = new VideoInfo();
                    videoInfo.setUrl(c20117813gr.LJJIJIL);
                    this.LIZ.LJIJJ.getPlayerEventReportService().LIZ(str, c20117813gr.LJJIJLIJ);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onNotifyCDNLog sourceId:");
                    sb3.append(str);
                    sb3.append(", url:");
                    sb3.append(c20117813gr.LJJIJIL);
                    sb3.append(", ip:");
                    sb3.append(c20117813gr.LJJIJLIJ);
                    StringBuilderCache.release(sb3);
                    EnginePreloader.LJLJL();
                    this.LIZ.LJIJJ.getPlayerEventReportService().LIZIZ(str, videoInfo);
                }
                List<C20117813gr> arrayList = this.LIZ.LJIIL.get(c20117813gr.LIZJ);
                if (arrayList == null) {
                    if (!TextUtils.isEmpty(c20117813gr.LIZJ)) {
                        arrayList = new ArrayList<>();
                        this.LIZ.LJIIL.put(c20117813gr.LIZJ, arrayList);
                        arrayList.add(c20117813gr);
                    }
                } else {
                    arrayList.add(c20117813gr);
                }
                this.LIZ.LJIJJ.getPlayerEventReportService().LIZJ(c20117813gr.LIZJ, c20117813gr);
            }
        }
    }

    @Override // com.ss.ttvideoengine.DataLoaderListener
    public final void onLogInfo(int i, String str, JSONObject jSONObject) throws JSONException {
        try {
            String currentSessionId = this.LIZ.LJIJJ.getAppLog().getCurrentSessionId();
            if (jSONObject != null && !TextUtils.isEmpty(currentSessionId)) {
                jSONObject.put("session_id", currentSessionId);
            }
            if (C20059413Tx.LIZ().isEnabled() && jSONObject != null) {
                C20059413Tx.LIZ().e(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
            this.LIZ.LJIJJ.getAppLog().recordMiscLog(C20059413Tx.LIZ, str, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.pre1.eng2.EnginePreloader$3", "oli", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a0  */
    @Override // com.ss.ttvideoengine.DataLoaderListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onNotify(final int r23, final long r24, final long r26, java.lang.String r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20053713Rs.onNotify(int, long, long, java.lang.String):void");
    }
}
