package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.homepage.tab.data.defaultdata.IDefaultHomeDataFactory;
import com.ss.android.ugc.aweme.homepage.tab.data.defaultdata.impl.defaultimpl.DefaultHomeDataFactoryDefaultImpl;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BOC, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BOC {
    public static final String LIZ(C1BNJ c1bnj) {
        Intrinsics.checkNotNullParameter(c1bnj, "<this>");
        if (!Intrinsics.areEqual(c1bnj.LIZLLL(), "homepage_home")) {
            return null;
        }
        C1BOD c1bodLJIILIIL = c1bnj.LJIILIIL();
        if (c1bodLJIILIIL == null) {
            return LIZIZ(c1bnj, true);
        }
        List<C2208231BNy> listLJFF = c1bodLJIILIIL.LJFF();
        if (listLJFF == null) {
            return LIZIZ(c1bnj, true);
        }
        String strLIZJ = c1bodLJIILIIL.LIZJ();
        if (StringExtKt.isNotNullOrEmpty(strLIZJ)) {
            Iterator<T> it = listLJFF.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((C1BNK) next).LIZLLL(), strLIZJ)) {
                    if (next != null) {
                        return strLIZJ;
                    }
                }
            }
        }
        return LIZIZ(c1bnj, true);
    }

    public static final String LIZIZ(C1BNJ c1bnj, boolean z) {
        IDefaultHomeDataFactory iDefaultHomeDataFactoryLIZ;
        Intrinsics.checkNotNullParameter(c1bnj, "<this>");
        String str = "homepage_home";
        if (!Intrinsics.areEqual(c1bnj.LIZLLL(), "homepage_home")) {
            return null;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDefaultHomeDataFactory.class, false);
        if (serviceFromMap != null) {
            iDefaultHomeDataFactoryLIZ = (IDefaultHomeDataFactory) serviceFromMap;
        } else {
            iDefaultHomeDataFactoryLIZ = DefaultHomeDataFactoryDefaultImpl.LIZ();
        }
        C1BOD c1bodLJIILIIL = c1bnj.LJIILIIL();
        if (c1bodLJIILIIL == null) {
            C1BOV dataSource = iDefaultHomeDataFactoryLIZ.getDataSource();
            String strLIZLLL = c1bnj.LIZLLL();
            if (strLIZLLL != null) {
                str = strLIZLLL;
            }
            return dataSource.LIZJ(str);
        }
        List<C2208231BNy> listLJFF = c1bodLJIILIIL.LJFF();
        if (listLJFF == null) {
            C1BOV dataSource2 = iDefaultHomeDataFactoryLIZ.getDataSource();
            String strLIZLLL2 = c1bnj.LIZLLL();
            if (strLIZLLL2 != null) {
                str = strLIZLLL2;
            }
            return dataSource2.LIZJ(str);
        }
        String strLIZLLL3 = c1bodLJIILIIL.LIZLLL();
        if (StringExtKt.isNotNullOrEmpty(strLIZLLL3)) {
            Iterator<T> it = listLJFF.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((C1BNK) next).LIZLLL(), strLIZLLL3)) {
                    if (next != null) {
                        return strLIZLLL3;
                    }
                }
            }
        }
        C1BOV dataSource3 = iDefaultHomeDataFactoryLIZ.getDataSource();
        String strLIZLLL4 = c1bnj.LIZLLL();
        if (strLIZLLL4 != null) {
            str = strLIZLLL4;
        }
        return dataSource3.LIZJ(str);
    }
}
