package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X4g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C846950X4g {
    public static final /* synthetic */ int LIZ = 0;

    public static Observable LIZ(final float f, final int i, final int i2, final int i3, final Context context, final int[] colors) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(colors, "colors");
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0X4f
            public final /* synthetic */ int LJ = 5;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Drawable> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, colors);
                if (Build.VERSION.SDK_INT >= 26) {
                    Context context2 = context;
                    int i4 = i;
                    int i5 = i2;
                    int i6 = this.LJ;
                    int i7 = i3;
                    float f2 = f;
                    try {
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i4, i5, Bitmap.Config.ARGB_8888);
                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                        gradientDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                        gradientDrawable.draw(canvas);
                        NativeBlurFilter.iterativeBoxBlur(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, i6, i7);
                        RoundedBitmapDrawable roundedBitmapDrawableCreate = RoundedBitmapDrawableFactory.create(context2.getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                        roundedBitmapDrawableCreate.setCornerRadius(f2);
                        Intrinsics.checkNotNull(roundedBitmapDrawableCreate);
                        gradientDrawable = roundedBitmapDrawableCreate;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mus4.gra5", "gbludra1abon", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                } else {
                    gradientDrawable.setCornerRadius(f);
                }
                emitter.onNext(gradientDrawable);
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }
}
