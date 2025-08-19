package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.ugc.android.davinciresource.jni.CKDownloadCallback;
import com.ss.ugc.android.davinciresource.jni.CKDownloadInfo;
import com.ss.ugc.android.davinciresource.jni.CKLogger;
import java.io.File;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1Fia, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2318611Fia implements IDownloadListener {
    public final String a;
    public final String b;
    public final CKDownloadInfo c;
    public final CKDownloadCallback d;
    public final Function0<Integer> e;

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstStart(DownloadInfo downloadInfo) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstSuccess(DownloadInfo downloadInfo) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPrepare(DownloadInfo downloadInfo) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onPause(DownloadInfo downloadInfo) {
        LIZ(downloadInfo, "Paused");
        CKDownloadCallback cKDownloadCallback = this.d;
        if (cKDownloadCallback != null) {
            cKDownloadCallback.onPaused(this.c);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onProgress(DownloadInfo downloadInfo) {
        CKDownloadCallback cKDownloadCallback = this.d;
        if (cKDownloadCallback != null) {
            cKDownloadCallback.onProgress(this.c, (float) ((downloadInfo.getDownloadProcess() * 1.0d) / downloadInfo.getTotalBytes()));
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onStart(DownloadInfo downloadInfo) {
        LIZ(downloadInfo, "Started");
        this.c.setFileSize(downloadInfo.getTotalBytes());
        CKDownloadCallback cKDownloadCallback = this.d;
        if (cKDownloadCallback != null) {
            cKDownloadCallback.onStart(this.c);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onCanceled(DownloadInfo downloadInfo) {
        LIZ(downloadInfo, "Canceled");
        CKDownloadCallback cKDownloadCallback = this.d;
        if (cKDownloadCallback != null) {
            cKDownloadCallback.onCanceled(this.c);
        }
        C2314381Fbl.LIZ(-1006, "download task is canceled", this.c, downloadInfo, this.e.invoke().intValue());
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onSuccessed(DownloadInfo downloadInfo) {
        LIZ(downloadInfo, "Finished");
        CKDownloadCallback cKDownloadCallback = this.d;
        if (cKDownloadCallback != null) {
            cKDownloadCallback.onFinish(this.c);
        }
        C2314381Fbl.LIZ(0, "", this.c, downloadInfo, this.e.invoke().intValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onFailed(com.ss.android.socialbase.downloader.model.DownloadInfo r5, com.ss.android.socialbase.downloader.exception.BaseException r6) {
        /*
            r4 = this;
            java.lang.String r0 = "Failed"
            r4.LIZ(r5, r0)
            if (r6 == 0) goto L2c
            int r3 = r6.getErrorCode()
            java.lang.String r2 = r6.getErrorMessage()
            if (r2 == 0) goto L2d
        L11:
            com.ss.ugc.android.davinciresource.jni.CKDownloadCallback r1 = r4.d
            if (r1 == 0) goto L1a
            com.ss.ugc.android.davinciresource.jni.CKDownloadInfo r0 = r4.c
            r1.onFail(r0, r3, r2)
        L1a:
            com.ss.ugc.android.davinciresource.jni.CKDownloadInfo r1 = r4.c
            kotlin.jvm.functions.Function0<java.lang.Integer> r0 = r4.e
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            X.C2314381Fbl.LIZ(r3, r2, r1, r5, r0)
            return
        L2c:
            r3 = -1
        L2d:
            java.lang.String r2 = "unknown error"
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2318611Fia.onFailed(com.ss.android.socialbase.downloader.model.DownloadInfo, com.ss.android.socialbase.downloader.exception.BaseException):void");
    }

    public final void LIZ(DownloadInfo downloadInfo, String str) {
        boolean z;
        String str2 = this.a;
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            CKLogger cKLoggerObtain = CKLogger.obtain();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Downloader][");
            sb.append(str);
            sb.append("][EffectId: ");
            sb.append(this.a);
            sb.append("][Path: ");
            sb.append(downloadInfo.getSavePath());
            sb.append(File.separator);
            sb.append(downloadInfo.getName());
            sb.append("][Url: ");
            sb.append(downloadInfo.getUrl());
            sb.append(']');
            cKLoggerObtain.d(StringBuilderCache.release(sb));
            return;
        }
        String str3 = this.b;
        if (str3 == null || str3.length() == 0) {
            return;
        }
        CKLogger cKLoggerObtain2 = CKLogger.obtain();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[Downloader][");
        sb2.append(str);
        sb2.append("][ModelName: ");
        sb2.append(this.b);
        sb2.append("][Path: ");
        sb2.append(downloadInfo.getSavePath());
        sb2.append(File.separator);
        sb2.append(downloadInfo.getName());
        sb2.append("][Url: ");
        sb2.append(downloadInfo.getUrl());
        sb2.append(']');
        cKLoggerObtain2.d(StringBuilderCache.release(sb2));
    }

    public C2318611Fia(CKDownloadInfo cKDownloadInfo, CKDownloadCallback cKDownloadCallback, Function0<Integer> function0) {
        this.c = cKDownloadInfo;
        this.d = cKDownloadCallback;
        this.e = function0;
        this.a = (String) cKDownloadInfo.getExtraMap().get("effect_id");
        this.b = (String) cKDownloadInfo.getExtraMap().get("model_name");
    }
}
