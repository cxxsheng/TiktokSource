package X;

import android.view.View;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lLa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1358510lLa {
    public static final float[] LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
        return new float[]{r5[0] + (view.getWidth() / 2.0f), r5[1] + (view.getHeight() / 2.0f)};
    }
}
