package X;

import android.content.Context;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1607, reason: invalid class name */
/* loaded from: classes38.dex */
public final class AnonymousClass1607 {
    public static final boolean LIZ(Integer num) {
        return !LIZLLL(num);
    }

    public static final boolean LIZLLL(Integer num) {
        if (num != null && num.intValue() >= 0) {
            return true;
        }
        return false;
    }

    public static final boolean LIZJ(C160D c160d) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4 = null;
        if (c160d != null) {
            numValueOf = Integer.valueOf(c160d.LIZ);
        } else {
            numValueOf = null;
        }
        if (!LIZLLL(numValueOf)) {
            if (c160d != null) {
                numValueOf2 = Integer.valueOf(c160d.LIZIZ);
            } else {
                numValueOf2 = null;
            }
            if (!LIZLLL(numValueOf2)) {
                if (c160d != null) {
                    numValueOf3 = Integer.valueOf(c160d.LIZJ);
                } else {
                    numValueOf3 = null;
                }
                if (!LIZLLL(numValueOf3)) {
                    if (c160d != null) {
                        numValueOf4 = Integer.valueOf(c160d.LIZLLL);
                    }
                    if (!LIZLLL(numValueOf4)) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public static final String LIZIZ(int i) {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(i / 60.0f);
        if (i < 60) {
            return ResUtilKt.getString(R.string.__res_0x7f116aa6);
        }
        if (iRoundToInt < 60) {
            String string = applicationContext.getString(R.string.__res_0x7f11694f);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(iRoundToInt)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        int i2 = iRoundToInt / 60;
        int i3 = iRoundToInt % 60;
        if (i3 > 0) {
            String string2 = applicationContext.getString(R.string.__res_0x7f11694d);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(i2), Integer.valueOf(i3)}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        String string3 = applicationContext.getString(R.string.__res_0x7f11694e);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String str3 = String.format(string3, Arrays.copyOf(new Object[]{Integer.valueOf(i2)}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        return str3;
    }
}
