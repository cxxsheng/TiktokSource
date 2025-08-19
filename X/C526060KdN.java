package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KdN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C526060KdN {
    public final List<MyMediaModel> LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final Map<String, C526220Kdd> LIZLLL;

    public C526060KdN() {
        this(null, false, null, null, 15);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaRefreshData(mediaModelList=");
        sb.append(this.LIZ);
        sb.append(", allRefresh=");
        sb.append(this.LIZIZ);
        sb.append(", folderKey=");
        sb.append(this.LIZJ);
        sb.append(", searchCategoryTagMap=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        int i;
        int iHashCode = this.LIZ.hashCode() * 31;
        if (this.LIZIZ) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i2 = iHashCode + i;
        Map<String, C526220Kdd> map = this.LIZLLL;
        if (map != null) {
            return (i2 * 31) + map.hashCode();
        }
        return i2;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        Integer numValueOf;
        Map<String, C526220Kdd> map;
        if (this == obj) {
            return true;
        }
        C526060KdN c526060KdN = C0QM5.LIZ;
        if (this == c526060KdN && obj != c526060KdN) {
            return false;
        }
        Integer numValueOf2 = null;
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C526060KdN.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.utils.MediaRefreshData");
        C526060KdN c526060KdN2 = (C526060KdN) obj;
        if (this.LIZIZ != c526060KdN2.LIZIZ || this.LIZ.size() != c526060KdN2.LIZ.size()) {
            return false;
        }
        Map<String, C526220Kdd> map2 = this.LIZLLL;
        if (map2 != null) {
            numValueOf = Integer.valueOf(map2.size());
        } else {
            numValueOf = null;
        }
        Map<String, C526220Kdd> map3 = c526060KdN2.LIZLLL;
        if (map3 != null) {
            numValueOf2 = Integer.valueOf(map3.size());
        }
        if (!Intrinsics.areEqual(numValueOf, numValueOf2)) {
            return false;
        }
        Iterator<T> it = this.LIZ.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            if (c526060KdN2.LIZ.get(i) != it.next()) {
                return false;
            }
            i = i2;
        }
        if (this.LIZLLL == null || !(!r0.isEmpty()) || (map = c526060KdN2.LIZLLL) == null || !(!map.isEmpty())) {
            return false;
        }
        Set<String> setKeySet = c526060KdN2.LIZLLL.keySet();
        int i3 = 0;
        for (Object obj2 : this.LIZLLL.keySet()) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (!Intrinsics.areEqual(obj2, CollectionsKt___CollectionsKt.elementAt(setKeySet, i3)) || !Intrinsics.areEqual(this.LIZLLL.get(obj2), c526060KdN2.LIZLLL.get(obj2))) {
                return false;
            }
            i3 = i4;
        }
        return true;
    }

    public C526060KdN(List mediaModelList, boolean z, String folderKey, Map map, int i) {
        mediaModelList = (i & 1) != 0 ? new ArrayList() : mediaModelList;
        z = (i & 2) != 0 ? true : z;
        folderKey = (i & 4) != 0 ? "" : folderKey;
        map = (i & 8) != 0 ? null : map;
        Intrinsics.checkNotNullParameter(mediaModelList, "mediaModelList");
        Intrinsics.checkNotNullParameter(folderKey, "folderKey");
        this.LIZ = mediaModelList;
        this.LIZIZ = z;
        this.LIZJ = folderKey;
        this.LIZLLL = map;
    }
}
