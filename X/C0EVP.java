package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EVP, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EVP extends AbstractC369960EVr {
    public final C0EWV LIZ;
    public final C0EWV LIZIZ;

    public C0EVP(C0EWV c0ewv, C0EWV c0ewv2) {
        this.LIZ = c0ewv;
        this.LIZIZ = c0ewv2;
    }

    public /* synthetic */ C0EVP(C0EWV c0ewv, int i) {
        this((C0EWV) null, (i & 2) != 0 ? null : c0ewv);
    }

    @Override // X.C0EWV
    public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
        Object objLIZ;
        C0EUM c0eum;
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(state, "state");
        C0EWV c0ewv = this.LIZIZ;
        if (c0ewv == null) {
            return state.LJIIL;
        }
        Object objLIZ2 = c0ewv.LIZ(property, context, state);
        C0EWV c0ewv2 = this.LIZ;
        if (c0ewv2 == null || (objLIZ = c0ewv2.LIZ(property, context, state)) == null) {
            objLIZ = state.LIZ.LJ;
        }
        if (objLIZ instanceof C0EVQ) {
            if (objLIZ2 instanceof String) {
                c0eum = ((C0EVQ) objLIZ).LIZJ().get(objLIZ2);
            } else if (objLIZ2 instanceof Number) {
                c0eum = ((C0EVQ) objLIZ).LIZLLL().get(Integer.valueOf(((Number) objLIZ2).intValue()));
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("layer(.) takes string or number argument but got ");
                sb.append(objLIZ2);
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalStateException(strRelease);
            }
            if (c0eum != null) {
                return c0eum;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Layer with name(index) '");
            sb2.append(this.LIZIZ);
            sb2.append("' wasn't found in composition ");
            sb2.append(((C0EVQ) objLIZ).getName());
            String strRelease2 = StringBuilderCache.release(sb2);
            strRelease2.toString();
            throw new IllegalStateException(strRelease2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Failed to cast ");
        sb3.append(objLIZ);
        sb3.append(" to Composition");
        String strRelease3 = StringBuilderCache.release(sb3);
        strRelease3.toString();
        throw new IllegalArgumentException(strRelease3);
    }
}
