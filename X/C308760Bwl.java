package X;

import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bwl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308760Bwl extends AbstractC664820Pvh {
    public final ILinkPlayerInfoBridge LJIIJ;
    public final int LJIIJJI;

    public final Object[] LIZ() {
        return new Object[]{this.LJIIJ, Integer.valueOf(this.LJIIJJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C308760Bwl) {
            return CheckNpe.checkEqual(((C308760Bwl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MultiLinkPaidViewBinder$PaidItemData:%s,%s", LIZ());
    }

    public C308760Bwl(int i, ILinkPlayerInfoBridge linkPlayerInfo) {
        Intrinsics.checkNotNullParameter(linkPlayerInfo, "linkPlayerInfo");
        this.LJIIJ = linkPlayerInfo;
        this.LJIIJJI = i;
    }
}
