package X;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k4u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1309730k4u {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final Function1<? super View, Unit> LJ;

    public C1309730k4u(String title, String tag, int i, int i2, Function1 function1) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = title;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = tag;
        this.LJ = function1;
    }
}
