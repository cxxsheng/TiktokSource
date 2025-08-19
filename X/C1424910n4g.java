package X;

import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n4g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1424910n4g {
    public final String LIZ;
    public final InteractID LIZIZ;
    public final Map<String, String> LIZJ;
    public boolean LIZLLL;
    public String LJ;
    public final boolean LJFF;
    public final String LJI;

    public C1424910n4g() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1424910n4g)) {
            return false;
        }
        C1424910n4g c1424910n4g = (C1424910n4g) obj;
        return Intrinsics.areEqual(this.LIZ, c1424910n4g.LIZ) && this.LIZIZ == c1424910n4g.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1424910n4g.LIZJ) && this.LIZLLL == c1424910n4g.LIZLLL && Intrinsics.areEqual(this.LJ, c1424910n4g.LJ) && this.LJFF == c1424910n4g.LJFF && Intrinsics.areEqual(this.LJI, c1424910n4g.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        Map<String, String> map = this.LIZJ;
        return ((((((((iHashCode + (map != null ? map.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode()) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginInfo(pluginId=");
        sb.append(this.LIZ);
        sb.append(", pluginType=");
        sb.append(this.LIZIZ);
        sb.append(", extras=");
        sb.append(this.LIZJ);
        sb.append(", isRepel=");
        sb.append(this.LIZLLL);
        sb.append(", status=");
        sb.append(this.LJ);
        sb.append(", isDebug=");
        sb.append(this.LJFF);
        sb.append(", startId=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1424910n4g(String str, InteractID pluginType, Map map) {
        Intrinsics.checkNotNullParameter(pluginType, "pluginType");
        this.LIZ = str;
        this.LIZIZ = pluginType;
        this.LIZJ = map;
        this.LIZLLL = false;
        this.LJ = "close";
        this.LJFF = false;
        this.LJI = "";
    }
}
