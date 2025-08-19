package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gbA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1175970gbA {
    public static final /* synthetic */ int LIZ = 0;

    public static Integer LIZ(Context context, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            i = R.color.__res_0x7f06189f;
        } else if (C860140Xhx.LIZ()) {
            i = R.color.TextPrimary;
        } else {
            i = R.color.Primary2;
        }
        return C1170870gSw.LIZJ(context, i);
    }

    public static int LIZIZ(Context context, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            i = R.color.__res_0x7f06189f;
        } else if (C860140Xhx.LIZ()) {
            i = R.color.TextPrimary;
        } else {
            i = R.color.Primary2;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
    }
}
