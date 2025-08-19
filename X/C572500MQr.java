package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MQr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C572500MQr implements State {
    public final List<C2166608Ub> a;
    public final boolean b;

    public final Object[] LIZ() {
        return new Object[]{this.a, Boolean.valueOf(this.b)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C572500MQr) {
            return CheckNpe.checkEqual(((C572500MQr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ConsultTrayState:%s,%s", LIZ());
    }

    public C572500MQr() {
        this(new ArrayList(), false);
    }

    public C572500MQr(List<C2166608Ub> dataList, boolean z) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.a = dataList;
        this.b = z;
    }
}
