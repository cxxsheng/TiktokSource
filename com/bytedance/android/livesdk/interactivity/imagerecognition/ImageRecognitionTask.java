package com.bytedance.android.livesdk.interactivity.imagerecognition;

import X.C0B0F;
import X.C1624630sGo;
import X.C1624660sGr;
import X.C1624680sGt;
import X.C1624700sGv;
import X.InterfaceC1624720sGx;
import X.RunnableC1624670sGs;
import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.SystemClock;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.functional.Optional;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.livesdk.interactivity.imagerecognition.ImageRecognitionDialogFragment;
import com.bytedance.android.livesdk.interactivity.imagerecognition.ImageRecognitionTask;
import com.bytedance.android.livesdk.interactivity.imagerecognition.util.ImageRecognitionUtil;
import com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionBusiness;
import com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionEntry;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS110S0400000_32;
import kotlin.jvm.internal.ALambdaS255S0300000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes27.dex */
public final class ImageRecognitionTask {
    public final C1624630sGo LIZ;
    public final int LIZIZ;
    public final ImageRecognitionEntry LIZJ;
    public final String LIZLLL;
    public final ImageRecognitionBusiness LJ;
    public final Context LJFF;
    public final FragmentManager LJI;
    public final InterfaceC1624720sGx LJII;
    public int LJIIIIZZ;
    public long LJIIIZ;
    public ImageRecognitionDialogFragment LJIIJ;
    public long LJIIJJI;
    public final TransmitHandler LJIIL;
    public final CompositeDisposable LJIILIIL;
    public RunnableC1624670sGs LJIILJJIL;
    public final C1624700sGv LJIILL;

    public final boolean LIZJ() {
        if (this.LJIIIIZZ == 1) {
            return true;
        }
        return false;
    }

    public final void LIZ() {
        int i;
        if (!LIZJ() && (i = this.LJIIIIZZ) != 2) {
            if (i == 0) {
                this.LJIIIIZZ = 5;
                InterfaceC1624720sGx interfaceC1624720sGx = this.LJII;
                if (interfaceC1624720sGx != null) {
                    interfaceC1624720sGx.onCancel();
                    return;
                }
                return;
            }
            return;
        }
        if (LIZJ() || this.LJIILL.LIZJ == 0) {
            if (LIZJ()) {
                this.LJIILL.LJIIL = System.currentTimeMillis() - this.LJIIIZ;
            }
            C1624700sGv c1624700sGv = this.LJIILL;
            c1624700sGv.LIZJ = -1;
            c1624700sGv.LIZLLL = "user cancel";
            int i2 = this.LIZIZ;
            ImageRecognitionEntry entry = this.LIZJ;
            C1624700sGv ctx = this.LJIILL;
            Intrinsics.checkNotNullParameter(entry, "entry");
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            C1624680sGt.LIZ(i2, entry, ctx);
        }
        this.LJIIIIZZ = 5;
        LIZIZ(AFLambdaS330S0000000_32.get$arr$(328), true);
        this.LJIILIIL.dispose();
        QmiHandler.removeCallbacksAndMessages2(this.LJIIL, null);
        InterfaceC1624720sGx interfaceC1624720sGx2 = this.LJII;
        if (interfaceC1624720sGx2 == null) {
            return;
        }
        interfaceC1624720sGx2.onCancel();
    }

