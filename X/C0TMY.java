package X;

import com.ss.android.ugc.aweme.port.in.publish.IMetadataCacheManager$MediaType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TMY, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TMY {
    public final String LIZ;
    public final IMetadataCacheManager$MediaType LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0TMY) {
            return CheckNpe.checkEqual(((C0TMY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMetadataCacheManager$MediaInfo:%s,%s,%s", LIZ());
    }

    public C0TMY(String uniqueKey, IMetadataCacheManager$MediaType type, String uri) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = uniqueKey;
        this.LIZIZ = type;
        this.LIZJ = uri;
    }
}
