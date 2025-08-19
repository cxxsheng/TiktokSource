package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rvm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715830Rvm {
    public C0S0X LIZ;
    public final List<C0S0Y> LIZIZ = new ArrayList();

    public final void LIZ(CharSequence title, Integer num, Function1 function1) {
        Intrinsics.checkNotNullParameter(title, "title");
        ((ArrayList) this.LIZIZ).add(new C0S0Y(title, num, false, null, function1));
    }
}
