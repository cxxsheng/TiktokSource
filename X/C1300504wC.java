package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04wC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1300504wC {
    public final Function0<Unit> LIZ;
    public final Function1<Integer, Unit> LIZIZ;
    public final Function2<Integer, String, Unit> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1300504wC(Function0<Unit> hidePreview, Function1<? super Integer, Unit> clickRetake, Function2<? super Integer, ? super String, Unit> confirmRetake) {
        Intrinsics.checkNotNullParameter(hidePreview, "hidePreview");
        Intrinsics.checkNotNullParameter(clickRetake, "clickRetake");
        Intrinsics.checkNotNullParameter(confirmRetake, "confirmRetake");
        this.LIZ = hidePreview;
        this.LIZIZ = clickRetake;
        this.LIZJ = confirmRetake;
    }
}
