package X;

import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* renamed from: X.0X9n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C848320X9n {
    public long LIZ;
    public long LIZIZ;
    public final Set<IDanmakuItem> LIZJ;
    public final ArrayList<IDanmakuItem> LIZLLL;
    public final Set<IDanmakuItem> LJ;
    public final Map<Integer, Integer> LJFF;
    public final Map<Integer, Integer> LJI;

    public C848320X9n() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C848320X9n) {
            return CheckNpe.checkEqual(((C848320X9n) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DanmakuStaticCompat$Statics:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C848320X9n(Object obj) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList<IDanmakuItem> arrayList = new ArrayList<>(100);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        this.LIZ = 0L;
        this.LIZIZ = 0L;
        this.LIZJ = linkedHashSet;
        this.LIZLLL = arrayList;
        this.LJ = linkedHashSet2;
        this.LJFF = linkedHashMap;
        this.LJI = linkedHashMap2;
    }
}
