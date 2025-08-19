package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ybr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1868320ybr {
    public final Object LIZ;
    public final Object LIZIZ;
    public final InterfaceC1870790yfq<? extends Object> LIZJ;
    public final InterfaceC1868330ybs LIZLLL;
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1868320ybr) {
            return CheckNpe.checkEqual(((C1868320ybr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EvilAttributeMap$EntryValue:%s,%s,%s,%s,%s", LIZ());
    }

    public C1868320ybr(Object key, Object obj, InterfaceC1870790yfq<? extends Object> value, InterfaceC1868330ybs interfaceC1868330ybs, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = key;
        this.LIZIZ = obj;
        this.LIZJ = value;
        this.LIZLLL = interfaceC1868330ybs;
        this.LJ = i;
    }
}
