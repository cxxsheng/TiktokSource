package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sweep.fileupload.GenUploadInfoRes;
import com.bytedance.sweep.fileupload.IFileApi;
import com.ss.bduploader.BDObjectInfo;
import com.ss.bduploader.BDObjectUploader;
import com.ss.bduploader.BDObjectUploaderListener;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0isF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final /* synthetic */ class C1263440isF implements ObservableOnSubscribe {
    public final /* synthetic */ File LIZ;
    public final /* synthetic */ int LIZIZ;
    public final /* synthetic */ String LIZJ;

    public /* synthetic */ C1263440isF(File file, String str, int i) {
        this.LIZ = file;
        this.LIZIZ = i;
        this.LIZJ = str;
    }

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(final ObservableEmitter _observer) {
        final File file = this.LIZ;
        final int i = this.LIZIZ;
        final String extraJson = this.LIZJ;
        Intrinsics.checkNotNullParameter(file, "$file");
        Intrinsics.checkNotNullParameter(extraJson, "$extraJson");
        Intrinsics.checkNotNullParameter(_observer, "_observer");
        C1274240j9f.LIZ.getClass();
        InterfaceC1263430isE interfaceC1263430isE = C1274240j9f.LIZJ;
        if (interfaceC1263430isE != null && !interfaceC1263430isE.LIZIZ()) {
            _observer.onError(new Throwable("not wifi, skip upload"));
            _observer.onComplete();
        }
        Single.just(1).observeOn(Schedulers.io()).subscribe(new Consumer() { // from class: X.0isG
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                final File file2 = file;
                final int i2 = i;
                final String extraJson2 = extraJson;
                final ObservableEmitter observableEmitter = _observer;
                Intrinsics.checkNotNullParameter(file2, "$file");
                Intrinsics.checkNotNullParameter(extraJson2, "$extraJson");
                final C1274240j9f c1274240j9f = C1274240j9f.LIZ;
                try {
                    if (file2.exists() && !file2.isDirectory()) {
                        IFileApi.LIZ.getClass();
                        GenUploadInfoRes genUploadInfoResLIZ = IFileApi.Companion.LIZ(i2, extraJson2);
                        if (genUploadInfoResLIZ != null && genUploadInfoResLIZ.getCode() == 200) {
                            c1274240j9f.getClass();
                            final BDObjectUploader bDObjectUploaderLIZ = C1274240j9f.LIZ(genUploadInfoResLIZ);
                            bDObjectUploaderLIZ.setFilePath(1, new String[]{file2.getAbsolutePath()});
                            bDObjectUploaderLIZ.setListener(new BDObjectUploaderListener() { // from class: X.0isI
                                @Override // com.ss.bduploader.BDObjectUploaderListener
                                public final int objectUploadCheckNetState(int i3, int i4) {
                                    return 0;
                                }

                                @Override // com.ss.bduploader.BDObjectUploaderListener
                                public final void onLog(int i3, int i4, String str) {
                                    c1274240j9f.getClass();
                                }

                                @Override // com.ss.bduploader.BDObjectUploaderListener
                                public final void onNotify(int i3, long j, BDObjectInfo bDObjectInfo) {
                                    String str = "";
                                    boolean z = false;
                                    if (i3 != 6) {
                                        if (i3 == 7) {
                                            bDObjectUploaderLIZ.close();
                                            C1274240j9f c1274240j9f2 = c1274240j9f;
                                            int i4 = i2;
                                            String str2 = extraJson2;
                                            ObservableEmitter<Boolean> observableEmitter2 = observableEmitter;
                                            c1274240j9f2.getClass();
                                            C1274240j9f.LIZIZ(false, "", i4, str2, observableEmitter2);
                                            ObservableEmitter<Boolean> observableEmitter3 = observableEmitter;
                                            if (observableEmitter3 != null) {
                                                observableEmitter3.onNext(Boolean.FALSE);
                                            }
                                            ObservableEmitter<Boolean> observableEmitter4 = observableEmitter;
                                            if (observableEmitter4 != null) {
                                                observableEmitter4.onComplete();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    bDObjectUploaderLIZ.close();
                                    C1274240j9f c1274240j9f3 = c1274240j9f;
                                    if (bDObjectInfo != null) {
                                        z = true;
                                        String str3 = bDObjectInfo.mImageTosKey;
                                        if (str3 != null) {
                                            str = str3;
                                        }
                                    }
                                    int i5 = i2;
                                    String str4 = extraJson2;
                                    ObservableEmitter<Boolean> observableEmitter5 = observableEmitter;
                                    c1274240j9f3.getClass();
                                    C1274240j9f.LIZIZ(z, str, i5, str4, observableEmitter5);
                                    C1274240j9f c1274240j9f4 = c1274240j9f;
                                    File file3 = file2;
                                    c1274240j9f4.getClass();
                                    try {
                                        Result.m1866constructorimpl(Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3)));
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.sw.fileupload.FileUploader", "delfi", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    }
                                    ObservableEmitter<Boolean> observableEmitter6 = observableEmitter;
                                    if (observableEmitter6 != null) {
                                        observableEmitter6.onNext(Boolean.TRUE);
                                    }
                                    ObservableEmitter<Boolean> observableEmitter7 = observableEmitter;
                                    if (observableEmitter7 == null) {
                                        return;
                                    }
                                    observableEmitter7.onComplete();
                                }
                            });
                            bDObjectUploaderLIZ.start();
                            Result.m1866constructorimpl(Unit.INSTANCE);
                            return;
                        }
                        if (observableEmitter != null) {
                            observableEmitter.onError(new Throwable("GetUploadInfo Error"));
                            observableEmitter.onComplete();
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sw.fileupload.FileUploader", "uploadFileInternal$lambda-2", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
    }
}
