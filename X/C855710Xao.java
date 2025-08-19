package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xao, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C855710Xao {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LongPressPanelSelectItemChangeEvent:%s", this.LIZ);
    }

    public C855710Xao(String selectedItem) {
        Intrinsics.checkNotNullParameter(selectedItem, "selectedItem");
        this.LIZ = selectedItem;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C855710Xao)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C855710Xao) obj).LIZ}, new Object[]{this.LIZ});
    }
}
