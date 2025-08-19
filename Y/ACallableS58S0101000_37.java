package Y;

import X.C1900180zRF;
import X.C1900210zRI;
import android.content.Context;
import android.content.res.Resources;
import com.airbnb.lottie.LottieCompositionFactory;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.InputStream;
import java.util.concurrent.Callable;

/* loaded from: classes32.dex */
public class ACallableS58S0101000_37 implements Callable {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS58S0101000_37 aCallableS58S0101000_37) {
        return LottieCompositionFactory.fromRawResSync((Context) aCallableS58S0101000_37.l0, aCallableS58S0101000_37.i1);
    }

    public static final Object call$1(ACallableS58S0101000_37 aCallableS58S0101000_37) throws Resources.NotFoundException {
        Context context = (Context) aCallableS58S0101000_37.l0;
        int i = aCallableS58S0101000_37.i1;
        try {
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("rawRes_");
            sb.append(i);
            return C1900210zRI.LIZJ(inputStreamOpenRawResource, StringBuilderCache.release(sb), true);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.lot.LottieCompositionFactory", "fromRawResSync", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            return new C1900180zRF(e);
        }
    }

    public ACallableS58S0101000_37(Context context, int i, int i2) {
        this.$t = i2;
        this.l0 = context;
        this.i1 = i;
    }
}
