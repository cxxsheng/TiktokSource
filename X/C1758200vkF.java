package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vkF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758200vkF {
    public final List<C1910280zhX> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DitoTreeNodeWakeUpMessage:%s", this.LIZ);
    }

    public C1758200vkF() {
        this(new ArrayList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1758200vkF(List<? extends C1910280zhX> updateMessage) {
        Intrinsics.checkNotNullParameter(updateMessage, "updateMessage");
        this.LIZ = updateMessage;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1758200vkF)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1758200vkF) obj).LIZ}, new Object[]{this.LIZ});
    }
}
