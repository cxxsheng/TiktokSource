package X;

import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0pEe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1507970pEe {
    public final boolean LIZ;
    public final String LIZIZ;
    public final KClass<? extends XBaseModel> LIZJ;
    public final KClass<? extends Object> LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final C1508020pEj LJI;
    public final Class<?> LJII;
    public final List<String> LJIIIIZZ;
    public final List<Integer> LJIIIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1507970pEe) {
            return CheckNpe.checkEqual(((C1507970pEe) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IDLParamField:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1507970pEe(boolean z, String keyPath, KClass<? extends XBaseModel> nestedClassType, KClass<? extends Object> primitiveClassType, boolean z2, boolean z3, C1508020pEj defaultValue, Class<?> returnType, List<String> stringEnum, List<Integer> intEnum) {
        Intrinsics.checkNotNullParameter(keyPath, "keyPath");
        Intrinsics.checkNotNullParameter(nestedClassType, "nestedClassType");
        Intrinsics.checkNotNullParameter(primitiveClassType, "primitiveClassType");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        Intrinsics.checkNotNullParameter(stringEnum, "stringEnum");
        Intrinsics.checkNotNullParameter(intEnum, "intEnum");
        this.LIZ = z;
        this.LIZIZ = keyPath;
        this.LIZJ = nestedClassType;
        this.LIZLLL = primitiveClassType;
        this.LJ = z2;
        this.LJFF = z3;
        this.LJI = defaultValue;
        this.LJII = returnType;
        this.LJIIIIZZ = stringEnum;
        this.LJIIIZ = intEnum;
    }
}
