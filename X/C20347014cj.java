package X;

import com.ss.android.ugc.aweme.feed.adapter.load.LoadFactoryEnum;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14cj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20347014cj {
    public final int LIZ;
    public final LoadFactoryEnum LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20347014cj) {
            return CheckNpe.checkEqual(((C20347014cj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedLoadConfig:%s,%s", LIZ());
    }

    public C20347014cj(int i, LoadFactoryEnum loadType) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        this.LIZ = i;
        this.LIZIZ = loadType;
    }
}
