package X;

import android.content.Context;
import android.widget.TextView;
import com.GlobalProxyLancet;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YWv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C879860YWv {
    public static WeakReference<Context> LIZ = new WeakReference<>(null);

    public static int LIZ(int i) {
        Context context = LIZ.get();
        if (context == null) {
            return 0;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
    }

    public static void LIZIZ(int i, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.setTextColor(LIZ(i));
    }
}
