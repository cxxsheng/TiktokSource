package X;

import O.O;
import Y.AObjectS39S0000000_32;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sis, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642030sis implements InterfaceC21216617th {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new AObjectS39S0000000_32(3));

    @Override // X.InterfaceC21216617th
    public final String LIZ() {
        return LIZJ();
    }

    public final String LIZJ() {
        Object value = this.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    @Override // X.InterfaceC21216617th
    public final String LIZIZ(C21215217tT request) {
        Intrinsics.checkNotNullParameter(request, "request");
        String strLIZJ = LIZJ();
        String str = File.separator;
        String strC = O.C(strLIZJ, str, request.LIZJ, str);
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        return strC;
    }
}
