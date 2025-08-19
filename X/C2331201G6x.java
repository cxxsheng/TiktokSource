package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frankie.exception.PatchDownloadException;
import com.bytedance.frankie.model.PatchFetchInfo;
import com.bytedance.hotfix.common.event.Event;
import com.bytedance.hotfix.common.utils.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1G6x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2331201G6x {
    public final /* synthetic */ long LIZ;
    public final /* synthetic */ JSONObject LIZIZ;
    public final /* synthetic */ C2331181G6v LIZJ;

    public final void LIZ(List<PatchFetchInfo> list) {
        C2331181G6v c2331181G6v = this.LIZJ;
        long j = this.LIZ;
        final JSONObject jSONObject = this.LIZIZ;
        synchronized (c2331181G6v) {
            String strLIZ = C972600bJ9.LIZ(list);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("query remote patch info success. ");
            sb.append(strLIZ);
            C20036013Kx.LIZIZ("PatchManager", StringBuilderCache.release(sb));
            Event eventLIZJ = C1G7I.LIZJ(true);
            eventLIZJ.LJIIIIZZ = strLIZ;
            eventLIZJ.LIZLLL = j;
            eventLIZJ.LJFF = true;
            eventLIZJ.LJIIIIZZ();
            C2331181G6v.LJ(list);
            List<PatchFetchInfo> listLIZJ = c2331181G6v.LIZJ(list);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("need update patch list: ");
            sb2.append(C972600bJ9.LIZ(listLIZJ));
            C20036013Kx.LIZIZ("PatchManager", StringBuilderCache.release(sb2));
            ArrayList arrayList = (ArrayList) listLIZJ;
            if (arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    final PatchFetchInfo patchFetchInfo = (PatchFetchInfo) it.next();
                    ExecutorService executorServiceLIZIZ = c2331181G6v.LIZIZ();
                    final C1G87 c1g87 = c2331181G6v.LIZJ;
                    executorServiceLIZIZ.execute(new Runnable(patchFetchInfo, c1g87, jSONObject) { // from class: X.1G6y
                        public CallbackRunnable _d_p;
                        public final PatchFetchInfo a;
                        public final C1G87 b;
                        public long c;
                        public final JSONObject d;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            this.c = System.currentTimeMillis();
                            try {
                                LIZ();
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.fra4.PatchUpdateTask", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                C20036013Kx.LIZ("PatchUpdateTask", "something wrong", th);
                            }
                        }

                        public final void LIZ() throws Throwable {
                            JSONObject jSONObject2;
                            long length;
                            if (this.d != null) {
                                jSONObject2 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.d));
                            } else {
                                jSONObject2 = null;
                            }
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
                            C1G87 c1g872 = this.b;
                            String strValueOf = String.valueOf(this.a.getVersionCode());
                            c1g872.getClass();
                            File file = new File(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(c1g872.LIZ), "hotfix-root"), strValueOf);
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("download");
                            sb4.append(File.separator);
                            sb4.append(strRelease);
                            File file2 = new File(file, StringBuilderCache.release(sb4));
                            C2268071DjG c2268071DjG = new C2268071DjG();
                            C1G6V.LIZJ().LJ(0, this.a.getMd5());
                            String url = this.a.getUrl();
                            C1G7X c1g7x = new C1G7X(this, jSONObject2, file2);
                            if (!TextUtils.isEmpty(url)) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("start to download, will save to ");
                                sb5.append(file2.getAbsolutePath());
                                C20036013Kx.LIZIZ("PatchDownloader", StringBuilderCache.release(sb5));
                                c2268071DjG.LIZIZ = c1g7x;
                                Request.Builder builder = new Request.Builder();
                                builder.url(url);
                                try {
                                    Response responseExecute = c2268071DjG.LIZ.newCall(builder.build()).execute();
                                    if (!responseExecute.isSuccessful()) {
                                        PatchDownloadException patchDownloadException = new PatchDownloadException(responseExecute.body().string());
                                        InterfaceC2268091DjI interfaceC2268091DjI = c2268071DjG.LIZIZ;
                                        if (interfaceC2268091DjI != null) {
                                            C1G7X c1g7x2 = (C1G7X) interfaceC2268091DjI;
                                            c1g7x2.LIZJ.LIZIZ(patchDownloadException, c1g7x2.LIZIZ);
                                            return;
                                        }
                                        return;
                                    }
                                    C444720HPf.LJFF(file2, responseExecute.body().byteStream());
                                    InterfaceC2268091DjI interfaceC2268091DjI2 = c2268071DjG.LIZIZ;
                                    if (interfaceC2268091DjI2 != null) {
                                        C1G7X c1g7x3 = (C1G7X) interfaceC2268091DjI2;
                                        RunnableC2331211G6y runnableC2331211G6y = c1g7x3.LIZJ;
                                        JSONObject jSONObject3 = c1g7x3.LIZ;
                                        if (!TextUtils.equals(runnableC2331211G6y.a.getMd5(), DigestUtils.md5Hex(file2))) {
                                            runnableC2331211G6y.LIZIZ(new PatchDownloadException("md5 not match, update skipped.", 1), file2);
                                            return;
                                        }
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append("download success, save into ");
                                        sb6.append(file2.getAbsolutePath());
                                        C20036013Kx.LIZIZ("PatchUpdateTask", StringBuilderCache.release(sb6));
                                        PatchFetchInfo patchFetchInfo2 = runnableC2331211G6y.a;
                                        long j2 = runnableC2331211G6y.c;
                                        Event eventLIZ = C1G7I.LIZ(patchFetchInfo2, true);
                                        eventLIZ.LJIIIIZZ = String.format("download %s success.", patchFetchInfo2.toString());
                                        if (!C444720HPf.LJ(file2)) {
                                            length = 0;
                                        } else {
                                            length = file2.length();
                                        }
                                        Long lValueOf = Long.valueOf(length);
                                        if (eventLIZ.LJIIIZ == null) {
                                            eventLIZ.LJIIIZ = new HashMap<>();
                                        }
                                        eventLIZ.LJIIIZ.put("patch_size", lValueOf);
                                        eventLIZ.LIZLLL = j2;
                                        eventLIZ.LJFF = true;
                                        eventLIZ.LJIIIIZZ();
                                        C1G6V.LIZJ().LJ(1, runnableC2331211G6y.a.getMd5());
                                        C1G6V.LIZJ().LJI(runnableC2331211G6y.a.convertToUpdateRequest(file2, jSONObject3));
                                    }
                                } catch (IOException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.fra4.do.PatchDownloader", "downloadPatch", "java/io/IOException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append("down load ");
                                    sb7.append(url);
                                    sb7.append(" failed.");
                                    PatchDownloadException patchDownloadException2 = new PatchDownloadException(StringBuilderCache.release(sb7), e);
                                    InterfaceC2268091DjI interfaceC2268091DjI3 = c2268071DjG.LIZIZ;
                                    if (interfaceC2268091DjI3 != null) {
                                        C1G7X c1g7x4 = (C1G7X) interfaceC2268091DjI3;
                                        c1g7x4.LIZJ.LIZIZ(patchDownloadException2, c1g7x4.LIZIZ);
                                    }
                                }
                            }
                        }

                        public final void LIZIZ(PatchDownloadException patchDownloadException, File file) throws JSONException {
                            PatchFetchInfo patchFetchInfo2 = this.a;
                            long j2 = this.c;
                            Event eventLIZ = C1G7I.LIZ(patchFetchInfo2, false);
                            eventLIZ.LJII = patchDownloadException;
                            eventLIZ.LIZLLL = j2;
                            eventLIZ.LJIIIIZZ();
                            C20036013Kx.LIZ("PatchUpdateTask", "download failed. ", patchDownloadException);
                            C444720HPf.LIZIZ(file);
                            C1G6V.LIZJ().LJ(2, this.a.getMd5());
                        }

                        {
                            this.a = patchFetchInfo;
                            this.b = c1g87;
                            this.d = jSONObject;
                        }
                    });
                }
            } else {
                C20036013Kx.LIZIZ("PatchManager", "there is no new patch in server");
            }
        }
    }

    public C2331201G6x(C2331181G6v c2331181G6v, long j, JSONObject jSONObject) {
        this.LIZJ = c2331181G6v;
        this.LIZ = j;
        this.LIZIZ = jSONObject;
    }
}
