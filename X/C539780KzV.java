package X;

import Y.AConsumerS99S0100000_12;
import Y.AOSubscribeS30S1300000_12;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback;
import com.ss.android.ugc.aweme.sticker.channel.download.FileUrlModel;
import com.ss.android.ugc.aweme.sticker.channel.download.IFileDownloader;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0KzV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C539780KzV implements IFileDownloader {
    public final File LIZ;
    public final InterfaceC539760KzT LIZIZ;

    public final File LIZ(String str) {
        boolean z;
        boolean z2;
        try {
            String path = Uri.parse(str).getPath();
            if (path == null) {
                return null;
            }
            boolean z3 = false;
            int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) path, "/", 0, false, 6, (Object) null);
            String strSubstring = path.substring(iLastIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = path.substring(0, iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            if (strSubstring.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                int iLastIndexOf$default2 = StringsKt__StringsKt.lastIndexOf$default((CharSequence) strSubstring2, "/", 0, false, 6, (Object) null);
                if (iLastIndexOf$default2 >= 0 && iLastIndexOf$default2 < strSubstring2.length()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    strSubstring = path.substring(iLastIndexOf$default2 + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
                if (strSubstring.length() == 0) {
                    z3 = true;
                }
                if (z3) {
                    strSubstring = "effect";
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ.getAbsolutePath());
            sb.append(strSubstring2);
            File file = new File(StringBuilderCache.release(sb));
            if (!file.exists()) {
                file.mkdirs();
            }
            return new File(file, strSubstring);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.cha1.do.fil18", "des12fi", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIIZZ(C418520GMl.LIZIZ, "FileDownloader", e);
            return null;
        }
    }

    public C539780KzV(File cacheDir, C539820KzZ netWorker) {
        Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
        Intrinsics.checkNotNullParameter(netWorker, "netWorker");
        this.LIZ = cacheDir;
        this.LIZIZ = netWorker;
    }

    public static void LIZIZ(String str, Bundle bundle, DownloadCallback downloadCallback) {
        try {
            String strSubstringBefore$default = StringsKt__StringsKt.substringBefore$default(str, ".zip", (String) null, 2, (Object) null);
            String strLIZ = C2315281FdD.LIZ(strSubstringBefore$default);
            C2315281FdD.LJ(strLIZ);
            Intrinsics.checkNotNull(strLIZ);
            C2315281FdD.LJIIJJI(str, strLIZ);
            C2315281FdD.LJIIIZ(strLIZ, strSubstringBefore$default, true);
            if (downloadCallback != null) {
                downloadCallback.onSuccess(strSubstringBefore$default, bundle);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.cha1.do.fil18", "exe1unz", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIIZZ(C418520GMl.LIZIZ, "FileDownloader", e);
            if (downloadCallback != null) {
                downloadCallback.onFailed(e, bundle);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x006a A[SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.sticker.channel.download.IFileDownloader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void download(final com.ss.android.ugc.aweme.sticker.channel.download.FileUrlModel r19, android.os.Bundle r20, final com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C539780KzV.download(com.ss.android.ugc.aweme.sticker.channel.download.FileUrlModel, android.os.Bundle, com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback):void");
    }

    @Override // com.ss.android.ugc.aweme.sticker.channel.download.IFileDownloader
    public final void downloadAsync(final FileUrlModel fileModel, Bundle bundle, final DownloadCallback downloadCallback) {
        String string;
        File fileLIZ;
        String absolutePath;
        Intrinsics.checkNotNullParameter(fileModel, "fileModel");
        List<String> urlList = fileModel.getUrlList();
        if (urlList != null && !urlList.isEmpty()) {
            String str = fileModel.getUrlList().get(0);
            if (str != null && (fileLIZ = LIZ(str)) != null && fileLIZ.exists() && (absolutePath = fileLIZ.getAbsolutePath()) != null) {
                if (downloadCallback != null) {
                    downloadCallback.onSuccess(absolutePath, bundle);
                    return;
                }
                return;
            }
            DownloadCallback downloadCallback2 = new DownloadCallback() { // from class: X.0KzX
                @Override // com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback
                public final void onProgress(int i) {
                    DownloadCallback downloadCallback3 = downloadCallback;
                    if (downloadCallback3 != null) {
                        downloadCallback3.onProgress(i);
                    }
                }

                @Override // com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback
                public final void onFailed(Throwable throwable, Bundle bundle2) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    DownloadCallback downloadCallback3 = downloadCallback;
                    if (downloadCallback3 != null) {
                        downloadCallback3.onFailed(throwable, bundle2);
                    }
                }

                @Override // com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback
                public final void onSuccess(String filePath, Bundle bundle2) {
                    Intrinsics.checkNotNullParameter(filePath, "filePath");
                    if (fileModel.getNeedUpZip() == 1) {
                        C539780KzV c539780KzV = this;
                        DownloadCallback downloadCallback3 = downloadCallback;
                        c539780KzV.getClass();
                        C539780KzV.LIZIZ(filePath, bundle2, downloadCallback3);
                        return;
                    }
                    DownloadCallback downloadCallback4 = downloadCallback;
                    if (downloadCallback4 == null) {
                        return;
                    }
                    downloadCallback4.onSuccess(filePath, bundle2);
                }
            };
            List<String> urlList2 = fileModel.getUrlList();
            int size = urlList2.size();
            for (int i = 0; i < size; i++) {
                String str2 = urlList2.get(i);
                File fileLIZ2 = LIZ(str2);
                if (fileLIZ2 == null) {
                    downloadCallback2.onFailed(new RuntimeException("create dest file failed"), bundle);
                } else {
                    if (bundle != null) {
                        string = bundle.getString("download_scene");
                    } else {
                        string = null;
                    }
                    if (Intrinsics.areEqual(string, "user_info")) {
                        Observable observableCreate = Observable.create(new AOSubscribeS30S1300000_12(str2, bundle, this, fileLIZ2, 2));
                        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                        observableCreate.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS235S0300000_12(downloadCallback2, bundle, fileLIZ2, 82), 99), new AConsumerS99S0100000_12((Function1) new ALambdaS485S0200000_12(downloadCallback2, bundle, 313), 99));
                    } else {
                        Observable observableCreate2 = Observable.create(new AOSubscribeS30S1300000_12(str2, bundle, this, fileLIZ2, 2));
                        Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
                        observableCreate2.observeOn(Schedulers.io()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS235S0300000_12(downloadCallback2, bundle, fileLIZ2, 83), 99), new AConsumerS99S0100000_12((Function1) new ALambdaS485S0200000_12(downloadCallback2, bundle, 314), 99));
                    }
                }
            }
            return;
        }
        C1G59.LIZLLL(C418520GMl.LIZIZ, "FileDownloader", "fileModel.urlList isNullOrEmpty");
    }
}
