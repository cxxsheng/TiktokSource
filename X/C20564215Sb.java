package X;

import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.15Sb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20564215Sb {
    public static C20564715Sg LIZ(CommentParams commentParams, List list, long j, long j2, boolean z, long j3, List list2, String extra, boolean z2, int i, int i2, String contextInfo, long j4, String previousPage) {
        C20564715Sg c20564815Sh;
        long jLongValue;
        String shopId;
        Long longOrNull;
        long jLongValue2;
        long j5;
        String referKolId;
        Long longOrNull2;
        String productId;
        Long longOrNull3;
        long jLongValue3;
        int showOrderStat;
        String referKolId2;
        Long longOrNull4;
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(contextInfo, "contextInfo");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        C0DMN.LIZ.getClass();
        long jLongValue4 = 0;
        if (C0DMN.LIZIZ()) {
            if (commentParams != null && (referKolId2 = commentParams.getReferKolId()) != null && (longOrNull4 = StringsKt__StringNumberConversionsKt.toLongOrNull(referKolId2)) != null) {
                jLongValue3 = longOrNull4.longValue();
            } else {
                jLongValue3 = 0;
                if (commentParams == null) {
                    showOrderStat = 0;
                }
                c20564815Sh = new C20564315Sc("", jLongValue3, list, z2 ? 1 : 0, list2, showOrderStat);
            }
            showOrderStat = commentParams.getShowOrderStat();
            c20564815Sh = new C20564315Sc("", jLongValue3, list, z2 ? 1 : 0, list2, showOrderStat);
        } else {
            if (commentParams != null && (shopId = commentParams.getShopId()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(shopId)) != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            c20564815Sh = new C20564815Sh(jLongValue);
        }
        if (commentParams != null && (productId = commentParams.getProductId()) != null && (longOrNull3 = StringsKt__StringNumberConversionsKt.toLongOrNull(productId)) != null) {
            jLongValue2 = longOrNull3.longValue();
        } else {
            jLongValue2 = 0;
        }
        c20564815Sh.LIZ = jLongValue2;
        c20564815Sh.LIZIZ = j3;
        c20564815Sh.LIZJ = j;
        long j6 = -1;
        if (z) {
            j5 = j2;
        } else {
            j5 = -1;
        }
        c20564815Sh.LIZLLL = j5;
        if (!z) {
            j6 = j2;
        }
        c20564815Sh.LJ = j6;
        if (commentParams != null && (referKolId = commentParams.getReferKolId()) != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(referKolId)) != null) {
            jLongValue4 = longOrNull2.longValue();
        }
        c20564815Sh.LJFF = jLongValue4;
        c20564815Sh.LJI = i;
        C15SO c15so = new C15SO();
        c15so.LIZIZ();
        c15so.LIZ(Boolean.FALSE);
        c20564815Sh.LJII = CollectionsKt__CollectionsKt.mutableListOf(c15so);
        c20564815Sh.LJIIIIZZ = C0DS6.LIZ();
        c20564815Sh.LJIIIZ = i2;
        c20564815Sh.LJIIJ = contextInfo;
        c20564815Sh.LJIIJJI = extra;
        c20564815Sh.LJIIL = j4;
        c20564815Sh.LJIILIIL = previousPage;
        return c20564815Sh;
    }
}
