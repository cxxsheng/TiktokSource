package X;

import androidx.compose.ui.semantics.SemanticsProperties;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0Ed8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373030Ed8 extends C0FK7 implements C0FKV {
    public boolean n;
    public String o;
    public C393320FNn p;
    public Function0<Unit> q;
    public String r = null;
    public Function0<Unit> s = null;

    @Override // X.C0FKV
    public final /* synthetic */ boolean LJIILLIIL() {
        return false;
    }

    @Override // X.C0FKV
    public final boolean LJLJLLL() {
        return true;
    }

    @Override // X.C0FKV
    public final void LJJZZIII(C0FLM c0flm) {
        C393320FNn c393320FNn = this.p;
        if (c393320FNn != null) {
            Intrinsics.checkNotNull(c393320FNn);
            C0FLS.LIZJ(c0flm, c393320FNn.LIZ);
        }
        String str = this.o;
        ALambdaS839S0100000_8 aLambdaS839S0100000_8 = new ALambdaS839S0100000_8(this, 6);
        KProperty<Object>[] kPropertyArr = C0FLS.LIZ;
        c0flm.LIZ(C392760FLj.LIZIZ, new C392750FLi(str, aLambdaS839S0100000_8));
        if (this.s != null) {
            c0flm.LIZ(C392760FLj.LIZJ, new C392750FLi(this.r, new ALambdaS839S0100000_8(this, 7)));
        }
        if (!this.n) {
            c0flm.LIZ(SemanticsProperties.LJIIIZ, Unit.INSTANCE);
        }
    }

    public C373030Ed8(boolean z, String str, C393320FNn c393320FNn, Function0 function0) {
        this.n = z;
        this.o = str;
        this.p = c393320FNn;
        this.q = function0;
    }
}
