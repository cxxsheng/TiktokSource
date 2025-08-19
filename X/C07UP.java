package X;

import android.os.Bundle;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07UP, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07UP {
    public String LIZIZ;
    public String LIZJ;
    public String LJ;
    public String LJFF;
    public String LJII;
    public Function1<? super Map<String, String>, Unit> LJIIIZ;
    public Function0<Unit> LJIIJ;
    public Function1<? super Bundle, Unit> LJIIJJI;
    public int LIZ = 1;
    public String[] LIZLLL = new String[0];
    public boolean LJI = true;
    public boolean LJIIIIZZ = true;

    public final boolean equals(Object obj) {
        if (!(obj instanceof C07UP)) {
            return false;
        }
        C07UP c07up = (C07UP) obj;
        if (this.LIZ != c07up.LIZ || !Intrinsics.areEqual(this.LJ, c07up.LJ) || !Intrinsics.areEqual(this.LJFF, c07up.LJFF) || !Intrinsics.areEqual(this.LJII, c07up.LJII)) {
            return false;
        }
        return true;
    }
}
