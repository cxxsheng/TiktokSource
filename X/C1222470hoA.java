package X;

import android.widget.TextView;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hoA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1222470hoA {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(boolean z, TextView... textViews) {
        String str;
        Intrinsics.checkNotNullParameter(textViews, "textViews");
        if (z) {
            str = "#80FFFFFF";
        } else {
            str = "#80161823";
        }
        for (TextView textView : textViews) {
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            }
        }
    }

    public static void LIZIZ(boolean z, TextView... textViews) {
        String str;
        Intrinsics.checkNotNullParameter(textViews, "textViews");
        if (z) {
            str = "#FFFFFF";
        } else {
            str = "#161823";
        }
        for (TextView textView : textViews) {
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            }
        }
    }
}
