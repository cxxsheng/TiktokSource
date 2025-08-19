package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gq5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1185220gq5 {
    public final String LIZ;
    public final String LIZIZ;
    public boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1185220gq5) {
            return CheckNpe.checkEqual(((C1185220gq5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FoldLoadMoreData:%s,%s,%s", LIZ());
    }

    public C1185220gq5(String pageLoadMoreScene, String pageLoadMoreUUID) {
        Intrinsics.checkNotNullParameter(pageLoadMoreScene, "pageLoadMoreScene");
        Intrinsics.checkNotNullParameter(pageLoadMoreUUID, "pageLoadMoreUUID");
        this.LIZ = pageLoadMoreScene;
        this.LIZIZ = pageLoadMoreUUID;
        this.LIZJ = false;
    }
}
