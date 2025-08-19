package X;

import com.bytedance.lynx.hybrid.base.IKitView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N5V, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N5V {
    public final String LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public final boolean LIZLLL;
    public Map<String, ? extends Object> LJ;
    public final boolean LJFF;
    public final C0N5W<? extends IKitView> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0N5V)) {
            return false;
        }
        C0N5V c0n5v = (C0N5V) obj;
        return Intrinsics.areEqual(this.LIZ, c0n5v.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0n5v.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0n5v.LIZJ) && this.LIZLLL == c0n5v.LIZLLL && Intrinsics.areEqual(this.LJ, c0n5v.LJ) && this.LJFF == c0n5v.LJFF && Intrinsics.areEqual(this.LJI, c0n5v.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Map<String, ? extends Object> map = this.LJ;
        return ((((iHashCode + (map != null ? map.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MakeOriginBridgeNeedParams(sceneID=");
        sb.append(this.LIZ);
        sb.append(", containerId=");
        sb.append(this.LIZIZ);
        sb.append(", eventName=");
        sb.append(this.LIZJ);
        sb.append(", enableStrictMode=");
        sb.append(this.LIZLLL);
        sb.append(", eventParams=");
        sb.append(this.LJ);
        sb.append(", enableJSRuntime=");
        sb.append(this.LJFF);
        sb.append(", kitViewSupplier=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0N5V(String str, String containerId, String eventName, boolean z, Map<String, ? extends Object> map, boolean z2, C0N5W<? extends IKitView> kitViewSupplier) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(kitViewSupplier, "kitViewSupplier");
        this.LIZ = str;
        this.LIZIZ = containerId;
        this.LIZJ = eventName;
        this.LIZLLL = z;
        this.LJ = map;
        this.LJFF = z2;
        this.LJI = kitViewSupplier;
    }

    public /* synthetic */ C0N5V(String str, String str2, String str3, boolean z, Map map, boolean z2, C0N5W c0n5w, int i) {
        this((i & 1) != 0 ? null : str, str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? false : z, (i & 16) == 0 ? map : null, (i & 32) != 0 ? false : z2, c0n5w);
    }
}
