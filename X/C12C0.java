package X;

import Y.AComparatorS76S0000000_23;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.ICloudGameRuntimeProvider;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.12C0, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12C0 {
    public final C19758012Bz LIZ;
    public final C12C1 LIZIZ;

    public C12C0(C19758012Bz CGRuntimeV2) {
        Intrinsics.checkNotNullParameter(CGRuntimeV2, "CGRuntimeV2");
        this.LIZ = CGRuntimeV2;
        this.LIZIZ = new C12C1();
    }

    public final <T extends ICloudGameRuntimeProvider> T LIZIZ(KClass<T> clz) {
        Intrinsics.checkNotNullParameter(clz, "clz");
        C12C1 c12c1 = this.LIZIZ;
        String qualifiedName = clz.getQualifiedName();
        if (qualifiedName == null) {
            qualifiedName = "";
        }
        c12c1.getClass();
        T t2 = (T) c12c1.LIZIZ.get(qualifiedName);
        if (!(t2 instanceof ICloudGameRuntimeProvider)) {
            return null;
        }
        return t2;
    }

    public final <T extends ICloudGameRuntimeProvider> T LIZ(KClass<T> kClass) {
        C123Z c123z;
        Object objNewInstance = JvmClassMappingKt.getJavaClass((KClass) kClass).newInstance();
        Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.bytedance.gamecp.cloudgame_impl.providerv2.base.ICloudGameRuntimeProvider");
        T value = (T) objNewInstance;
        C12C1 c12c1 = this.LIZIZ;
        String qualifiedName = kClass.getQualifiedName();
        if (qualifiedName == null) {
            qualifiedName = "";
        }
        c12c1.getClass();
        Intrinsics.checkNotNullParameter(value, "value");
        c12c1.LIZIZ.put(qualifiedName, value);
        ((ArrayList) c12c1.LIZ).add(value);
        ArrayList arrayList = (ArrayList) c12c1.LIZ;
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS76S0000000_23(6));
        }
        if ((value instanceof C123Z) && (c123z = (C123Z) value) != null) {
            c123z.LIZIZ(this.LIZ);
        }
        return value;
    }
}
