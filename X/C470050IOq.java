package X;

import android.content.SharedPreferences;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.ttvideoengine.download.DownloadTask;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: X.0IOq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470050IOq {
    public static final C470050IOq LJIIIZ = new C470050IOq();
    public final long LIZIZ;
    public ArrayList<DownloadTask> LJFF;
    public C438960H3b LJII;
    public final C469820INt LJIIIIZZ = new C469820INt();
    public final ArrayList<DownloadTask> LIZJ = new ArrayList<>();
    public final ArrayList<Long> LJI = new ArrayList<>();
    public final ArrayList<DownloadTask> LIZLLL = new ArrayList<>();
    public final ArrayList<DownloadTask> LJ = new ArrayList<>();
    public final long LIZ = 1;

    public C470050IOq() {
        this.LIZIZ = 1073741824L;
        this.LIZIZ = 1073741824L;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x00c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00de A[Catch: all -> 0x0189, TryCatch #3 {all -> 0x0189, blocks: (B:38:0x00c3, B:40:0x00c9, B:41:0x00de), top: B:110:0x00c3 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList<com.ss.ttvideoengine.download.DownloadTask> LIZ() {
        /*
            Method dump skipped, instructions count: 441
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C470050IOq.LIZ():java.util.ArrayList");
    }

    public static ArrayList LJ(String str) {
        ArrayList arrayList = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            if (strArrSplit == null || strArrSplit.length <= 0) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            try {
                for (String str2 : strArrSplit) {
                    if (!TextUtils.isEmpty(str2)) {
                        arrayList2.add(str2);
                    }
                }
                return arrayList2;
            } catch (Throwable th) {
                th = th;
                arrayList = arrayList2;
                CatcherTrace.reportThrowable(th, "c.s.tt.do.dow46", "strtstrar", "java/lang/Throwable", ProfileManager.VERSION);
                TTVideoEngineLog.d(th);
                return arrayList;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void LIZJ(DownloadTask downloadTask) {
        if (!this.LJ.contains(downloadTask)) {
            this.LJ.add(downloadTask);
        }
        if (this.LIZLLL.contains(downloadTask)) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[downloader] resume task. is waiting,  task = ");
                sb.append(downloadTask.toString());
                TTVideoEngineLog.i("TTVideoEngine.Downloader", StringBuilderCache.release(sb));
            }
            this.LIZLLL.remove(downloadTask);
        }
    }

    public final boolean LIZLLL(DownloadTask downloadTask) {
        int i;
        if (this.LJ.size() < this.LIZ || (this.LJ.contains(downloadTask) && ((i = downloadTask.LJFF) == 3 || i == 5))) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[downloader] get free size, size = ");
                sb.append(-1L);
                sb.append(", limite = ");
                sb.append(this.LIZIZ);
                TTVideoEngineLog.i("TTVideoEngine.Downloader", StringBuilderCache.release(sb));
            }
            if (-1 > this.LIZIZ) {
                return true;
            }
            downloadTask.LJI(new Error("kTTVideoErrorDomainDownload", -9947, 0, "available size is less than 1073741824 M"));
            return false;
        }
        downloadTask.LJIIIIZZ(1);
        if (!this.LIZLLL.contains(downloadTask)) {
            this.LIZLLL.add(downloadTask);
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[downloader] task is waiting, task info ");
            sb2.append(downloadTask.toString());
            TTVideoEngineLog.d("TTVideoEngine.Downloader", StringBuilderCache.release(sb2));
        }
        return false;
    }

    public final void LIZIZ(DownloadTask downloadTask, Error error) {
        if (downloadTask.LJIIJ && !downloadTask.LJIIJJI) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[downloader] task did finished, info = ");
                sb.append(downloadTask.toString());
                TTVideoEngineLog.d("TTVideoEngine.Downloader", StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        if (error != null && TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[downloader] error info ");
            sb2.append(error.toString());
            TTVideoEngineLog.d("TTVideoEngine.Downloader", StringBuilderCache.release(sb2));
        }
        downloadTask.LJIIJ = true;
        C470020IOn c470020IOn = new C470020IOn();
        c470020IOn.LIZ = downloadTask;
        c470020IOn.LIZIZ = new ArrayList<>(this.LIZJ);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        arrayList.add(c470020IOn);
        C469820INt c469820INt = this.LJIIIIZZ;
        if (c469820INt.LIZIZ != null && c469820INt.LIZ != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 11;
            messageObtain.obj = arrayList;
            c469820INt.LIZIZ.sendMessage(messageObtain);
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[downloader] task complete, task info = ");
            sb3.append(downloadTask.toString());
            TTVideoEngineLog.d("TTVideoEngine.Downloader", StringBuilderCache.release(sb3));
        }
        if (this.LJ.contains(downloadTask)) {
            this.LJ.remove(downloadTask);
        }
        if (this.LJ.size() >= this.LIZ) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[downloader] running task count is ");
                sb4.append(this.LJ.size());
                sb4.append(" max count is ");
                sb4.append(this.LIZ);
                TTVideoEngineLog.d("TTVideoEngine.Downloader", StringBuilderCache.release(sb4));
                return;
            }
            return;
        }
        if (this.LIZLLL.size() < 1) {
            TTVideoEngineLog.d("TTVideoEngine.Downloader", "[downloader] waiting task is empty");
            return;
        }
        DownloadTask downloadTask2 = this.LIZLLL.get(0);
        this.LIZLLL.remove(downloadTask2);
        downloadTask2.LJII();
        if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("[downloader] auto resume waiting task: ");
        sb5.append(downloadTask2.toString());
        TTVideoEngineLog.d("TTVideoEngine.Downloader", StringBuilderCache.release(sb5));
    }

    public final void LJFF(DownloadTask downloadTask, ArrayList<DownloadTask> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator<DownloadTask> it = arrayList.iterator();
        while (it.hasNext()) {
            DownloadTask next = it.next();
            if (!arrayList2.contains(Long.valueOf(next.LIZIZ))) {
                arrayList2.add(Long.valueOf(next.LIZIZ));
            }
        }
        Collections.sort(arrayList2);
        StringBuilder sb = new StringBuilder(arrayList2.size());
        for (int i = 0; i < arrayList2.size(); i++) {
            sb.append(arrayList2.get(i));
            if (i < arrayList2.size() - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        String string = sb.toString();
        this.LJII.LIZLLL("index", string);
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(null, "TTVideoEngine_download_index_v01", 0).edit();
        editorEdit.putString("index", string);
        editorEdit.commit();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(downloadTask.LIZJ());
        String strValueOf = String.valueOf(downloadTask.LIZIZ);
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[downloader] write task. key ");
            sb2.append(strValueOf);
            sb2.append(" value: ");
            sb2.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            TTVideoEngineLog.i("TTVideoEngine.Downloader", StringBuilderCache.release(sb2));
        }
        if (arrayList.contains(downloadTask)) {
            if (!this.LJII.LIZLLL(strValueOf, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[downloader] save task fail, videoid = ");
                    sb3.append(downloadTask.LJIIL);
                    sb3.append(" taskIdentifier = ");
                    sb3.append(downloadTask.LIZIZ);
                    TTVideoEngineLog.e("TTVideoEngine.Downloader", StringBuilderCache.release(sb3));
                }
                downloadTask.LJI(new Error("kTTVideoErrorDomainDownload", -9949, -1, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                return;
            }
            return;
        }
        if (this.LJII.LIZJ(strValueOf)) {
            return;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[downloader] remove task fail, videoid = ");
            sb4.append(downloadTask.LJIIL);
            sb4.append(" taskIdentifier = ");
            sb4.append(downloadTask.LIZIZ);
            TTVideoEngineLog.e("TTVideoEngine.Downloader", StringBuilderCache.release(sb4));
        }
        downloadTask.LJI(new Error("kTTVideoErrorDomainDownload", -9949, -1, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
    }
}
