package X;

import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10W3, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10W3 {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Bundle LIZLLL;
    public final Map<String, String> LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final LifecycleOwner LJII;
    public final C117M LJIIIIZZ;
    public final Function1<C10W4, Unit> LJIIIZ;
    public final boolean LJIIJ;

    public C10W3(C10W2 builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ = builder.LIZ;
        String str = builder.LIZIZ;
        this.LIZIZ = str == null ? "" : str;
        String str2 = builder.LIZJ;
        this.LIZJ = str2 != null ? str2 : "";
        this.LIZLLL = builder.LJ;
        this.LJ = builder.LIZLLL;
        this.LJFF = builder.LJFF;
        this.LJI = builder.LJI;
        this.LJII = builder.LJII;
        this.LJIIIIZZ = builder.LJIIJ;
        this.LJIIIZ = builder.LJIIIZ;
        this.LJIIJ = builder.LJIIIIZZ;
    }
}
