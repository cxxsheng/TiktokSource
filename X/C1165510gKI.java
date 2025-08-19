package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gKI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1165510gKI {
    public static final void LIZ(int i, int i2, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (i == 0) {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), i2));
            return;
        }
        Integer numLJI = C1170870gSw.LJI(view.getContext(), i, i2);
        if (numLJI != null) {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), numLJI.intValue()));
        }
    }

    public static final void LIZIZ(TextView textView, int i, int i2) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (i == 0) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), i2));
            return;
        }
        Integer numLJI = C1170870gSw.LJI(textView.getContext(), i, i2);
        if (numLJI != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), numLJI.intValue()));
        }
    }
}
