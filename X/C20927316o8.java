package X;

import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16o8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20927316o8 {
    public final PlayMode LIZ;
    public final int LIZIZ;
    public final List<String> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20927316o8) {
            return CheckNpe.checkEqual(((C20927316o8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MultiPkLauncher$FirstPkData:%s,%s,%s", LIZ());
    }

    public C20927316o8(PlayMode playMode, int i, List<String> selectAnchorIds) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        Intrinsics.checkNotNullParameter(selectAnchorIds, "selectAnchorIds");
        this.LIZ = playMode;
        this.LIZIZ = i;
        this.LIZJ = selectAnchorIds;
    }
}
