package X;

import X.InterfaceC1406270mac;
import X.InterfaceC19346010ff;
import X.InterfaceC19374810kJ;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10kF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19374410kF<STATE extends InterfaceC19374810kJ<DATA>, DATA extends InterfaceC1406270mac, CONFIG extends InterfaceC19346010ff> {
    public final C19368510jI LIZ;
    public final DATA LIZIZ;
    public final STATE LIZJ;
    public final CONFIG LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19374410kF)) {
            return false;
        }
        C19374410kF c19374410kF = (C19374410kF) obj;
        return Intrinsics.areEqual(this.LIZ, c19374410kF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19374410kF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19374410kF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19374410kF.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        DATA data = this.LIZIZ;
        return ((((iHashCode + (data == null ? 0 : data.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserViewClickParam(context=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", state=");
        sb.append(this.LIZJ);
        sb.append(", config=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19374410kF(C19368510jI context, DATA data, STATE state, CONFIG config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = context;
        this.LIZIZ = data;
        this.LIZJ = state;
        this.LIZLLL = config;
    }
}
