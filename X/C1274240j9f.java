package X;

import com.bytedance.sweep.fileupload.GenUploadInfoRes;
import com.ss.bduploader.BDObjectUploader;
import io.reactivex.ObservableEmitter;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;

/* renamed from: X.0j9f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1274240j9f {
    public static final C1274240j9f LIZ = new C1274240j9f();
    public static boolean LIZIZ;
    public static InterfaceC1263430isE LIZJ;

    public static BDObjectUploader LIZ(GenUploadInfoRes genUploadInfoRes) {
        BDObjectUploader bDObjectUploader = new BDObjectUploader();
        bDObjectUploader.setSliceSize(5);
        bDObjectUploader.setSocketNum(5);
        bDObjectUploader.setFileRetryCount(2);
        bDObjectUploader.setSliceRetryCount(2);
        bDObjectUploader.setTopAccessKey(genUploadInfoRes.getAccessKey());
        bDObjectUploader.setTopSecretKey(genUploadInfoRes.getSecretKey());
        bDObjectUploader.setTopSessionToken(genUploadInfoRes.getSession());
        bDObjectUploader.setSpaceName(genUploadInfoRes.getSpaceName());
        bDObjectUploader.setEnableHttps(1);
        bDObjectUploader.setUploadDomain(genUploadInfoRes.getDomain());
        return bDObjectUploader;
    }

    public static void LIZIZ(boolean z, final String str, final int i, final String str2, final ObservableEmitter observableEmitter) {
        if (!z) {
            if (observableEmitter != null) {
                observableEmitter.onError(new Throwable("upload file error"));
                observableEmitter.onComplete();
                return;
            }
            return;
        }
        Single.just(1).observeOn(Schedulers.io()).subscribe(new Consumer() { // from class: X.0isH
            /* JADX WARN: Removed duplicated region for block: B:9:0x003f  */
            @Override // io.reactivex.functions.Consumer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void accept(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.String r5 = r1
                    int r4 = r2
                    java.lang.String r3 = r3
                    io.reactivex.ObservableEmitter r2 = r4
                    java.lang.String r0 = "$tosKey"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    java.lang.String r0 = "$extraJson"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                    com.bytedance.sweep.fileupload.RecordFileReq r1 = new com.bytedance.sweep.fileupload.RecordFileReq     // Catch: java.lang.Throwable -> L54
                    r1.<init>()     // Catch: java.lang.Throwable -> L54
                    r1.setProjectId(r5)     // Catch: java.lang.Throwable -> L54
                    r1.setType(r4)     // Catch: java.lang.Throwable -> L54
                    r1.setExtra(r3)     // Catch: java.lang.Throwable -> L54
                    r0 = 1
                    r1.setSendRig(r0)     // Catch: java.lang.Throwable -> L54
                    com.bytedance.sweep.fileupload.IFileApi$Companion r0 = com.bytedance.sweep.fileupload.IFileApi.LIZ     // Catch: java.lang.Throwable -> L54
                    r0.getClass()     // Catch: java.lang.Throwable -> L54
                    com.bytedance.sweep.fileupload.RecordFileRes r0 = com.bytedance.sweep.fileupload.IFileApi.Companion.LIZIZ(r1)     // Catch: java.lang.Throwable -> L54
                    if (r0 != 0) goto L32
                    if (r2 == 0) goto L3f
                    goto L41
                L32:
                    if (r2 == 0) goto L3f
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L54
                    r2.onNext(r0)     // Catch: java.lang.Throwable -> L54
                    r2.onComplete()     // Catch: java.lang.Throwable -> L54
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L54
                    goto L50
                L3f:
                    r0 = 0
                    goto L50
                L41:
                    java.lang.Throwable r1 = new java.lang.Throwable     // Catch: java.lang.Throwable -> L54
                    java.lang.String r0 = "reportFileUpload error"
                    r1.<init>(r0)     // Catch: java.lang.Throwable -> L54
                    r2.onError(r1)     // Catch: java.lang.Throwable -> L54
                    r2.onComplete()     // Catch: java.lang.Throwable -> L54
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L54
                L50:
                    kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L54
                    return
                L54:
                    r4 = move-exception
                    java.lang.String r3 = "c.b.sw.fileupload.FileUploader"
                    java.lang.String r2 = "reportUploadState$lambda-5"
                    java.lang.String r1 = "java/lang/Throwable"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
                    kotlin.Result.m1866constructorimpl(r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1263460isH.accept(java.lang.Object):void");
            }
        });
    }
}
