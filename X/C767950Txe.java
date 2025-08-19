package X;

import com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Txe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C767950Txe {
    public final List<AbsUnifyEditorFunctionalItem> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BaseUnifyEditorFunctionalItemContainerState:%s", this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C767950Txe(List<? extends AbsUnifyEditorFunctionalItem> installedItems) {
        Intrinsics.checkNotNullParameter(installedItems, "installedItems");
        this.LIZ = installedItems;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C767950Txe)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C767950Txe) obj).LIZ}, new Object[]{this.LIZ});
    }
}
