package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GBf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C415600GBf implements InterfaceC415550GBa {
    public final List<InterfaceC415570GBc> LIZ;

    @Override // X.InterfaceC415550GBa
    public final List<InterfaceC415570GBc> getList() {
        return this.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C415600GBf(List<? extends InterfaceC415570GBc> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = list;
    }
}
