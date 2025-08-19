package X;

import android.content.Context;
import com.GlobalProxyLancet;
import java.util.Arrays;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Qd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1392005Qd {
    @JvmStatic
    public static int LIZ(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
    }

    @JvmStatic
    public static String LIZIZ(Context context, int i, Object... formattedArgs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(formattedArgs, "formattedArgs");
        String string = context.getString(i, Arrays.copyOf(formattedArgs, formattedArgs.length));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
