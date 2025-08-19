package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mHS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1394390mHS {
    public final String LIZ;
    public final InterfaceC1815200xEB LIZIZ;
    public final String LIZJ;
    public String LIZLLL;
    public Map<String, Float> LJ;
    public String LJFF;
    public int LJI;

    public final int hashCode() {
        return this.LIZJ.hashCode();
    }

    public final String LIZIZ() {
        if (this.LJ.isEmpty()) {
            return "";
        }
        Map<String, Float> map = this.LJ;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, Float> entry : map.entrySet()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(entry.getKey());
            sb.append(':');
            sb.append(entry.getValue().floatValue());
            arrayList.add(StringBuilderCache.release(sb));
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, "|", null, null, 0, null, null, 62, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XQBeautyModel(effectID='");
        sb.append(this.LIZ);
        sb.append("', resourceId=");
        sb.append(this.LIZJ);
        sb.append("  name='");
        sb.append(this.LJFF);
        sb.append("', gender=");
        sb.append(this.LJI);
        sb.append(", path=");
        sb.append(this.LIZLLL);
        sb.append(", nodesValues=");
        sb.append(LIZIZ());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZJ(int i) {
        if (i == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("female");
            sb.append('_');
            sb.append(this.LIZJ);
            sb.append("_extra");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("male");
        sb2.append('_');
        sb2.append(this.LIZJ);
        sb2.append("_extra");
        return StringBuilderCache.release(sb2);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1394390mHS.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.xferrari.effect.entity.XQBeautyModel");
        C1394390mHS c1394390mHS = (C1394390mHS) obj;
        if (Intrinsics.areEqual(this.LIZ, c1394390mHS.LIZ) && Intrinsics.areEqual(this.LIZJ, c1394390mHS.LIZJ)) {
            return true;
        }
        return false;
    }

    public final void LJII(int i, boolean z) {
        if (this.LJI != i) {
            this.LJI = i;
            this.LIZIZ.LIZ(Integer.valueOf(i), LIZLLL(i, z));
        }
    }

    public final void LJIIIIZZ(String name, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!Intrinsics.areEqual(this.LJFF, name)) {
            this.LJFF = name;
            this.LIZIZ.LIZ(name, LJ(this.LJI, z));
        }
    }

    public final String LIZLLL(int i, boolean z) {
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ);
            sb.append("_gender");
            return StringBuilderCache.release(sb);
        }
        if (i == 1) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("female");
            sb2.append('_');
            sb2.append(this.LIZJ);
            sb2.append("_gender");
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("male");
        sb3.append('_');
        sb3.append(this.LIZJ);
        sb3.append("_gender");
        return StringBuilderCache.release(sb3);
    }

    public final String LJ(int i, boolean z) {
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ);
            sb.append("_name");
            return StringBuilderCache.release(sb);
        }
        if (i == 1) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("female");
            sb2.append('_');
            sb2.append(this.LIZJ);
            sb2.append("_name");
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("male");
        sb3.append('_');
        sb3.append(this.LIZJ);
        sb3.append("_name");
        return StringBuilderCache.release(sb3);
    }

    public final String LJFF(int i, boolean z) {
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ);
            sb.append("_nodes");
            return StringBuilderCache.release(sb);
        }
        if (i == 1) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("female");
            sb2.append('_');
            sb2.append(this.LIZJ);
            sb2.append("_nodes");
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("male");
        sb3.append('_');
        sb3.append(this.LIZJ);
        sb3.append("_nodes");
        return StringBuilderCache.release(sb3);
    }

    public final String LJI(int i, boolean z) {
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ);
            sb.append("_path");
            return StringBuilderCache.release(sb);
        }
        if (i == 1) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("female");
            sb2.append('_');
            sb2.append(this.LIZJ);
            sb2.append("_path");
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("male");
        sb3.append('_');
        sb3.append(this.LIZJ);
        sb3.append("_path");
        return StringBuilderCache.release(sb3);
    }

    public final void LIZ(String node, float f, boolean z) {
        Intrinsics.checkNotNullParameter(node, "node");
        this.LJ.put(node, Float.valueOf(f));
        this.LIZIZ.LIZ(LIZIZ(), LJFF(this.LJI, z));
    }

    public C1394390mHS(String effectID, InterfaceC1815200xEB xqKeva, String resourceId) {
        Intrinsics.checkNotNullParameter(effectID, "effectID");
        Intrinsics.checkNotNullParameter(xqKeva, "xqKeva");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        this.LIZ = effectID;
        this.LIZIZ = xqKeva;
        this.LIZJ = resourceId;
        this.LIZLLL = "";
        this.LJ = new LinkedHashMap();
        this.LJFF = "";
        this.LJI = -1;
    }
}
