package X;

import androidx.fragment.app.FragmentActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hFT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1200960hFT {
    public final FragmentActivity LIZ;
    public final Object LIZIZ;
    public final Integer LIZJ;
    public final C1201090hFg LIZLLL;
    public final Function0<Unit> LJ;
    public final Function0<Unit> LJFF;
    public final Integer LJI;
    public final Integer LJII;
    public final boolean LJIIIIZZ;

    public C1200960hFT(FragmentActivity activity, Object obj, C1201090hFg mobParams, Function0 function0, Function0 function02, Integer num, int i) {
        boolean z;
        function0 = (i & 32) != 0 ? null : function0;
        function02 = (i & 64) != 0 ? null : function02;
        num = (i & 128) != 0 ? null : num;
        if ((i & 512) != 0) {
            z = true;
        } else {
            z = false;
        }
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.LIZ = activity;
        this.LIZIZ = obj;
        this.LIZJ = null;
        this.LIZLLL = mobParams;
        this.LJ = function0;
        this.LJFF = function02;
        this.LJI = num;
        this.LJII = null;
        this.LJIIIIZZ = z;
    }
}
