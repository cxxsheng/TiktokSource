package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gLh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166380gLh {
    public static int LIZ;
    public static int LIZIZ;

    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGPrimary);
        Integer numLIZJ = C1170870gSw.LIZJ(context, R.color.BGPrimary);
        if (numLIZJ != null) {
            LIZIZ = numLIZJ.intValue();
        }
    }
}
