package X;

import com.bytedance.android.livesdk.chatroom.model.interact.IMVTab;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PiU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C656630PiU {
    public final IMVTab LIZ;
    public final List<C656510PiI> LIZIZ;

    public C656630PiU() {
        this((IMVTab) null, 3);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C656630PiU) {
            return CheckNpe.checkEqual(((C656630PiU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MvSelectTabBean:%s,%s", LIZ());
    }

    public C656630PiU(IMVTab tabName, List<C656510PiI> mvList) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(mvList, "mvList");
        this.LIZ = tabName;
        this.LIZIZ = mvList;
    }

    public /* synthetic */ C656630PiU(IMVTab iMVTab, int i) {
        ArrayList arrayList;
        iMVTab = (i & 1) != 0 ? (IMVTab) C21248617yr.LIZLLL(IMVTab.class) : iMVTab;
        if ((i & 2) != 0) {
            arrayList = new ArrayList();
        } else {
            arrayList = null;
        }
        this(iMVTab, arrayList);
    }
}
