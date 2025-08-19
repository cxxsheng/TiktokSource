package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1011, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1011 {
    public final C1758790vlC LIZ;
    public final C1758790vlC LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass1011) {
            return CheckNpe.checkEqual(((AnonymousClass1011) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RevGameStickerInfo:%s,%s", LIZ());
    }

    public AnonymousClass1011(C1758790vlC stickerInfo, C1758790vlC playerInfo) {
        Intrinsics.checkNotNullParameter(stickerInfo, "stickerInfo");
        Intrinsics.checkNotNullParameter(playerInfo, "playerInfo");
        this.LIZ = stickerInfo;
        this.LIZIZ = playerInfo;
    }
}
