package X;

import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.multilink.layoutconfig.model.LayoutConfigModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q4n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C668660Q4n {
    public static final /* synthetic */ int LIZ = 0;

    public static LinkWindowLayoutConfig LIZ(LayoutConfigModel layoutConfigModel) {
        ArrayList arrayList;
        int iLIZLLL;
        int iLJ;
        int iLIZJ;
        int iLIZLLL2;
        int iLIZJ2;
        String strLIZIZ;
        int iLIZJ3;
        int iLJ2;
        int iLIZLLL3;
        int iLIZIZ;
        Intrinsics.checkNotNullParameter(layoutConfigModel, "layoutConfigModel");
        LinkWindowLayoutConfig linkWindowLayoutConfig = new LinkWindowLayoutConfig();
        linkWindowLayoutConfig.LJJII(layoutConfigModel.LJIIJ());
        linkWindowLayoutConfig.LJJIJ(layoutConfigModel.LJIILLIIL());
        linkWindowLayoutConfig.LJJ(layoutConfigModel.LJI());
        linkWindowLayoutConfig.LJJI(layoutConfigModel.LJII());
        linkWindowLayoutConfig.LJJIIZ(layoutConfigModel.LJIILJJIL());
        linkWindowLayoutConfig.LJJIIJZLJL(layoutConfigModel.LJIILIIL());
        linkWindowLayoutConfig.LJJIIJ(layoutConfigModel.LJIIL());
        linkWindowLayoutConfig.LJJIIZI(new C668630Q4k());
        C668630Q4k c668630Q4kLJIJI = linkWindowLayoutConfig.LJIJI();
        int iLIZIZ2 = 0;
        if (c668630Q4kLJIJI != null) {
            C668780Q4z c668780Q4zLJIILL = layoutConfigModel.LJIILL();
            if (c668780Q4zLJIILL != null) {
                iLIZJ3 = c668780Q4zLJIILL.LIZJ();
            } else {
                iLIZJ3 = 0;
            }
            c668630Q4kLJIJI.LJI(iLIZJ3);
            C668780Q4z c668780Q4zLJIILL2 = layoutConfigModel.LJIILL();
            if (c668780Q4zLJIILL2 != null) {
                iLJ2 = c668780Q4zLJIILL2.LJ();
            } else {
                iLJ2 = 0;
            }
            c668630Q4kLJIJI.LJIIIIZZ(iLJ2);
            C668780Q4z c668780Q4zLJIILL3 = layoutConfigModel.LJIILL();
            if (c668780Q4zLJIILL3 != null) {
                iLIZLLL3 = c668780Q4zLJIILL3.LIZLLL();
            } else {
                iLIZLLL3 = 0;
            }
            c668630Q4kLJIJI.LJII(iLIZLLL3);
            C668780Q4z c668780Q4zLJIILL4 = layoutConfigModel.LJIILL();
            if (c668780Q4zLJIILL4 != null) {
                iLIZIZ = c668780Q4zLJIILL4.LIZIZ();
            } else {
                iLIZIZ = 0;
            }
            c668630Q4kLJIJI.LJFF(iLIZIZ);
        }
        linkWindowLayoutConfig.LJIJJLI(new C668670Q4o());
        C668670Q4o c668670Q4oLIZLLL = linkWindowLayoutConfig.LIZLLL();
        if (c668670Q4oLIZLLL != null) {
            C0Q51 c0q51LJ = layoutConfigModel.LJ();
            if (c0q51LJ != null) {
                iLIZLLL2 = c0q51LJ.LIZLLL();
            } else {
                iLIZLLL2 = 0;
            }
            c668670Q4oLIZLLL.LJIIJ(iLIZLLL2);
            C0Q51 c0q51LJ2 = layoutConfigModel.LJ();
            if (c0q51LJ2 != null) {
                iLIZJ2 = c0q51LJ2.LIZJ();
            } else {
                iLIZJ2 = 0;
            }
            c668670Q4oLIZLLL.LJIIIIZZ(iLIZJ2);
            c668670Q4oLIZLLL.LJIIIZ(layoutConfigModel.LJIIIZ());
            c668670Q4oLIZLLL.LJI(layoutConfigModel.LIZLLL());
            C0Q51 c0q51LJ3 = layoutConfigModel.LJ();
            if (c0q51LJ3 == null || (strLIZIZ = c0q51LJ3.LIZIZ()) == null) {
                strLIZIZ = "#322542";
            }
            c668670Q4oLIZLLL.LJII(strLIZIZ);
        }
        linkWindowLayoutConfig.LJIL(new C668650Q4m());
        C668650Q4m c668650Q4mLJ = linkWindowLayoutConfig.LJ();
        if (c668650Q4mLJ != null) {
            C0Q50 c0q50LJFF = layoutConfigModel.LJFF();
            if (c0q50LJFF != null) {
                iLIZLLL = (int) c0q50LJFF.LIZLLL();
            } else {
                iLIZLLL = 0;
            }
            c668650Q4mLJ.LJII(iLIZLLL);
            C0Q50 c0q50LJFF2 = layoutConfigModel.LJFF();
            if (c0q50LJFF2 != null) {
                iLJ = (int) c0q50LJFF2.LJ();
            } else {
                iLJ = 0;
            }
            c668650Q4mLJ.LJIIIIZZ(iLJ);
            C0Q50 c0q50LJFF3 = layoutConfigModel.LJFF();
            if (c0q50LJFF3 != null) {
                iLIZJ = c0q50LJFF3.LIZJ();
            } else {
                iLIZJ = 0;
            }
            c668650Q4mLJ.LJI(iLIZJ);
            C0Q50 c0q50LJFF4 = layoutConfigModel.LJFF();
            if (c0q50LJFF4 != null) {
                iLIZIZ2 = c0q50LJFF4.LIZIZ();
            }
            c668650Q4mLJ.LJFF(iLIZIZ2);
        }
        List<C668730Q4u> listLJIIIIZZ = layoutConfigModel.LJIIIIZZ();
        ArrayList arrayList2 = null;
        if (listLJIIIIZZ != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
            for (C668730Q4u c668730Q4u : listLJIIIIZZ) {
                C666830Pyw c666830Pyw = new C666830Pyw();
                c666830Pyw.LJIIJJI(c668730Q4u.LJI());
                c666830Pyw.LJII(c668730Q4u.LIZJ());
                c666830Pyw.LJIIIZ(c668730Q4u.LJ());
                c666830Pyw.LJIIJ(c668730Q4u.LJFF());
                c666830Pyw.LJIIIIZZ(c668730Q4u.LIZLLL());
                c666830Pyw.LJI(c668730Q4u.LIZIZ());
                arrayList.add(c666830Pyw);
            }
        } else {
            arrayList = null;
        }
        linkWindowLayoutConfig.LJJIFFI(arrayList);
        List<C668680Q4p> listLJIIJJI = layoutConfigModel.LJIIJJI();
        if (listLJIIJJI != null) {
            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIJJI, 10));
            for (C668680Q4p c668680Q4p : listLJIIJJI) {
                C668640Q4l c668640Q4l = new C668640Q4l();
                c668640Q4l.LJIIL(c668680Q4p.LJI());
                c668640Q4l.LJIIIIZZ(c668680Q4p.LIZJ());
                c668640Q4l.LJIIJ(c668680Q4p.LJ());
                c668640Q4l.LJIIJJI(c668680Q4p.LJFF());
                c668640Q4l.LJIIIZ(c668680Q4p.LIZLLL());
                c668640Q4l.LJII(c668680Q4p.LIZIZ());
                arrayList2.add(c668640Q4l);
            }
        }
        linkWindowLayoutConfig.LJJIII(arrayList2);
        return linkWindowLayoutConfig;
    }
}
