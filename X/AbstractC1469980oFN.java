package X;

import com.bytedance.android.live.openplatform.api.model.shelf.ProductIntroductionInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductLabelInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oFN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1469980oFN {
    public abstract boolean LIZ();

    public abstract boolean LIZIZ();

    public abstract boolean LIZJ();

    public abstract boolean LIZLLL();

    public abstract boolean LJ();

    public abstract boolean LJFF();

    public abstract boolean LJI();

    public final boolean LJIIIIZZ() {
        if (!LIZLLL() && !LIZ()) {
            return false;
        }
        return true;
    }

    public final boolean LJIIIZ() {
        if (!LIZIZ() && !LJI()) {
            return false;
        }
        return true;
    }

    public final boolean LJII() {
        if (!LIZJ() && !LJFF() && !LIZLLL() && !LIZ() && !LIZIZ() && !LJI() && !LJ()) {
            return false;
        }
        return true;
    }

    public final List<ProductIntroductionInfo> LJIIJ(List<ProductIntroductionInfo> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!LIZLLL()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((ProductIntroductionInfo) obj).d != 1) {
                    arrayList.add(obj);
                }
            }
            list = arrayList;
        }
        if (!LIZ()) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (((ProductIntroductionInfo) obj2).d != 2) {
                    arrayList2.add(obj2);
                }
            }
            return arrayList2;
        }
        return list;
    }

    public final List<ProductLabelInfo> LJIIJJI(List<ProductLabelInfo> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!LIZIZ()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((ProductLabelInfo) obj).h != 2) {
                    arrayList.add(obj);
                }
            }
            list = arrayList;
        }
        if (!LJI()) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (((ProductLabelInfo) obj2).h != 3) {
                    arrayList2.add(obj2);
                }
            }
            return arrayList2;
        }
        return list;
    }
}
