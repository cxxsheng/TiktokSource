package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.route_monitor.utils.Logger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iar, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252660iar {
    public static final ConcurrentHashMap<String, C1252820ib7> LIZ = new ConcurrentHashMap<>();
    public static C1251250iYa<InterfaceC1253100ibZ> LIZIZ;

    public static C1251250iYa LIZIZ() {
        if (LIZIZ == null) {
            LIZIZ = new C1251250iYa<>();
            C1253790icg c1253790icg = C1253790icg.LIZIZ;
            if (c1253790icg.LIZIZ()) {
                C1251250iYa<InterfaceC1253100ibZ> c1251250iYa = LIZIZ;
                if (c1251250iYa == null) {
                    Intrinsics.throwNpe();
                }
                List<InterfaceC1253100ibZ> listLJFF = c1253790icg.LJFF();
                c1251250iYa.getClass();
                Iterator<InterfaceC1253100ibZ> it = listLJFF.iterator();
                while (it.hasNext()) {
                    c1251250iYa.LIZ(it.next());
                }
            }
        }
        return LIZIZ;
    }

    public static List LJ() {
        ConcurrentHashMap<String, C1252820ib7> concurrentHashMap = LIZ;
        ArrayList arrayList = new ArrayList(concurrentHashMap.size());
        Iterator<Map.Entry<String, C1252820ib7>> it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        return arrayList;
    }

    public static C1252820ib7 LIZJ(String str) {
        C1251120iYN c1251120iYN;
        C1252820ib7 c1252820ib7 = LIZ.get(str);
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRoutePageStack() called with: session = ");
        sb.append(str);
        sb.append(", launchInfo = ");
        if (c1252820ib7 != null) {
            c1251120iYN = c1252820ib7.LJJIFFI;
        } else {
            c1251120iYN = null;
        }
        sb.append(c1251120iYN);
        sb.append(",singleRouteStack = ");
        sb.append(c1252820ib7);
        logger.i("RouteStackManager", StringBuilderCache.release(sb));
        return c1252820ib7;
    }

    public static void LIZ(C1252820ib7 c1252820ib7) {
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelPageStack() called with: session = ");
        sb.append(c1252820ib7.LJJI);
        sb.append(",routeStack = ");
        sb.append(c1252820ib7.LJJI);
        logger.i("RouteStackManager", StringBuilderCache.release(sb));
        LIZ.remove(c1252820ib7.LJJI);
        C1252910ibG c1252910ibG = C1252910ibG.LJ;
        String str = c1252820ib7.LJJI;
        c1252910ibG.getClass();
        if (!TextUtils.isEmpty(str)) {
            c1252910ibG.LIZLLL.execute(new RunnableC1253020ibR(c1252910ibG, str, new Throwable()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C1252820ib7 LIZLLL(C1251120iYN c1251120iYN, boolean z) {
        boolean z2;
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRoutePageStack() called with: launchInfo = ");
        sb.append(c1251120iYN);
        logger.i("RouteStackManager", StringBuilderCache.release(sb));
        Collection<C1252820ib7> collectionValues = LIZ.values();
        Intrinsics.checkExpressionValueIsNotNull(collectionValues, "sessionPageStackMap.values");
        String strRelease = "";
        for (C1252820ib7 c1252820ib7 : collectionValues) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(", session:");
            sb2.append(c1252820ib7.LJJI);
            sb2.append(", launchInfo:");
            sb2.append(c1252820ib7.LJJIFFI);
            sb2.append(",routePageStack:");
            sb2.append(c1252820ib7);
            sb2.append('\n');
            strRelease = StringBuilderCache.release(sb2);
        }
        Logger logger2 = Logger.LIZJ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("routePageStack size:");
        sb3.append(collectionValues.size());
        sb3.append(",\n ");
        sb3.append(strRelease);
        logger2.i("RouteStackManager", StringBuilderCache.release(sb3));
        for (C1252820ib7 c1252820ib72 : collectionValues) {
            C1251120iYN c1251120iYN2 = c1252820ib72.LJJIFFI;
            c1251120iYN.getClass();
            if (Intrinsics.areEqual(c1251120iYN2.LIZ, c1251120iYN.LIZ) && c1251120iYN2.LIZJ == c1251120iYN.LIZJ && Intrinsics.areEqual(c1251120iYN2.LIZIZ, c1251120iYN.LIZIZ) && C1250900iY1.LIZ().LIZ(c1251120iYN2.LJII, c1251120iYN.LJII) && (!z || Intrinsics.areEqual(c1252820ib72.LJJII, C1253130ibc.LIZIZ))) {
                return c1252820ib72;
            }
        }
        C1252820ib7 c1252820ib73 = null;
        if (collectionValues.size() == 1) {
            Iterator<T> it = collectionValues.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                C1251120iYN c1251120iYN3 = ((C1252820ib7) next).LJJIFFI;
                if (Intrinsics.areEqual(c1251120iYN3.LIZ, C1251100iYL.LJFF) && c1251120iYN3.LIZJ && Intrinsics.areEqual(c1251120iYN3.LIZIZ, "")) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z3 = c1251120iYN.LIZJ;
                if (z2 && z3) {
                    c1252820ib73 = next;
                    break;
                }
            }
            c1252820ib73 = c1252820ib73;
            if (c1252820ib73 != null) {
                c1252820ib73.LJJIFFI = c1251120iYN;
            }
        }
        return c1252820ib73;
    }
}
