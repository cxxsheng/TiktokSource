package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xh7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C859620Xh7 {
    public final ArrayList<? extends CharSequence> LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C859620Xh7) {
            return CheckNpe.checkEqual(((C859620Xh7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TextSwitcherDataSpec:%s,%s", LIZ());
    }

    public C859620Xh7(ArrayList textList) {
        Intrinsics.checkNotNullParameter(textList, "textList");
        this.LIZ = textList;
        this.LIZIZ = 0;
    }
}
