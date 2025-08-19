package Y;

import X.C0HQ2;
import X.C2268221DjV;
import X.C445820HTl;
import X.InterfaceC1760420vnp;
import android.app.Application;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes2.dex */
public class AOSubscribeS32S1000000_9 implements ObservableOnSubscribe {
    public final int $t;
    public String s0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Bitmap> observableEmitter) throws Throwable {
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

    public AOSubscribeS32S1000000_9(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }

    public static final void subscribe$0(AOSubscribeS32S1000000_9 aOSubscribeS32S1000000_9, final ObservableEmitter emitter) throws JSONException {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        VEUtils.getVideoFrames(aOSubscribeS32S1000000_9.s0, new int[]{0}, new InterfaceC1760420vnp() { // from class: X.0Gmp
            @Override // X.InterfaceC1760420vnp
            public final boolean processFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(byteBuffer, "byteBuffer");
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(byteBuffer.array()));
                emitter.onNext(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                emitter.onComplete();
                return false;
            }
        });
    }

    public static final void subscribe$1(AOSubscribeS32S1000000_9 aOSubscribeS32S1000000_9, ObservableEmitter emitter) {
        boolean z;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        boolean zLIZ = FileUtils.LIZ(aOSubscribeS32S1000000_9.s0);
        boolean zLIZ2 = C445820HTl.LIZ(aOSubscribeS32S1000000_9.s0);
        if (zLIZ && zLIZ2) {
            z = true;
        } else {
            z = false;
        }
        emitter.onNext(Boolean.valueOf(z));
    }

    public static final void subscribe$4(AOSubscribeS32S1000000_9 aOSubscribeS32S1000000_9, final ObservableEmitter emitter) throws JSONException {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        VEUtils.getVideoFrames(aOSubscribeS32S1000000_9.s0, new int[]{0}, new InterfaceC1760420vnp() { // from class: X.0Gmq
            @Override // X.InterfaceC1760420vnp
            public final boolean processFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(byteBuffer, "byteBuffer");
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(byteBuffer.array()));
                emitter.onNext(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                emitter.onComplete();
                return false;
            }
        });
    }

    public static final void subscribe$2(AOSubscribeS32S1000000_9 aOSubscribeS32S1000000_9, ObservableEmitter it) throws Throwable {
        Intrinsics.checkNotNullParameter(it, "it");
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        C0HQ2.LIZJ(R.raw.live_photo_change_effect, applicationLIZIZ, aOSubscribeS32S1000000_9.s0);
        if (com.ss.android.ugc.tools.utils.FileUtils.LIZJ(aOSubscribeS32S1000000_9.s0)) {
            it.onNext(Boolean.TRUE);
            it.onComplete();
        } else {
            "unzip is error".toString();
            throw new IllegalStateException("unzip is error");
        }
    }

    public static final void subscribe$3(AOSubscribeS32S1000000_9 aOSubscribeS32S1000000_9, ObservableEmitter it) throws Throwable {
        Intrinsics.checkNotNullParameter(it, "it");
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        C0HQ2.LIZJ(R.raw.live_photo_change_effect, applicationLIZIZ, aOSubscribeS32S1000000_9.s0);
        if (com.ss.android.ugc.tools.utils.FileUtils.LIZJ(aOSubscribeS32S1000000_9.s0)) {
            it.onNext(Boolean.TRUE);
            it.onComplete();
        } else {
            "unzip is error".toString();
            throw new IllegalStateException("unzip is error");
        }
    }
}
