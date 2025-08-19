package X;

import androidx.fragment.app.FragmentActivity;
import com.google.gson.JsonElement;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BNH, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BNH {
    public static C2207911BMs LIZ(C2207911BMs rootNode, FragmentActivity context, C1BNJ c1bnj) {
        Intrinsics.checkNotNullParameter(rootNode, "rootNode");
        Intrinsics.checkNotNullParameter(context, "context");
        JsonElement jsonElementLIZIZ = null;
        if (c1bnj == null || c1bnj.LIZLLL() == null) {
            return null;
        }
        Class<C1BUP> clsLIZ = C8385039g.LIZ(c1bnj.LJFF());
        if (clsLIZ == null) {
            clsLIZ = C1BUP.class;
        }
        Iterator it = ((ArrayList) rootNode.LIZJ).iterator();
        while (it.hasNext()) {
            String str = ((C2207911BMs) it.next()).LIZ;
            String strLIZLLL = c1bnj.LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = c1bnj.LJFF();
            }
            if (Intrinsics.areEqual(str, strLIZLLL)) {
                break;
            }
        }
        String strLIZLLL2 = c1bnj.LIZLLL();
        if (strLIZLLL2 == null) {
            strLIZLLL2 = c1bnj.LJFF();
            Intrinsics.checkNotNull(strLIZLLL2);
        }
        C2207911BMs c2207911BMs = new C2207911BMs(strLIZLLL2);
        c2207911BMs.LJFF = c1bnj;
        String strLJFF = c1bnj.LJFF();
        String strLIZLLL3 = c1bnj.LIZLLL();
        if (strLIZLLL3 == null) {
            strLIZLLL3 = c1bnj.LJFF();
        }
        String strLJ = c1bnj.LJ();
        String strLIZ = c1bnj.LIZ();
        Integer numLIZJ = c1bnj.LIZJ();
        C1BOD c1bodLJIILIIL = c1bnj.LJIILIIL();
        if (c1bodLJIILIIL != null) {
            jsonElementLIZIZ = c1bodLJIILIIL.LIZIZ();
        }
        C1BNM c1bnm = new C1BNM(-1, context, strLJFF, strLIZLLL3, strLJ, strLIZ, jsonElementLIZIZ, numLIZJ, c1bnj.LJIILJJIL(), 132);
        Constructor<C1BUP> constructor = clsLIZ.getConstructor(C1BNM.class);
        Intrinsics.checkNotNull(constructor);
        C1BUP c1bupNewInstance = constructor.newInstance(c1bnm);
        Intrinsics.checkNotNullExpressionValue(c1bupNewInstance, "newInstance(...)");
        C1BUP itab = c1bupNewInstance;
        Intrinsics.checkNotNullParameter(itab, "itab");
        c2207911BMs.LJI = itab;
        C2207911BMs.LIZ(rootNode, c2207911BMs);
        return c2207911BMs;
    }
}
