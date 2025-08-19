package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GhB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C426500GhB {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(long j) {
        if (j >= 100000000) {
            DecimalFormat decimalFormat = new DecimalFormat("0.0");
            decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
            String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11177e, decimalFormat.format(Float.valueOf(j / 1.0E8f)));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (j >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            DecimalFormat decimalFormat2 = new DecimalFormat("0.0");
            decimalFormat2.setRoundingMode(RoundingMode.HALF_UP);
            String string2 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f111780, decimalFormat2.format(Float.valueOf(j / 10000.0f)));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        return String.valueOf(j);
    }
}
