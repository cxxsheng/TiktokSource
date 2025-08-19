package X;

import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.05wI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1555905wI {
    public static String LIZIZ(DataCenter dataCenter) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interaction_context_");
        if (dataCenter != null) {
            numValueOf = Integer.valueOf(dataCenter.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        return StringBuilderCache.release(sb);
    }

    public static C1641106Ny LIZ(DataCenter dataCenter) {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(LIZIZ(dataCenter));
        C1627510sLS c1627510sLS = null;
        if (!(c1627510sLSLJFF instanceof C1641106Ny)) {
            c1627510sLSLJFF = null;
        }
        C1641106Ny c1641106Ny = (C1641106Ny) c1627510sLSLJFF;
        if (c1641106Ny != null) {
            return c1641106Ny;
        }
        C1627510sLS c1627510sLSLJFF2 = C183P.LJFF("interaction_context");
        if (c1627510sLSLJFF2 instanceof C1641106Ny) {
            c1627510sLS = c1627510sLSLJFF2;
        }
        return (C1641106Ny) c1627510sLS;
    }
}
