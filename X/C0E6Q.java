package X;

import com.bytedance.android.ec.yata.common.protocol.data.DownLinkData;
import com.bytedance.android.ec.yata.store.frontier.FrontierMessageHandleType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0E6Q, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E6Q {
    public FrontierMessageHandleType LIZ;
    public final DownLinkData LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0E6Q) {
            return CheckNpe.checkEqual(((C0E6Q) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("YataFrontierMessageData:%s,%s", LIZ());
    }

    public C0E6Q(DownLinkData downLinkData, String str) {
        this.LIZIZ = downLinkData;
        this.LIZJ = str;
    }
}
