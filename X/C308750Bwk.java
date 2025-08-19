package X;

import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bwk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308750Bwk extends AbstractC664820Pvh {
    public final ILinkPlayerInfoBridge LJIIJ;
    public final int LJIIJJI;

    public final Object[] LIZ() {
        return new Object[]{this.LJIIJ, Integer.valueOf(this.LJIIJJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C308750Bwk) {
            return CheckNpe.checkEqual(((C308750Bwk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MultiLinkSelfDisciplineEndViewBinder$SelfDisciplineEndItemData:%s,%s", LIZ());
    }

    public C308750Bwk(int i, ILinkPlayerInfoBridge linkPlayerInfo) {
        Intrinsics.checkNotNullParameter(linkPlayerInfo, "linkPlayerInfo");
        this.LJIIJ = linkPlayerInfo;
        this.LJIIJJI = i;
    }
}
