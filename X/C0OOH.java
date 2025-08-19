package X;

import android.view.View;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OOH, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OOH {
    public static final float[] LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
        return new float[]{r5[0] + (view.getWidth() / 2.0f), r5[1] + (view.getHeight() / 2.0f)};
    }
}
