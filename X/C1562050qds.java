package X;

import android.app.Application;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.hybrid.resource.config.TaskConfig;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import java.io.File;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0qds, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562050qds implements InterfaceC1562310qeI {
    /* JADX WARN: Removed duplicated region for block: B:31:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0105  */
    @Override // X.InterfaceC1562310qeI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r22, boolean r23, com.bytedance.lynx.hybrid.resource.config.TaskConfig r24, X.C1562760qf1 r25) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1562050qds.LIZ(java.lang.String, boolean, com.bytedance.lynx.hybrid.resource.config.TaskConfig, X.0qf1):void");
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [T, java.lang.Object, java.lang.String] */
    public final void LIZIZ(final Application application, final String str, final TaskConfig taskConfig, final String str2, final String str3, final boolean z, final File file, final int i, final InterfaceC1562120qdz interfaceC1562120qdz) {
        C1562040qdr c1562040qdr;
        String string;
        boolean zAreEqual;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        if (taskConfig instanceof C1562040qdr) {
            c1562040qdr = (C1562040qdr) taskConfig;
        } else {
            c1562040qdr = null;
        }
        if (c1562040qdr != null && c1562040qdr.LJIJJ == 1) {
            Uri sourceUri = Uri.parse(str);
            if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) c1562040qdr.LJIJI.get(i), false, 2, (Object) null)) {
                Uri.Builder builder = new Uri.Builder();
                Intrinsics.checkExpressionValueIsNotNull(sourceUri, "sourceUri");
                string = builder.scheme(sourceUri.getScheme()).authority(c1562040qdr.LJIJI.get(i)).query(sourceUri.getQuery()).path(sourceUri.getPath()).toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "targetUri.toString()");
            } else {
                string = str;
            }
            if (i + 1 < c1562040qdr.LJIJI.size()) {
                Uri.Builder builder2 = new Uri.Builder();
                Intrinsics.checkExpressionValueIsNotNull(sourceUri, "sourceUri");
                ?? string2 = builder2.scheme(sourceUri.getScheme()).authority(c1562040qdr.LJIJI.get(i)).query(sourceUri.getQuery()).path(sourceUri.getPath()).toString();
                Intrinsics.checkExpressionValueIsNotNull(string2, "Uri.Builder().scheme(sou…ourceUri.path).toString()");
                objectRef.element = string2;
            }
        } else {
            string = str;
        }
        AbsDownloadListener absDownloadListener = new AbsDownloadListener(application, z, file, objectRef, str, taskConfig, str2, str3, i, interfaceC1562120qdz) { // from class: X.0qdt
            public final WeakReference<InterfaceC1562120qdz> a;
            public final WeakReference<InterfaceC1562120qdz> b;
            public final /* synthetic */ Application d;
            public final /* synthetic */ boolean e;
            public final /* synthetic */ File f;
            public final /* synthetic */ Ref.ObjectRef g;
            public final /* synthetic */ String h;
            public final /* synthetic */ TaskConfig i;
            public final /* synthetic */ String j;
            public final /* synthetic */ String k;
            public final /* synthetic */ int l;

            /* renamed from: m, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1562120qdz f3433m;

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                InterfaceC1562120qdz interfaceC1562120qdz2;
                InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download success，");
                sb.append(downloadInfo.getUrl());
                C595820NIj.LIZ(LogLevel.D, StringBuilderCache.release(sb), "res-DownloaderDepend");
                Downloader.getInstance(this.d).removeMainThreadListener(downloadInfo.getId(), this);
                if (!this.e && (interfaceC1562120qdz2 = this.a.get()) != null) {
                    String absolutePath = this.f.getAbsolutePath();
                    Intrinsics.checkExpressionValueIsNotNull(absolutePath, "destination.absolutePath");
                    interfaceC1562120qdz2.LIZ(new C1562240qeB(absolutePath, downloadInfo.isSuccessByCache()));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                InterfaceC1562120qdz interfaceC1562120qdz2;
                InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download failed,errorCode:");
                sb.append(baseException.getErrorCode());
                sb.append(";errorMsg:");
                sb.append(baseException.getErrorMessage());
                C595820NIj.LIZ(LogLevel.D, StringBuilderCache.release(sb), "res-DownloaderDepend");
                Downloader.getInstance(this.d).removeMainThreadListener(downloadInfo.getId(), this);
                if (((String) this.g.element).length() > 0) {
                    this.c.LIZIZ(this.d, this.h, this.i, this.j, this.k, this.e, this.f, this.l + 1, this.f3433m);
                    return;
                }
                if (this.e || (interfaceC1562120qdz2 = this.b.get()) == null) {
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Download Failed:reason ");
                sb2.append(baseException.getErrorCode());
                interfaceC1562120qdz2.onFailed(StringBuilderCache.release(sb2));
            }

            {
                this.f3433m = interfaceC1562120qdz;
                this.a = new WeakReference<>(interfaceC1562120qdz);
                this.b = new WeakReference<>(interfaceC1562120qdz);
            }
        };
        String queryParameter = Uri.parse(string).getQueryParameter("cdn_negotiate");
        if (C1562170qe4.LIZLLL(queryParameter)) {
            zAreEqual = Intrinsics.areEqual(queryParameter, ProfileManager.VERSION);
        } else {
            zAreEqual = taskConfig.LJIILJJIL;
        }
        DownloadTask downloadTaskWith = BaseDownloader.with(application);
        downloadTaskWith.url(string);
        downloadTaskWith.name(str3);
        downloadTaskWith.savePath(str2);
        downloadTaskWith.addListenerToSameTask(true);
        downloadTaskWith.deleteCacheIfCheckFailed(true);
        downloadTaskWith.retryCount(taskConfig.LIZIZ);
        downloadTaskWith.autoSetHashCodeForSameTask(true);
        downloadTaskWith.ttnetProtectTimeout(20000L);
        downloadTaskWith.expiredRedownload(zAreEqual);
        downloadTaskWith.setCacheLifeTimeMax(1209600L);
        downloadTaskWith.monitorScene("HybridKit");
        downloadTaskWith.mainThreadListener(absDownloadListener);
        downloadTaskWith.download();
    }
}
