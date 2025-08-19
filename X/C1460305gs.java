package X;

import androidx.core.util.Consumer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05gs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1460305gs implements Consumer {
    public final /* synthetic */ Function1 LIZ;

    public C1460305gs(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.LIZ = function;
    }

    @Override // androidx.core.util.Consumer
    public final /* synthetic */ void accept(Object obj) {
        this.LIZ.invoke(obj);
    }
}
