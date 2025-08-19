package X;

import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kzo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C539970Kzo {
    public static String[] LIZ(Resources res, short... indexes) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(res, "res");
        Intrinsics.checkNotNullParameter(indexes, "indexes");
        short[] sArrCopyOf = Arrays.copyOf(indexes, indexes.length);
        String[] stringArray = res.getStringArray(R.array.__res_0x7f030054);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        String[] strArr = new String[sArrCopyOf.length];
        int length = sArrCopyOf.length;
        for (int i = 0; i < length; i++) {
            strArr[i] = stringArray[sArrCopyOf[i]];
        }
        return strArr;
    }
}
