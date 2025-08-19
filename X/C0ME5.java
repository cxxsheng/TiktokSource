package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ME5, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0ME5 implements InterfaceC551120Lch {
    public String a = "";

    @Override // X.InterfaceC551120Lch
    public final String getRequestFrom() {
        return this.a;
    }

    @Override // X.InterfaceC551120Lch
    public final void setRequestFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.a = str;
    }

    @Override // X.InterfaceC551120Lch
    public final void addClientExtra(String str, Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
    }
}
