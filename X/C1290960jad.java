package X;

import com.bytedance.android.bcm.impl.paramcheck.EnumTypeAdapterFactory;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0jad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1290960jad {
    public final Object LIZ;
    public final EnumTypeAdapterFactory.BasicType LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1290960jad) {
            return CheckNpe.checkEqual(((C1290960jad) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnumTypeAdapterFactory$ValueType:%s,%s", LIZ());
    }

    public C1290960jad(Object obj, EnumTypeAdapterFactory.BasicType basicType) {
        this.LIZ = obj;
        this.LIZIZ = basicType;
    }
}
