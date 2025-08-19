package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.memories.FlashbackEntranceCategory;
import com.ss.android.ugc.aweme.memories.MemoriesEntranceType;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m7R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1388180m7R implements InterfaceC1389380m9N {
    public final MemoriesEntranceType LIZ;
    public final String LIZIZ;
    public final FlashbackEntranceCategory LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final List<MemoriesThemeVideoServerInfo> LJFF;
    public boolean LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlashbackEntranceData(type=");
        sb.append(this.LIZ);
        sb.append(", cover=");
        sb.append(this.LIZIZ);
        sb.append(", category=");
        sb.append(this.LIZJ);
        sb.append(", schema=");
        sb.append(this.LIZLLL);
        sb.append(", version=");
        sb.append(this.LJ);
        sb.append(", themeVideoInfo=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1389380m9N
    public final MemoriesEntranceType getType() {
        return this.LIZ;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ;
        List<MemoriesThemeVideoServerInfo> list = this.LJFF;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                iHashCode = (iHashCode * 31) + ((MemoriesThemeVideoServerInfo) it.next()).hashCode();
            }
        }
        return iHashCode;
    }

    public final boolean equals(Object obj) {
        C1388180m7R c1388180m7R;
        int size;
        if (obj instanceof C1388180m7R) {
            c1388180m7R = (C1388180m7R) obj;
        } else {
            c1388180m7R = null;
        }
        if (c1388180m7R == null || this.LIZ != c1388180m7R.LIZ || !TextUtils.equals(this.LIZIZ, c1388180m7R.LIZIZ) || this.LIZJ != c1388180m7R.LIZJ || !TextUtils.equals(this.LIZLLL, c1388180m7R.LIZLLL) || this.LJ != c1388180m7R.LJ) {
            return false;
        }
        List<MemoriesThemeVideoServerInfo> list = ((C1388180m7R) obj).LJFF;
        List<MemoriesThemeVideoServerInfo> list2 = this.LJFF;
        int size2 = -1;
        if (list2 != null) {
            size = list2.size();
        } else {
            size = -1;
        }
        if (list != null) {
            size2 = list.size();
        }
        if (size != size2) {
            return false;
        }
        List<MemoriesThemeVideoServerInfo> listEmptyList = this.LJFF;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(listEmptyList);
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                mutableSet.remove(it.next());
            }
        }
        if (!mutableSet.isEmpty()) {
            return false;
        }
        return true;
    }

    public C1388180m7R(MemoriesEntranceType type, String cover, FlashbackEntranceCategory category, String schema, int i, List<MemoriesThemeVideoServerInfo> list) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = type;
        this.LIZIZ = cover;
        this.LIZJ = category;
        this.LIZLLL = schema;
        this.LJ = i;
        this.LJFF = list;
    }
}
