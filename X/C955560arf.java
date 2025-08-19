package X;

import android.content.Context;
import com.bytedance.ies.utility.SharedPrefHelper;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0arf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C955560arf {
    public static boolean LIZ(Context context, String spKey) {
        Intrinsics.checkNotNullParameter(spKey, "spKey");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (SharedPrefHelper.LIZIZ(context).LJI(spKey, -1L) < jCurrentTimeMillis - ((TimeZone.getDefault().getRawOffset() + jCurrentTimeMillis) % 86400000)) {
            return true;
        }
        return false;
    }
}
