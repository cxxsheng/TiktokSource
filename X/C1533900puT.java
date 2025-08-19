package X;

import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0puT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1533900puT {
    public final CubeInternalSchemaModel LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final int hashCode() {
        return (((((((this.LIZ.getSchema().hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode();
    }

    public C1533900puT(CubeInternalSchemaModel schemaModel) {
        Intrinsics.checkNotNullParameter(schemaModel, "schemaModel");
        this.LIZ = schemaModel;
        this.LIZIZ = schemaModel.getLynxChannel();
        this.LIZJ = schemaModel.getLynxBundle();
        C1GFB c1gfb = C1GFB.LIZ;
        String schema = schemaModel.getSchema();
        c1gfb.getClass();
        this.LIZLLL = C1GFB.LJIIIIZZ(schema, false);
        this.LJ = C1GFB.LJIIIIZZ(schemaModel.getSchema(), true);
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
        if (!Intrinsics.areEqual(C1533900puT.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.cube.impl.CubeLoadRecord");
        C1533900puT c1533900puT = (C1533900puT) obj;
        if (Intrinsics.areEqual(this.LIZ.getSchema(), c1533900puT.LIZ.getSchema()) && Intrinsics.areEqual(this.LIZIZ, c1533900puT.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1533900puT.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1533900puT.LIZLLL) && Intrinsics.areEqual(this.LJ, c1533900puT.LJ)) {
            return true;
        }
        return false;
    }
}
