package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UaL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778980UaL {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C778980UaL) {
            return CheckNpe.checkEqual(((C778980UaL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoPlayCacheKey:%s,%s,%s", LIZ());
    }

    public C778980UaL(String msgUuid, String url, boolean z) {
        Intrinsics.checkNotNullParameter(msgUuid, "msgUuid");
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = msgUuid;
        this.LIZIZ = url;
        this.LIZJ = z;
    }
}
