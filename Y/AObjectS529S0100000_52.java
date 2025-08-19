package Y;

import X.AbstractViewOnTouchListenerC2384681IGp;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import kotlin.jvm.functions.Function0;

/* loaded from: classes49.dex */
public class AObjectS529S0100000_52 implements Function0 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS529S0100000_52 aObjectS529S0100000_52) {
        ((AbstractViewOnTouchListenerC2384681IGp) aObjectS529S0100000_52.l0).invalidate();
        return null;
    }

    public static final Object invoke$1(AObjectS529S0100000_52 aObjectS529S0100000_52) {
        ((AbstractViewOnTouchListenerC2384681IGp) aObjectS529S0100000_52.l0).invalidate();
        return null;
    }

    public static final Object invoke$2(AObjectS529S0100000_52 aObjectS529S0100000_52) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap((Bitmap) aObjectS529S0100000_52.l0, 270, 67, true);
    }

    public static final Object invoke$3(AObjectS529S0100000_52 aObjectS529S0100000_52) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap((Bitmap) aObjectS529S0100000_52.l0, 270, 67, true);
    }

    public static final Object invoke$4(AObjectS529S0100000_52 aObjectS529S0100000_52) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap((Bitmap) aObjectS529S0100000_52.l0, 168, 67, true);
    }

    public static final Object invoke$5(AObjectS529S0100000_52 aObjectS529S0100000_52) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap((Bitmap) aObjectS529S0100000_52.l0, 270, 67, true);
    }

    public AObjectS529S0100000_52(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
