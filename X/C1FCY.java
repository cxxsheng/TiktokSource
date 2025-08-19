package X;

import android.graphics.Typeface;
import com.ss.android.ugc.tools.AVViewConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FCY, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FCY implements C1FCZ {
    public InterfaceC831610Wd2 LIZ;
    public Function0<? extends Typeface> LIZIZ;
    public Function1<? super AVViewConfig, Unit> LIZJ;
    public Function1<? super C1FCZ, Unit> LIZLLL;

    @Override // X.C1FCZ
    public final Function0<Typeface> LIZLLL() {
        LJFF();
        return this.LIZIZ;
    }

    @Override // X.C1FCZ
    public final InterfaceC831610Wd2 LJ() {
        LJFF();
        return this.LIZ;
    }

    @Override // X.C1FCZ
    public final Function1<AVViewConfig, Unit> vg() {
        LJFF();
        return this.LIZJ;
    }

    public final void LJFF() {
        if (this.LIZLLL != null) {
            synchronized (this) {
                Function1<? super C1FCZ, Unit> function1 = this.LIZLLL;
                if (function1 != null) {
                    Intrinsics.checkNotNull(function1);
                    function1.invoke(this);
                }
                this.LIZLLL = null;
            }
        }
    }

    @Override // X.C1FCZ
    public final void LIZ(C2313431FaE provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZIZ = provider;
    }

    @Override // X.C1FCZ
    public final void LIZIZ(C2313441FaF configure) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        this.LIZJ = configure;
    }

    @Override // X.C1FCZ
    public final void LIZJ(InterfaceC831610Wd2 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = source;
    }
}
