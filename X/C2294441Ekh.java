package X;

import android.content.Context;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ekh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2294441Ekh {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    public static int LIZLLL(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() <= 7) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        }
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        return (iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor << 24) | (iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor >>> 8);
    }

    public static int LIZ(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int LIZJ(float f, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) ((f * context.getResources().getDisplayMetrics().widthPixels) / 750);
    }
}
