package Y;

import X.AbstractC295400BbD;
import X.AbstractC296050BcG;
import X.C295450BbI;
import X.C296060BcH;
import X.InterfaceC295390BbC;
import X.InterfaceC295990BcA;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes52.dex */
public class AComparatorS10S0010000_6 implements Comparator {
    public final int $t;
    public boolean z0;

    @Override // java.util.Comparator
    public final int compare(T t2, T t3) {
        switch (this.$t) {
            case 0:
                return compare$0(this, t2, t3);
            case 1:
                return compare$1(this, t2, t3);
            default:
                return 0;
        }
    }

    public AComparatorS10S0010000_6(boolean z, int i) {
        this.$t = i;
        this.z0 = z;
    }

    public static final int compare$0(AComparatorS10S0010000_6 aComparatorS10S0010000_6, Object obj, Object obj2) {
        int iLIZ;
        int iLIZ2;
        InterfaceC295990BcA interfaceC295990BcA = (InterfaceC295990BcA) obj;
        if (aComparatorS10S0010000_6.z0) {
            iLIZ = C296060BcH.LIZIZ(interfaceC295990BcA.LIZIZ());
        } else {
            iLIZ = C296060BcH.LIZ(interfaceC295990BcA.LIZIZ());
        }
        Integer numValueOf = Integer.valueOf(iLIZ);
        boolean z = aComparatorS10S0010000_6.z0;
        AbstractC296050BcG abstractC296050BcGLIZIZ = ((InterfaceC295990BcA) obj2).LIZIZ();
        if (z) {
            iLIZ2 = C296060BcH.LIZIZ(abstractC296050BcGLIZIZ);
        } else {
            iLIZ2 = C296060BcH.LIZ(abstractC296050BcGLIZIZ);
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(iLIZ2));
    }

    public static final int compare$1(AComparatorS10S0010000_6 aComparatorS10S0010000_6, Object obj, Object obj2) {
        int iLIZ;
        int iLIZ2;
        InterfaceC295390BbC interfaceC295390BbC = (InterfaceC295390BbC) obj;
        if (aComparatorS10S0010000_6.z0) {
            iLIZ = C295450BbI.LIZIZ(interfaceC295390BbC.LIZIZ());
        } else {
            iLIZ = C295450BbI.LIZ(interfaceC295390BbC.LIZIZ());
        }
        Integer numValueOf = Integer.valueOf(iLIZ);
        boolean z = aComparatorS10S0010000_6.z0;
        AbstractC295400BbD abstractC295400BbDLIZIZ = ((InterfaceC295390BbC) obj2).LIZIZ();
        if (z) {
            iLIZ2 = C295450BbI.LIZIZ(abstractC295400BbDLIZIZ);
        } else {
            iLIZ2 = C295450BbI.LIZ(abstractC295400BbDLIZIZ);
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(iLIZ2));
    }
}
