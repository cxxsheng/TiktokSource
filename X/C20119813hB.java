package X;

import android.os.Bundle;
import com.bytedance.android.shopping.api.video.ECPlayerOptions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13hB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20119813hB {
    public static final C13ZW LIZ(ECPlayerOptions eCPlayerOptions) {
        Intrinsics.checkNotNullParameter(eCPlayerOptions, "<this>");
        C13ZW c13zw = new C13ZW();
        c13zw.LJJIJL = eCPlayerOptions.LIZ;
        c13zw.LIZIZ = eCPlayerOptions.getLoop();
        c13zw.LJIILLIIL = eCPlayerOptions.LIZLLL;
        c13zw.LJIIZILJ = eCPlayerOptions.LJ;
        c13zw.LJIILL = eCPlayerOptions.LIZJ;
        Bundle bundle = eCPlayerOptions.LJIIIIZZ;
        if (bundle != null) {
            c13zw.LJJJJI = bundle;
            c13zw.LJJJJJ = true;
            c13zw.LJJJJ = true;
        }
        return c13zw;
    }
}
