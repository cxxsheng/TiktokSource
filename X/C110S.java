package X;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.110S, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C110S {
    public final String LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final Function1<View, Unit> LIZLLL;

    public C110S(int i, String text, Function1 onClick, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.LIZ = text;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = onClick;
    }
}
