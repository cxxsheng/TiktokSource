package X;

import android.view.View;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.194D, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C194D {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        return iArr[1];
    }
}
