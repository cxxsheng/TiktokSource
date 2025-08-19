package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03hr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C956803hr {
    public final String LIZ;
    public final boolean LIZIZ;
    public final Aweme LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C956803hr) {
            return CheckNpe.checkEqual(((C956803hr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LongVideoCollectEvent:%s,%s,%s", LIZ());
    }

    public C956803hr(boolean z, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = "landscape";
        this.LIZIZ = z;
        this.LIZJ = aweme;
    }
}
