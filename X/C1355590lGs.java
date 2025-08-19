package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.tools.infosticker.repository.api.ProviderStickerState;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lGs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1355590lGs {
    public final ProviderStickerState LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1355590lGs) {
            return CheckNpe.checkEqual(((C1355590lGs) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProviderStickerInfo:%s,%s", LIZ());
    }

    public C1355590lGs(ProviderStickerState state, String filePath) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.LIZ = state;
        this.LIZIZ = filePath;
    }
}
