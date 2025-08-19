package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EVJ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EVJ extends AbstractC369920EVn {
    public final C0EWV LIZ;

    public C0EVJ(C0EWV c0ewv) {
        this.LIZ = c0ewv;
    }

    @Override // X.C0EWV
    public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
        Object objLIZ;
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(state, "state");
        C0EWV c0ewv = this.LIZ;
        if (c0ewv != null && (objLIZ = c0ewv.LIZ(property, context, state)) != null) {
            if (Intrinsics.areEqual(objLIZ, state.LIZ.LIZ.LJFF)) {
                return state.LIZ.LJ;
            }
            Object obj = ((Map) state.LIZ.LJI.getValue()).get(objLIZ);
            if (obj != null) {
                return obj;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Composition with name '");
            sb.append(objLIZ);
            sb.append("' wasn't found");
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
        return state.LJIILIIL;
    }
}
