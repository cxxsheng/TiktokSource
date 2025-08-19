package X;

import android.app.Application;
import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.reparo.RemotePatchFetcher;
import com.bytedance.reparo.core.PatchEventReporter;
import com.bytedance.reparo.core.common.event.Event;
import com.bytedance.reparo.core.exception.PatchDownloadException;
import com.bytedance.reparo.core.exception.PatchException;
import com.bytedance.reparo.core.exception.PatchInstallException;
import com.bytedance.reparo.model.PatchFetchInfo;
import com.bytedance.reparo.provider.ReparoProvider;
import com.bytedance.reparo.secondary.Logger;
import com.bytedance.thanos.hdiff.HDifferHelper;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1G73, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G73 implements InterfaceC21750219xZ {
    public static volatile C1G73 h;
    public ScheduledExecutorService a;
    public Application b;
    public C21750119xY c;
    public String d;
    public boolean e;
    public boolean f;
    public RemotePatchFetcher g;

    public static C1G73 LIZJ() {
        if (h == null) {
            synchronized (C1G73.class) {
                if (h == null) {
                    h = new C1G73();
                }
            }
        }
        return h;
    }

    public final ScheduledExecutorService LIZIZ() {
        if (this.a == null) {
            this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(1, new ThreadFactoryC435860GwH("reparo"));
        }
        return this.a;
    }

    @Override // X.InterfaceC21750219xZ
    public final void onChanged() {
        String str;
        Object[] objArr = new Object[1];
        if (this.e) {
            str = "main";
        } else {
            str = "sub";
        }
        objArr[0] = str;
        String.format("patch changed in %s process", objArr);
        Logger.LIZJ();
        if (this.e) {
            ReparoProvider.notifySubProcess(this.b);
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.1G7N] */
    public final void LJI() {
        if (this.e) {
            return;
        }
        try {
            LIZ(this.b.getContentResolver(), C438790H2k.LIZ(this.b), new ContentObserver() { // from class: X.1G7N
                public AsyncContext _async_context;

                @Override // android.database.ContentObserver
                public final void onChange(boolean z, Uri uri) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        if (!C1G73.LIZJ().e) {
                            C1G78 c1g78LIZIZ = C1G78.LIZIZ();
                            c1g78LIZIZ.LIZ();
                            c1g78LIZIZ.LIZLLL.LJ(true);
                        }
                    } finally {
                        try {
                        } finally {
                        }
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.reparo.PatchUpdateManager", "registerObserverForSubProcess", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("registerContentObserver failed, current process name: ");
            sb.append(C0H7X.LIZ(this.b));
            Logger.LIZ("PatchManager", StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.1G79] */
    public final void LJII() {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        RemotePatchFetcher remotePatchFetcher = this.g;
        ?? r6 = new Object() { // from class: X.1G79
            public final void LIZ(PatchException patchException) {
                if (patchException instanceof RemotePatchFetcher.ResponseNullException) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("query remote patch info failed: ");
                    sb.append(patchException.getMessage());
                    Logger.LIZ("PatchManager", StringBuilderCache.release(sb));
                } else {
                    Logger.LIZIZ("PatchManager", "query remote patch info failed", patchException);
                }
                long j = jElapsedRealtime;
                Event eventLIZJ = C1G7J.LIZJ(false);
                eventLIZJ.LIZLLL = j;
                eventLIZJ.LJ(patchException);
                eventLIZJ.LJIIIZ();
            }

            public final void LIZIZ(List<PatchFetchInfo> list) {
                C1G73 c1g73 = this.LIZIZ;
                long j = jElapsedRealtime;
                synchronized (c1g73) {
                    String strLIZ = C972610bJA.LIZ(list);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("query remote patch info success. ");
                    sb.append(strLIZ);
                    StringBuilderCache.release(sb);
                    Logger.LIZJ();
                    Event eventLIZJ = C1G7J.LIZJ(true);
                    eventLIZJ.LJIIIZ = strLIZ;
                    eventLIZJ.LIZLLL = j;
                    eventLIZJ.LJFF = true;
                    eventLIZJ.LJIIIZ();
                    C1G73.LJFF(list);
                    List<PatchFetchInfo> listLIZLLL = c1g73.LIZLLL(list);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("need update patch list: ");
                    sb2.append(C972610bJA.LIZ(listLIZLLL));
                    StringBuilderCache.release(sb2);
                    Logger.LIZJ();
                    ArrayList arrayList = (ArrayList) listLIZLLL;
                    if (arrayList.size() > 0) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            c1g73.LIZIZ().execute(new Runnable((PatchFetchInfo) it.next(), c1g73.c) { // from class: X.1G6z
                                public CallbackRunnable _d_p;
                                public final PatchFetchInfo a;
                                public final C21750119xY b;
                                public long c;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.c = SystemClock.elapsedRealtime();
                                    try {
                                        LIZ();
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.reparo.PatchUpdateTask", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                        Logger.LIZIZ("PatchUpdateTask", "something wrong", th);
                                    }
                                }

                                /* JADX WARN: Type inference failed for: r12v0, types: [X.1FFM] */
                                public final void LIZ() throws Throwable {
                                    long length;
                                    String str;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(this.a.getHostAppVersion());
                                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                                    sb3.append(this.a.getVersionCode());
                                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                                    sb3.append(System.currentTimeMillis());
                                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                                    sb3.append(this.a.getMd5());
                                    sb3.append(".patch");
                                    String strRelease = StringBuilderCache.release(sb3);
                                    C21750119xY c21750119xY = this.b;
                                    String strValueOf = String.valueOf(this.a.getVersionCode());
                                    c21750119xY.getClass();
                                    File file = new File(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(c21750119xY.LIZ), "reparo-root"), strValueOf);
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("download");
                                    sb4.append(File.separator);
                                    sb4.append(strRelease);
                                    File file2 = new File(file, StringBuilderCache.release(sb4));
                                    C2268081DjH c2268081DjH = new C2268081DjH();
                                    String url = this.a.getUrl();
                                    C2331461G7x c2331461G7x = new C2331461G7x(this, file2);
                                    if (!TextUtils.isEmpty(url)) {
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("start to download, will save to ");
                                        sb5.append(file2.getAbsolutePath());
                                        StringBuilderCache.release(sb5);
                                        Logger.LIZJ();
                                        c2268081DjH.LIZIZ = c2331461G7x;
                                        Request.Builder builder = new Request.Builder();
                                        builder.url(url);
                                        try {
                                            Response responseExecute = c2268081DjH.LIZ.newCall(builder.build()).execute();
                                            if (!responseExecute.isSuccessful()) {
                                                PatchDownloadException patchDownloadException = new PatchDownloadException(responseExecute.body().string());
                                                InterfaceC2268101DjJ interfaceC2268101DjJ = c2268081DjH.LIZIZ;
                                                if (interfaceC2268101DjJ != null) {
                                                    C2331461G7x c2331461G7x2 = (C2331461G7x) interfaceC2268101DjJ;
                                                    RunnableC2331221G6z runnableC2331221G6z = c2331461G7x2.LIZIZ;
                                                    File file3 = c2331461G7x2.LIZ;
                                                    PatchFetchInfo patchFetchInfo = runnableC2331221G6z.a;
                                                    long j2 = runnableC2331221G6z.c;
                                                    Event eventLIZ = C1G7J.LIZ(patchFetchInfo, false);
                                                    eventLIZ.LJ(patchDownloadException);
                                                    eventLIZ.LIZLLL = j2;
                                                    eventLIZ.LJIIIZ();
                                                    Logger.LIZIZ("PatchUpdateTask", "download failed. ", patchDownloadException);
                                                    C0HT2.LIZJ(file3);
                                                    return;
                                                }
                                                return;
                                            }
                                            C0HT2.LJIIIZ(file2, responseExecute.body().byteStream());
                                            InterfaceC2268101DjJ interfaceC2268101DjJ2 = c2268081DjH.LIZIZ;
                                            if (interfaceC2268101DjJ2 != null) {
                                                RunnableC2331221G6z runnableC2331221G6z2 = ((C2331461G7x) interfaceC2268101DjJ2).LIZIZ;
                                                if (!TextUtils.equals(runnableC2331221G6z2.a.getMd5(), C0HG7.LIZ(file2))) {
                                                    PatchDownloadException patchDownloadException2 = new PatchDownloadException("md5 not match, update skipped.", 1);
                                                    PatchFetchInfo patchFetchInfo2 = runnableC2331221G6z2.a;
                                                    long j3 = runnableC2331221G6z2.c;
                                                    Event eventLIZ2 = C1G7J.LIZ(patchFetchInfo2, false);
                                                    eventLIZ2.LJ(patchDownloadException2);
                                                    eventLIZ2.LIZLLL = j3;
                                                    eventLIZ2.LJIIIZ();
                                                    Logger.LIZIZ("PatchUpdateTask", "download failed. ", patchDownloadException2);
                                                    C0HT2.LIZJ(file2);
                                                    return;
                                                }
                                                StringBuilder sb6 = StringBuilderCache.get();
                                                sb6.append("download success, save into ");
                                                sb6.append(file2.getAbsolutePath());
                                                StringBuilderCache.release(sb6);
                                                Logger.LIZJ();
                                                PatchFetchInfo patchFetchInfo3 = runnableC2331221G6z2.a;
                                                long j4 = runnableC2331221G6z2.c;
                                                Event eventLIZ3 = C1G7J.LIZ(patchFetchInfo3, true);
                                                eventLIZ3.LJIIIZ = String.format("download %s success.", patchFetchInfo3.toString());
                                                if (!C0HT2.LJII(file2)) {
                                                    length = 0;
                                                } else {
                                                    length = file2.length();
                                                }
                                                Long lValueOf = Long.valueOf(length);
                                                if (eventLIZ3.LJIIJ == null) {
                                                    eventLIZ3.LJIIJ = new HashMap<>();
                                                }
                                                eventLIZ3.LJIIJ.put("patch_size", lValueOf);
                                                eventLIZ3.LIZLLL = j4;
                                                eventLIZ3.LJFF = true;
                                                eventLIZ3.LJIIIZ();
                                                C1G78 c1g78LIZIZ = C1G78.LIZIZ();
                                                C1G7B c1g7bConvertToUpdateRequest = runnableC2331221G6z2.a.convertToUpdateRequest(file2);
                                                c1g78LIZIZ.LIZ();
                                                C1G72 c1g72 = c1g78LIZIZ.LIZLLL;
                                                if (c1g72.LJIIJ) {
                                                    c1g7bConvertToUpdateRequest.getClass();
                                                    StringBuilder sb7 = StringBuilderCache.get();
                                                    sb7.append(C1G88.LIZ(c1g7bConvertToUpdateRequest.LIZIZ));
                                                    sb7.append("_");
                                                    sb7.append(C1G88.LIZ(c1g7bConvertToUpdateRequest.LJFF));
                                                    sb7.append("_");
                                                    sb7.append(C1G88.LIZ(c1g7bConvertToUpdateRequest.LIZLLL));
                                                    sb7.append("_");
                                                    sb7.append(C1G88.LIZ(c1g7bConvertToUpdateRequest.LIZJ));
                                                    sb7.append("_");
                                                    boolean z = c1g7bConvertToUpdateRequest.LJI;
                                                    String str2 = ProfileManager.VERSION;
                                                    if (!z) {
                                                        str = "0";
                                                    } else {
                                                        str = ProfileManager.VERSION;
                                                    }
                                                    sb7.append(str);
                                                    sb7.append("_");
                                                    if (!c1g7bConvertToUpdateRequest.LJII) {
                                                        str2 = "0";
                                                    }
                                                    sb7.append(str2);
                                                    String strRelease2 = StringBuilderCache.release(sb7);
                                                    synchronized (C1G72.LJIIL) {
                                                        if (c1g72.LJIIIIZZ.containsKey(strRelease2)) {
                                                            StringBuilder sb8 = StringBuilderCache.get();
                                                            sb8.append("the patch update request already exist. ");
                                                            sb8.append(c1g7bConvertToUpdateRequest.toString());
                                                            C2331381G7p.LIZJ("PatchManager", StringBuilderCache.release(sb8));
                                                            return;
                                                        }
                                                        if (c1g72.LIZJ(c1g7bConvertToUpdateRequest)) {
                                                            StringBuilder sb9 = StringBuilderCache.get();
                                                            sb9.append("the patch already updated.");
                                                            sb9.append(c1g7bConvertToUpdateRequest.toString());
                                                            C2331381G7p.LIZJ("PatchManager", StringBuilderCache.release(sb9));
                                                            return;
                                                        }
                                                        c1g72.LJIIIIZZ.put(strRelease2, c1g7bConvertToUpdateRequest);
                                                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                                        C1G7Q c1g7q = c1g72.LIZ;
                                                        c1g7q.getClass();
                                                        if (c1g7q.LJ == null) {
                                                            c1g7q.LJ = new File(c1g7q.LIZIZ(), "install");
                                                        }
                                                        File file4 = new File(c1g7q.LJ, c1g7bConvertToUpdateRequest.LIZLLL);
                                                        Application application = c1g72.LJ;
                                                        File file5 = c1g7bConvertToUpdateRequest.LIZ;
                                                        C1G8D c1g8d = c1g72.LIZIZ;
                                                        InterfaceC459770Htk interfaceC459770Htk = c1g72.LJFF;
                                                        ?? r12 = new Object(application, file5, file4, c1g8d, interfaceC459770Htk, c1g72.LIZ) { // from class: X.1FFM
                                                            public final File LIZ;
                                                            public final File LIZIZ;
                                                            public final C1G7Q LIZJ;

                                                            public final void LIZ(C1FFJ c1ffj) throws Throwable {
                                                                C1G7Q c1g7q2 = this.LIZJ;
                                                                File file6 = this.LIZIZ;
                                                                c1g7q2.getClass();
                                                                File file7 = new File(new File(file6, "c"), c1ffj.LIZJ);
                                                                try {
                                                                    C0HT2.LIZIZ(c1ffj.LIZLLL, file7);
                                                                } catch (IOException e) {
                                                                    CatcherTrace.reportThrowable(e, "c.b.reparo.co.ins.PatchInstaller", "copySoLibrary", "java/io/IOException", ProfileManager.VERSION);
                                                                    throw new PatchInstallException(String.format("copy so file %s to %s failed.", c1ffj.LIZJ, file7.getAbsolutePath()), e);
                                                                }
                                                            }

                                                            public final void LIZLLL(C1G70 c1g70, PatchInstallException patchInstallException) {
                                                                C0HT2.LIZJ(this.LIZIZ);
                                                                c1g70.LIZLLL.LJIIIIZZ.remove(c1g70.LIZJ);
                                                                C1G7C c1g7cLIZIZ = c1g70.LIZ.LIZIZ();
                                                                StringBuilder sb10 = StringBuilderCache.get();
                                                                sb10.append("install patch failed. ");
                                                                sb10.append(c1g7cLIZIZ.toString());
                                                                C2331381G7p.LIZIZ("PatchManager", StringBuilderCache.release(sb10), patchInstallException);
                                                                long j5 = c1g70.LIZIZ;
                                                                Event eventLIZ4 = PatchEventReporter.LIZ(c1g7cLIZIZ, 0);
                                                                eventLIZ4.LIZLLL = j5;
                                                                eventLIZ4.LJ(patchInstallException);
                                                                eventLIZ4.LJIIIZ();
                                                                long j6 = c1g70.LIZIZ;
                                                                Event eventLIZLLL = PatchEventReporter.LIZLLL(c1g7cLIZIZ, 0);
                                                                eventLIZLLL.LIZLLL = j6;
                                                                eventLIZLLL.LJ(patchInstallException);
                                                                eventLIZLLL.LJIIIZ();
                                                            }

                                                            public final void LIZIZ(C1FFJ c1ffj, ZipFile zipFile, ZipEntry zipEntry) throws Throwable {
                                                                C1G7Q c1g7q2 = this.LIZJ;
                                                                File file6 = this.LIZIZ;
                                                                String name = zipEntry.getName();
                                                                c1g7q2.getClass();
                                                                File file7 = new File(new File(file6, "source"), name);
                                                                try {
                                                                    C0HT2.LJIIIZ(file7, zipFile.getInputStream(zipEntry));
                                                                    C1G7Q c1g7q3 = this.LIZJ;
                                                                    File file8 = this.LIZIZ;
                                                                    c1g7q3.getClass();
                                                                    File file9 = new File(new File(file8, "c"), c1ffj.LIZJ);
                                                                    C0HT2.LIZJ(file9);
                                                                    C0HT2.LJ(file9);
                                                                    if (HDifferHelper.LIZ(file7.getAbsolutePath(), c1ffj.LIZLLL.getAbsolutePath(), file9.getAbsolutePath()) == 0) {
                                                                    } else {
                                                                        throw new PatchInstallException(String.format("patch source so %s and diff so %s failed.", file7.getAbsolutePath(), c1ffj.LIZLLL.getAbsolutePath()));
                                                                    }
                                                                } catch (IOException e) {
                                                                    CatcherTrace.reportThrowable(e, "c.b.reparo.co.ins.PatchInstaller", "hPatchSoLibrary", "java/io/IOException", ProfileManager.VERSION);
                                                                    throw new PatchInstallException(String.format("write source %s so file failed. ", zipEntry.getName()), e);
                                                                }
                                                            }

                                                            public final void LIZJ(Application application2, C1FFI c1ffi, C1G8D c1g8d2) throws Throwable {
                                                                C1FFJ c1ffj;
                                                                c1g8d2.getClass();
                                                                if (!(!((HashMap) c1ffi.LJI).isEmpty())) {
                                                                    C2331381G7p.LIZJ("PatchInstaller", String.format("patch %s don't have any so libraries, install so libraries skipped.", this.LIZ.getName()));
                                                                    return;
                                                                }
                                                                C1FFK c1ffk = (C1FFK) ((HashMap) c1ffi.LJI).get(c1ffi.LIZJ.getHostAbi());
                                                                if (c1ffk != null && ((ArrayList) c1ffk.LIZ).size() != 0) {
                                                                    if (!C0HT2.LJII(c1ffi.LJ)) {
                                                                        C2331381G7p.LJ("PatchInstaller", "so-info.txt not exit, install so libraries failed.");
                                                                        return;
                                                                    }
                                                                    HashMap map = new HashMap();
                                                                    Iterator it2 = ((ArrayList) c1ffk.LIZ).iterator();
                                                                    while (it2.hasNext()) {
                                                                        C1FFJ c1ffj2 = (C1FFJ) it2.next();
                                                                        map.put(c1ffj2.LIZJ, c1ffj2);
                                                                    }
                                                                    try {
                                                                        ZipFile zipFile = new ZipFile(new File(application2.getApplicationInfo().sourceDir));
                                                                        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                                                                        while (enumerationEntries.hasMoreElements()) {
                                                                            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                                                                            if (!zipEntryNextElement.getName().contains("..") && zipEntryNextElement.getName().endsWith(".so") && (c1ffj = (C1FFJ) map.get(zipEntryNextElement.getName())) != null) {
                                                                                map.remove(zipEntryNextElement.getName());
                                                                                if (c1ffj.LJ) {
                                                                                    LIZIZ(c1ffj, zipFile, zipEntryNextElement);
                                                                                } else {
                                                                                    LIZ(c1ffj);
                                                                                }
                                                                            }
                                                                        }
                                                                        zipFile.close();
                                                                        if (!map.isEmpty()) {
                                                                            Iterator it3 = map.values().iterator();
                                                                            while (it3.hasNext()) {
                                                                                LIZ((C1FFJ) it3.next());
                                                                            }
                                                                            return;
                                                                        }
                                                                        return;
                                                                    } catch (IOException e) {
                                                                        CatcherTrace.reportThrowable(e, "c.b.reparo.co.ins.PatchInstaller", "maybeInstallSoLibraries", "java/io/IOException", ProfileManager.VERSION);
                                                                        throw new PatchInstallException("install so libraries failed.", e);
                                                                    }
                                                                }
                                                                C2331381G7p.LJ("PatchInstaller", String.format("target abi %s so list is empty, install so libraries failed.", c1ffi.LIZJ.getHostAbi()));
                                                            }

                                                            {
                                                                this.LIZ = file5;
                                                                this.LIZIZ = file4;
                                                                this.LIZJ = c1g7q;
                                                            }
                                                        };
                                                        C1G70 c1g70 = new C1G70(c1g72, c1g7bConvertToUpdateRequest, jElapsedRealtime2, strRelease2);
                                                        try {
                                                            if (!C0HT2.LJII(file5)) {
                                                                C2331381G7p.LJ("PatchInstaller", String.format("patch file %s not exists. install skipped.", file5.getAbsolutePath()));
                                                                r12.LIZLLL(c1g70, new PatchInstallException(String.format("patch file %s not exists. install skipped.", file5.getAbsolutePath())));
                                                                return;
                                                            }
                                                            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                                                            StringBuilder sb10 = StringBuilderCache.get();
                                                            sb10.append("start install ");
                                                            sb10.append(file5.getName());
                                                            C2331381G7p.LIZJ("PatchInstaller", StringBuilderCache.release(sb10));
                                                            C0HT2.LIZJ(file4);
                                                            C1FFI c1ffi = new C1FFI(file5, interfaceC459770Htk, file4, c1g8d);
                                                            c1ffi.LIZIZ();
                                                            r12.LIZJ(application, c1ffi, c1g8d);
                                                            StringBuilder sb11 = StringBuilderCache.get();
                                                            sb11.append("install ");
                                                            sb11.append(file5.getName());
                                                            sb11.append(" success, cost %s milliseconds");
                                                            C2331381G7p.LIZJ("PatchInstaller", String.format(StringBuilderCache.release(sb11), String.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime3)));
                                                            C1G7V c1g7v = new C1G7V();
                                                            c1g7v.LIZ = file4;
                                                            if (!C0HT2.LJI(c1ffi.LJFF)) {
                                                                c1g7v.LIZIZ = true;
                                                                c1g7v.LIZJ = c1ffi.LJFF;
                                                            }
                                                            if (!((HashMap) c1ffi.LJI).isEmpty()) {
                                                                c1g7v.LIZLLL = true;
                                                                c1g7v.LJ = ((C1FFK) ((HashMap) c1ffi.LJI).get(c1ffi.LIZJ.getHostAbi())).LIZIZ;
                                                                c1g7v.LJFF = c1ffi.LJ;
                                                            }
                                                            c1g70.LIZ(c1g7v);
                                                        } catch (Throwable th) {
                                                            CatcherTrace.reportThrowable(th, "c.b.reparo.co.ins.PatchInstaller", "ins2", "java/lang/Throwable", ProfileManager.VERSION);
                                                            C2331381G7p.LIZIZ("PatchInstaller", "", th);
                                                            r12.LIZLLL(c1g70, new PatchInstallException("install failed. ", th));
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (IOException e) {
                                            CatcherTrace.reportThrowable(e, "c.b.reparo.do.PatchDownloader", "downloadPatch", "java/io/IOException", ProfileManager.VERSION);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                            StringBuilder sb12 = StringBuilderCache.get();
                                            sb12.append("down load ");
                                            sb12.append(url);
                                            sb12.append(" failed.");
                                            PatchDownloadException patchDownloadException3 = new PatchDownloadException(StringBuilderCache.release(sb12), e);
                                            InterfaceC2268101DjJ interfaceC2268101DjJ3 = c2268081DjH.LIZIZ;
                                            if (interfaceC2268101DjJ3 != null) {
                                                C2331461G7x c2331461G7x3 = (C2331461G7x) interfaceC2268101DjJ3;
                                                RunnableC2331221G6z runnableC2331221G6z3 = c2331461G7x3.LIZIZ;
                                                File file6 = c2331461G7x3.LIZ;
                                                PatchFetchInfo patchFetchInfo4 = runnableC2331221G6z3.a;
                                                long j5 = runnableC2331221G6z3.c;
                                                Event eventLIZ4 = C1G7J.LIZ(patchFetchInfo4, false);
                                                eventLIZ4.LJ(patchDownloadException3);
                                                eventLIZ4.LIZLLL = j5;
                                                eventLIZ4.LJIIIZ();
                                                Logger.LIZIZ("PatchUpdateTask", "download failed. ", patchDownloadException3);
                                                C0HT2.LIZJ(file6);
                                            }
                                        }
                                    }
                                }

                                {
                                    this.a = patchFetchInfo;
                                    this.b = c21750119xY;
                                }
                            });
                        }
                    } else {
                        Logger.LIZJ();
                    }
                }
            }
        };
        remotePatchFetcher.getClass();
        try {
            C1G78 c1g78LIZIZ = C1G78.LIZIZ();
            c1g78LIZIZ.LIZ();
            int iLIZ = c1g78LIZIZ.LIZIZ.LIZ();
            if (iLIZ == -1) {
                r6.LIZ(new PatchException("wrong abi bits", 0));
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("patch", new JSONArray());
            int i = 1;
            if ((remotePatchFetcher.LIZIZ.getApplicationInfo().flags & 2) == 0) {
                i = 0;
            }
            jSONObject.put("debug", i);
            Uri.Builder builderBuildUpon = Uri.parse(C1G7A.LIZ().LJIIIIZZ).buildUpon();
            builderBuildUpon.appendQueryParameter("hotfix_abi", String.valueOf(iLIZ));
            builderBuildUpon.appendQueryParameter("sdk_version", C1G88.LIZ("0.0.4-rc.50"));
            builderBuildUpon.appendQueryParameter("hotfix_type", "reparo");
            builderBuildUpon.appendQueryParameter("channel", remotePatchFetcher.LIZ.getChannel());
            r6.LIZIZ(remotePatchFetcher.LIZ(remotePatchFetcher.LIZ.executePatchRequest(a.PARSE_IS_REMOVABLE_PREINSTALLED_APK, builderBuildUpon.toString(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes(), "application/json; charset=utf-8")));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.reparo.RemotePatchFetcher", "queryRemotePatchInfo", "java/lang/Throwable", ProfileManager.VERSION);
            r6.LIZ(new PatchException("queryRemotePatchInfo error.", th, 0));
        }
    }

    public final List<PatchFetchInfo> LIZLLL(List<PatchFetchInfo> list) {
        ArrayList arrayList = new ArrayList();
        Map<C1G7C, C1G7F> mapLIZLLL = C1G78.LIZIZ().LIZLLL();
        for (PatchFetchInfo patchFetchInfo : list) {
            boolean z = false;
            if (TextUtils.equals(this.d, patchFetchInfo.getHostAppVersion()) && !TextUtils.isEmpty(patchFetchInfo.getMd5()) && !TextUtils.isEmpty(patchFetchInfo.getUrl())) {
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) mapLIZLLL;
                Set setKeySet = concurrentHashMap.keySet();
                if (concurrentHashMap.size() == 0) {
                    arrayList.add(patchFetchInfo);
                } else {
                    Iterator it = setKeySet.iterator();
                    while (it.hasNext()) {
                        if (patchFetchInfo.equals((C1G7C) it.next())) {
                            z = true;
                        }
                    }
                    if (!z) {
                        arrayList.add(patchFetchInfo);
                    }
                }
            }
        }
        return arrayList;
    }

    public static void LJFF(List list) {
        boolean z;
        Iterator it = ((ConcurrentHashMap) C1G78.LIZIZ().LIZLLL()).entrySet().iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            C1G7C c1g7c = (C1G7C) entry.getKey();
            C1G7F c1g7f = (C1G7F) entry.getValue();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (((PatchFetchInfo) it2.next()).equals(c1g7c)) {
                    z = true;
                }
            }
            if (!z) {
                c1g7f.LJI = true;
            }
        }
        C1G78 c1g78LIZIZ = C1G78.LIZIZ();
        c1g78LIZIZ.LIZ();
        C1G72 c1g72 = c1g78LIZIZ.LIZLLL;
        c1g72.getClass();
        synchronized (C1G72.LJIILIIL) {
            for (Map.Entry<C1G7C, C1G7F> entry2 : c1g72.LJII.entrySet()) {
                C1G7F value = entry2.getValue();
                if (value != null && value.LJI) {
                    if (value.LJ == null) {
                        c1g72.LIZLLL.LIZIZ().remove(entry2.getKey());
                    } else {
                        C1G7C key = entry2.getKey();
                        key.getClass();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(key.LJIIJ);
                        sb.append("_illegal");
                        key.LJIIJ = StringBuilderCache.release(sb);
                        key.LJIILIIL = true;
                    }
                    z = true;
                }
            }
            if (z) {
                c1g72.LIZLLL();
                c1g72.LJIIJ();
                c1g72.LJII();
            }
        }
    }

    public static void LIZ(ContentResolver contentResolver, Uri uri, C1G7N c1g7n) {
        CallbackContextCarrier.captureAndSet(c1g7n);
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.TRUE, c1g7n};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(1034226234);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, true, c1g7n);
    }

    public final synchronized void LJ(Application application, C0IH3 c0ih3, boolean z, String str, C1G8D c1g8d) {
        boolean z2;
        if (this.f) {
            return;
        }
        this.e = z;
        this.b = application;
        this.d = str;
        this.c = new C21750119xY(application);
        C1G78 c1g78LIZIZ = C1G78.LIZIZ();
        Application application2 = this.b;
        InterfaceC459770Htk abiHelper = c0ih3.getAbiHelper(application2);
        C21750619xd c21750619xdLIZ = C21750619xd.LIZ();
        ((HashSet) c21750619xdLIZ.LIZ).add("enable15");
        if (c21750619xdLIZ.LIZJ.opt("enable15") != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        c1g78LIZIZ.LIZJ(application2, c1g8d, str, abiHelper, z, z2);
        C1G78.LIZIZ().LJ(this);
        this.g = new RemotePatchFetcher(this.b, c0ih3);
        if (!z) {
            LJI();
        }
        this.f = true;
    }
}
