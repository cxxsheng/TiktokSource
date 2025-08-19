package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FyO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411690FyO {
    public final Function0<List<String>> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InpaintingCheckSecurityInput:%s", this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C411690FyO(Function0<? extends List<String>> uriList) {
        Intrinsics.checkNotNullParameter(uriList, "uriList");
        this.LIZ = uriList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C411690FyO)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C411690FyO) obj).LIZ}, new Object[]{this.LIZ});
    }
}
