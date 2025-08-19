package X;

import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pBh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1506140pBh {
    public final Class<?> LIZ;
    public final Class<?> LIZIZ;
    public final C1507860pET LIZJ;
    public final C1507860pET LIZLLL;
    public final Map<Class<? extends XBaseModel>, C1507860pET> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1506140pBh) {
            return CheckNpe.checkEqual(((C1506140pBh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IDLAnnotationData:%s,%s,%s,%s,%s", LIZ());
    }

    public C1506140pBh(Class<?> paramClass, Class<?> resultClass, C1507860pET xBridgeParamModel, C1507860pET xBridgeResultModel, Map<Class<? extends XBaseModel>, C1507860pET> models) {
        Intrinsics.checkNotNullParameter(paramClass, "paramClass");
        Intrinsics.checkNotNullParameter(resultClass, "resultClass");
        Intrinsics.checkNotNullParameter(xBridgeParamModel, "xBridgeParamModel");
        Intrinsics.checkNotNullParameter(xBridgeResultModel, "xBridgeResultModel");
        Intrinsics.checkNotNullParameter(models, "models");
        this.LIZ = paramClass;
        this.LIZIZ = resultClass;
        this.LIZJ = xBridgeParamModel;
        this.LIZLLL = xBridgeResultModel;
        this.LJ = models;
    }
}
