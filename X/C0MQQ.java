package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.picker.rips.list.content.DataLoadStatus;
import com.ss.android.ugc.aweme.rips.State;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MQQ, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MQQ implements State {
    public final String a;
    public final List<C1842120xvb> b;
    public final boolean c;
    public final DataLoadStatus d;
    public final List<C2192008bb> e;

    public C0MQQ() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MQQ)) {
            return false;
        }
        C0MQQ c0mqq = (C0MQQ) obj;
        return Intrinsics.areEqual(this.a, c0mqq.a) && Intrinsics.areEqual(this.b, c0mqq.b) && this.c == c0mqq.c && this.d == c0mqq.d && Intrinsics.areEqual(this.e, c0mqq.e);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + (this.c ? 1231 : 1237)) * 31) + this.d.hashCode()) * 31;
        List<C2192008bb> list = this.e;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dataList.size:");
        List<C1842120xvb> list = this.b;
        Integer numValueOf2 = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", hasMore:");
        sb.append(this.c);
        sb.append(", dataLoadStatus:");
        sb.append(this.d);
        sb.append(", sectionIndexer.size:");
        List<C2192008bb> list2 = this.e;
        if (list2 != null) {
            numValueOf2 = Integer.valueOf(list2.size());
        }
        sb.append(numValueOf2);
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0MQQ(int i) {
        this("", CollectionsKt__CollectionsKt.emptyList(), false, DataLoadStatus.LOADING_FIRST_PAGE, null);
    }

    public C0MQQ(String keyword, List<C1842120xvb> dataList, boolean z, DataLoadStatus loadStatus, List<C2192008bb> list) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        this.a = keyword;
        this.b = dataList;
        this.c = z;
        this.d = loadStatus;
        this.e = list;
    }

    public static C0MQQ LIZ(C0MQQ c0mqq, String str, List list, boolean z, DataLoadStatus dataLoadStatus, int i) {
        List<C2192008bb> list2;
        DataLoadStatus loadStatus = dataLoadStatus;
        boolean z2 = z;
        List dataList = list;
        String keyword = str;
        if ((i & 1) != 0) {
            keyword = c0mqq.a;
        }
        if ((i & 2) != 0) {
            dataList = c0mqq.b;
        }
        if ((i & 4) != 0) {
            z2 = c0mqq.c;
        }
        if ((i & 8) != 0) {
            loadStatus = c0mqq.d;
        }
        if ((i & 16) != 0) {
            list2 = c0mqq.e;
        } else {
            list2 = null;
        }
        c0mqq.getClass();
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        return new C0MQQ(keyword, dataList, z2, loadStatus, list2);
    }
}
