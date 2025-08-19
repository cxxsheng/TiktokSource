package X;

import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0puR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1533880puR {
    public final CubeInternalSchemaModel LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final int hashCode() {
        return (((((((this.LIZ.getSchema().hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode();
    }

    public C1533880puR(CubeInternalSchemaModel schemaModel) {
        Intrinsics.checkNotNullParameter(schemaModel, "schemaModel");
        this.LIZ = schemaModel;
        this.LIZIZ = schemaModel.getLynxChannel();
        this.LIZJ = schemaModel.getLynxBundle();
        C1GFA c1gfa = C1GFA.LIZ;
        String schema = schemaModel.getSchema();
        c1gfa.getClass();
        this.LIZLLL = C1GFA.LJIIIIZZ(schema, false);
        this.LJ = C1GFA.LJIIIIZZ(schemaModel.getSchema(), true);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1533880puR.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.locallife.cube.impl.CubeLoadRecord");
        C1533880puR c1533880puR = (C1533880puR) obj;
        if (Intrinsics.areEqual(this.LIZ.getSchema(), c1533880puR.LIZ.getSchema()) && Intrinsics.areEqual(this.LIZIZ, c1533880puR.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1533880puR.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1533880puR.LIZLLL) && Intrinsics.areEqual(this.LJ, c1533880puR.LJ)) {
            return true;
        }
        return false;
    }
}
