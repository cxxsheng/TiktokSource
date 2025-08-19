package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d3i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039910d3i implements InterfaceC961310b0w {
    public final UrlModel LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1039910d3i) {
            return CheckNpe.checkEqual(((C1039910d3i) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AvatarVHComponentState:%s,%s", LIZ());
    }

    public C1039910d3i(UrlModel urlModel, String contentDescription) {
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        this.LIZ = urlModel;
        this.LIZIZ = contentDescription;
    }
}
