package X;

import X.C1139810feq;
import X.C1139830fes;
import Y.AFunctionS458S0100000_25;
import Y.AOSubscribeS368S0200000_25;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.airbnb.lottie.ImageAssetDelegateOpt;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.LottieListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0feq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1139810feq {
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0feo] */
    public static void LIZ(WeakReference weakReference, final C1139830fes c1139830fes, String str, final String str2, String str3) {
        FileInputStream fileInputStream;
        final LottieAnimationView lottieAnimationView = (LottieAnimationView) weakReference.get();
        if (lottieAnimationView == null) {
            return;
        }
        final ?? r7 = new ImageAssetDelegateOpt() { // from class: X.0feo
            @Override // com.airbnb.lottie.ImageAssetDelegateOpt
            public final boolean forbidBitmapCopy() {
                return true;
            }

            @Override // com.airbnb.lottie.ImageAssetDelegate
            public final Bitmap fetchBitmap(LottieImageAsset lottieImageAsset) {
                String strLIZLLL;
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = null;
                if (lottieImageAsset == null) {
                    return null;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = lottieAnimationView.getContext().getApplicationContext().getResources().getDisplayMetrics().densityDpi;
                try {
                    if (str2 != null) {
                        strLIZLLL = c1139830fes.LIZLLL() + '/' + str2;
                    } else {
                        strLIZLLL = c1139830fes.LIZLLL();
                    }
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(new File(strLIZLLL, lottieImageAsset.getFileName()).getPath(), options);
                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.cam.ut.lottieutils.LottieResourceLoader$loadIntoView$delegate$1", "fetbit", "java/lang/Exception", ProfileManager.VERSION);
                    CampaignLogger.INSTANCE.e("LottieResourceLoader", "exception when load into view " + e);
                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
                }
            }
        };
        c1139830fes.getClass();
        if (str3 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str3);
            sb.append(".json");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c1139830fes.LIZLLL());
            sb2.append(File.separator);
            sb2.append(strRelease);
            fileInputStream = new FileInputStream(new File(StringBuilderCache.release(sb2)));
        } else {
            File[] fileArrListFiles = new File(c1139830fes.LIZLLL()).listFiles();
            fileInputStream = null;
            if (fileArrListFiles != null) {
                int length = fileArrListFiles.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    File file = fileArrListFiles[i];
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (StringsKt__StringsJVMKt.endsWith$default(name, ".json", false, 2, null)) {
                        fileInputStream = new FileInputStream(file);
                        break;
                    }
                    i++;
                }
            }
        }
        LottieCompositionFactory.fromJsonInputStream(fileInputStream, str).addListener(new LottieListener() { // from class: X.0fep
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Object obj) {
                lottieAnimationView.setImageAssetDelegate(r7);
                lottieAnimationView.setComposition((LottieComposition) obj);
                lottieAnimationView.playAnimation();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(final C1139810feq c1139810feq, LottieAnimationView lottieAnimationView, final String tag, String relativePath, List zipUrl, String md5) {
        File[] fileArrListFiles;
        final String str = "images";
        final String str2 = null;
        Object[] objArr = 0;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        Intrinsics.checkNotNullParameter(zipUrl, "zipUrl");
        Intrinsics.checkNotNullParameter(md5, "md5");
        if (lottieAnimationView != null) {
            final WeakReference weakReference = new WeakReference(lottieAnimationView);
            final C1139830fes c1139830fes = new C1139830fes(tag, relativePath, zipUrl, md5);
            File file = new File(c1139830fes.LJ());
            File file2 = new File(c1139830fes.LIZLLL());
            String str3 = c1139830fes.LIZLLL;
            if (file.exists() && file2.exists() && file2.isDirectory() && (fileArrListFiles = file2.listFiles()) != null && fileArrListFiles.length != 0 && file.exists() && TextUtils.equals(DigestUtils.md5Hex(file), str3)) {
                LIZ(weakReference, c1139830fes, tag, "images", null);
                return;
            }
            Context context = AppContextManager.INSTANCE.getApplicationContext();
            final Object[] objArr2 = objArr == true ? 1 : 0;
            final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.campaign.utils.lottieutils.LottieResourceLoader$loadLottieResourceToView$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C1139810feq c1139810feq2 = this.this$0;
                    WeakReference<LottieAnimationView> weakReference2 = weakReference;
                    C1139830fes c1139830fes2 = c1139830fes;
                    String str4 = tag;
                    String str5 = str;
                    String str6 = str2;
                    c1139810feq2.getClass();
                    C1139810feq.LIZ(weakReference2, c1139830fes2, str4, str5, str6);
                    Function0<Unit> function02 = objArr2;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    return Unit.INSTANCE;
                }
            };
            final ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25((Function0) null, (Function0<Unit>) 429);
            Intrinsics.checkNotNullParameter(context, "context");
            Observable observableRetry = Observable.create(new AOSubscribeS368S0200000_25(c1139830fes, context, 3)).retry(new Predicate<Throwable>() { // from class: X.0fer
                @Override // io.reactivex.functions.Predicate
                public final boolean test(Throwable t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    C1139830fes c1139830fes2 = c1139830fes;
                    if (c1139830fes2.LJ >= c1139830fes2.LIZJ.size() - 1) {
                        return false;
                    }
                    c1139830fes.LJ++;
                    return true;
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableRetry, "retry(...)");
            observableRetry.flatMap(new AFunctionS458S0100000_25(new Function1<String, ObservableSource<? extends Integer>>() { // from class: com.ss.android.ugc.campaign.utils.lottieutils.LottieFileManager$processFileLoad$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ ObservableSource<? extends Integer> invoke(String str4) {
                    final String it = str4;
                    Intrinsics.checkNotNullParameter(it, "it");
                    c1139830fes.getClass();
                    Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.02Ht
                        @Override // io.reactivex.ObservableOnSubscribe
                        public final void subscribe(ObservableEmitter<Integer> it2) {
                            Intrinsics.checkNotNullParameter(it2, "it");
                            try {
                                if (StringsKt__StringsJVMKt.endsWith$default(it, ".zip", false, 2, null)) {
                                    String strSubstring = it.substring(0, StringsKt__StringsKt.lastIndexOf$default((CharSequence) it, ".zip", 0, false, 6, (Object) null));
                                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                    C0HQ2.LIZLLL(new File(it), new File(strSubstring));
                                    it2.onNext(1);
                                    return;
                                }
                                it2.onError(new Throwable("file Path not ended with .zip!"));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.cam.ut.lottieutils.LottieFileManager$unzipFileObservable$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                                it2.onError(e);
                            }
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                    return observableCreate;
                }
            }, 19)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Integer>() { // from class: X.08Ca
                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onComplete() {
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    Function0<Unit> function02 = aLambdaS856S0100000_25;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }

                @Override // io.reactivex.Observer
                public final void onNext(Integer num) {
                    if (num.intValue() > 0) {
                        onComplete();
                    } else {
                        onError(new Throwable("UNKNOWN EXCEPTIION"));
                    }
                }
            });
        }
    }
}
