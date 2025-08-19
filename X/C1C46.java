package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkEventHelper;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.network.IBdpNetCall;
import com.bytedance.bdp.appbase.network.download.BdpDownloadCallback;
import com.bytedance.bdp.appbase.network.download.BdpDownloadRequest;
import com.bytedance.bdp.appbase.network.download.BdpDownloadResponse;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.TmpBufPool;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkMetric;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C46, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C46 {
    public final int LIZ;
    public final Context LIZIZ;
    public final BdpDownloadRequest LIZJ;
    public final BdpDownloadCallback LIZLLL;
    public final AtomicInteger LJ;
    public IBdpNetCall LJFF;
    public long LJI;

    /* JADX WARN: Removed duplicated region for block: B:100:0x02d8 A[Catch: all -> 0x02e7, TryCatch #4 {all -> 0x02e7, blocks: (B:98:0x02b9, B:100:0x02d8, B:101:0x02dc), top: B:117:0x02b9 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.bdp.appbase.network.download.BdpDownloadResponse LIZIZ() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 788
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1C46.LIZIZ():com.bytedance.bdp.appbase.network.download.BdpDownloadResponse");
    }

    public static boolean LIZLLL(File file, File file2) throws Throwable {
        if (file.renameTo(file2)) {
            return true;
        }
        try {
            LIZ(file, file2);
            BdpLogger.i("BdpDownloadTask", "copy success", file, file2);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.n.do.BdpDownloadTask", "moveFile", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("BdpDownloadTask", "copy fail", file, file2, e);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(File file, File file2) throws Throwable {
        FileInputStream fileInputStream;
        IOUtils.mkdirs(file2.getParentFile());
        byte[] bArrObtainBytes = TmpBufPool.obtainBytes(8192);
        Intrinsics.checkNotNullExpressionValue(bArrObtainBytes, "obtainBytes(IOUtils.TMP_BUF_SIZE)");
        FileInputStream fileInputStream2 = null;
        try {
            if (!file2.exists()) {
                file2.createNewFile();
            }
            FileInputStream fileInputStream3 = new FileInputStream(file);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                while (true) {
                    try {
                        int i = fileInputStream3.read(bArrObtainBytes);
                        if (i > 0) {
                            fileOutputStream.write(bArrObtainBytes, 0, i);
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                            TmpBufPool.recycleBytes(bArrObtainBytes);
                            IOUtils.close(fileInputStream3);
                            IOUtils.close(fileOutputStream);
                            return;
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream2 = fileOutputStream;
                        fileInputStream = fileInputStream2;
                        fileInputStream2 = fileInputStream3;
                        TmpBufPool.recycleBytes(bArrObtainBytes);
                        IOUtils.close(fileInputStream2);
                        IOUtils.close(fileInputStream);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }

    public final BdpDownloadResponse LJFF(File file, BdpNetResponse bdpNetResponse) {
        BdpDownloadCallback bdpDownloadCallback;
        BdpLogger.i("BdpDownloadTask", "success", file, bdpNetResponse, this.LJ);
        int code = bdpNetResponse.getCode();
        String message = bdpNetResponse.getMessage();
        BdpNetHeaders headers = bdpNetResponse.getHeaders();
        String strContentType = bdpNetResponse.contentType();
        if (strContentType == null) {
            strContentType = "";
        }
        BdpDownloadResponse bdpDownloadResponse = new BdpDownloadResponse(code, message, file, headers, strContentType, bdpNetResponse.contentLength(), bdpNetResponse.getThrowable(), bdpNetResponse.getLibType(), bdpNetResponse.getMetric());
        if (this.LJ.compareAndSet(2, 3)) {
            BdpDownloadCallback bdpDownloadCallback2 = this.LIZLLL;
            if (bdpDownloadCallback2 != null) {
                bdpDownloadCallback2.onFinish(this.LIZ, this.LIZJ, bdpDownloadResponse);
            }
        } else if (this.LJ.get() == 4 && (bdpDownloadCallback = this.LIZLLL) != null) {
            bdpDownloadCallback.onCancel(this.LIZ, this.LIZJ);
        }
        BdpNetworkEventHelper.INSTANCE.mpDownloadMonitor(this.LIZJ, bdpDownloadResponse, this.LJ.get());
        return bdpDownloadResponse;
    }

    public C1C46(int i, Context context, BdpDownloadRequest downloadRequest, BdpDownloadCallback bdpDownloadCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(downloadRequest, "downloadRequest");
        this.LIZ = i;
        this.LIZIZ = context;
        this.LIZJ = downloadRequest;
        this.LIZLLL = bdpDownloadCallback;
        this.LJ = new AtomicInteger(1);
    }

    public final void LJ(final BdpDownloadCallback bdpDownloadCallback, final int i, final long j, final long j2) {
        long progressInterval;
        if (j == j2) {
            BdpPool.postIOQuickly(new Runnable() { // from class: X.1C48
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    bdpDownloadCallback.onProgress(i, j, j2);
                }
            });
            return;
        }
        if (this.LJ.get() != 2) {
            return;
        }
        if (this.LIZJ.getProgressInterval() > 0) {
            progressInterval = this.LIZJ.getProgressInterval();
        } else {
            progressInterval = 100;
        }
        if (System.currentTimeMillis() - this.LJI < progressInterval) {
            return;
        }
        this.LJI = System.currentTimeMillis();
        BdpPool.postIOQuickly(new Runnable() { // from class: X.1C47
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.LJ.get() == 2) {
                    bdpDownloadCallback.onProgress(i, j, j2);
                }
            }
        });
    }

    public final BdpDownloadResponse LIZJ(int i, String str, BdpNetResponse bdpNetResponse, Throwable th) {
        BdpNetHeaders empty;
        String strContentType;
        long jContentLength;
        BdpNetworkMetric bdpNetworkMetric;
        BdpDownloadCallback bdpDownloadCallback;
        Throwable exc = th;
        BdpLogger.i("BdpDownloadTask", "failed", Integer.valueOf(i), str, bdpNetResponse, exc, this.LJ);
        if (bdpNetResponse == null || (empty = bdpNetResponse.getHeaders()) == null) {
            empty = BdpNetHeaders.Companion.getEmpty();
        }
        if (bdpNetResponse == null || (strContentType = bdpNetResponse.contentType()) == null) {
            strContentType = "";
        }
        if (bdpNetResponse != null) {
            jContentLength = bdpNetResponse.contentLength();
        } else {
            jContentLength = 0;
        }
        if (exc == null && (bdpNetResponse == null || (exc = bdpNetResponse.getThrowable()) == null)) {
            exc = new Exception(str);
        }
        BdpRequestType requestLibType = this.LIZJ.getRequestLibType();
        if (bdpNetResponse == null || (bdpNetworkMetric = bdpNetResponse.getMetric()) == null) {
            bdpNetworkMetric = new BdpNetworkMetric();
        }
        BdpDownloadResponse bdpDownloadResponse = new BdpDownloadResponse(i, str, null, empty, strContentType, jContentLength, exc, requestLibType, bdpNetworkMetric);
        if (this.LJ.compareAndSet(2, 3)) {
            BdpDownloadCallback bdpDownloadCallback2 = this.LIZLLL;
            if (bdpDownloadCallback2 != null) {
                bdpDownloadCallback2.onFinish(this.LIZ, this.LIZJ, bdpDownloadResponse);
            }
        } else if (this.LJ.get() == 4 && (bdpDownloadCallback = this.LIZLLL) != null) {
            bdpDownloadCallback.onCancel(this.LIZ, this.LIZJ);
        }
        BdpNetworkEventHelper.INSTANCE.mpDownloadMonitor(this.LIZJ, bdpDownloadResponse, this.LJ.get());
        return bdpDownloadResponse;
    }
}
