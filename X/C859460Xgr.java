package X;

import android.content.Context;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.R;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xgr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C859460Xgr {
    public static final String LIZ(long j, Context context) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        String str = "";
        if (j < 100) {
            return "";
        }
        Object[] objArr = new Object[2];
        if (j >= 100000000) {
            strValueOf = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(j / 1.0E8f)}, 1));
            Intrinsics.checkNotNullExpressionValue(strValueOf, "format(...)");
        } else if (j >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            strValueOf = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(j / 10000.0f)}, 1));
            Intrinsics.checkNotNullExpressionValue(strValueOf, "format(...)");
        } else {
            strValueOf = String.valueOf(j);
        }
        objArr[0] = strValueOf;
        if (j >= 100000000) {
            str = "亿";
        } else if (j >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            str = "万";
        }
        objArr[1] = str;
        String string = context.getString(R.string.__res_0x7f1139eb, objArr);
        Intrinsics.checkNotNull(string);
        return string;
    }
}
