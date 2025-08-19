package X;

import com.bytedance.im.core.proto.ImDynamicPatch;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.bullet.bean.ClientData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vQM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1745870vQM {
    public final ImDynamicPatch LIZ;
    public final ClientData LIZIZ;
    public final Map<String, String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1745870vQM)) {
            return false;
        }
        C1745870vQM c1745870vQM = (C1745870vQM) obj;
        return Intrinsics.areEqual(this.LIZ, c1745870vQM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1745870vQM.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1745870vQM.LIZJ);
    }

    public final int hashCode() {
        ImDynamicPatch imDynamicPatch = this.LIZ;
        int iHashCode = (((imDynamicPatch == null ? 0 : imDynamicPatch.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        Map<String, String> map = this.LIZJ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BulletParams(iMDynamicPatch=");
        sb.append(this.LIZ);
        sb.append(", clientData=");
        sb.append(this.LIZIZ);
        sb.append(", ext=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1745870vQM(ImDynamicPatch imDynamicPatch, ClientData clientData, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(clientData, "clientData");
        this.LIZ = imDynamicPatch;
        this.LIZIZ = clientData;
        this.LIZJ = map;
    }
}
