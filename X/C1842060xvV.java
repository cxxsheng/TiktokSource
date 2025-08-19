package X;

import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* renamed from: X.0xvV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1842060xvV implements C0LUB<IMContact, C1842120xvb> {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final Function3<IMContact, Boolean, String, String> LIZJ;
    public final boolean LIZLLL;
    public final Function1<IMContact, String> LJ;

    @Override // X.C0LUB
    public final Object LIZIZ(C0LUJ c0luj, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    @Override // X.C0LUB
    public final Object LIZJ(C0LUJ c0luj, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(X.C0LUJ r16, com.ss.android.ugc.aweme.im.service.model.IMContact r17) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1842060xvV.LIZLLL(X.0LUJ, com.ss.android.ugc.aweme.im.service.model.IMContact):java.lang.Object");
    }

    @Override // X.C0LUB
    public final /* bridge */ /* synthetic */ Object LIZ(C0LUJ c0luj, IMContact iMContact, Continuation<? super C1842120xvb> continuation) {
        return LIZLLL(c0luj, iMContact);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1842060xvV(boolean z, boolean z2, Function3<? super IMContact, ? super Boolean, ? super String, String> function3, boolean z3, Function1<? super IMContact, String> function1) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = function3;
        this.LIZLLL = z3;
        this.LJ = function1;
    }

    public /* synthetic */ C1842060xvV(boolean z, boolean z2, Function3 function3, Function1 function1, int i) {
        this(z, (i & 2) != 0 ? false : z2, (Function3<? super IMContact, ? super Boolean, ? super String, String>) ((i & 4) != 0 ? null : function3), false, (Function1<? super IMContact, String>) ((i & 16) == 0 ? function1 : null));
    }
}
