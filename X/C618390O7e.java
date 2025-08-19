package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O7e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C618390O7e implements InterfaceC618450O7k {
    public final Function1<Boolean, Unit> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C618390O7e(Function1<? super Boolean, Unit> res) {
        Intrinsics.checkNotNullParameter(res, "res");
        this.LIZ = res;
    }

    @Override // X.InterfaceC618450O7k
    public final void LIZ(boolean z) {
        this.LIZ.invoke(Boolean.valueOf(z));
    }
}
