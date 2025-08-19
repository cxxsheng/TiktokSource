package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KkU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C530470KkU implements InterfaceC755650Tdo {
    public final /* synthetic */ Function1<String, Unit> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C530470KkU(Function1<? super String, Unit> function1) {
        this.LIZ = function1;
    }

    @Override // X.InterfaceC755650Tdo
    public final void LIZ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ.invoke(path);
    }

    @Override // X.InterfaceC755650Tdo
    public final void LIZIZ(Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.LIZ.invoke("");
    }
}
