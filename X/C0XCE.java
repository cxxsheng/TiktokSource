package X;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XCE, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XCE {
    public static final void LIZ(C0XCJ c0xcj, Bundle params) {
        Intrinsics.checkNotNullParameter(c0xcj, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        c0xcj.LIZ = params.getInt("width", -1);
        c0xcj.LIZIZ = params.getInt("height", -1);
        c0xcj.LIZJ = params.getInt("marginLeft", 0);
        c0xcj.LIZLLL = params.getInt("marginTop", 0);
        c0xcj.LJ = params.getInt("marginRight", 0);
        c0xcj.LJFF = params.getInt("marginBottom", 0);
        c0xcj.LJI = params.getInt("paddingLeft", 0);
        c0xcj.LJII = params.getInt("paddingTop", 0);
        c0xcj.LJIIIIZZ = params.getInt("paddingRight", 0);
        c0xcj.LJIIIZ = params.getInt("paddingBottom", 0);
    }
}
