package X;

import android.content.Context;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BN5, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BN5 {
    public final C2207911BMs LIZ;

    public C1BN5(C2207911BMs rootNode) {
        Intrinsics.checkNotNullParameter(rootNode, "rootNode");
        this.LIZ = rootNode;
    }

    public final C2207911BMs LIZ(Context context, C2207951BMw tabItem) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabItem, "tabItem");
        if (tabItem.LJFF() == null) {
            return null;
        }
        C2207911BMs c2207911BMs = this.LIZ;
        Intrinsics.checkNotNull(c2207911BMs);
        Iterator it = ((ArrayList) c2207911BMs.LIZJ).iterator();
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
        C2207911BMs c2207911BMs2 = new C2207911BMs(strLIZLLL2);
        c2207911BMs2.LIZIZ = this.LIZ;
        c2207911BMs2.LJFF = tabItem;
        String strLJFF = tabItem.LJFF();
        String strLIZLLL3 = tabItem.LIZLLL();
        if (strLIZLLL3 == null) {
            strLIZLLL3 = tabItem.LJFF();
        }
        C1BN7 c1bn7NewInstance = tabItem.LJII.getConstructor(C1BNM.class).newInstance(new C1BNM(C1BNR.LIZ(tabItem.LIZLLL()), context, strLJFF, strLIZLLL3, tabItem.LJ(), tabItem.LIZ(), null, tabItem.LIZJ(), null, 1156));
        Intrinsics.checkNotNullExpressionValue(c1bn7NewInstance, "newInstance(...)");
        C1BN7 itab = c1bn7NewInstance;
        Intrinsics.checkNotNullParameter(itab, "itab");
        c2207911BMs2.LJI = itab;
        C2207911BMs.LIZ(this.LIZ, c2207911BMs2);
        return c2207911BMs2;
    }
}
