package Y;

import O.O;
import X.AbstractC427570Giu;
import X.C1423610n2a;
import X.C538250Kx2;
import X.C540660L2f;
import X.C542750LAg;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import bytedance.io.BdMediaFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.bytedance.timon.permission.storage.callback.TimonMediaCallback;
import com.bytedance.timon.permission.storage.constant.ResultCode;
import com.bytedance.timon.permission.storage.constant.TimonMediaType;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.feed.share.DownloadImageAndMusicHelper;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class AOSubscribeS24S2100000_12 implements ObservableOnSubscribe {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<String> observableEmitter) throws Throwable {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
            case 3:
                subscribe$3(this, observableEmitter);
                break;
            case 4:
                subscribe$4(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS24S2100000_12 aOSubscribeS24S2100000_12, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        DownloadTask downloadTaskWith = BaseDownloader.with(AppContextManager.INSTANCE.getApplicationContext());
        downloadTaskWith.url(aOSubscribeS24S2100000_12.s0);
        downloadTaskWith.savePath(((DownloadImageAndMusicHelper) aOSubscribeS24S2100000_12.l2).LIZJ);
        downloadTaskWith.name(aOSubscribeS24S2100000_12.s1);
        downloadTaskWith.monitorScene("image_music_resource_1");
        downloadTaskWith.force(true);
        downloadTaskWith.mainThreadListener(new AbstractC427570Giu() { // from class: X.0Git
            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                C20726415wp c20726415wp = C20726415wp.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[download] onSuccessed ");
                sb.append(downloadInfo);
                ToolsLogUtil.i(c20726415wp, StringBuilderCache.release(sb));
                if (downloadInfo == null) {
                    it.onNext("");
                    it.onComplete();
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(downloadInfo.getSavePath());
                sb2.append(File.separator);
                sb2.append(downloadInfo.getName());
                String strRelease = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[download] onSuccessed filePath = ");
                sb3.append(strRelease);
                ToolsLogUtil.i(c20726415wp, StringBuilderCache.release(sb3));
                it.onNext(strRelease);
                it.onComplete();
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                Unit unit;
                C20726415wp c20726415wp = C20726415wp.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[download] onFailed ");
                if (baseException != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(baseException);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                sb.append(unit);
                ToolsLogUtil.i(c20726415wp, StringBuilderCache.release(sb));
                it.onNext("");
                it.onComplete();
            }
        });
        downloadTaskWith.download();
    }

    public static final void subscribe$1(AOSubscribeS24S2100000_12 aOSubscribeS24S2100000_12, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Bitmap bitmapLIZ = C540660L2f.LIZ(aOSubscribeS24S2100000_12.s0, (int[]) aOSubscribeS24S2100000_12.l2);
        File fileLJ = C542750LAg.LJ(bitmapLIZ, aOSubscribeS24S2100000_12.s1, Bitmap.CompressFormat.PNG);
        if (fileLJ != null) {
            emitter.onNext(new Triple(fileLJ.getAbsolutePath(), Integer.valueOf(bitmapLIZ.getWidth()), Integer.valueOf(bitmapLIZ.getHeight())));
        } else {
            emitter.tryOnError(new IllegalStateException("Compress Error"));
        }
    }

    public static final void subscribe$2(AOSubscribeS24S2100000_12 aOSubscribeS24S2100000_12, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        try {
            C538250Kx2 c538250Kx2 = new C538250Kx2(TimonMediaType.IMAGE);
            c538250Kx2.LIZLLL = new File(aOSubscribeS24S2100000_12.s0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(new SimpleDateFormat("yyyyMMdd_HHmmssSS", Locale.US).format(new Date()));
            sb.append(".png");
            c538250Kx2.LIZIZ = StringBuilderCache.release(sb);
            TimonMedia.insertAlbum((FragmentActivity) aOSubscribeS24S2100000_12.l2, c538250Kx2, new TimonMedia.ExtraInfo(aOSubscribeS24S2100000_12.s1, true, true, null, false), new TimonMediaCallback<Uri>() { // from class: X.0KvY
                @Override // com.bytedance.timon.permission.storage.callback.TimonMediaCallback
                public final void LIZ(int i, Uri uri, String str) {
                    String str2;
                    if (i == ResultCode.RESULT_OK.getValue() && uri != null) {
                        emitter.onNext(uri);
                        emitter.onComplete();
                        return;
                    }
                    if (str == null) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    RuntimeException runtimeException = new RuntimeException(str2);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("save image to gallery fail. exception: ");
                    sb2.append(str);
                    PandaLog.LIZIZ("ProfileImageUtils", StringBuilderCache.release(sb2));
                    emitter.onError(runtimeException);
                    emitter.onComplete();
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.ProfileImageUtils$saveImageToGalleryOpt$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("save image to gallery fail. exception: ");
            sb2.append(e.getMessage());
            PandaLog.LIZIZ("ProfileImageUtils", StringBuilderCache.release(sb2));
            emitter.onError(e);
            emitter.onComplete();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.FileInputStream] */
    public static final void subscribe$3(AOSubscribeS24S2100000_12 aOSubscribeS24S2100000_12, ObservableEmitter observableEmitter) {
        ?? r2;
        Context context = (Context) aOSubscribeS24S2100000_12.l2;
        String str = aOSubscribeS24S2100000_12.s0;
        String str2 = aOSubscribeS24S2100000_12.s1;
        new StringBuilder();
        Uri uriCreateImageUri = BdMediaFileSystem.createImageUri(context, O.C(DigestUtils.md5Hex(str), ".png"));
        OutputStream outputStream = null;
        try {
            OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uriCreateImageUri);
            try {
                ?? fileInputStream = new FileInputStream(str2);
                while (true) {
                    try {
                        int i = fileInputStream.read();
                        if (i == -1) {
                            break;
                        }
                        Intrinsics.checkNotNull(outputStreamOpenOutputStream);
                        outputStreamOpenOutputStream.write(i);
                    } catch (Throwable th) {
                        th = th;
                        outputStream = fileInputStream;
                        r2 = outputStream;
                        outputStream = outputStreamOpenOutputStream;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.a.ann.car.web.ba.web12", "innsaim", "java/lang/Throwable", ProfileManager.VERSION);
                            C1423610n2a.LIZIZ(context);
                            if (outputStream != null) {
                                try {
                                    outputStream.close();
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.b.a.ann.car.web.ba.web12", "innsaim", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                            if (r2 != 0) {
                                try {
                                    r2.close();
                                    return;
                                } catch (Throwable th3) {
                                    CatcherTrace.reportThrowable(th3, "c.b.a.ann.car.web.ba.web12", "innsaim", "java/lang/Throwable", ProfileManager.VERSION);
                                    return;
                                }
                            }
                            return;
                        } catch (Throwable th4) {
                            if (outputStream != null) {
                                try {
                                    outputStream.close();
                                } catch (Throwable th5) {
                                    CatcherTrace.reportThrowable(th5, "c.b.a.ann.car.web.ba.web12", "innsaim", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                            if (r2 != 0) {
                                try {
                                    r2.close();
                                    throw th4;
                                } catch (Throwable th6) {
                                    CatcherTrace.reportThrowable(th6, "c.b.a.ann.car.web.ba.web12", "innsaim", "java/lang/Throwable", ProfileManager.VERSION);
                                    throw th4;
                                }
                            }
                            throw th4;
                        }
                    }
                }
                if (outputStreamOpenOutputStream != null) {
                    try {
                        outputStreamOpenOutputStream.close();
                    } catch (Throwable th7) {
                        CatcherTrace.reportThrowable(th7, "c.b.a.ann.car.web.ba.web12", "innsaim", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                try {
                    fileInputStream.close();
                } catch (Throwable th8) {
                    CatcherTrace.reportThrowable(th8, "c.b.a.ann.car.web.ba.web12", "innsaim", "java/lang/Throwable", ProfileManager.VERSION);
                }
                Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                intent.setData(uriCreateImageUri);
                context.sendBroadcast(intent);
                File file = new File(str2);
                if (file.exists() && file.isFile()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            } catch (Throwable th9) {
                th = th9;
            }
        } catch (Throwable th10) {
            th = th10;
            r2 = 0;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|2|(4:62|3|70|4)|(6:73|5|(2:6|(1:8)(1:75))|9|64|10)|66|39|40|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0082, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0083, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.a.li.ch.bac3.liv32", "lam11saalbtas1", "java/io/IOException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x007e A[EXC_TOP_SPLITTER, PHI: r6 r7
      0x007e: PHI (r6v8 ??) = (r6v6 ??), (r6v9 ??), (r6v9 ??) binds: [B:38:0x007c, B:12:0x004a, B:10:0x0045] A[DONT_GENERATE, DONT_INLINE]
      0x007e: PHI (r7v5 ??) = (r7v3 ??), (r7v8 ??), (r7v8 ??) binds: [B:38:0x007c, B:12:0x004a, B:10:0x0045] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.io.FileInputStream, java.io.InputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void subscribe$4(Y.AOSubscribeS24S2100000_12 r9, io.reactivex.ObservableEmitter r10) throws java.lang.Throwable {
        /*
            java.lang.Object r6 = r9.l2
            android.content.Context r6 = (android.content.Context) r6
            java.lang.String r0 = r9.s0
            java.lang.String r9 = r9.s1
            java.lang.String r5 = "java/io/IOException"
            java.lang.String r4 = "1"
            java.lang.String r3 = "lam11saalbtas1"
            java.lang.String r2 = "c.b.a.li.ch.bac3.liv32"
            r7 = 0
            android.content.ContentResolver r1 = r6.getContentResolver()     // Catch: java.lang.SecurityException -> L61 java.lang.NullPointerException -> L63 java.io.IOException -> L65 java.lang.Throwable -> La6
            android.net.Uri r0 = bytedance.io.BdMediaFileSystem.LIZJ(r6, r0)     // Catch: java.lang.SecurityException -> L61 java.lang.NullPointerException -> L63 java.io.IOException -> L65 java.lang.Throwable -> La6
            java.io.OutputStream r6 = r1.openOutputStream(r0)     // Catch: java.lang.SecurityException -> L61 java.lang.NullPointerException -> L63 java.io.IOException -> L65 java.lang.Throwable -> La6
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch: java.io.IOException -> L5b java.lang.SecurityException -> L5d java.lang.NullPointerException -> L5f java.lang.Throwable -> L8a
            java.io.File r0 = new java.io.File     // Catch: java.io.IOException -> L5b java.lang.SecurityException -> L5d java.lang.NullPointerException -> L5f java.lang.Throwable -> L8a
            r0.<init>(r9)     // Catch: java.io.IOException -> L5b java.lang.SecurityException -> L5d java.lang.NullPointerException -> L5f java.lang.Throwable -> L8a
            r8.<init>(r0)     // Catch: java.io.IOException -> L5b java.lang.SecurityException -> L5d java.lang.NullPointerException -> L5f java.lang.Throwable -> L8a
            r0 = 4096(0x1000, float:5.74E-42)
            byte[] r7 = new byte[r0]     // Catch: java.lang.Throwable -> L51 java.lang.SecurityException -> L54 java.lang.NullPointerException -> L56 java.io.IOException -> L58
        L2b:
            int r1 = r8.read(r7)     // Catch: java.lang.Throwable -> L51 java.lang.SecurityException -> L54 java.lang.NullPointerException -> L56 java.io.IOException -> L58
            if (r1 <= 0) goto L36
            r0 = 0
            r6.write(r7, r0, r1)     // Catch: java.lang.Throwable -> L51 java.lang.SecurityException -> L54 java.lang.NullPointerException -> L56 java.io.IOException -> L58
            goto L2b
        L36:
            r6.flush()     // Catch: java.lang.Throwable -> L51 java.lang.SecurityException -> L54 java.lang.NullPointerException -> L56 java.io.IOException -> L58
            r0 = 100
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L51 java.lang.SecurityException -> L54 java.lang.NullPointerException -> L56 java.io.IOException -> L58
            r10.onNext(r0)     // Catch: java.lang.Throwable -> L51 java.lang.SecurityException -> L54 java.lang.NullPointerException -> L56 java.io.IOException -> L58
            r10.onComplete()     // Catch: java.lang.Throwable -> L51 java.lang.SecurityException -> L54 java.lang.NullPointerException -> L56 java.io.IOException -> L58
            r8.close()     // Catch: java.io.IOException -> L49
            goto L7e
        L49:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            goto L7e
        L51:
            r1 = move-exception
            r7 = r8
            goto L8d
        L54:
            r1 = move-exception
            goto L59
        L56:
            r1 = move-exception
            goto L59
        L58:
            r1 = move-exception
        L59:
            r7 = r8
            goto L67
        L5b:
            r1 = move-exception
            goto L67
        L5d:
            r1 = move-exception
            goto L67
        L5f:
            r1 = move-exception
            goto L67
        L61:
            r1 = move-exception
            goto L66
        L63:
            r1 = move-exception
            goto L66
        L65:
            r1 = move-exception
        L66:
            r6 = r7
        L67:
            java.lang.String r0 = "java/lang/NullPointerException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)     // Catch: java.lang.Throwable -> L8a
            r10.onError(r1)     // Catch: java.lang.Throwable -> L8a
            if (r7 == 0) goto L7c
            r7.close()     // Catch: java.io.IOException -> L75
            goto L7c
        L75:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L7c:
            if (r6 == 0) goto L89
        L7e:
            r6.close()     // Catch: java.io.IOException -> L82
            return
        L82:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L89:
            return
        L8a:
            r1 = move-exception
            if (r7 == 0) goto L98
        L8d:
            r7.close()     // Catch: java.io.IOException -> L91
            goto L98
        L91:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L98:
            if (r6 == 0) goto La7
            r6.close()     // Catch: java.io.IOException -> L9e
            throw r1
        L9e:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            throw r1
        La6:
            r1 = move-exception
        La7:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AOSubscribeS24S2100000_12.subscribe$4(Y.AOSubscribeS24S2100000_12, io.reactivex.ObservableEmitter):void");
    }

    public AOSubscribeS24S2100000_12(String str, Object obj, String str2, int i) {
        this.$t = i;
        this.s0 = str;
        this.l2 = obj;
        this.s1 = str2;
    }

    public AOSubscribeS24S2100000_12(Context context, String str, String str2, int i) {
        this.$t = i;
        if (3 - i != 0) {
            this.l2 = context;
            this.s0 = str;
            this.s1 = str2;
        } else {
            this.l2 = context;
            this.s0 = str;
            this.s1 = str2;
        }
    }
}
