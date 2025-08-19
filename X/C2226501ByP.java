package X;

import android.view.ViewGroup;
import com.bytedance.bdp.app.miniapp.lynx.view.CardView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ByP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2226501ByP {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public String LJFF;
    public String LJI;
    public final String LJII;
    public final boolean LJIIIIZZ;
    public final Map<String, Object> LJIIIZ;
    public boolean LJIIJ;
    public final String LJIIJJI;
    public CardView LJIIL;
    public ViewGroup LJIILIIL;
    public boolean LJIILJJIL;
    public CopyOnWriteArraySet<String> LJIILL;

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

    public C2226501ByP(boolean z, String containerId, String str, String str2, String containerType, String showLevel, String schema, String str3, String str4) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        Intrinsics.checkNotNullParameter(showLevel, "showLevel");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = containerId;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = containerType;
        this.LJ = showLevel;
        this.LJFF = schema;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("bdp_container_id", containerId);
        this.LJIIIZ = linkedHashMap;
        this.LJIIJ = true;
        this.LJIIJJI = this.LJFF;
    }
}
