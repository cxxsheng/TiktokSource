package X;

import O.O;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.LottieOnCompositionLoadedListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.io.File;
import java.io.FileInputStream;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zTn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1901760zTn {
    public static final void LIZ(final LottieAnimationView lottieAnimationView, final Function0<Unit> handleAnimationEnd) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        Intrinsics.checkNotNullParameter(handleAnimationEnd, "handleAnimationEnd");
        lottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.03qJ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                lottieAnimationView.removeAnimatorListener(this);
                handleAnimationEnd.invoke();
            }
        });
    }

    public static final boolean LIZIZ(LottieAnimationView lottieAnimationView, String str, String str2, final int i, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        lottieAnimationView.addLottieOnCompositionLoadedListener(new LottieOnCompositionLoadedListener() { // from class: X.0zTo
            @Override // com.airbnb.lottie.LottieOnCompositionLoadedListener
            public final void onCompositionLoaded(LottieComposition lottieComposition) {
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        if (str != null) {
            File file = new File(str);
            if (file.exists()) {
                final String absolutePath = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                lottieAnimationView.setImageAssetDelegate(new ImageAssetDelegate() { // from class: X.0fev
                    @Override // com.airbnb.lottie.ImageAssetDelegate
                    public final Bitmap fetchBitmap(LottieImageAsset lottieImageAsset) {
                        new StringBuilder();
                        String imagePath = O.C(absolutePath, File.separator, lottieImageAsset.getFileName());
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        int i2 = 1;
                        options.inScaled = true;
                        int i3 = i;
                        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(imagePath, options2);
                        int i4 = options2.outWidth / i3;
                        if (i4 > 1) {
                            i2 = i4;
                        }
                        options.inSampleSize = i2;
                        try {
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(imagePath, options);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ba.ut.LottieExtKt$setImagesFromFile$1", "fetbit", "java/lang/Exception", ProfileManager.VERSION);
                            return null;
                        }
                    }
                });
                if (str2 != null) {
                    File file2 = new File(str2);
                    if (file2.exists()) {
                        try {
                            FileInputStream fileInputStream = new FileInputStream(file2);
                            Throwable th = null;
                            try {
                                LottieComposition value = LottieCompositionFactory.fromJsonInputStreamSync(fileInputStream, null).getValue();
                                if (value != null) {
                                    lottieAnimationView.setComposition(value);
                                }
                                CloseableKt.closeFinally(fileInputStream, null);
                                return true;
                            } catch (Throwable th2) {
                                try {
                                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.te.ba.ut.lot8", "secom19ffi", "java/lang/Throwable", ProfileManager.VERSION);
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                                try {
                                    throw th2;
                                } catch (Throwable th4) {
                                    th = th4;
                                    th = th2;
                                    CloseableKt.closeFinally(fileInputStream, th);
                                    throw th;
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ba.ut.lot8", "secom19ffi", "java/lang/Exception", ProfileManager.VERSION);
                            return false;
                        }
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
