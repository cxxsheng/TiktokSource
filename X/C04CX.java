package X;

import X.C04CX;
import X.C1139740fej;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.SystemClock;
import android.view.View;
import com.GlobalProxyLancet;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.constants.ListenerType;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationCenterHandler;
import com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationHandler$mainHandler$2;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.04CX, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04CX {
    public final int LIZ;
    public final InterfaceC964103j2 LIZIZ;
    public final Lazy LIZJ;
    public WeakReference<AnimatorSet> LIZLLL;
    public WeakReference<AnimatorSet> LJ;
    public WeakReference<AnimatorSet> LJFF;
    public WeakReference<ValueAnimator> LJI;
    public WeakReference<LottieAnimationView> LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public boolean LJIIL;
    public final C1107900epN LJIILIIL;

    public final void LIZJ() {
        ValueAnimator valueAnimator;
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        AnimatorSet animatorSet3;
        this.LJIIL = false;
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZJ.getValue(), null);
        WeakReference<AnimatorSet> weakReference = this.LIZLLL;
        if (weakReference != null && (animatorSet3 = weakReference.get()) != null && animatorSet3.isRunning()) {
            animatorSet3.cancel();
        }
        this.LIZLLL = null;
        WeakReference<AnimatorSet> weakReference2 = this.LJ;
        if (weakReference2 != null && (animatorSet2 = weakReference2.get()) != null && animatorSet2.isRunning()) {
            animatorSet2.cancel();
        }
        this.LJ = null;
        WeakReference<AnimatorSet> weakReference3 = this.LJFF;
        if (weakReference3 != null && (animatorSet = weakReference3.get()) != null && animatorSet.isRunning()) {
            animatorSet.cancel();
        }
        this.LJFF = null;
        WeakReference<ValueAnimator> weakReference4 = this.LJI;
        if (weakReference4 != null && (valueAnimator = weakReference4.get()) != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        this.LJI = null;
    }

    public static void LJFF(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        String message = e.getMessage();
        if (message == null) {
            message = "load error";
        }
        campaignLogger.e("NetAnimationHandler", message);
    }

    public static C1104304Dm LJI(File file) {
        File file2;
        File[] fileArrListFiles = file.listFiles();
        File file3 = null;
        if (fileArrListFiles != null) {
            int length = fileArrListFiles.length;
            for (int i = 0; i < length; i++) {
                file2 = fileArrListFiles[i];
                String name = file2.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (StringsKt__StringsJVMKt.endsWith$default(name, "data.json", false, 2, null)) {
                    break;
                }
            }
            file2 = null;
        } else {
            file2 = null;
        }
        File[] fileArrListFiles2 = file.listFiles();
        if (fileArrListFiles2 != null) {
            int length2 = fileArrListFiles2.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    break;
                }
                File file4 = fileArrListFiles2[i2];
                if (file4.isDirectory()) {
                    String name2 = file4.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    if (!StringsKt__StringsKt.contains$default((CharSequence) name2, (CharSequence) "__MACOSX", false, 2, (Object) null)) {
                        String name3 = file4.getName();
                        Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                        if (!StringsKt__StringsKt.contains$default((CharSequence) name3, (CharSequence) ".DS_Store", false, 2, (Object) null)) {
                            file3 = file4;
                            break;
                        }
                    } else {
                        continue;
                    }
                }
                i2++;
            }
        }
        return new C1104304Dm(file2, file3);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0fej] */
    public final void LJ(final String str) {
        boolean z;
        final File file = (File) ((HashMap) this.LJIIJ.getValue()).get(str);
        File file2 = (File) ((HashMap) this.LJIIIZ.getValue()).get(str);
        if (file != null && file.exists()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            CampaignLogger.INSTANCE.e("NetAnimationHandler", "loadAnimation assetFile not exit");
            return;
        }
        if (file2 != null && file2.exists()) {
            final Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            final ?? r2 = new ImageAssetDelegate() { // from class: X.0fej
                @Override // com.airbnb.lottie.ImageAssetDelegate
                public final Bitmap fetchBitmap(LottieImageAsset lottieImageAsset) {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = null;
                    if (lottieImageAsset == null) {
                        return null;
                    }
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = true;
                    options.inDensity = applicationContext.getApplicationContext().getResources().getDisplayMetrics().densityDpi;
                    try {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(new File(file.getPath(), lottieImageAsset.getFileName()).getPath(), options);
                        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.ali1.net23.NetAnimationHandler$loadAnimationToMemory$delegate$1", "fetbit", "java/lang/Exception", ProfileManager.VERSION);
                        CampaignLogger.INSTANCE.e("NetAnimationHandler", "setLottie fetchBitmap: " + e);
                        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
                    }
                }
            };
            try {
                LottieTask<LottieComposition> lottieTaskFromJsonInputStream = LottieCompositionFactory.fromJsonInputStream(new FileInputStream(file2), file2.getPath());
                lottieTaskFromJsonInputStream.addListener(new LottieListener() { // from class: X.03uW
                    @Override // com.airbnb.lottie.LottieListener
                    public final void onResult(Object obj) {
                        final LottieComposition lottieComposition = (LottieComposition) obj;
                        final C04CX c04cx = this.LIZ;
                        final String str2 = str;
                        final C1139740fej c1139740fej = r2;
                        ThreadUtilsKt.runOnMainThread(new Function0<Unit>() { // from class: com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationHandler$loadAnimationToMemory$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                C04CX c04cx2 = c04cx;
                                String str3 = str2;
                                C1139740fej c1139740fej2 = c1139740fej;
                                LottieComposition lottieComposition2 = lottieComposition;
                                Intrinsics.checkNotNull(lottieComposition2);
                                c04cx2.getClass();
                                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("replaceImageAssetDelegateAndLottieComposition zipUrl:");
                                sb.append(str3);
                                sb.append(" delegate:");
                                sb.append(c1139740fej2);
                                sb.append(" composition:");
                                sb.append(lottieComposition2);
                                campaignLogger.i("NetAnimationHandler", StringBuilderCache.release(sb));
                                ((HashMap) c04cx2.LJIIJJI.getValue()).put(str3, new Pair(c1139740fej2, lottieComposition2));
                                c04cx2.LIZ(str3, "replace imageAssetDelegateAndLottieComposition");
                                return Unit.INSTANCE;
                            }
                        });
                    }
                });
                lottieTaskFromJsonInputStream.addFailureListener(new LottieListener() { // from class: X.03uV
                    @Override // com.airbnb.lottie.LottieListener
                    public final void onResult(Object obj) {
                        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("changeLottieRes: ");
                        sb.append(obj);
                        campaignLogger.i("NetAnimationHandler", StringBuilderCache.release(sb));
                    }
                });
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.ali1.net23.net24", "loanitmem2", "java/lang/Exception", ProfileManager.VERSION);
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Exception when access json file ");
                sb.append(e);
                campaignLogger.e("NetAnimationHandler", StringBuilderCache.release(sb));
                return;
            }
        }
        CampaignLogger.INSTANCE.e("NetAnimationHandler", "loadAnimation jsonFile not exit");
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [X.0epN] */
    public C04CX(int i, NetAnimationBusinessOwner animationConfig) {
        Intrinsics.checkNotNullParameter(animationConfig, "animationConfig");
        this.LIZ = i;
        this.LIZIZ = animationConfig;
        this.LIZJ = LazyKt__LazyJVMKt.lazy((NetAnimationHandler$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationHandler$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "NetAnimationHandler$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS297S0000000_1.get$arr$(922));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(924));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(921));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(923));
        this.LJIILIIL = new C1107920epP() { // from class: X.0epN
            public long a;

            @Override // X.C1107920epP, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onStart(DownloadInfo downloadInfo) {
                this.a = SystemClock.elapsedRealtime();
            }

            @Override // X.C1107920epP, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPause(DownloadInfo downloadInfo) {
                CampaignLogger.INSTANCE.e("NetAnimationHandler", "CoinManager download failed cause onPause");
                if (downloadInfo != null) {
                    Downloader.getInstance(AppContextManager.INSTANCE.getApplicationContext()).removeSubThreadListener(downloadInfo.getId(), this);
                }
            }

            @Override // X.C1107920epP, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                String targetFilePath;
                File[] fileArrListFiles;
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.a;
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download resource on successed, duration=");
                sb.append(jElapsedRealtime);
                sb.append(" thread:");
                sb.append(ThreadMethodProxy.currentThread());
                campaignLogger.i("NetAnimationHandler", StringBuilderCache.release(sb));
                if (downloadInfo != null && (targetFilePath = downloadInfo.getTargetFilePath()) != null) {
                    String url = downloadInfo.getUrl();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("succeed loadUrl:");
                    sb2.append(url);
                    campaignLogger.i("NetAnimationHandler", StringBuilderCache.release(sb2));
                    Downloader.getInstance(AppContextManager.INSTANCE.getApplicationContext()).removeSubThreadListener(downloadInfo.getId(), this);
                    C04CX c04cx = this.b;
                    if (url == null) {
                        url = "";
                    }
                    synchronized (c04cx) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("onSuccessed: filter json file path:");
                        sb3.append(targetFilePath);
                        campaignLogger.i("NetAnimationHandler", StringBuilderCache.release(sb3));
                        File file = new File(StringsKt__StringsJVMKt.replace$default(targetFilePath, ".zip", "", false, 4, (Object) null));
                        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) {
                            String path = file.getPath();
                            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                            C2315281FdD.LJIIJJI(targetFilePath, path);
                        }
                        C1104304Dm c1104304DmLJI = C04CX.LJI(file);
                        if (c1104304DmLJI.LIZ == null || c1104304DmLJI.LIZIZ == null) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("Lottie resource is invalid. try unzip again. json=");
                            sb4.append(c1104304DmLJI.LIZ);
                            sb4.append(", asset=");
                            sb4.append(c1104304DmLJI.LIZIZ);
                            campaignLogger.e("NetAnimationHandler", StringBuilderCache.release(sb4));
                            C2315281FdD.LJ(file.getAbsolutePath());
                            String path2 = file.getPath();
                            Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
                            C2315281FdD.LJIIJJI(targetFilePath, path2);
                            c1104304DmLJI = C04CX.LJI(file);
                        }
                        if (c1104304DmLJI.LIZ != null && c1104304DmLJI.LIZIZ != null) {
                            ((HashMap) c04cx.LJIIIZ.getValue()).put(url, c1104304DmLJI.LIZ);
                            ((HashMap) c04cx.LJIIJ.getValue()).put(url, c1104304DmLJI.LIZIZ);
                            c04cx.LJ(url);
                            return;
                        } else {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("Lottie resource is invalid. json=");
                            sb5.append(c1104304DmLJI.LIZ);
                            sb5.append(", asset=");
                            sb5.append(c1104304DmLJI.LIZIZ);
                            C04CX.LJFF(new Exception(StringBuilderCache.release(sb5)));
                            return;
                        }
                    }
                }
                C04CX c04cx2 = this.b;
                Exception exc = new Exception("CoinManager download error: path is null");
                c04cx2.getClass();
                C04CX.LJFF(exc);
            }

            @Override // X.C1107920epP, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CoinManager download failed ");
                sb.append(baseException);
                campaignLogger.e("NetAnimationHandler", StringBuilderCache.release(sb));
                C04CX c04cx = this.b;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CoinManager download failed ");
                sb2.append(baseException);
                Exception exc = new Exception(StringBuilderCache.release(sb2));
                c04cx.getClass();
                C04CX.LJFF(exc);
                if (downloadInfo != null) {
                    Downloader.getInstance(AppContextManager.INSTANCE.getApplicationContext()).removeMainThreadListener(downloadInfo.getId(), this);
                }
            }
        };
    }

    public final void LIZIZ(View view, View view2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LottieAnimationView lottieAnimationView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        LIZJ();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d2a)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.clearAnimation();
        }
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d2a);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof LottieAnimationView) && (lottieAnimationView = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            lottieAnimationView.cancelAnimation();
        }
        if (view != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d2b);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.clearAnimation();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d2b);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.clearAnimation();
            }
        }
        if (view2 != null) {
            view2.clearAnimation();
        }
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZJ.getValue(), null);
    }

    public final void LIZLLL(String str, String str2) {
        String path;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        DownloadTask downloadTaskWith = BaseDownloader.with(applicationContext);
        downloadTaskWith.url(str);
        StringBuilder sb = StringBuilderCache.get();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir != null) {
            path = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getPath();
        } else {
            path = null;
        }
        sb.append(path);
        sb.append(File.separator);
        sb.append("coin_net");
        downloadTaskWith.savePath(StringBuilderCache.release(sb));
        downloadTaskWith.monitorScene("ug_coin_base_manager");
        downloadTaskWith.setCacheLifeTimeMax(1209600L);
        downloadTaskWith.retryCount(2);
        downloadTaskWith.md5(str2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str2);
        sb2.append(".zip");
        downloadTaskWith.name(StringBuilderCache.release(sb2));
        downloadTaskWith.addListenerToSameTask(true);
        downloadTaskWith.addDownloadListener(hashCode(), this.LJIILIIL, ListenerType.SUB, true);
        downloadTaskWith.download();
    }

    public final void LIZ(String str, String str2) {
        ImageAssetDelegate imageAssetDelegate;
        Pair pair = (Pair) ((HashMap) this.LJIIJJI.getValue()).get(str);
        LottieComposition lottieComposition = null;
        if (pair != null) {
            imageAssetDelegate = (ImageAssetDelegate) pair.getFirst();
            lottieComposition = (LottieComposition) pair.getSecond();
        } else {
            imageAssetDelegate = null;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("actualShowPlayAnimation enterFrom:");
        sb.append(str2);
        sb.append(" needShowAnimation:");
        sb.append(this.LJIIL);
        sb.append(" delegate:");
        sb.append(imageAssetDelegate);
        sb.append(" composition:");
        sb.append(lottieComposition);
        sb.append(" url:");
        sb.append(str);
        campaignLogger.i("NetAnimationHandler", StringBuilderCache.release(sb));
        if (!C1020003s3.LIZIZ(str) && imageAssetDelegate != null && lottieComposition != null && this.LJIIL) {
            try {
                WeakReference<LottieAnimationView> weakReference = this.LJII;
                Intrinsics.checkNotNull(weakReference);
                LottieAnimationView lottieAnimationView = weakReference.get();
                Intrinsics.checkNotNull(lottieAnimationView);
                LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                lottieAnimationView2.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.04CY
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.a.getClass();
                    }
                });
                lottieAnimationView2.setImageAssetDelegate(imageAssetDelegate);
                lottieAnimationView2.setComposition(lottieComposition);
                if (this.LIZIZ.LIZJ()) {
                    ((NetAnimationCenterHandler) this.LJIIIIZZ.getValue()).LIZIZ(lottieAnimationView2, AFLambdaS297S0000000_1.get$arr$(920));
                } else {
                    lottieAnimationView2.playAnimation();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.ali1.net23.net24", "act3plani", "java/lang/Throwable", ProfileManager.VERSION);
                CampaignLogger.INSTANCE.e("NetAnimationHandler", "actualPlayAnimation wrong, because " + th.getMessage());
            }
            this.LJIIL = false;
        }
    }
}
