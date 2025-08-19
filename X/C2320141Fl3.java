package X;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mira.plugin.Plugin;
import com.bytedance.morpheus.mira.MiraMorpheusHelper;
import com.bytedance.morpheus.mira.download.PreDownloadManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.constants.EnqueueType;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.depend.IDownloadInterceptor;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.1Fl3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2320141Fl3 {
    public static final String LJ;
    public static volatile C2320141Fl3 LJFF;
    public final Map<String, Integer> LIZJ;
    public MiraMorpheusHelper.DownloadType LIZIZ = MiraMorpheusHelper.DownloadType.CONCURRENCE;
    public final List<Integer> LIZLLL = new ArrayList();
    public final Application LIZ = C2319901Fkf.LIZJ.LJII();

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("morpheus-");
        sb.append(C2320141Fl3.class.getSimpleName());
        LJ = StringBuilderCache.release(sb);
    }

    public static C2320141Fl3 LIZIZ() {
        if (LJFF == null) {
            synchronized (C2320141Fl3.class) {
                if (LJFF == null) {
                    LJFF = new C2320141Fl3();
                }
            }
        }
        return LJFF;
    }

    public C2320141Fl3() {
        KevaSpAopHook.getSharedPreferences(C2319901Fkf.LIZIZ, "morpheus_pre_download", 0);
        this.LIZJ = new HashMap();
        List<String> installedPackageNames = Mira.getInstalledPackageNames();
        if (installedPackageNames != null) {
            for (String str : installedPackageNames) {
                Map<String, Integer> map = this.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("_");
                sb.append(C457880Hqh.LJFF(str));
                ((HashMap) map).put(StringBuilderCache.release(sb), 0);
            }
        }
    }

    public final void LIZJ(Context context) {
        synchronized (DownloadComponentManager.getDownloadEngine()) {
            Iterator it = ((ArrayList) this.LIZLLL).iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                C2320201Fl9.LIZJ(context.getApplicationContext()).LIZIZ(num);
                String str = LJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("resumeAllPausedDownloadTask : id=");
                sb.append(num);
                MiraLogger.LIZ(str, StringBuilderCache.release(sb));
            }
            ((ArrayList) this.LIZLLL).clear();
        }
    }

    public final void LIZLLL(int i, int i2, String str) {
        Map<String, Integer> map = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_");
        sb.append(i);
        ((HashMap) map).put(StringBuilderCache.release(sb), Integer.valueOf(i2));
    }

    public final void LIZ(final C2320191Fl8 c2320191Fl8, final C2320221FlB c2320221FlB, C2320171Fl6 c2320171Fl6, final int i, final boolean z, final InterfaceC2320331FlM interfaceC2320331FlM) {
        EnqueueType enqueueType;
        String strLJ;
        boolean z2;
        String str;
        String str2;
        AbsDownloadListener absDownloadListener = new AbsDownloadListener(c2320221FlB, c2320191Fl8, i, z, interfaceC2320331FlM) { // from class: X.1Fl2
            public static final String g;
            public final Application a = C2319901Fkf.LIZJ.LJII();
            public final C2320221FlB b;
            public final C2320191Fl8 c;
            public final int d;
            public final boolean e;
            public final InterfaceC2320331FlM f;

            static {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("morpheus-");
                sb.append(C2320131Fl2.class.getSimpleName());
                g = StringBuilderCache.release(sb);
            }

            public final void LIZIZ() {
                if (this.b.LJIIL != 3) {
                    C2320141Fl3 c2320141Fl3LIZIZ = C2320141Fl3.LIZIZ();
                    C2320221FlB c2320221FlB2 = this.b;
                    c2320141Fl3LIZIZ.LIZLLL(c2320221FlB2.LIZIZ, 0, c2320221FlB2.LIZ);
                }
            }

            public final boolean LIZ() {
                if (!PreDownloadManager.getInstance().isPreDownloadPlugin(this.b) && C458010Hqu.LIZIZ().LIZJ(this.b.LIZ).LJIIZILJ()) {
                    return true;
                }
                return false;
            }

            public final void LIZJ(Exception exc) {
                C2320221FlB c2320221FlB2 = this.b;
                C2320001Fkp c2320001Fkp = new C2320001Fkp(c2320221FlB2.LIZ, c2320221FlB2.LIZIZ, 6);
                c2320001Fkp.LJI = -100;
                c2320001Fkp.LJIIIIZZ = exc;
                C2320021Fkr.LIZ().LIZJ(c2320001Fkp);
                if (LIZ()) {
                    C2320021Fkr.LIZ().LIZIZ(c2320001Fkp);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onCanceled(DownloadInfo downloadInfo) {
                String str3 = g;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download onCanceled : ");
                sb.append(this.b.LIZ);
                sb.append(" : ");
                sb.append(this.b.LIZIZ);
                sb.append(" => ");
                sb.append(downloadInfo.getId());
                MiraLogger.LIZ(str3, StringBuilderCache.release(sb));
                super.onCanceled(downloadInfo);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFirstStart(DownloadInfo downloadInfo) {
                String str3 = g;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download onFirstStart : ");
                sb.append(this.b.LIZ);
                sb.append(" : ");
                sb.append(this.b.LIZIZ);
                sb.append(" => ");
                sb.append(downloadInfo.getId());
                MiraLogger.LIZ(str3, StringBuilderCache.release(sb));
                super.onFirstStart(downloadInfo);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFirstSuccess(DownloadInfo downloadInfo) {
                String str3 = g;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download onFirstSuccess : ");
                sb.append(this.b.LIZ);
                sb.append(" : ");
                sb.append(this.b.LIZIZ);
                sb.append(" => ");
                sb.append(downloadInfo.getId());
                MiraLogger.LIZ(str3, StringBuilderCache.release(sb));
                super.onFirstSuccess(downloadInfo);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener
            public final void onIntercept(DownloadInfo downloadInfo) {
                String str3 = g;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download onIntercept : ");
                sb.append(this.b.LIZ);
                sb.append(" : ");
                sb.append(this.b.LIZIZ);
                sb.append(" => ");
                sb.append(downloadInfo.getId());
                MiraLogger.LIZ(str3, StringBuilderCache.release(sb));
                super.onIntercept(downloadInfo);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPrepare(DownloadInfo downloadInfo) {
                String str3 = g;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download onPrepare : ");
                sb.append(this.b.LIZ);
                sb.append(" : ");
                sb.append(this.b.LIZIZ);
                sb.append(" => ");
                sb.append(downloadInfo.getId());
                MiraLogger.LIZ(str3, StringBuilderCache.release(sb));
                super.onPrepare(downloadInfo);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPause(DownloadInfo downloadInfo) {
                String str3 = g;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download onPause : ");
                sb.append(this.b.LIZ);
                sb.append(" : ");
                sb.append(this.b.LIZIZ);
                sb.append(" => ");
                sb.append(downloadInfo.getId());
                MiraLogger.LIZ(str3, StringBuilderCache.release(sb));
                super.onPause(downloadInfo);
                C2320201Fl9 c2320201Fl9LIZJ = C2320201Fl9.LIZJ(this.a);
                Integer numValueOf = Integer.valueOf(downloadInfo.getId());
                c2320201Fl9LIZJ.getClass();
                synchronized (DownloadComponentManager.getDownloadEngine()) {
                    Iterator<C2320321FlL> it = c2320201Fl9LIZJ.LIZ.iterator();
                    while (it.hasNext()) {
                        C2320321FlL next = it.next();
                        if (next.LIZ == numValueOf.intValue()) {
                            if (next.LIZIZ) {
                                String str4 = C2320201Fl9.LIZJ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("doResume resumeUnLock: id=");
                                sb2.append(numValueOf);
                                MiraLogger.LIZ(str4, StringBuilderCache.release(sb2));
                                Downloader.getInstance(c2320201Fl9LIZJ.LIZIZ).resume(numValueOf.intValue());
                            }
                            it.remove();
                            return;
                        }
                    }
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) {
                int i2;
                if (!PreDownloadManager.getInstance().isPreDownloadPlugin(this.b) && downloadInfo != null && downloadInfo.getTotalBytes() > 0) {
                    C2320181Fl7 c2320181Fl7LIZJ = C2320181Fl7.LIZJ();
                    C2320221FlB c2320221FlB2 = this.b;
                    if (!MiraMorpheusHelper.LIZ) {
                        c2320181Fl7LIZJ.getClass();
                    } else if (!c2320181Fl7LIZJ.LIZIZ.contains(c2320221FlB2.LIZ)) {
                        c2320181Fl7LIZJ.LIZIZ.add(c2320221FlB2.LIZ);
                        if (MiraMorpheusHelper.LIZ) {
                            boolean zLIZLLL = C2320181Fl7.LIZLLL(downloadInfo.getConnectionUrl());
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (zLIZLLL) {
                                c2320181Fl7LIZJ.LIZ(14102, c2320221FlB2);
                            }
                            Map<String, Long> map = c2320181Fl7LIZJ.LIZ.get(c2320221FlB2.LIZ);
                            if (map == null) {
                                map = new HashMap<>();
                            }
                            map.put("PROGRESS", Long.valueOf(jCurrentTimeMillis));
                            c2320181Fl7LIZJ.LIZ.put(c2320221FlB2.LIZ, map);
                            if (c2320181Fl7LIZJ.LIZ.containsKey(c2320221FlB2.LIZ)) {
                                Map<String, Long> map2 = c2320181Fl7LIZJ.LIZ.get(c2320221FlB2.LIZ);
                                if (map2.containsKey("START")) {
                                    long jLongValue = jCurrentTimeMillis - map2.get("START").longValue();
                                    if (zLIZLLL) {
                                        i2 = 14113;
                                    } else {
                                        i2 = 11100;
                                    }
                                    c2320181Fl7LIZJ.LIZIZ(i2, c2320221FlB2, jLongValue);
                                }
                            }
                        }
                    }
                    C2320221FlB c2320221FlB3 = this.b;
                    C2320001Fkp c2320001Fkp = new C2320001Fkp(c2320221FlB3.LIZ, c2320221FlB3.LIZIZ, 2);
                    c2320001Fkp.LIZLLL = downloadInfo.getTotalBytes();
                    c2320001Fkp.LJ = downloadInfo.getCurBytes();
                    C2320021Fkr.LIZ().LIZJ(c2320001Fkp);
                    if (LIZ()) {
                        C2320021Fkr.LIZ().LIZIZ(c2320001Fkp);
                    }
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onStart(DownloadInfo downloadInfo) {
                String str3 = g;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download start : ");
                sb.append(this.b.LIZ);
                sb.append(" : ");
                sb.append(this.b.LIZIZ);
                MiraLogger.LIZ(str3, StringBuilderCache.release(sb));
                if (!PreDownloadManager.getInstance().isPreDownloadPlugin(this.b)) {
                    C2320181Fl7 c2320181Fl7LIZJ = C2320181Fl7.LIZJ();
                    C2320221FlB c2320221FlB2 = this.b;
                    synchronized (c2320181Fl7LIZJ) {
                        if (!MiraMorpheusHelper.LIZ) {
                            c2320181Fl7LIZJ.LIZ(10000, c2320221FlB2);
                        } else {
                            if (C2320181Fl7.LIZLLL(downloadInfo.getUrl())) {
                                c2320181Fl7LIZJ.LIZ(14101, c2320221FlB2);
                            } else {
                                c2320181Fl7LIZJ.LIZ(10000, c2320221FlB2);
                            }
                            Map<String, Long> map = c2320181Fl7LIZJ.LIZ.get(c2320221FlB2.LIZ);
                            if (map == null) {
                                map = new HashMap<>();
                            }
                            map.put("START", Long.valueOf(System.currentTimeMillis()));
                            c2320181Fl7LIZJ.LIZ.put(c2320221FlB2.LIZ, map);
                        }
                    }
                    InterfaceC2320331FlM interfaceC2320331FlM2 = this.f;
                    if (interfaceC2320331FlM2 != null) {
                        interfaceC2320331FlM2.onDownloadEvent(0, downloadInfo);
                        return;
                    }
                    return;
                }
                C2319741FkP.LIZ().getClass();
                InterfaceC2319891Fke interfaceC2319891Fke = C2319741FkP.LIZJ;
                C2320221FlB c2320221FlB3 = this.b;
                String str4 = c2320221FlB3.LIZ;
                int i2 = c2320221FlB3.LIZIZ;
                long jCurrentTimeMillis = System.currentTimeMillis();
                C2320221FlB c2320221FlB4 = this.b;
                interfaceC2319891Fke.LIZJ(BuildConfig.VERSION_CODE, str4, i2, -1L, -1, null, jCurrentTimeMillis, c2320221FlB4.LJIILL, c2320221FlB4.LIZJ, c2320221FlB4.LIZLLL);
            }

            /* JADX WARN: Removed duplicated region for block: B:75:0x02ea  */
            /* JADX WARN: Type inference failed for: r9v26, types: [X.19wX] */
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccessed(com.ss.android.socialbase.downloader.model.DownloadInfo r30) throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 1092
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2320131Fl2.onSuccessed(com.ss.android.socialbase.downloader.model.DownloadInfo):void");
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
                String str3 = g;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download onRetry : ");
                sb.append(this.b.LIZ);
                sb.append(" : ");
                sb.append(this.b.LIZIZ);
                sb.append(" => ");
                sb.append(downloadInfo.getId());
                MiraLogger.LIZ(str3, StringBuilderCache.release(sb));
                super.onRetry(downloadInfo, baseException);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
                String str3 = g;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download onRetryDelay : ");
                sb.append(this.b.LIZ);
                sb.append(" : ");
                sb.append(this.b.LIZIZ);
                sb.append(" => ");
                sb.append(downloadInfo.getId());
                MiraLogger.LIZ(str3, StringBuilderCache.release(sb));
                super.onRetryDelay(downloadInfo, baseException);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                C2320191Fl8 c2320191Fl82;
                String str3 = g;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download onFailed : ");
                sb.append(this.b.LIZ);
                sb.append(" : ");
                sb.append(this.b.LIZIZ);
                sb.append(" => ");
                sb.append(downloadInfo.getId());
                sb.append("\n\t e : ");
                sb.append(baseException.toString());
                MiraLogger.LIZ(str3, StringBuilderCache.release(sb));
                if (!C2319901Fkf.LIZJ.LIZIZ()) {
                    C2320081Fkx.LIZIZ().LIZLLL(this.b.LIZ);
                }
                String extra = downloadInfo.getExtra();
                if (!TextUtils.isEmpty(extra)) {
                    String[] strArrSplit = extra.split("#");
                    if (strArrSplit.length == 19 && (c2320191Fl82 = new C2320191Fl8(strArrSplit)) != null) {
                        int errorCode = baseException.getErrorCode() + 11100;
                        int iLIZ = C438870H2s.LIZ(this.a);
                        if (c2320191Fl82.LIZ && this.c == null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("download onFailed : ");
                            sb2.append(this.b.LIZ);
                            sb2.append(" : ");
                            sb2.append(this.b.LIZIZ);
                            sb2.append(" patch");
                            MiraLogger.LIZ(str3, StringBuilderCache.release(sb2));
                            long downloadTime = downloadInfo.getDownloadTime();
                            c2320191Fl82.LIZLLL = false;
                            c2320191Fl82.LJ = downloadTime;
                            c2320191Fl82.LJFF = 0L;
                            if (errorCode > 0) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("");
                                sb3.append(errorCode);
                                c2320191Fl82.LJI = StringBuilderCache.release(sb3);
                            }
                            C2320141Fl3.LIZIZ().LIZ(c2320191Fl82, this.b, null, this.d, this.e, this.f);
                            return;
                        }
                        if (!PreDownloadManager.getInstance().isPreDownloadPlugin(this.b)) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("download onFailed : ");
                            sb4.append(this.b.LIZ);
                            sb4.append(" : ");
                            sb4.append(this.b.LIZIZ);
                            MiraLogger.LIZ(str3, StringBuilderCache.release(sb4));
                            long downloadTime2 = downloadInfo.getDownloadTime();
                            c2320191Fl82.LJIILIIL = false;
                            c2320191Fl82.LJIILJJIL = downloadTime2;
                            c2320191Fl82.LJIILL = 0L;
                            if (errorCode > 0) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("");
                                sb5.append(errorCode);
                                c2320191Fl82.LJIILLIIL = StringBuilderCache.release(sb5);
                            }
                            if (!C2319901Fkf.LIZJ.LIZIZ()) {
                                C2320141Fl3.LIZIZ().LIZJ(this.a);
                            }
                            LIZJ(baseException);
                            C2320181Fl7 c2320181Fl7LIZJ = C2320181Fl7.LIZJ();
                            C2320221FlB c2320221FlB2 = this.b;
                            synchronized (c2320181Fl7LIZJ) {
                                if (MiraMorpheusHelper.LIZ) {
                                    c2320181Fl7LIZJ.LIZIZ.remove(c2320221FlB2.LIZ);
                                    c2320181Fl7LIZJ.LIZ.remove(c2320221FlB2.LIZ);
                                }
                            }
                            C2319741FkP.LIZ().getClass();
                            InterfaceC2319891Fke interfaceC2319891Fke = C2319741FkP.LIZJ;
                            C2320221FlB c2320221FlB3 = this.b;
                            String str4 = c2320221FlB3.LIZ;
                            int i2 = c2320221FlB3.LIZIZ;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            C2320221FlB c2320221FlB4 = this.b;
                            interfaceC2319891Fke.LIZJ(errorCode, str4, i2, -1L, iLIZ, baseException, jCurrentTimeMillis, c2320221FlB4.LJIILL, c2320221FlB4.LIZJ, c2320221FlB4.LIZLLL);
                            C2320221FlB c2320221FlB5 = this.b;
                            c2320191Fl82.LIZIZ(c2320221FlB5.LIZIZ, c2320221FlB5.LIZ);
                            LIZIZ();
                            InterfaceC2320331FlM interfaceC2320331FlM2 = this.f;
                            if (interfaceC2320331FlM2 == null) {
                                return;
                            }
                            interfaceC2320331FlM2.onDownloadEvent(2, downloadInfo);
                            return;
                        }
                        if (!C2319901Fkf.LIZJ.LIZIZ()) {
                            C2320141Fl3.LIZIZ().LIZJ(this.a);
                        }
                        C2320221FlB c2320221FlB6 = this.b;
                        C2320001Fkp c2320001Fkp = new C2320001Fkp(c2320221FlB6.LIZ, c2320221FlB6.LIZIZ, 6);
                        c2320001Fkp.LJI = -100;
                        c2320001Fkp.LJIIIIZZ = baseException;
                        if (LIZ()) {
                            C2320021Fkr.LIZ().LIZIZ(c2320001Fkp);
                        }
                        C2319741FkP.LIZ().getClass();
                        InterfaceC2319891Fke interfaceC2319891Fke2 = C2319741FkP.LIZJ;
                        C2320221FlB c2320221FlB7 = this.b;
                        String str5 = c2320221FlB7.LIZ;
                        int i3 = c2320221FlB7.LIZIZ;
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        C2320221FlB c2320221FlB8 = this.b;
                        interfaceC2319891Fke2.LIZJ(12013, str5, i3, -1L, iLIZ, baseException, jCurrentTimeMillis2, c2320221FlB8.LJIILL, c2320221FlB8.LIZJ, c2320221FlB8.LIZLLL);
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:114:0x02bd  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x0080 A[PHI: r3
              0x0080: PHI (r3v12 java.lang.String) = (r3v0 java.lang.String), (r3v0 java.lang.String), (r3v16 java.lang.String), (r3v16 java.lang.String) binds: [B:35:0x0073, B:37:0x007d, B:43:0x008a, B:45:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:46:0x0096 A[PHI: r3
              0x0096: PHI (r3v1 java.lang.String) = (r3v0 java.lang.String), (r3v16 java.lang.String) binds: [B:37:0x007d, B:45:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:99:0x0221  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZLLL(java.io.File r29, com.ss.android.socialbase.downloader.model.DownloadInfo r30, X.C2320191Fl8 r31) throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 782
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2320131Fl2.LIZLLL(java.io.File, com.ss.android.socialbase.downloader.model.DownloadInfo, X.1Fl8):void");
            }

            {
                this.b = c2320221FlB;
                this.c = c2320191Fl8;
                this.d = i;
                this.e = z;
                this.f = interfaceC2320331FlM;
            }
        };
        IDownloadInterceptor iDownloadInterceptor = new IDownloadInterceptor(c2320221FlB, interfaceC2320331FlM) { // from class: X.1Fl5
            public static final String d;
            public final Application a = C2319901Fkf.LIZJ.LJII();
            public final C2320221FlB b;
            public final InterfaceC2320331FlM c;

            public static String LIZ(PackageInfo packageInfo) {
                if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
                    return packageInfo.packageName;
                }
                Object[] objArr = new Object[0];
                if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
                    return packageInfo.packageName;
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
                extraInfo.setHashTokenValue(517689188);
                extraInfo.psm = 1;
                Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                    return (String) resultPreInvoke.getReturnValue();
                }
                String str3 = packageInfo.packageName;
                heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, str3, extraInfo, true);
                return str3;
            }

            static {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("morpheus-");
                sb.append(C2320161Fl5.class.getSimpleName());
                d = StringBuilderCache.release(sb);
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadInterceptor
            public final boolean intercepte() {
                int i2;
                int i3;
                int i4;
                int i5;
                boolean z3;
                Plugin pluginLJII = C457880Hqh.LJII(this.b.LIZ);
                boolean z4 = false;
                if (pluginLJII != null) {
                    i2 = pluginLJII.c;
                } else {
                    i2 = 0;
                }
                C2320221FlB c2320221FlB2 = this.b;
                int i6 = c2320221FlB2.LIZIZ;
                if (i6 > i2) {
                    String str3 = c2320221FlB2.LIZ;
                    try {
                        for (File file : new File(C458640Hrv.LJ()).listFiles()) {
                            if (!file.getName().endsWith(".tp") && !file.getName().endsWith(".temp")) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            if (file.getName().contains(str3) && !z3) {
                                PackageInfo packageInfoLIZIZ = C459310Ht0.LIZIZ(0, file);
                                if (!TextUtils.equals(LIZ(packageInfoLIZIZ), str3) || packageInfoLIZIZ.versionCode != i6) {
                                }
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.morpheus.mir.do.DownloadInterceptor", "isPluginDownloaded", "java/lang/Exception", ProfileManager.VERSION);
                        MiraLogger.LIZIZ(d, "isPluginDownloaded failed.", e);
                    }
                    return false;
                }
                String str4 = d;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download intercept : ");
                sb.append(this.b.LIZ);
                sb.append(" : ");
                sb.append(this.b.LIZIZ);
                MiraLogger.LIZJ(str4, StringBuilderCache.release(sb));
                if (!C2319901Fkf.LIZJ.LIZIZ()) {
                    C2320141Fl3.LIZIZ().LIZJ(this.a);
                }
                if (!PreDownloadManager.getInstance().isPreDownloadPlugin(this.b)) {
                    C2320141Fl3 c2320141Fl3LIZIZ = C2320141Fl3.LIZIZ();
                    C2320221FlB c2320221FlB3 = this.b;
                    c2320141Fl3LIZIZ.LIZLLL(c2320221FlB3.LIZIZ, 0, c2320221FlB3.LIZ);
                }
                C2320221FlB c2320221FlB4 = this.b;
                int i7 = c2320221FlB4.LIZIZ;
                String str5 = c2320221FlB4.LIZ;
                if (i7 <= i2) {
                    z4 = true;
                }
                if (z4) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                C2320001Fkp c2320001Fkp = new C2320001Fkp(str5, i7, i3);
                if (z4) {
                    i4 = -104;
                } else {
                    i4 = -105;
                }
                c2320001Fkp.LJI = i4;
                C2320021Fkr.LIZ().LIZJ(c2320001Fkp);
                InterfaceC2320331FlM interfaceC2320331FlM2 = this.c;
                if (interfaceC2320331FlM2 != null) {
                    if (z4) {
                        i5 = 904;
                    } else {
                        i5 = 901;
                    }
                    interfaceC2320331FlM2.onDownloadEvent(i5, null);
                }
                if (!C2319901Fkf.LIZJ.LIZIZ()) {
                    C2320081Fkx.LIZIZ().LIZLLL(str5);
                }
                return true;
            }

            {
                this.b = c2320221FlB;
                this.c = interfaceC2320331FlM;
            }
        };
        if (!C2319901Fkf.LIZJ.LIZIZ()) {
            if (this.LIZIZ == MiraMorpheusHelper.DownloadType.QUEUE && i != 1) {
                enqueueType = EnqueueType.ENQUEUE_TAIL;
            } else {
                enqueueType = EnqueueType.ENQUEUE_NONE;
            }
        } else if (this.LIZIZ == MiraMorpheusHelper.DownloadType.QUEUE && i != 1) {
            enqueueType = EnqueueType.NEW_ENQUEUE_NORMAL;
        } else {
            enqueueType = EnqueueType.NEW_ENQUEUE_IMMEDIATE;
        }
        C2319901Fkf.LIZJ.getClass();
        ArrayList arrayList = new ArrayList();
        String host = null;
        if (!TextUtils.isEmpty(null)) {
            arrayList.add(new HttpHeader("host", null));
        }
        if (c2320221FlB.LJIIL == 3) {
            strLJ = C2320261FlF.LIZIZ();
        } else {
            strLJ = C458640Hrv.LJ();
        }
        DownloadTask downloadTaskWith = BaseDownloader.with(Mira.LIZ);
        downloadTaskWith.onlyWifi(c2320221FlB.LJIIIZ);
        downloadTaskWith.savePath(strLJ);
        downloadTaskWith.monitorScene("morpheus_plugin_download");
        downloadTaskWith.extraHeaders(arrayList);
        downloadTaskWith.mimeType("mime_type_plugin");
        downloadTaskWith.interceptor(iDownloadInterceptor);
        downloadTaskWith.isOpenLimitSpeed(c2320221FlB.LJIILJJIL);
        downloadTaskWith.enqueueType(enqueueType);
        downloadTaskWith.ignoreInterceptor(true);
        if (C2319901Fkf.LIZJ.LJ()) {
            downloadTaskWith.subThreadListener(absDownloadListener);
        } else {
            downloadTaskWith.mainThreadListener(absDownloadListener);
        }
        if (c2320171Fl6 != null && ((!TextUtils.isEmpty(c2320171Fl6.LIZIZ) || !c2320171Fl6.LIZJ.isEmpty()) && !TextUtils.isEmpty(c2320171Fl6.LIZLLL) && c2320171Fl6.LJFF > 0)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (TextUtils.isEmpty(c2320171Fl6.LJ)) {
                str2 = c2320171Fl6.LIZLLL;
            } else {
                str2 = c2320171Fl6.LJ;
            }
            downloadTaskWith.name(C2320261FlF.LIZ(c2320221FlB.LJIIL, c2320221FlB.LIZIZ, c2320221FlB.LIZ, str2, true));
            downloadTaskWith.url(c2320171Fl6.LIZIZ);
            downloadTaskWith.backUpUrls(c2320171Fl6.LIZJ);
            downloadTaskWith.md5(c2320171Fl6.LIZLLL);
            downloadTaskWith.taskKey(str2);
            downloadTaskWith.retryCount(5);
        } else {
            if (TextUtils.isEmpty(c2320221FlB.LJFF)) {
                str = c2320221FlB.LJ;
            } else {
                str = c2320221FlB.LJFF;
            }
            downloadTaskWith.name(C2320261FlF.LIZ(c2320221FlB.LJIIL, c2320221FlB.LIZIZ, c2320221FlB.LIZ, str, false));
            downloadTaskWith.url(c2320221FlB.LIZJ);
            downloadTaskWith.backUpUrls(c2320221FlB.LIZLLL);
            downloadTaskWith.md5(c2320221FlB.LJ);
            downloadTaskWith.taskKey(str);
            C2320181Fl7 c2320181Fl7LIZJ = C2320181Fl7.LIZJ();
            String str3 = c2320221FlB.LIZJ;
            c2320181Fl7LIZJ.getClass();
            if (!C2320181Fl7.LIZLLL(str3)) {
                downloadTaskWith.retryCount(5);
            } else {
                List<String> list = c2320221FlB.LIZLLL;
                if (list != null && !((ArrayList) list).isEmpty()) {
                    String str4 = (String) ((ArrayList) c2320221FlB.LIZLLL).get(0);
                    C2320181Fl7.LIZJ().getClass();
                    try {
                        host = new URL(str4).getHost();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.morpheus.mir.rep7.PCDNRecorder", "ghos", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    arrayList.add(new HttpHeader("X-Origin-Server-Host", host));
                    downloadTaskWith.extraHeaders(arrayList);
                }
            }
        }
        if (c2320191Fl8 != null) {
            downloadTaskWith.extra(c2320191Fl8.LIZJ());
        } else {
            downloadTaskWith.extra(new C2320191Fl8(z2).LIZJ());
        }
        int iDownload = downloadTaskWith.download();
        if (!C2319901Fkf.LIZJ.LIZIZ() && i == 1) {
            Application application = this.LIZ;
            synchronized (DownloadComponentManager.getDownloadEngine()) {
                for (DownloadInfo downloadInfo : Downloader.getInstance(application).getDownloadingDownloadInfosWithMimeType("mime_type_plugin")) {
                    if (downloadInfo.getId() != iDownload) {
                        C2320201Fl9.LIZJ(application.getApplicationContext()).LIZ(Integer.valueOf(downloadInfo.getId()));
                        ((ArrayList) this.LIZLLL).add(Integer.valueOf(downloadInfo.getId()));
                        String str5 = LJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("pauseAllOtherDownloadTask : id=");
                        sb.append(downloadInfo.getId());
                        sb.append(" name=");
                        sb.append(downloadInfo.getName());
                        sb.append(" md5=");
                        sb.append(downloadInfo.getMd5());
                        MiraLogger.LIZ(str5, StringBuilderCache.release(sb));
                        C2320001Fkp c2320001Fkp = new C2320001Fkp(downloadInfo.getPackageName(), downloadInfo.getAppVersionCode(), 10);
                        c2320001Fkp.LIZLLL = downloadInfo.getTotalBytes();
                        c2320001Fkp.LJ = downloadInfo.getCurBytes();
                        C2320021Fkr.LIZ().LIZIZ(c2320001Fkp);
                        if (!C2319901Fkf.LIZJ.LIZIZ()) {
                            C2320081Fkx.LIZIZ().LIZLLL(downloadInfo.getName());
                        }
                    }
                }
            }
        }
    }
}
