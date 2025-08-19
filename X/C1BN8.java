package X;

import android.content.Context;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.homepage.experiment.HomeTabLegoTaskOpt;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BN8, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BN8 {
    public static C2207911BMs LIZJ(C2207911BMs rootNode, int i) {
        Intrinsics.checkNotNullParameter(rootNode, "rootNode");
        if (i >= 0 && i < ((ArrayList) rootNode.LIZJ).size()) {
            return (C2207911BMs) ((ArrayList) rootNode.LIZJ).get(i);
        }
        return null;
    }

    public static C1BQV LIZIZ(Context context, C2208231BNy tabItem) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        JsonElement jsonElementLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabItem, "tabItem");
        String strLJFF = tabItem.LJFF();
        String strLIZLLL = tabItem.LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = tabItem.LJFF();
        }
        int iLIZ = C1BNR.LIZ(tabItem.LIZLLL());
        String strLJ = tabItem.LJ();
        String strLIZ = tabItem.LIZ();
        C1BNU c1bnuLJIILIIL = tabItem.LJIILIIL();
        if (c1bnuLJIILIIL != null) {
            jsonElementLIZIZ = c1bnuLJIILIIL.LIZIZ();
        } else {
            jsonElementLIZIZ = null;
        }
        C1BNM c1bnm = new C1BNM(iLIZ, context, strLJFF, strLIZLLL, strLJ, strLIZ, jsonElementLIZIZ, tabItem.LIZJ(), null, 1156);
        Class<C1BQV> clsLIZIZ = C8385039g.LIZIZ(tabItem.LJFF());
        if (clsLIZIZ == null) {
            clsLIZIZ = C1BQV.class;
        }
        C1BQV c1bqvNewInstance = clsLIZIZ.getConstructor(C1BNM.class).newInstance(c1bnm);
        Intrinsics.checkNotNullExpressionValue(c1bqvNewInstance, "newInstance(...)");
        return c1bqvNewInstance;
    }

    public static C2207911BMs LIZ(C2207911BMs rootNode, Context context, C2208231BNy tabItem) {
        Intrinsics.checkNotNullParameter(rootNode, "rootNode");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabItem, "tabItem");
        if (tabItem.LJFF() == null) {
            return null;
        }
        C8385039g.LIZIZ(tabItem.LJFF());
        Iterator it = ((ArrayList) rootNode.LIZJ).iterator();
        while (it.hasNext()) {
            String str = ((C2207911BMs) it.next()).LIZ;
            String strLIZLLL = tabItem.LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = tabItem.LJFF();
            }
            if (Intrinsics.areEqual(str, strLIZLLL)) {
                break;
            }
        }
        String strLIZLLL2 = tabItem.LIZLLL();
        if (strLIZLLL2 == null) {
            strLIZLLL2 = tabItem.LJFF();
            Intrinsics.checkNotNull(strLIZLLL2);
        }
        C2207911BMs c2207911BMs = new C2207911BMs(strLIZLLL2);
        c2207911BMs.LIZIZ = rootNode;
        c2207911BMs.LJFF = tabItem;
        String strLIZLLL3 = tabItem.LIZLLL();
        Map<String, C1BQV> map = C11IR.LIZ;
        C1BQV homeTab = (C1BQV) ((LinkedHashMap) map).get(strLIZLLL3);
        if (homeTab != null) {
            homeTab.a.LIZIZ = context;
        } else {
            homeTab = LIZIZ(context, tabItem);
            String strLIZLLL4 = tabItem.LIZLLL();
            if (strLIZLLL4 == null) {
                strLIZLLL4 = "";
            }
            Intrinsics.checkNotNullParameter(homeTab, "homeTab");
            if (HomeTabLegoTaskOpt.LIZ() && !C11IR.LIZIZ) {
                map.put(strLIZLLL4, homeTab);
            }
        }
        c2207911BMs.LJI = homeTab;
        C2207911BMs.LIZ(rootNode, c2207911BMs);
        return c2207911BMs;
    }
}
