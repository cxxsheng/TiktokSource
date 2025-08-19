package Y;

import X.C329550CpC;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ConsumerC;
import com.bytedance.android.ec.core.utils.ECLiveImageUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class AOSubscribeS8S1001000_7 implements ObservableOnSubscribe {
    public final int $t;
    public int i1;
    public String s0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<C329550CpC> observableEmitter) {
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
        }
    }

    public static final void subscribe$0(AOSubscribeS8S1001000_7 aOSubscribeS8S1001000_7, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final String str = aOSubscribeS8S1001000_7.s0;
        final int i = aOSubscribeS8S1001000_7.i1;
        ECLiveImageUtils.loadBitmapSynchronized(str, 0, 0, new ConsumerC() { // from class: X.0CkH
            @Override // com.bytedance.android.ec.core.utils.ConsumerC
            public final void accept(Object obj) {
                Bitmap bitmap = (Bitmap) obj;
                if (!emitter.isDisposed()) {
                    if (bitmap == null) {
                        ObservableEmitter<C329550CpC> observableEmitter = emitter;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("load remote url fails: ");
                        sb.append(str);
                        observableEmitter.onError(new Throwable(StringBuilderCache.release(sb)));
                        return;
                    }
                    emitter.onNext(new C329550CpC(i, str, bitmap));
                    emitter.onComplete();
                }
            }
        });
    }

    public static final void subscribe$1(AOSubscribeS8S1001000_7 aOSubscribeS8S1001000_7, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final String str = aOSubscribeS8S1001000_7.s0;
        final int i = aOSubscribeS8S1001000_7.i1;
        ECLiveImageUtils.loadBitmapSynchronized(str, 0, 0, new ConsumerC() { // from class: X.0Ckh
            @Override // com.bytedance.android.ec.core.utils.ConsumerC
            public final void accept(Object obj) {
                Bitmap bitmap = (Bitmap) obj;
                if (!emitter.isDisposed()) {
                    if (bitmap == null) {
                        ObservableEmitter<AbstractC326850Ckq> observableEmitter = emitter;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("load remote url fails: ");
                        sb.append(str);
                        observableEmitter.onError(new Throwable(StringBuilderCache.release(sb)));
                        return;
                    }
                    C332590Cu6.LIZ.put(str, new WeakReference<>(bitmap));
                    emitter.onNext(new C326840Ckp(i, bitmap));
                    emitter.onComplete();
                }
            }
        });
    }

    public static final void subscribe$2(AOSubscribeS8S1001000_7 aOSubscribeS8S1001000_7, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(aOSubscribeS8S1001000_7.s0, options);
            options.inJustDecodeBounds = false;
            options.inSampleSize = options.outWidth / aOSubscribeS8S1001000_7.i1;
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(aOSubscribeS8S1001000_7.s0, options);
            int i = aOSubscribeS8S1001000_7.i1;
            int i2 = options.outWidth;
            if (i == i2) {
                emitter.onNext(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
                emitter.onComplete();
            } else {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, i, (int) (((options.outHeight * 1.0f) / i2) * i), true);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
                emitter.onNext(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
                emitter.onComplete();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.vec1.ImagesChooseCoverFragment$loadBitmap$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
            emitter.onError(th);
        }
    }

    public AOSubscribeS8S1001000_7(String str, int i, int i2) {
        this.$t = i2;
        this.s0 = str;
        this.i1 = i;
    }
}