    public static void LIZLLL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[RecognitionTask] ");
        sb.append(str);
        C0B0F.LIZIZ(StringBuilderCache.release(sb));
    }

    public final void LJFF(Throwable th) {
        if (LIZJ()) {
            this.LJIIIIZZ = 2;
            this.LJIILL.LJIIL = System.currentTimeMillis() - this.LJIIIZ;
            int i = this.LIZIZ;
            ImageRecognitionEntry entry = this.LIZJ;
            C1624700sGv ctx = this.LJIILL;
            Intrinsics.checkNotNullParameter(entry, "entry");
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            C1624680sGt.LIZ(i, entry, ctx);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRecognitionFailed. cost ");
            sb.append(this.LJIILL.LJIIL);
            sb.append("ms. logId=");
            sb.append(this.LJIILL.LJIILJJIL);
            sb.append(" msg=");
            sb.append(this.LJIILL.LIZLLL);
            sb.append(" requestId=");
            sb.append(this.LJIILL.LJIILIIL);
            LJ(StringBuilderCache.release(sb), th);
            LIZIZ(new ALambdaS863S0100000_32(this, 267), false);
        }
    }

    public static void LJ(String str, Throwable th) {
        if (th == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[RecognitionTask] ");
            sb.append(str);
            C0B0F.LIZ(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[RecognitionTask] ");
        sb2.append(str);
        String info = StringBuilderCache.release(sb2);
        Intrinsics.checkNotNullParameter(info, "info");
        ALogger.e("ImageRecognition", info, th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0sGs, java.lang.Runnable] */
    public final void LIZIZ(final Function0 function0, boolean z) {
        RunnableC1624670sGs runnableC1624670sGs = this.LJIILJJIL;
        if (runnableC1624670sGs != null) {
            QmiHandler.removeCallbacks2(this.LJIIL, runnableC1624670sGs);
            this.LJIILJJIL = null;
        }
        ?? r6 = new Runnable() { // from class: X.0sGs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ImageRecognitionTask imageRecognitionTask = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("close action run. state=");
                sb.append(this.a.LJIIIIZZ);
                String strRelease = StringBuilderCache.release(sb);
                imageRecognitionTask.getClass();
                ImageRecognitionTask.LIZLLL(strRelease);
                ImageRecognitionTask imageRecognitionTask2 = this.a;
                ImageRecognitionDialogFragment imageRecognitionDialogFragment = imageRecognitionTask2.LJIIJ;
                if (imageRecognitionDialogFragment != null) {
                    imageRecognitionDialogFragment.dismissAllowingStateLoss();
                    imageRecognitionTask2.LJIIJ = null;
                }
                this.a.LJIIJJI = 0L;
                function0.invoke();
            }
        };
        if (!z) {
            long j = this.LJIIJJI;
            if (j != 0) {
                long jElapsedRealtime = j - SystemClock.elapsedRealtime();
                if (jElapsedRealtime > 0) {
                    this.LJIILJJIL = r6;
                    this.LJIIL.postDelayed(r6, jElapsedRealtime);
                    return;
                } else {
                    r6.run();
                    return;
                }
            }
        }
        r6.run();
    }

    public static final void LJI(ImageRecognitionTask imageRecognitionTask, final Bitmap bitmap, String str) {
        Integer numValueOf;
        Integer numValueOf2;
        final LivePlayerView livePlayerView;
        Observable observableJust;
        if (!imageRecognitionTask.LIZJ()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - imageRecognitionTask.LJIIIZ;
        imageRecognitionTask.LJIILL.LJII = jCurrentTimeMillis;
        final Integer numValueOf3 = null;
        if (bitmap != null && bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
            Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = System.currentTimeMillis();
            Ref.LongRef longRef2 = new Ref.LongRef();
            ImageRecognitionUtil.LIZ.getClass();
            ILivePlatformPlayer iLivePlatformPlayerCurRoomPlayer = LivePlatformPlayerManager.INSTANCE.curRoomPlayer();
            if (iLivePlatformPlayerCurRoomPlayer != null) {
                livePlayerView = iLivePlatformPlayerCurRoomPlayer.getLivePlayerView();
                if (livePlayerView != null) {
                    numValueOf3 = Integer.valueOf(livePlayerView.getScaleType());
                }
            } else {
                livePlayerView = null;
            }
            if (bitmap.getHeight() > bitmap.getWidth() && livePlayerView != null && numValueOf3 != null && numValueOf3.intValue() == 2) {
                observableJust = Observable.create(new ObservableOnSubscribe() { // from class: X.06zn
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<Optional<Bitmap>> emitter) {
                        float f;
                        float f2;
                        float f3;
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                        Integer numValueOf4;
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        int width = livePlayerView.getWidth();
                        int height = livePlayerView.getHeight();
                        int width2 = bitmap.getWidth();
                        int height2 = bitmap.getHeight();
                        int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(12);
                        int iLJIIJ2 = UtilityKotlinExtentionsKt.LJIIJ(12);
                        int iLJIIJ3 = UtilityKotlinExtentionsKt.LJIIJ(140);
                        int iLJIIJ4 = UtilityKotlinExtentionsKt.LJIIJ(36);
                        if (height2 / width2 > height / width) {
                            f = width / width2;
                            f3 = (((height2 * f) - height) * 0.5f) + iLJIIJ3;
                            f2 = 0.0f;
                        } else {
                            f = height / height2;
                            f2 = (((width2 * f) - width) * 0.5f) + iLJIIJ;
                            f3 = 0.0f;
                        }
                        int i = (width - iLJIIJ) - iLJIIJ2;
                        int i2 = (height - iLJIIJ3) - iLJIIJ4;
                        Integer numValueOf5 = null;
                        try {
                            Matrix matrix = new Matrix();
                            matrix.setScale(f, f);
                            matrix.postTranslate(-f2, -f3);
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, bitmap.getConfig());
                            Bitmap bitmap2 = bitmap;
                            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                            canvas.concat(matrix);
                            canvas.drawBitmap(bitmap2, 0.0f, 0.0f, new Paint(6));
                        } catch (IllegalArgumentException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.int.ima18.uti.ImageRecognitionUtil$crop$1", "sub1", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                            ALogger.e("ImageRecognition", "crop image failed", e);
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
                        }
                        long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("cropDuration=");
                        sb.append(jCurrentTimeMillis3);
                        sb.append(" frameSize=");
                        sb.append(bitmap.getWidth());
                        sb.append('*');
                        sb.append(bitmap.getHeight());
                        sb.append(" playerViewSize=");
                        sb.append(width);
                        sb.append('*');
                        sb.append(height);
                        sb.append(" cropSize=");
                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                            numValueOf4 = Integer.valueOf(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth());
                        } else {
                            numValueOf4 = null;
                        }
                        sb.append(numValueOf4);
                        sb.append('*');
                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                            numValueOf5 = Integer.valueOf(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight());
                        }
                        sb.append(numValueOf5);
                        sb.append(" scaleType=");
                        sb.append(numValueOf3);
                        C0B0F.LIZIZ(StringBuilderCache.release(sb));
                        emitter.onNext(Optional.LIZJ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                    }
                });
                Intrinsics.checkNotNull(observableJust);
            } else {
                observableJust = Observable.just(Optional.LIZIZ);
                Intrinsics.checkNotNull(observableJust);
            }
            RxUtilKt.LIZIZ(observableJust.flatMap(new AFunctionS464S0100000_32((Function1) new ALambdaS110S0400000_32(bitmap, longRef2, imageRecognitionTask, longRef, 5), 28)).map(new AFunctionS464S0100000_32((Function1) new ALambdaS255S0300000_32(longRef2, imageRecognitionTask, longRef, 31), 28)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(imageRecognitionTask, 736), 336), new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(imageRecognitionTask, longRef, 208), 336)), imageRecognitionTask.LJIILIIL);
            return;
        }
        C1624700sGv c1624700sGv = imageRecognitionTask.LJIILL;
        c1624700sGv.getClass();
        c1624700sGv.LIZLLL = "save frame failed";
        C1624700sGv c1624700sGv2 = imageRecognitionTask.LJIILL;
        c1624700sGv2.LIZJ = -1;
        if (str == null) {
            str = "unknown_error";
        }
        c1624700sGv2.LJ = str;
        imageRecognitionTask.LJFF(null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("frameSize=");
        if (bitmap != null) {
            numValueOf = Integer.valueOf(bitmap.getWidth());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append('*');
        if (bitmap != null) {
            numValueOf2 = Integer.valueOf(bitmap.getHeight());
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        sb.append(" cost=");
        sb.append(jCurrentTimeMillis);
        LJ(StringBuilderCache.release(sb), null);
    }

    public ImageRecognitionTask(C1624630sGo config, int i, ImageRecognitionEntry entry, String str, ImageRecognitionBusiness business, Context context, FragmentManager fragmentManager, C1624660sGr c1624660sGr) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(business, "business");
        this.LIZ = config;
        this.LIZIZ = i;
        this.LIZJ = entry;
        this.LIZLLL = str;
        this.LJ = business;
        this.LJFF = context;
        this.LJI = fragmentManager;
        this.LJII = c1624660sGr;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ImageRecognitionTask_<init>_mainHandler");
        this.LJIIL = transmitHandler;
        this.LJIILIIL = new CompositeDisposable();
        this.LJIILL = new C1624700sGv();
    }
}
