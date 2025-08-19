package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ar6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C955210ar6 {
    public final C955190ar4 LIZ;
    public final C955190ar4 LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C955210ar6) {
            return CheckNpe.checkEqual(((C955210ar6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoadInfo:%s,%s", LIZ());
    }

    public C955210ar6(C955190ar4 shop, C955190ar4 honourWall) {
        Intrinsics.checkNotNullParameter(shop, "shop");
        Intrinsics.checkNotNullParameter(honourWall, "honourWall");
        this.LIZ = shop;
        this.LIZIZ = honourWall;
    }
}
