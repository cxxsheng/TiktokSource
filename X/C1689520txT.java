package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0txT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1689520txT {
    public final List<C1689540txV> LIZ = new ArrayList();
    public final List<C1689530txU> LIZIZ = new ArrayList();
    public String LIZJ = "";

    public final void LIZ(Function1<? super C1689530txU, Unit> replaceProvider) {
        Intrinsics.checkNotNullParameter(replaceProvider, "replaceProvider");
        List<C1689530txU> list = this.LIZIZ;
        C1689530txU c1689530txU = new C1689530txU();
        replaceProvider.invoke(c1689530txU);
        ((ArrayList) list).add(c1689530txU);
    }
}
