package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MCH, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MCH {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Function0<Unit> LIZLLL;

    public C0MCH(String title, String iconUrlLight, String iconUrlDark, Function0 function0) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(iconUrlLight, "iconUrlLight");
        Intrinsics.checkNotNullParameter(iconUrlDark, "iconUrlDark");
        this.LIZ = title;
        this.LIZIZ = iconUrlLight;
        this.LIZJ = iconUrlDark;
        this.LIZLLL = function0;
    }
}
