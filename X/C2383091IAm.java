package X;

import Y.AObjectS154S0100000_16;
import Y.AObjectS286S0100000_16;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import bolts.Task;
import bytedance.io.BdMediaFileSystem;
import bytedance.io.BdMediaItem;
import bytedance.util.BdFileUtils;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.absettings.SearchTarget15CompatExp;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.visualsearch.VisualImageGuideTracker;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.ScanParam;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.scan.permission.ScanRecordPermissionStatus;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanRecordRootScene;
import com.ss.android.ugc.aweme.shortvideo.scan.scanguide.albumguide.ScanAlbumGuideComponent$mainHandler$2;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.1IAm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2383091IAm extends LogicComponent<C0RLJ> implements InterfaceC680210QfQ, C0RLJ {
    public static final C1168200gOd x;
    public static final /* synthetic */ KProperty<Object>[] y;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C2383111IAo c;
    public final VisualImageGuideTracker d;
    public Disposable e;
    public DuxImageView f;
    public DuxPopover g;
    public String h;
    public final C680160QfL i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS154S0100000_16 f5024m;
    public final C680160QfL n;
    public volatile long o;
    public String p;
    public boolean q;
    public boolean r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f5025t;
    public final Lazy u;
    public final Lazy v;
    public final C2383081IAl w;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        iN();
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.j.getValue(this, y[1]);
    }

    @Override // X.C0RLJ
    public final boolean isShowing() {
        DuxPopover duxPopover = this.g;
        if (duxPopover != null) {
            return duxPopover.isShowing();
        }
        return false;
    }

    public final InterfaceC684120Qlj s0() {
        return (InterfaceC684120Qlj) this.i.getValue(this, y[0]);
    }

    public final Keva t0() {
        return (Keva) this.v.getValue();
    }

    public final InterfaceC683530Qkm u0() {
        return (InterfaceC683530Qkm) this.k.getValue(this, y[2]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C694510R5y c694510R5yR0;
        super.onCreate();
        InterfaceC684120Qlj interfaceC684120QljS0 = s0();
        if (interfaceC684120QljS0 != null && (c694510R5yR0 = interfaceC684120QljS0.R0()) != null) {
            c694510R5yR0.observe(this, new AObjectS286S0100000_16(this, 257));
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        this.d.pageStart();
        ((Handler) this.s.getValue()).post(new Runnable() { // from class: X.0QwM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                    this.a.x0();
                }
            }
        });
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C2383091IAm.class, "bottomTabComponent", "getBottomTabComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/tab/ScanBottomTabApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C2383091IAm.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C2383091IAm.class, "scanRecordPermissionApi", "getScanRecordPermissionApi()Lcom/ss/android/ugc/aweme/shortvideo/scan/permission/ScanRecordPermissionApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C2383091IAm.class, "qrIntermediateComponent", "getQrIntermediateComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/qrcode/ScanQRCodeResultComponent2;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C2383091IAm.class, "albumComponent", "getAlbumComponent()Lcom/ss/android/ugc/aweme/album/als/AlbumApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        y = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
        x = new C1168200gOd();
    }

    @Override // X.C0RLJ
    public final void iN() {
        boolean z;
        this.q = false;
        u0().L50().removeObserver(this.f5024m);
        Disposable disposable = this.e;
        if (disposable != null && !disposable.isDisposed()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Disposable disposable2 = this.e;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.e = null;
        }
        DuxPopover duxPopover = this.g;
        if (duxPopover != null && duxPopover.isShowing()) {
            DuxPopover duxPopover2 = this.g;
            if (duxPopover2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover2);
            }
            if (!this.r) {
                C2383191IAw c2383191IAw = new C2383191IAw();
                c2383191IAw.LIZJ(getShortVideoContext().LJJ().b);
                c2383191IAw.LJI(this.h);
                c2383191IAw.LIZLLL(this.p);
                c2383191IAw.LIZ("hide_type", "loose_focus");
                c2383191IAw.LJFF(Long.valueOf(this.o));
                c2383191IAw.LJ();
            }
        }
        this.p = null;
        this.o = 0L;
    }

    public final void x0() {
        String strP1;
        if (getShortVideoContext().LJJ().b.length() == 0) {
            ScanParam scanParamLJJ = getShortVideoContext().LJJ();
            C684050Qlc.LIZ.getClass();
            scanParamLJJ.LIZIZ(C684050Qlc.LIZIZ);
        }
        InterfaceC684120Qlj interfaceC684120QljS0 = s0();
        if (interfaceC684120QljS0 != null && (strP1 = interfaceC684120QljS0.P1()) != null && !Intrinsics.areEqual(strP1, "scan")) {
            return;
        }
        if (u0().L50().getValue() == ScanRecordPermissionStatus.REQUEST_PERMISSION) {
            u0().L50().observe(this, this.f5024m);
        } else {
            if (u0().BK()) {
                return;
            }
            this.d.trigger();
            z0();
        }
    }

    public final void z0() {
        boolean zIsLogin;
        InterfaceC497690JWy accountService;
        ISearchService iSearchService = (ISearchService) this.u.getValue();
        if (iSearchService != null && iSearchService.LLLFFI()) {
            InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
            if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                zIsLogin = accountService.isLogin();
            } else {
                zIsLogin = false;
            }
            new C420420GTt(zIsLogin);
            if (!zIsLogin) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 33 && SearchTarget15CompatExp.LIZ()) {
                C1168200gOd c1168200gOd = x;
                Activity activityLJ = C2274291DtI.LJ(this);
                c1168200gOd.getClass();
                if (ContextCompat.checkSelfPermission(activityLJ, "android.permission.READ_MEDIA_IMAGES") == -1) {
                    return;
                }
            } else {
                C1168200gOd c1168200gOd2 = x;
                Activity activityLJ2 = C2274291DtI.LJ(this);
                c1168200gOd2.getClass();
                if (ContextCompat.checkSelfPermission(activityLJ2, "android.permission.READ_EXTERNAL_STORAGE") == -1) {
                    return;
                }
            }
            if (t0().getInt("continuation_no_click_times_scan", 0) >= this.c.LIZLLL()) {
                C2383181IAv c2383181IAv = new C2383181IAv();
                c2383181IAv.LIZJ(getShortVideoContext().LJJ().b);
                c2383181IAv.LJI(this.h);
                c2383181IAv.LIZLLL(this.p);
                c2383181IAv.LJFF(Long.valueOf(this.o));
                int iLIZLLL = this.c.LIZLLL();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("conti_");
                sb.append(iLIZLLL);
                sb.append("_miss_click");
                c2383181IAv.LIZ("fail_type", StringBuilderCache.release(sb));
                c2383181IAv.LJ();
                Task.callInBackground(new CallableC2383051IAi(null, null, this));
                return;
            }
            Single singleObserveOn = Single.create(new SingleOnSubscribe() { // from class: X.1IAh
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<C2383071IAk> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    List<BdMediaItem> images = BdMediaFileSystem.getImages(appContextManager.getApplicationContext(), null, null, "_id DESC", 1, 0);
                    Intrinsics.checkNotNull(images);
                    int i = 1;
                    if (!images.isEmpty()) {
                        BdMediaItem bdMediaItem = images.get(0);
                        C2383091IAm c2383091IAm = this.LIZ;
                        Intrinsics.checkNotNull(bdMediaItem);
                        c2383091IAm.getClass();
                        String strConvertUriToPath = BdFileUtils.convertUriToPath(appContextManager.getApplicationContext(), bdMediaItem.getUri());
                        if (FileUtils.LIZ(strConvertUriToPath) && strConvertUriToPath != null) {
                            C2383091IAm c2383091IAm2 = this.LIZ;
                            bdMediaItem.k = Uri.parse(strConvertUriToPath);
                            c2383091IAm2.getClass();
                            c2383091IAm2.o = (System.currentTimeMillis() - (bdMediaItem.getDateAdded() * 1000)) / 1000;
                            if (c2383091IAm2.o > c2383091IAm2.c.LIZJ()) {
                                C2383181IAv c2383181IAv2 = new C2383181IAv();
                                c2383181IAv2.LIZJ(c2383091IAm2.getShortVideoContext().LJJ().b);
                                c2383181IAv2.LJI(c2383091IAm2.h);
                                c2383181IAv2.LIZ("fail_type", "time_not_expected");
                                c2383181IAv2.LIZLLL(c2383091IAm2.p);
                                c2383181IAv2.LJFF(Long.valueOf(c2383091IAm2.o));
                                c2383181IAv2.LJ();
                            } else {
                                Keva kevaT0 = c2383091IAm2.t0();
                                C2383091IAm.x.getClass();
                                if (Intrinsics.areEqual(kevaT0.getString("last_showed_image_path", ""), bdMediaItem.getUri().toString())) {
                                    C2383181IAv c2383181IAv3 = new C2383181IAv();
                                    c2383181IAv3.LIZJ(c2383091IAm2.getShortVideoContext().LJJ().b);
                                    c2383181IAv3.LJI(c2383091IAm2.h);
                                    c2383181IAv3.LIZ("fail_type", "has_show");
                                    c2383181IAv3.LIZLLL(c2383091IAm2.p);
                                    c2383181IAv3.LJFF(Long.valueOf(c2383091IAm2.o));
                                    c2383181IAv3.LJ();
                                } else {
                                    if (FileUtils.LIZ(strConvertUriToPath)) {
                                        BitmapFactory.Options options = new BitmapFactory.Options();
                                        options.inJustDecodeBounds = true;
                                        try {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(strConvertUriToPath, options);
                                            int i2 = options.outHeight;
                                            int i3 = options.outWidth;
                                            int screenWidth = UIUtils.getScreenWidth(appContextManager.getApplicationContext());
                                            if (screenWidth > 0) {
                                                if (screenWidth < 720) {
                                                    screenWidth = OpenOptimizeTakePhotoMaxW.OPTION_W;
                                                }
                                                int i4 = i2 >> 1;
                                                for (int i5 = i3 >> 1; i4 >= 720 && i5 >= screenWidth; i5 >>= 1) {
                                                    i <<= 1;
                                                    i4 >>= 1;
                                                }
                                            }
                                            options.inSampleSize = i;
                                            options.inJustDecodeBounds = false;
                                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(strConvertUriToPath, options);
                                            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null) {
                                                Integer numValueOf = Integer.valueOf(bdMediaItem.n);
                                                if (numValueOf != null) {
                                                    numValueOf.intValue();
                                                    if (numValueOf.intValue() > 0) {
                                                        Matrix matrix = new Matrix();
                                                        matrix.postRotate(numValueOf.intValue());
                                                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, 0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight(), matrix, false);
                                                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, "createBitmap(...)");
                                                    }
                                                }
                                                if (emitter.isDisposed()) {
                                                    return;
                                                }
                                                emitter.onSuccess(new C2383071IAk(bdMediaItem, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile));
                                                return;
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sca.sca4.alb17.sca50", "decbitfpat", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                    emitter.tryOnError(new Throwable("bitmap is null"));
                                    return;
                                }
                            }
                            emitter.tryOnError(new Throwable("image can not show"));
                            return;
                        }
                        emitter.tryOnError(new Throwable("path convert error"));
                        return;
                    }
                    emitter.tryOnError(new Throwable("image empty"));
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(singleObserveOn, "observeOn(...)");
            singleObserveOn.subscribe(new SingleObserver<C2383071IAk>() { // from class: X.1IAn
                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    this.a.e = d;
                }

                /* JADX WARN: Removed duplicated region for block: B:76:0x0273  */
                @Override // io.reactivex.SingleObserver
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onSuccess(X.C2383071IAk r16) {
                    /*
                        Method dump skipped, instructions count: 675
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2383101IAn.onSuccess(java.lang.Object):void");
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v28, types: [X.1IAl] */
    public C2383091IAm(ScanRecordRootScene parentScene, ObjectContainer diContainer, C2383111IAo config, VisualImageGuideTracker visualImageGuideTracker) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(visualImageGuideTracker, "visualImageGuideTracker");
        this.a = parentScene;
        this.b = diContainer;
        this.c = config;
        this.d = visualImageGuideTracker;
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC684120Qlj.class);
        this.j = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.k = C680170QfM.LIZ(diContainer, InterfaceC683530Qkm.class);
        this.l = C680170QfM.LIZIZ(diContainer, C0RLL.class);
        this.f5024m = new AObjectS154S0100000_16(this, 15);
        this.n = C680170QfM.LIZIZ(diContainer, InterfaceC681950QiE.class);
        this.s = LazyKt__LazyJVMKt.lazy((ScanAlbumGuideComponent$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.shortvideo.scan.scanguide.albumguide.ScanAlbumGuideComponent$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "ScanAlbumGuideComponent$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.f5025t = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 209));
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(884));
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(1001));
        this.w = new DuxPopover.OnBubbleDismissListener() { // from class: X.1IAl
            @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
            public final void bubbleDismiss() {
                if (this.LIZ.q) {
                    C2383191IAw c2383191IAw = new C2383191IAw();
                    c2383191IAw.LIZJ(this.LIZ.getShortVideoContext().LJJ().b);
                    c2383191IAw.LJI(this.LIZ.h);
                    c2383191IAw.LIZLLL(this.LIZ.p);
                    int iLIZ = this.LIZ.c.LIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("hide_");
                    sb.append(iLIZ);
                    sb.append("_s");
                    c2383191IAw.LIZ("hide_type", StringBuilderCache.release(sb));
                    c2383191IAw.LJFF(Long.valueOf(this.LIZ.o));
                    c2383191IAw.LJ();
                }
            }
        };
    }
}
