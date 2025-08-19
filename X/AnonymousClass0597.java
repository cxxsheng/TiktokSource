package X;

import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0597, reason: invalid class name */
/* loaded from: classes23.dex */
public final class AnonymousClass0597 {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final XrRoomInfo LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass0597) {
            return CheckNpe.checkEqual(((AnonymousClass0597) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XrDebugInfoAdapter$XrDebugInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public AnonymousClass0597(String key, String value, boolean z, XrRoomInfo roomInfo, int i) {
        z = (i & 4) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        this.LIZ = key;
        this.LIZIZ = value;
        this.LIZJ = z;
        this.LIZLLL = false;
        this.LJ = roomInfo;
    }
}
