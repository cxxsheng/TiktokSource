package X;

import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YoT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C889660YoT {
    public static final Integer LIZJ(C893960YvP c893960YvP) {
        Intrinsics.checkNotNullParameter(c893960YvP, "<this>");
        return (Integer) C889670YoU.LIZIZ(c893960YvP, "position");
    }

    public static final SearchAggregateCommodity LIZLLL(C893960YvP c893960YvP) {
        Intrinsics.checkNotNullParameter(c893960YvP, "<this>");
        return (SearchAggregateCommodity) C889670YoU.LIZIZ(c893960YvP, "commodity");
    }

    public static final ItemMobParam LJ(C893960YvP c893960YvP) {
        Intrinsics.checkNotNullParameter(c893960YvP, "<this>");
        return (ItemMobParam) C889670YoU.LIZIZ(c893960YvP, "itemMobParam");
    }

    public static final DynamicCardData LIZ(C893960YvP c893960YvP) {
        Intrinsics.checkNotNullParameter(c893960YvP, "<this>");
        Object businessData = c893960YvP.LIZIZ.getBusinessData();
        if (businessData instanceof DynamicCardData) {
            return (DynamicCardData) businessData;
        }
        return null;
    }

    public static final SearchDynamicPatch LIZIZ(C893960YvP c893960YvP) {
        DynamicCardData dynamicCardData;
        Intrinsics.checkNotNullParameter(c893960YvP, "<this>");
        Object businessData = c893960YvP.LIZIZ.getBusinessData();
        if (!(businessData instanceof DynamicCardData) || (dynamicCardData = (DynamicCardData) businessData) == null) {
            return null;
        }
        return dynamicCardData.getDynamicPatch();
    }
}
