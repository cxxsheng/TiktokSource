package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rJ4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1587590rJ4 {
    public final InterfaceC1587830rJS LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TopAggregateMsgClickSpanEvent:%s", this.LIZ);
    }

    public C1587590rJ4(InterfaceC1587830rJS msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = msg;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1587590rJ4)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1587590rJ4) obj).LIZ}, new Object[]{this.LIZ});
    }
}
