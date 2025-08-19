package X;

import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16UW, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16UW {
    public final String LIZ;
    public final IPoiLynxKitDelegate LIZIZ;
    public final InterfaceC20824116Ua LIZJ;
    public final C16UY LIZLLL;
    public final InterfaceC20824516Ue LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16UW)) {
            return false;
        }
        C16UW c16uw = (C16UW) obj;
        return Intrinsics.areEqual(this.LIZ, c16uw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c16uw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c16uw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c16uw.LIZLLL) && Intrinsics.areEqual(this.LJ, c16uw.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (iPoiLynxKitDelegate == null ? 0 : iPoiLynxKitDelegate.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        InterfaceC20824516Ue interfaceC20824516Ue = this.LJ;
        return iHashCode2 + (interfaceC20824516Ue != null ? interfaceC20824516Ue.hashCode() : 0);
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

    public C16UW(String schema, IPoiLynxKitDelegate iPoiLynxKitDelegate, C16RE loadParamsGenerator, C16T4 loadResultCallback) {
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
