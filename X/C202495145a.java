package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.route.MLVideoLargeDetailAnim;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.145a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202495145a {
    public static void LIZ(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
        if (z) {
            C202496145b c202496145b = new C202496145b();
            c202496145b.LIZ = r3[1];
            MLVideoLargeDetailAnim.enterParams = c202496145b;
        }
        C202496145b c202496145b2 = new C202496145b();
        c202496145b2.LIZ = r3[1];
        MLVideoLargeDetailAnim.exitParams = c202496145b2;
    }
}
