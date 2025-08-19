package X;

import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16UV, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16UV {
    public final String LIZ;
    public final IPoiLynxKitDelegate LIZIZ;
    public final C16UZ LIZJ;
    public final C16UX LIZLLL;
    public final InterfaceC20824416Ud LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16UV)) {
            return false;
        }
        C16UV c16uv = (C16UV) obj;
        return Intrinsics.areEqual(this.LIZ, c16uv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c16uv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c16uv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c16uv.LIZLLL) && Intrinsics.areEqual(this.LJ, c16uv.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (iPoiLynxKitDelegate == null ? 0 : iPoiLynxKitDelegate.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        InterfaceC20824416Ud interfaceC20824416Ud = this.LJ;
        return iHashCode2 + (interfaceC20824416Ud != null ? interfaceC20824416Ud.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadRequestParams(schema=");
        sb.append(this.LIZ);
        sb.append(", delegate=");
        sb.append(this.LIZIZ);
        sb.append(", loadParamsGenerator=");
        sb.append(this.LIZJ);
        sb.append(", loadResultCallback=");
        sb.append(this.LIZLLL);
        sb.append(", loadStatusChangeCallback=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C16UV(String schema, IPoiLynxKitDelegate iPoiLynxKitDelegate, C16RD loadParamsGenerator, C16T1 loadResultCallback) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(loadParamsGenerator, "loadParamsGenerator");
        Intrinsics.checkNotNullParameter(loadResultCallback, "loadResultCallback");
        this.LIZ = schema;
        this.LIZIZ = iPoiLynxKitDelegate;
        this.LIZJ = loadParamsGenerator;
        this.LIZLLL = loadResultCallback;
        this.LJ = null;
    }
}
