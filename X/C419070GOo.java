package X;

import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GOo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C419070GOo implements InterfaceC419050GOm {
    public final MaterialDetail LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InspireLoraWallModel:%s", this.LIZ);
    }

    public C419070GOo(MaterialDetail material) {
        Intrinsics.checkNotNullParameter(material, "material");
        this.LIZ = material;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C419070GOo)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C419070GOo) obj).LIZ}, new Object[]{this.LIZ});
    }
}
