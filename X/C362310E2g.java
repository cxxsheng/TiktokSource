package X;

import com.bytedance.android.ec.yata.common.protocol.YataProtocol;
import com.bytedance.android.ec.yata.common.protocol.data.Facade;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS583S0200000_7;

/* renamed from: X.0E2g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C362310E2g {
    public static final C362320E2h LIZJ = new C362320E2h();
    public final YataProtocol LIZ;
    public final YataProtocol LIZIZ;

    public C362310E2g(YataProtocol yataProtocol) {
        this.LIZIZ = yataProtocol;
        this.LIZ = yataProtocol.LIZJ(1);
    }

    public final void LIZ(C361990E1a c361990E1a) {
        String strLJIIIZ;
        List<String> listEmptyList;
        String strLJIIIZ2;
        List<String> listEmptyList2;
        String[] strArr = new String[1];
        Facade facadeLJIIJ = this.LIZIZ.LJIIJ();
        if (facadeLJIIJ != null) {
            strLJIIIZ = facadeLJIIJ.LJIIIZ();
        } else {
            strLJIIIZ = null;
        }
        strArr[0] = strLJIIIZ;
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(strArr);
        Facade facadeLJIIJ2 = this.LIZIZ.LJIIJ();
        if (facadeLJIIJ2 == null || (listEmptyList = facadeLJIIJ2.LJIIIIZZ()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        for (String str : CollectionsKt___CollectionsKt.plus((Collection) listMutableListOf, (Iterable) listEmptyList)) {
            Facade facadeLJIIJ3 = this.LIZIZ.LJIIJ();
            if (facadeLJIIJ3 != null) {
                C362320E2h c362320E2h = LIZJ;
                ALambdaS583S0200000_7 aLambdaS583S0200000_7 = new ALambdaS583S0200000_7(this, c361990E1a, 1);
                c362320E2h.getClass();
                C362320E2h.LIZ(facadeLJIIJ3, null, str, aLambdaS583S0200000_7);
            }
            Facade facadeLJIIJ4 = this.LIZ.LJIIJ();
            if (facadeLJIIJ4 != null) {
                facadeLJIIJ4.LIZIZ();
            }
            Facade facadeLJIIJ5 = this.LIZ.LJIIJ();
            if (facadeLJIIJ5 != null) {
                facadeLJIIJ5.LIZ();
            }
            Facade facadeLJIIJ6 = this.LIZ.LJIIJ();
            if (facadeLJIIJ6 != null) {
                C362320E2h c362320E2h2 = LIZJ;
                ALambdaS583S0200000_7 aLambdaS583S0200000_72 = new ALambdaS583S0200000_7(this, c361990E1a, 2);
                c362320E2h2.getClass();
                C362320E2h.LIZ(facadeLJIIJ6, null, str, aLambdaS583S0200000_72);
            }
        }
        String[] strArr2 = new String[1];
        Facade facadeLJIIJ7 = this.LIZ.LJIIJ();
        if (facadeLJIIJ7 != null) {
            strLJIIIZ2 = facadeLJIIJ7.LJIIIZ();
        } else {
            strLJIIIZ2 = null;
        }
        strArr2[0] = strLJIIIZ2;
        List listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(strArr2);
        Facade facadeLJIIJ8 = this.LIZ.LJIIJ();
        if (facadeLJIIJ8 == null || (listEmptyList2 = facadeLJIIJ8.LJIIIIZZ()) == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        List<String> listPlus = CollectionsKt___CollectionsKt.plus((Collection) listMutableListOf2, (Iterable) listEmptyList2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str2 : listPlus) {
            Facade facadeLJIIJ9 = this.LIZ.LJIIJ();
            if (facadeLJIIJ9 != null) {
                C362320E2h c362320E2h3 = LIZJ;
                ALambdaS583S0200000_7 aLambdaS583S0200000_73 = new ALambdaS583S0200000_7(this, linkedHashMap, 0);
                c362320E2h3.getClass();
                C362320E2h.LIZ(facadeLJIIJ9, null, str2, aLambdaS583S0200000_73);
            }
        }
        this.LIZ.LJIJI(linkedHashMap);
    }
}
