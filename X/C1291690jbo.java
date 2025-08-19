package X;

import com.ss.android.ugc.aweme.im.bullet.bean.EnumTypeAdapterFactory;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jbo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1291690jbo {
    public final Object LIZ;
    public final EnumTypeAdapterFactory.BasicType LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1291690jbo) {
            return CheckNpe.checkEqual(((C1291690jbo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnumTypeAdapterFactory$ValueType:%s,%s", LIZ());
    }

    public C1291690jbo(Object value, EnumTypeAdapterFactory.BasicType type) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = value;
        this.LIZIZ = type;
    }
}
