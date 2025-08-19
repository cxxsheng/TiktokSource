package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r54, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578910r54 {
    public final String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;

    public C1578910r54() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ, Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1578910r54) {
            return CheckNpe.checkEqual(((C1578910r54) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BaseChatChannelUtils$ChatChannelTrackInfo:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1578910r54(int i) {
        this("", "", "", false, "", true);
    }

    public C1578910r54(String createType, String subCreateType, String channelId, boolean z, String createAppId, boolean z2) {
        Intrinsics.checkNotNullParameter(createType, "createType");
        Intrinsics.checkNotNullParameter(subCreateType, "subCreateType");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(createAppId, "createAppId");
        this.LIZ = createType;
        this.LIZIZ = z;
        this.LIZJ = subCreateType;
        this.LIZLLL = channelId;
        this.LJ = createAppId;
        this.LJFF = z2;
    }
}
