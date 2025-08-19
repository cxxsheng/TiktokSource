package X;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BNL, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BNL {
    public static final Map<String, String> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("homepage_familiar", "familiar"), TuplesKt.to("familiar", "homepage_familiar"));

    public static C1BNJ LIZ(C2208231BNy homeTopTabItem) {
        Intrinsics.checkNotNullParameter(homeTopTabItem, "homeTopTabItem");
        String str = null;
        C1BNJ c1bnj = new C1BNJ(null, null);
        c1bnj.LIZ = homeTopTabItem.LIZ;
        String strLJFF = homeTopTabItem.LJFF();
        if (strLJFF != null && (str = LIZ.get(strLJFF)) == null) {
            str = strLJFF;
        }
        c1bnj.LJIIJJI(str);
        c1bnj.LJIIIZ(homeTopTabItem.LIZLLL());
        c1bnj.LJIIJ(homeTopTabItem.LJ());
        c1bnj.LJI(homeTopTabItem.LIZ());
        c1bnj.LJII(homeTopTabItem.LIZIZ());
        c1bnj.LJIIIIZZ(homeTopTabItem.LIZJ());
        return c1bnj;
    }

    public static C2208231BNy LIZIZ(C1BNJ homeBottomTabItem) {
        Intrinsics.checkNotNullParameter(homeBottomTabItem, "homeBottomTabItem");
        String str = null;
        C2208231BNy c2208231BNy = new C2208231BNy(true, 1, true, null);
        c2208231BNy.LIZ = homeBottomTabItem.LIZ;
        String strLJFF = homeBottomTabItem.LJFF();
        if (strLJFF != null && (str = LIZ.get(strLJFF)) == null) {
            str = strLJFF;
        }
        c2208231BNy.LJIIJJI(str);
        c2208231BNy.LJIIIZ(homeBottomTabItem.LIZLLL());
        c2208231BNy.LJIIJ(homeBottomTabItem.LJ());
        c2208231BNy.LJI(homeBottomTabItem.LIZ());
        c2208231BNy.LJII(homeBottomTabItem.LIZIZ());
        c2208231BNy.LJIIIIZZ(homeBottomTabItem.LIZJ());
        return c2208231BNy;
    }
}
