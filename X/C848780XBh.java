package X;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XBh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C848780XBh {
    public static final void LIZ(C848900XBt c848900XBt, Bundle params) {
        Intrinsics.checkNotNullParameter(c848900XBt, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        c848900XBt.LIZ = params.getInt("width", -1);
        c848900XBt.LIZIZ = params.getInt("height", -1);
        c848900XBt.LIZJ = params.getInt("marginLeft", 0);
        c848900XBt.LIZLLL = params.getInt("marginTop", 0);
        c848900XBt.LJ = params.getInt("marginRight", 0);
        c848900XBt.LJFF = params.getInt("marginBottom", 0);
        c848900XBt.LJI = params.getInt("paddingLeft", 0);
        c848900XBt.LJII = params.getInt("paddingTop", 0);
        c848900XBt.LJIIIIZZ = params.getInt("paddingRight", 0);
        c848900XBt.LJIIIZ = params.getInt("paddingBottom", 0);
    }
}
