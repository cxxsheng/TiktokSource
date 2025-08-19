package X;

import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.CertChecker;
import java.util.ArrayList;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iNF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244220iNF {
    public static boolean LIZ;

    @JvmStatic
    public static final void LIZJ(C1243820iMb c1243820iMb) {
        C1244240iNH.LIZ.remove(c1243820iMb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void LIZIZ(C1243820iMb c1243820iMb, Class<? extends CertChecker>[] clsArr) throws BPEAException, IllegalAccessException, InstantiationException {
        Map<C1243820iMb, CertChecker[]> map = C1244240iNH.LIZ;
        if (!map.containsKey(c1243820iMb)) {
            ArrayList arrayList = new ArrayList();
            for (Class<? extends CertChecker> cls : clsArr) {
                CertChecker certCheckerNewInstance = cls.newInstance();
                Intrinsics.checkExpressionValueIsNotNull(certCheckerNewInstance, "it.newInstance()");
                arrayList.add(certCheckerNewInstance);
            }
            Object[] array = arrayList.toArray(new CertChecker[0]);
            if (array != null) {
                map.put(c1243820iMb, array);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        throw new BPEAException(-1, "duplicate pipeline");
    }

    @JvmStatic
    public static final void LIZ(C1243820iMb c1243820iMb, String str, int i, InterfaceC1244060iMz interfaceC1244060iMz) {
        C1244020iMv.LIZ.put(C1244020iMv.LIZ(c1243820iMb, str, i), interfaceC1244060iMz);
    }
}
