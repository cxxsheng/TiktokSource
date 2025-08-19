package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.129G, reason: invalid class name */
/* loaded from: classes35.dex */
public class C129G implements C129V {
    public InterfaceC197421125w a;

    @Override // X.C129V
    public void onRemove() {
        this.a = null;
    }

    @Override // X.C129V
    public void LIZ(InterfaceC197421125w runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        this.a = runtime;
    }
}
