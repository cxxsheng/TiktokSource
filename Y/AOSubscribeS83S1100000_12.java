package Y;

import X.C0GU1;
import X.C1147990fs2;
import X.C408190Fsk;
import X.C505180Jkn;
import X.C536980Kuz;
import X.C539050KyK;
import X.C539090KyO;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.bridge.image.picker.JSBImageResultCode;
import com.ss.android.ugc.aweme.dsp.settings.MaxBitmapAllocationSettings;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.im.sdk.iescore.client.ReadSwitchPresenter;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class AOSubscribeS83S1100000_12 implements ObservableOnSubscribe {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Boolean> observableEmitter) {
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

    public static final void subscribe$4(AOSubscribeS83S1100000_12 aOSubscribeS83S1100000_12, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C0GU1 c0gu1LIZIZ = EffectPlatformExtension.LIZIZ((Context) aOSubscribeS83S1100000_12.l1, true, null);
        String str = aOSubscribeS83S1100000_12.s0;
        final Context context = (Context) aOSubscribeS83S1100000_12.l1;
        c0gu1LIZIZ.LJIIJJI(str, null, new IFetchEffectListener() { // from class: X.0LKe
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                Effect effect2 = effect;
                if (!emitter.isDisposed()) {
                    if (effect2 == null) {
                        emitter.onError(new Throwable());
                    } else {
                        emitter.onNext(new C545480LKt(effect2, null));
                    }
                    emitter.onComplete();
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (emitter.isDisposed()) {
                    return;
                }
                if (e.getErrorCode() != 2002 && e.getErrorCode() != 2004) {
                    emitter.onNext(new C545480LKt(null, context.getString(R.string.__res_0x7f112209)));
                } else {
                    emitter.onNext(new C545480LKt(null, context.getString(R.string.__res_0x7f11220b)));
                }
                emitter.onComplete();
            }
        });
    }

    public static final void subscribe$1(AOSubscribeS83S1100000_12 aOSubscribeS83S1100000_12, ObservableEmitter observableEmitter) {
        C536980Kuz c536980Kuz = (C536980Kuz) aOSubscribeS83S1100000_12.l1;
        String str = aOSubscribeS83S1100000_12.s0;
        c536980Kuz.getClass();
        File file = new File(C536980Kuz.LIZLLL(str));
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (File file2 : fileArrListFiles) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        observableEmitter.onComplete();
    }

    public static final void subscribe$3(AOSubscribeS83S1100000_12 aOSubscribeS83S1100000_12, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List list = (List) aOSubscribeS83S1100000_12.l1;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ConcurrentMap<Long, Integer> concurrentMap = C505180Jkn.LIZ;
            if (C505180Jkn.LIZ(((C408190Fsk) obj).LIZ())) {
                arrayList.add(obj);
            }
        }
        Disposable disposable = ReadSwitchPresenter.LIZ;
        if (!arrayList.isEmpty()) {
            it.onNext(arrayList);
        }
        if (Intrinsics.areEqual(aOSubscribeS83S1100000_12.s0, "only_current_user")) {
            it.onNext(arrayList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void subscribe$2(AOSubscribeS83S1100000_12 aOSubscribeS83S1100000_12, ObservableEmitter emitter) {
        BitmapFactory.Options options;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C539090KyO c539090KyO = (C539090KyO) aOSubscribeS83S1100000_12.l1;
        String str = aOSubscribeS83S1100000_12.s0;
        c539090KyO.getClass();
        T t2 = 0;
        C539050KyK c539050KyK = new C539050KyK(JSBImageResultCode.INTERNAL_PARAMS_ERROR, (String) null, 6);
        if (str != null) {
            try {
                options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.br.ima.pic.jsb3", "chimall7", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure2 = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure2);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                if (thM1869exceptionOrNullimpl != null) {
                    EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
                }
            }
            if (options.outWidth * options.outHeight * 4 <= ((Number) MaxBitmapAllocationSettings.LIZ.getValue()).longValue()) {
                int pictureDegree = BitmapUtils.readPictureDegree(str);
                Bitmap bitmapFromSD = BitmapUtils.getBitmapFromSD(str);
                if (bitmapFromSD != null) {
                    try {
                        objCreateFailure = BitmapUtils.rotateBitmap(bitmapFromSD, pictureDegree);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ds.br.ima.pic.jsb3", "reabit", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl2 != null) {
                        c539050KyK.LIZIZ(JSBImageResultCode.CROP_READ_EXCEPTION);
                        c539050KyK.LIZ(thM1869exceptionOrNullimpl2);
                    } else {
                        if (!Result.m1872isFailureimpl(objCreateFailure)) {
                            t2 = objCreateFailure;
                        }
                        if (!Intrinsics.areEqual(t2, bitmapFromSD)) {
                            bitmapFromSD.recycle();
                        }
                        if (t2 != 0) {
                            c539050KyK.LIZIZ(JSBImageResultCode.SUCCESS);
                        }
                        c539050KyK.LIZJ = t2;
                    }
                } else {
                    c539050KyK.LIZIZ(JSBImageResultCode.FILE_NOT_FOUND);
                }
            } else {
                c539050KyK.LIZIZ(JSBImageResultCode.IMAGE_TOO_LARGE);
            }
        }
        emitter.onNext(c539050KyK);
        emitter.onComplete();
    }

    public static final void subscribe$0(AOSubscribeS83S1100000_12 aOSubscribeS83S1100000_12, ObservableEmitter it) {
        String str = "jpg";
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            String str2 = aOSubscribeS83S1100000_12.s0;
            if (Intrinsics.areEqual(str2, "png") || Intrinsics.areEqual(str2, "jpg")) {
                str = aOSubscribeS83S1100000_12.s0;
            }
            String str3 = UGFileUtilsKt.getStorageDir("/share", true) + ("/IMG_" + DigestUtils.md5Hex(String.valueOf(System.currentTimeMillis())) + '.' + str);
            C1147990fs2.LIZIZ("saveBitmapToLocal", "start save bitmap to local, time is " + System.currentTimeMillis() + ", path = " + str3);
            Bitmap bitmap = (Bitmap) aOSubscribeS83S1100000_12.l1;
            UGPermissionsCert uGPermissionsCert = UGPermissionsCert.LIZ;
            C1147990fs2.LIZIZ("saveBitmapToLocal", "save bitmap to local res = " + UGFileUtilsKt.saveBitmap(bitmap, str3, uGPermissionsCert.getProviderQrcodeCert()) + ", time is " + System.currentTimeMillis());
            File file = new File(str3);
            String str4 = UGFileUtilsKt.getExternalStorageDirectory("/Camera", true) + '/' + file.getName();
            C1147990fs2.LIZIZ("saveBitmapToLocal", "start copy file to local, time is " + System.currentTimeMillis() + ", dstPath = " + str4);
            boolean zCopyFile = UGFileUtilsKt.copyFile(str3, str4, uGPermissionsCert.getProviderQrcodeCert());
            C1147990fs2.LIZIZ("saveBitmapToLocal", "copy file to local res = " + zCopyFile + ", time is " + System.currentTimeMillis());
            if (zCopyFile) {
                ShareServiceImpl.LIZIZ().forceIgnoreCheckAfterImgSave(UGFileUtilsKt.convertToAbsPath(str4, false, uGPermissionsCert.getProviderQrcodeCert()));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            C1147990fs2.LIZLLL("LuckyCatShareConfig", "save bitmap to local, isSaveSuccess: " + zCopyFile);
            it.onNext(Boolean.valueOf(zCopyFile));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe1.LuckyCatShareConfig$cacheBitmapToAlbum$1$onSuccess$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            it.onNext(Boolean.FALSE);
            C1147990fs2.LIZIZ("LuckyCatShareConfig", "save bitmap to local error, exception: " + e);
        }
    }

    public AOSubscribeS83S1100000_12(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
