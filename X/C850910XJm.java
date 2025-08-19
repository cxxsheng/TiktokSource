package X;

import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XJm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C850910XJm {
    public final Class<?> LIZ;
    public final Class<EzViewHolder<?>> LIZIZ;
    public final C0X20<Object> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C850910XJm) {
            return CheckNpe.checkEqual(((C850910XJm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Type:%s,%s,%s", LIZ());
    }

    public C850910XJm(Class<?> type, Class<EzViewHolder<?>> holderType, C0X20<Object> typeMatcher) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(holderType, "holderType");
        Intrinsics.checkNotNullParameter(typeMatcher, "typeMatcher");
        this.LIZ = type;
        this.LIZIZ = holderType;
        this.LIZJ = typeMatcher;
    }
}
