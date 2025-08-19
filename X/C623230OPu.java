package X;

import com.bytedance.android.ec.model.promotion.ECUIAskExplainInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OPu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C623230OPu {
    public static final /* synthetic */ int LJFF = 0;
    public List<? extends C0OP6> LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public List<C0OQ3> LJ;

    public final List<C0OP6> LIZ() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.LIZ);
        List<C0OQ3> list = this.LJ;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C0OQ3) it.next()).LIZIZ);
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public final void LIZIZ(C0OP6 c0op6, boolean z) {
        ECUIAskExplainInfo askExplainInfo;
        String promotionId = null;
        if (c0op6 != null) {
            promotionId = c0op6.getPromotionId();
        }
        if (this.LIZIZ == 0) {
            List<? extends C0OP6> list = this.LIZ;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                C0OP6 c0op62 = (C0OP6) obj;
                if (c0op62.isRelatedInfo() && !c0op62.isDynamicRecommended()) {
                    arrayList.add(obj);
                }
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            List<C0OQ3> list2 = this.LJ;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(((C0OQ3) it.next()).LIZIZ);
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                C0OP6 c0op63 = (C0OP6) next;
                if (c0op63.isRelatedInfo() && !c0op63.isDynamicRecommended()) {
                    arrayList3.add(next);
                }
            }
            if (!arrayList3.isEmpty()) {
                mutableList.addAll(arrayList3);
            }
            List<? extends C0OP6> list3 = this.LIZ;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : list3) {
                if (((C0OP6) obj2).isDynamicRecommended()) {
                    arrayList4.add(obj2);
                }
            }
            List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4);
            List<C0OQ3> list4 = this.LJ;
            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
            Iterator<T> it3 = list4.iterator();
            while (it3.hasNext()) {
                arrayList5.add(((C0OQ3) it3.next()).LIZIZ);
            }
            ArrayList arrayList6 = new ArrayList();
            Iterator it4 = arrayList5.iterator();
            while (it4.hasNext()) {
                Object next2 = it4.next();
                if (((C0OP6) next2).isDynamicRecommended()) {
                    arrayList6.add(next2);
                }
            }
            if (!arrayList6.isEmpty()) {
                mutableList2.addAll(arrayList6);
            }
            List<? extends C0OP6> list5 = this.LIZ;
            ArrayList arrayList7 = new ArrayList();
            for (Object obj3 : list5) {
                C0OP6 c0op64 = (C0OP6) obj3;
                if (!c0op64.isOnTopExplaining() && !c0op64.isRelatedInfo()) {
                    arrayList7.add(obj3);
                }
            }
            List mutableList3 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList7);
            List<C0OQ3> list6 = this.LJ;
            ArrayList arrayList8 = new ArrayList();
            for (Object obj4 : list6) {
                if (!((C0OQ3) obj4).LIZIZ.isRelatedInfo()) {
                    arrayList8.add(obj4);
                }
            }
            for (int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(arrayList8); -1 < lastIndex; lastIndex--) {
                C0OQ3 c0oq3 = (C0OQ3) arrayList8.get(lastIndex);
                int size = mutableList3.size();
                int i = c0oq3.LIZ;
                if (i >= 0 && i <= size) {
                    mutableList3.add(i, c0oq3.LIZIZ);
                }
            }
            Pair pairLIZ = C623240OPv.LIZ(c0op6, mutableList, mutableList2, mutableList3);
            this.LIZ = (List) pairLIZ.getFirst();
            this.LJ = (List) pairLIZ.getSecond();
        }
        for (C0OP6 c0op65 : this.LIZ) {
            if (!Intrinsics.areEqual(c0op65.getPromotionId(), promotionId)) {
                if (z && (askExplainInfo = c0op65.getAskExplainInfo()) != null) {
                    askExplainInfo.resetAckExplainStatus();
                }
                c0op65.setExplainType(0);
            } else if (c0op65.getExplainType() != 2) {
                c0op65.setExplainType(1);
            }
        }
    }

    public C623230OPu(int i, int i2, int i3, List list, List removedPromotions) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(removedPromotions, "removedPromotions");
        this.LIZ = list;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = removedPromotions;
    }
}
