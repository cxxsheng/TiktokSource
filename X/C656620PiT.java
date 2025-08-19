package X;

import com.bytedance.android.livesdk.chatroom.model.interact.IMVTab;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PiT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C656620PiT {
    public final IMVTab LIZ;
    public final List<IMVTab> LIZIZ;
    public final C656630PiU LIZJ;

    public C656620PiT() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C656620PiT) {
            return CheckNpe.checkEqual(((C656620PiT) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MvSelectUIState:%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C656620PiT(int i) {
        this((IMVTab) C21248617yr.LIZLLL(IMVTab.class), CollectionsKt__CollectionsKt.emptyList(), new C656630PiU((IMVTab) null, 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C656620PiT(IMVTab defaultTab, List<? extends IMVTab> tabList, C656630PiU tabMvData) {
        Intrinsics.checkNotNullParameter(defaultTab, "defaultTab");
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        Intrinsics.checkNotNullParameter(tabMvData, "tabMvData");
        this.LIZ = defaultTab;
        this.LIZIZ = tabList;
        this.LIZJ = tabMvData;
    }

    public static C656620PiT LIZ(C656620PiT c656620PiT, IMVTab defaultTab, List tabList, C656630PiU tabMvData, int i) {
        if ((i & 1) != 0) {
            defaultTab = c656620PiT.LIZ;
        }
        if ((i & 2) != 0) {
            tabList = c656620PiT.LIZIZ;
        }
        if ((i & 4) != 0) {
            tabMvData = c656620PiT.LIZJ;
        }
        c656620PiT.getClass();
        Intrinsics.checkNotNullParameter(defaultTab, "defaultTab");
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        Intrinsics.checkNotNullParameter(tabMvData, "tabMvData");
        return new C656620PiT(defaultTab, tabList, tabMvData);
    }
}
