package X;

import Y.ACallableS218S0000000_16;
import Y.AFunctionS449S0100000_16;
import Y.AFunctionS468S0200000_16;
import Y.AObjectS64S1200000_16;
import android.graphics.Bitmap;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.photo.PhotoMvEnable1080p;
import com.ss.android.ugc.aweme.photo.TakePhotoSize;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.tools.extract.ExtractFrameConfig;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Function;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;

/* renamed from: X.0R84, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R84 implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int k = 0;
    public final IMediaController a;
    public final ICameraController b;
    public final C0R8D c;
    public C0KYC d;
    public String e;
    public boolean f;
    public final HandlerC285110Azi g;
    public List<String> h;
    public final String i;
    public ShortVideoContext j;

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void dismissDialog() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            dismissDialog();
        }
    }

    static {
        int i = C527120Kf5.LIZ;
        int i2 = C527120Kf5.LIZ;
    }

    public final InterfaceC527130Kf6 LIZIZ() {
        String str;
        String str2;
        String str3;
        if (this.d == null || ((str3 = this.j.F) != null && !str3.equals(this.e))) {
            ShortVideoContext shortVideoContext = this.j;
            if (shortVideoContext != null) {
                str = shortVideoContext.F;
            } else {
                str = this.i;
            }
            this.e = str;
            if (shortVideoContext != null) {
                str2 = shortVideoContext.F;
            } else {
                str2 = this.i;
            }
            this.d = new C0KYC(str2);
        }
        return this.d;
    }

    public final void LJ(String str, boolean z, boolean z2, InterfaceC1759540vmP interfaceC1759540vmP, int i) {
        int i2;
        int iLIZ = TakePhotoSize.LIZ();
        if (PhotoMvEnable1080p.LIZ()) {
            i2 = 1920;
        } else {
            i2 = OpenOptimizeTakePhotoMaxH.OPTION_H;
        }
        LIZLLL(str, iLIZ, i2, z, z2, interfaceC1759540vmP, i);
    }

    public final Observable LIZ(final int i, final int i2, final int i3, final C0R8G c0r8g, boolean z) {
        final String str;
        Observable observableTimeout;
        if (z) {
            ShortVideoContext shortVideoContext = this.j;
            if (shortVideoContext != null) {
                str = shortVideoContext.F;
            } else {
                str = this.i;
            }
            ObservableOnSubscribe observableOnSubscribe = new ObservableOnSubscribe() { // from class: X.0R87
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter observableEmitter) {
                    C0R84 c0r84 = this.LIZ;
                    C0R8G c0r8g2 = c0r8g;
                    String str2 = str;
                    int i4 = i;
                    int i5 = i2;
                    int i6 = i3;
                    c0r84.getClass();
                    c0r8g2.LJIILJJIL = System.currentTimeMillis();
                    C0KYC c0kyc = new C0KYC(str2);
                    c0kyc.LIZIZ = Bitmap.CompressFormat.JPEG;
                    String strLIZJ = c0kyc.LIZJ();
                    if (FileUtils.LJIJI(strLIZJ)) {
                        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "PhotoShoot", "delete exist frame file");
                    }
                    int i7 = ExtractFrameConfig.LIZ[0];
                    if (i7 < i4) {
                        i5 = (int) (i7 * ((i5 * 1.0d) / i4));
                    } else {
                        i7 = i4;
                    }
                    C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("start shotScreenForExtractFrame ");
                    sb.append(i7);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(i5);
                    C1G59.LJIILJJIL(c1339120kqJ, "PhotoShoot", StringBuilderCache.release(sb));
                    c0r84.a.LJJIJLIJ(strLIZJ, i7, i5, false, Bitmap.CompressFormat.JPEG, new AObjectS64S1200000_16(c0r8g2, strLIZJ, observableEmitter, 4), false, i6);
                }
            };
            if (shortVideoContext != null && shortVideoContext.LJIIJJI() != null && Boolean.TRUE.equals(Boolean.valueOf(this.j.LJIIJJI().isOpen()))) {
                Observable observableCreate = Observable.create(observableOnSubscribe);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                observableTimeout = observableCreate.timeout(1000L, timeUnit).retryWhen(new AFunctionS449S0100000_16(observableOnSubscribe, 16)).timeout(PageSessionHandleDelay.DEFAULT, timeUnit).retryWhen(new AFunctionS468S0200000_16(this, c0r8g, 0));
            } else {
                observableTimeout = Observable.create(observableOnSubscribe).timeout(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS);
            }
            return observableTimeout.map(new Function() { // from class: X.0R8E
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return obj;
                }
            });
        }
        return Observable.fromCallable(new ACallableS218S0000000_16(1));
    }

    public C0R84(FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner, String str, IMediaController iMediaController, ICameraController iCameraController, C0R8D c0r8d) {
        this(fragmentActivity, lifecycleOwner, str, iMediaController, iCameraController, c0r8d, 0);
    }

    public final void LIZJ(String str, float f, boolean z, boolean z2, InterfaceC1759540vmP interfaceC1759540vmP, int i) {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shoot screen width:");
        sb.append(TakePhotoSize.LIZ());
        sb.append(", ratio:");
        sb.append(f);
        C1G59.LJIILJJIL(c1339120kqJ, "PhotoShoot", StringBuilderCache.release(sb));
        LIZLLL(str, TakePhotoSize.LIZ(), (int) (TakePhotoSize.LIZ() / f), z, z2, interfaceC1759540vmP, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0R84(FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner, String str, IMediaController iMediaController, ICameraController iCameraController, C0R8D c0r8d, int i) {
        this.a = iMediaController;
        this.b = iCameraController;
        this.c = c0r8d;
        this.i = str;
        lifecycleOwner.getLifecycle().addObserver(this);
        Lazy lazy = SCreationConfig.LIZ;
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(SCreationConfig.LIZ() ? lifecycleOwner : fragmentActivity);
        QmiHandler.setName2(handlerC285110Azi, "PhotoModule_<init>_mSafeHandler");
        this.g = handlerC285110Azi;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0131  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(final java.lang.String r18, int r19, int r20, final boolean r21, boolean r22, X.InterfaceC1759540vmP r23, final int r24) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0R84.LIZLLL(java.lang.String, int, int, boolean, boolean, X.0vmP, int):void");
    }
}
