package X;

import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14MU, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14MU implements InterfaceC534800KrT {
    public final Aweme LIZ;
    public final LightenImageRequestBuilder LIZIZ;
    public final int LIZJ;

    public /* synthetic */ C14MU() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14MU) {
            return CheckNpe.checkEqual(((C14MU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CoverRequestEvent:%s,%s,%s", LIZ());
    }

    public C14MU(int i, LightenImageRequestBuilder builder, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ = aweme;
        this.LIZIZ = builder;
        this.LIZJ = i;
    }
}
