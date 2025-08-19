package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07pe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2024307pe {
    public final List<String> LIZ;

    public C2024307pe() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BubbleContent:%s", this.LIZ);
    }

    public /* synthetic */ C2024307pe(int i) {
        this((List<String>) CollectionsKt__CollectionsKt.emptyList());
    }

    public C2024307pe(List<String> uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ = uid;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2024307pe)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2024307pe) obj).LIZ}, new Object[]{this.LIZ});
    }
}
