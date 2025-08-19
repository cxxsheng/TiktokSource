package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uw8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1727130uw8 {
    public final InterfaceC1705040uMV LIZ;
    public final List<Message> LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Map<String, String> LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1727130uw8) {
            return CheckNpe.checkEqual(((C1727130uw8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnterPublishPreviewParams:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1727130uw8(InterfaceC1705040uMV sessionInfo, List<Message> msgList, String shootWay, String enterFrom, String entranceFrom, Map<String, String> mobExt) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(msgList, "msgList");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(entranceFrom, "entranceFrom");
        Intrinsics.checkNotNullParameter(mobExt, "mobExt");
        this.LIZ = sessionInfo;
        this.LIZIZ = msgList;
        this.LIZJ = shootWay;
        this.LIZLLL = enterFrom;
        this.LJ = entranceFrom;
        this.LJFF = mobExt;
    }
}
