package X;

import android.text.TextUtils;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15yI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20735515yI extends AbsDownloadListener {
    public final AbstractC20734715yA a;
    public final InterfaceC20737315ya b;

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onCanceled(final DownloadInfo downloadInfo) {
        this.a.LJFF(new Runnable() { // from class: X.15yE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Integer numValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("downloader Canceled");
                DownloadInfo downloadInfo2 = downloadInfo;
                if (downloadInfo2 != null) {
                    numValueOf = Integer.valueOf(downloadInfo2.getId());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(' ');
                sb.append(downloadInfo);
                CrashlyticsWrapper.log(4, "DownLoadExecutor", StringBuilderCache.release(sb));
                C20735515yI c20735515yI = this;
                InterfaceC20737315ya interfaceC20737315ya = c20735515yI.b;
                if (interfaceC20737315ya != null) {
                    interfaceC20737315ya.LIZIZ(c20735515yI.a);
                }
            }
        });
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onProgress(final DownloadInfo downloadInfo) {
        this.a.LJFF(new Runnable() { // from class: X.15yM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Integer numValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("downloader Progress ");
                DownloadInfo downloadInfo2 = downloadInfo;
                if (downloadInfo2 != null) {
                    numValueOf = Integer.valueOf(downloadInfo2.getId());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(' ');
                sb.append(downloadInfo);
                StringBuilderCache.release(sb);
                InterfaceC20737315ya interfaceC20737315ya = this.b;
                if (interfaceC20737315ya != null) {
                    interfaceC20737315ya.LIZ();
                }
            }
        });
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onStart(final DownloadInfo downloadInfo) {
        this.a.LJFF(new Runnable() { // from class: X.0KCC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Integer numValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("downloader Start ");
                DownloadInfo downloadInfo2 = downloadInfo;
                if (downloadInfo2 != null) {
                    numValueOf = Integer.valueOf(downloadInfo2.getId());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(' ');
                sb.append(downloadInfo);
                StringBuilderCache.release(sb);
            }
        });
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onSuccessed(final DownloadInfo downloadInfo) {
        this.a.LJFF(new Runnable() { // from class: X.15y9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Integer numValueOf;
                DownloadInfo downloadInfo2 = downloadInfo;
                if (downloadInfo2 == null) {
                    return;
                }
                String targetFilePath = downloadInfo2.getTargetFilePath();
                if (TextUtils.isEmpty(targetFilePath)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("downloader failed because filepath is empty");
                    sb.append(targetFilePath);
                    sb.append(' ');
                    sb.append(downloadInfo);
                    CrashlyticsWrapper.log(6, "DownLoadExecutor", StringBuilderCache.release(sb));
                    C20735515yI c20735515yI = this;
                    InterfaceC20737315ya interfaceC20737315ya = c20735515yI.b;
                    if (interfaceC20737315ya != null) {
                        interfaceC20737315ya.LJ(1, c20735515yI.a);
                        return;
                    }
                    return;
                }
                if (!UGFileUtilsKt.checkFileExists(targetFilePath)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("downloader failed because file is null bd ");
                    sb2.append(targetFilePath);
                    sb2.append(' ');
                    sb2.append(downloadInfo);
                    CrashlyticsWrapper.log(5, "DownLoadExecutor", StringBuilderCache.release(sb2));
                }
                if (!new File(targetFilePath).exists()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("downloader failed because file is null ");
                    sb3.append(targetFilePath);
                    sb3.append(' ');
                    sb3.append(downloadInfo);
                    CrashlyticsWrapper.log(6, "DownLoadExecutor", StringBuilderCache.release(sb3));
                    C20735515yI c20735515yI2 = this;
                    InterfaceC20737315ya interfaceC20737315ya2 = c20735515yI2.b;
                    if (interfaceC20737315ya2 != null) {
                        interfaceC20737315ya2.LJ(1, c20735515yI2.a);
                        return;
                    }
                    return;
                }
                if (Intrinsics.areEqual(this.a.LJIIIIZZ.LIZIZ, C20737015yX.LIZ)) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("downloader Successed");
                    DownloadInfo downloadInfo3 = downloadInfo;
                    if (downloadInfo3 != null) {
                        numValueOf = Integer.valueOf(downloadInfo3.getId());
                    } else {
                        numValueOf = null;
                    }
                    sb4.append(numValueOf);
                    CrashlyticsWrapper.log(3, "DownLoadExecutor", StringBuilderCache.release(sb4));
                    AbstractC20734715yA abstractC20734715yA = this.a;
                    Intrinsics.checkNotNull(targetFilePath);
                    abstractC20734715yA.getClass();
                    Intrinsics.checkNotNullParameter(targetFilePath, "<set-?>");
                    abstractC20734715yA.LIZJ = targetFilePath;
                    C20735515yI c20735515yI3 = this;
                    InterfaceC20737315ya interfaceC20737315ya3 = c20735515yI3.b;
                    if (interfaceC20737315ya3 != null) {
                        interfaceC20737315ya3.LIZJ(c20735515yI3.a);
                        return;
                    }
                    return;
                }
                AbstractC20734715yA abstractC20734715yA2 = this.a;
                Intrinsics.checkNotNull(targetFilePath);
                abstractC20734715yA2.getClass();
                Intrinsics.checkNotNullParameter(targetFilePath, "<set-?>");
                abstractC20734715yA2.LIZJ = targetFilePath;
                C20735515yI c20735515yI4 = this;
                InterfaceC20737315ya interfaceC20737315ya4 = c20735515yI4.b;
                if (interfaceC20737315ya4 != null) {
                    interfaceC20737315ya4.LIZJ(c20735515yI4.a);
                }
            }
        });
    }

    public C20735515yI(AbstractC20734715yA task, C20736215yP c20736215yP) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.a = task;
        this.b = c20736215yP;
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFailed(final DownloadInfo downloadInfo, BaseException baseException) {
        this.a.LJFF(new Runnable() { // from class: X.15yG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Integer numValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("downloader Failed");
                DownloadInfo downloadInfo2 = downloadInfo;
                if (downloadInfo2 != null) {
                    numValueOf = Integer.valueOf(downloadInfo2.getId());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(' ');
                sb.append(downloadInfo);
                CrashlyticsWrapper.log(6, "DownLoadExecutor", StringBuilderCache.release(sb));
                C20735515yI c20735515yI = this;
                InterfaceC20737315ya interfaceC20737315ya = c20735515yI.b;
                if (interfaceC20737315ya != null) {
                    interfaceC20737315ya.LJ(1, c20735515yI.a);
                }
            }
        });
    }
}
