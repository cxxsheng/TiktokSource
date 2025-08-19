package X;

import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ssQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1647950ssQ {
    public final List<IGiftPage> LIZ;
    public final Map<IGiftPage, Map<Integer, List<AbsPanel<?>>>> LIZIZ;
    public final List<C1648220ssr> LIZJ;
    public final List<List<AbsPanel<?>>> LIZLLL;
    public final Map<Integer, Integer> LJ;
    public final boolean LJFF;

    public C1647950ssQ() {
        this(null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1647950ssQ)) {
            return false;
        }
        C1647950ssQ c1647950ssQ = (C1647950ssQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1647950ssQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1647950ssQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1647950ssQ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1647950ssQ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1647950ssQ.LJ) && this.LJFF == c1647950ssQ.LJFF;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        List<C1648220ssr> list = this.LIZJ;
        return ((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GiftListData(giftPages=");
        sb.append(this.LIZ);
        sb.append(", mGiftPanelMap=");
        sb.append(this.LIZIZ);
        sb.append(", propPanels=");
        sb.append(this.LIZJ);
        sb.append(", mGiftAllList=");
        sb.append(this.LIZLLL);
        sb.append(", tabToPageMap=");
        sb.append(this.LJ);
        sb.append(", isSend=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1647950ssQ(List list, int i) {
        ArrayList arrayList;
        HashMap map;
        ArrayList arrayList2;
        List list2 = list;
        if ((i & 1) != 0) {
            arrayList = new ArrayList();
        } else {
            arrayList = null;
        }
        if ((i & 2) != 0) {
            map = new HashMap();
        } else {
            map = null;
        }
        list2 = (i & 4) != 0 ? null : list2;
        if ((i & 8) != 0) {
            arrayList2 = new ArrayList();
        } else {
            arrayList2 = null;
        }
        this(arrayList, map, list2, arrayList2, (i & 16) != 0 ? new HashMap() : null, false);
    }

    public static C1647950ssQ LIZ(C1647950ssQ c1647950ssQ, List list, List list2, boolean z, int i) {
        Map<IGiftPage, Map<Integer, List<AbsPanel<?>>>> mGiftPanelMap;
        List<List<AbsPanel<?>>> mGiftAllList;
        boolean z2 = z;
        List list3 = list2;
        List giftPages = list;
        if ((i & 1) != 0) {
            giftPages = c1647950ssQ.LIZ;
        }
        Map<Integer, Integer> tabToPageMap = null;
        if ((i & 2) != 0) {
            mGiftPanelMap = c1647950ssQ.LIZIZ;
        } else {
            mGiftPanelMap = null;
        }
        if ((i & 4) != 0) {
            list3 = c1647950ssQ.LIZJ;
        }
        if ((i & 8) != 0) {
            mGiftAllList = c1647950ssQ.LIZLLL;
        } else {
            mGiftAllList = null;
        }
        if ((i & 16) != 0) {
            tabToPageMap = c1647950ssQ.LJ;
        }
        if ((i & 32) != 0) {
            z2 = c1647950ssQ.LJFF;
        }
        Intrinsics.checkNotNullParameter(giftPages, "giftPages");
        Intrinsics.checkNotNullParameter(mGiftPanelMap, "mGiftPanelMap");
        Intrinsics.checkNotNullParameter(mGiftAllList, "mGiftAllList");
        Intrinsics.checkNotNullParameter(tabToPageMap, "tabToPageMap");
        return new C1647950ssQ(giftPages, mGiftPanelMap, list3, mGiftAllList, tabToPageMap, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1647950ssQ(List<? extends IGiftPage> giftPages, Map<IGiftPage, Map<Integer, List<AbsPanel<?>>>> mGiftPanelMap, List<? extends C1648220ssr> list, List<List<AbsPanel<?>>> mGiftAllList, Map<Integer, Integer> tabToPageMap, boolean z) {
        Intrinsics.checkNotNullParameter(giftPages, "giftPages");
        Intrinsics.checkNotNullParameter(mGiftPanelMap, "mGiftPanelMap");
        Intrinsics.checkNotNullParameter(mGiftAllList, "mGiftAllList");
        Intrinsics.checkNotNullParameter(tabToPageMap, "tabToPageMap");
        this.LIZ = giftPages;
        this.LIZIZ = mGiftPanelMap;
        this.LIZJ = list;
        this.LIZLLL = mGiftAllList;
        this.LJ = tabToPageMap;
        this.LJFF = z;
    }
}
