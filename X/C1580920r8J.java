package X;

import com.bytedance.android.livesdk.interactivity.chatchannel.model.ChannelLinkUserInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r8J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1580920r8J {
    public final ChannelLinkUserInfo.ChannelUserRole LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1580920r8J) {
            return CheckNpe.checkEqual(((C1580920r8J) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChannelLinkUserInfo$ChannelUserInfo:%s,%s", LIZ());
    }

    public C1580920r8J(ChannelLinkUserInfo.ChannelUserRole channelUserRole, boolean z) {
        Intrinsics.checkNotNullParameter(channelUserRole, "channelUserRole");
        this.LIZ = channelUserRole;
        this.LIZIZ = z;
    }
}
