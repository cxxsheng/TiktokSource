package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.158o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205135158o implements Observer<String> {
    public final String a;
    public final Function1<String, Unit> b;

    public C205135158o(Function1 doCheck) {
        Intrinsics.checkNotNullParameter(doCheck, "doCheck");
        this.a = "interact";
        this.b = doCheck;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        if (Intrinsics.areEqual(this.a, obj)) {
            this.b.invoke(this.a);
        }
    }
}
