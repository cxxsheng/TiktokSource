package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F4V, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F4V<Target, Type> extends C1F4T<Target, Type> {
    public final InterfaceC2304971F4a<Target, Type> LIZ;
    public final String LIZIZ;
    public final Type LIZJ;
    public final C1F4Z<Target> LIZLLL;

    @Override // X.C1F4S
    public final InterfaceC2304971F4a<Target, Type> LIZ() {
        return this.LIZ;
    }

    @Override // X.C1F4S
    public final Type getDefaultValue() {
        return this.LIZJ;
    }

    @Override // X.C1F4S
    public final String getName() {
        return this.LIZIZ;
    }

    @Override // X.C1F4S
    public final C1F4Z<Target> getSign() {
        return this.LIZLLL;
    }

    public C1F4V(C2304981F4b accessor, C442700HHl c442700HHl, int i) {
        String name;
        if ((i & 2) != 0) {
            name = accessor.getName();
        } else {
            name = null;
        }
        Object obj = (i & 4) != 0 ? (Type) null : c442700HHl;
        Intrinsics.checkNotNullParameter(accessor, "accessor");
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = accessor;
        this.LIZIZ = name;
        this.LIZJ = (Type) obj;
        this.LIZLLL = null;
    }
}
