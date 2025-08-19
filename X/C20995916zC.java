package X;

import com.bytedance.android.live.revlink.api.scope.LinkScope;
import com.bytedance.android.scope.ScopeManager;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.16zC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20995916zC {
    public static final <T extends InterfaceC1458120nwF> T LIZIZ(KClass<T> kClass) {
        if (C21000716zy.LIZ.LIZ()) {
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1936107bQ interfaceC1936107bQLIZ = C15979067i.LIZ();
            if (interfaceC1936107bQLIZ == null) {
                return null;
            }
            C1486680ogJ.LIZIZ(interfaceC1936107bQLIZ, JvmClassMappingKt.getJavaClass((KClass) kClass));
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1936107bQ interfaceC1936107bQLIZ2 = C15979067i.LIZ();
        Intrinsics.checkNotNull(interfaceC1936107bQLIZ2);
        return (T) C1486680ogJ.LIZIZ(interfaceC1936107bQLIZ2, JvmClassMappingKt.getJavaClass((KClass) kClass));
    }

    public static final <T extends InterfaceC1147730frc> T LIZJ(KClass<T> kClass) {
        if (C21000716zy.LIZ.LIZ()) {
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1936107bQ interfaceC1936107bQLIZ = C15979067i.LIZ();
            if (interfaceC1936107bQLIZ == null) {
                return null;
            }
            return (T) C1486800ogV.LIZJ(interfaceC1936107bQLIZ, JvmClassMappingKt.getJavaClass((KClass) kClass));
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1936107bQ interfaceC1936107bQLIZ2 = C15979067i.LIZ();
        Intrinsics.checkNotNull(interfaceC1936107bQLIZ2);
        return (T) C1486800ogV.LIZJ(interfaceC1936107bQLIZ2, JvmClassMappingKt.getJavaClass((KClass) kClass));
    }

    public static final C07VH LIZ(KClass kClass) {
        LinkScope linkScope;
        if (C21000716zy.LIZ.LIZ()) {
            InterfaceC15980067j.LJJLIL.getClass();
            C20971316vE c20971316vE = (C20971316vE) C1486800ogV.LJ(C15979067i.LIZ(), C20971316vE.class);
            if (c20971316vE == null || (linkScope = c20971316vE.d) == null) {
                return null;
            }
            ScopeManager scopeManager = ScopeManager.LIZ;
            Class javaClass = JvmClassMappingKt.getJavaClass(kClass);
            scopeManager.getClass();
            return (C07VH) ScopeManager.LJFF(linkScope, javaClass);
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1936107bQ interfaceC1936107bQLIZ = C15979067i.LIZ();
        Intrinsics.checkNotNull(interfaceC1936107bQLIZ);
        LinkScope linkScope2 = ((C20971316vE) C1486800ogV.LIZJ(interfaceC1936107bQLIZ, C20971316vE.class)).d;
        if (linkScope2 == null) {
            return null;
        }
        ScopeManager scopeManager2 = ScopeManager.LIZ;
        Class javaClass2 = JvmClassMappingKt.getJavaClass(kClass);
        scopeManager2.getClass();
        return (C07VH) ScopeManager.LJFF(linkScope2, javaClass2);
    }
}
