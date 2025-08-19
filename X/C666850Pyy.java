package X;

import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.SeatUpdateType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pyy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C666850Pyy {
    public final String LIZ;
    public final SeatUpdateType LIZIZ;
    public final List<C665270PwQ> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C666850Pyy) {
            return CheckNpe.checkEqual(((C666850Pyy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SeatExtraObject:%s,%s,%s", LIZ());
    }

    public C666850Pyy(String bizId, SeatUpdateType type, List<C665270PwQ> itemList) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        this.LIZ = bizId;
        this.LIZIZ = type;
        this.LIZJ = itemList;
    }
}
