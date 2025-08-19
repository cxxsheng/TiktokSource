package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IQg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470470IQg {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AlbumTagClickEvent:%s", this.LIZ);
    }

    public C470470IQg(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C470470IQg)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C470470IQg) obj).LIZ}, new Object[]{this.LIZ});
    }
}
