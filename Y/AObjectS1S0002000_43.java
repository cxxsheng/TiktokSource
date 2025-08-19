package Y;

import X.C21167617ln;
import X.C946760adT;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class AObjectS1S0002000_43 implements Function1 {
    public final int $t;
    public int i0;
    public int i1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public AObjectS1S0002000_43(int i, int i2) {
        this.$t = i2;
        this.i0 = OpenOptimizeTakePhotoMaxW.OPTION_W;
        this.i1 = i;
    }

    public static final Object invoke$0(AObjectS1S0002000_43 aObjectS1S0002000_43, Object obj) {
        int i = aObjectS1S0002000_43.i0;
        int i2 = aObjectS1S0002000_43.i1;
        Bitmap it = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(it, i, i2, false);
    }

    public static final Object invoke$1(AObjectS1S0002000_43 aObjectS1S0002000_43, Object obj) {
        int i = aObjectS1S0002000_43.i0;
        int i2 = aObjectS1S0002000_43.i1;
        JSONObject extra = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(extra, "extra");
        C946760adT.LIZ(extra, C21167617ln.LIZ(i, i2));
        return Unit.INSTANCE;
    }

    public AObjectS1S0002000_43(int i, int i2, int i3) {
        this.$t = i3;
        this.i0 = i;
        this.i1 = i2;
    }
}
