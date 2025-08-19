package X;

import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ByM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2226471ByM {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Map<String, Object> LJFF;
    public final Map<String, ? extends Object> LJI;
    public boolean LJII;
    public C2226751Byo LJIIIIZZ;
    public ViewGroup LJIIIZ;

    public final String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tag=");
        sb.append(this.LIZJ);
        sb.append(" containerId=");
        sb.append(this.LIZ);
        sb.append(" mpId=");
        sb.append(this.LIZIZ);
        sb.append(" containerType=");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public C2226471ByM(String containerId, String str, String str2, String containerType, String schema, Map map, Map map2) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = containerId;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = containerType;
        this.LJ = schema;
        this.LJFF = map;
        this.LJI = map2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map2 != null) {
            linkedHashMap.putAll(map2);
        }
        linkedHashMap.put("bdp_container_id", containerId);
        this.LJI = linkedHashMap;
        this.LJII = true;
    }
}
