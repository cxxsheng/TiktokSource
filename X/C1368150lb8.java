package X;

import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.shortvideo.infini.AdjustmentData;
import com.ss.android.ugc.aweme.shortvideo.infini.SlotAdjustment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lb8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368150lb8 {
    public static final boolean LIZJ(AdjustmentData adjustmentData) {
        boolean z;
        Intrinsics.checkNotNullParameter(adjustmentData, "<this>");
        if (adjustmentData.getIntensity() == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    public static final List<SlotAdjustment> LIZ(List<SlotAdjustment> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((SlotAdjustment) it.next()).copy());
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }

    public static final void LIZIZ(List list, String str, AdjustmentData adjustment) {
        Object obj;
        Object next;
        Integer numValueOf;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(adjustment, "adjustment");
        if (str == null) {
            new ArrayList();
            return;
        }
        Iterator it = list.iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((SlotAdjustment) next).getSlotId(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        SlotAdjustment slotAdjustment = (SlotAdjustment) next;
        if (slotAdjustment == null) {
            slotAdjustment = new SlotAdjustment("", new ArrayList());
            slotAdjustment.setSlotId(str);
            slotAdjustment.setAdjustmentDataList(new ArrayList());
            list.add(slotAdjustment);
        }
        Iterator<AdjustmentData> it2 = slotAdjustment.getAdjustmentDataList().iterator();
        int i = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            FilterBean filterBean = it2.next().getFilterBean();
            if (filterBean != null) {
                numValueOf = Integer.valueOf(filterBean.getId());
            } else {
                numValueOf = null;
            }
            FilterBean filterBean2 = adjustment.getFilterBean();
            if (filterBean2 != null) {
                numValueOf2 = Integer.valueOf(filterBean2.getId());
            } else {
                numValueOf2 = null;
            }
            if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                if (i != -1) {
                    slotAdjustment.getAdjustmentDataList().set(i, adjustment.copy(adjustment.filterBean, adjustment.intensity, adjustment.f68default, adjustment.slideTypeDoubleDirection, adjustment.state, adjustment.cancel));
                }
            } else {
                i++;
            }
        }
        slotAdjustment.getAdjustmentDataList().add(adjustment.copy(adjustment.filterBean, adjustment.intensity, adjustment.f68default, adjustment.slideTypeDoubleDirection, adjustment.state, adjustment.cancel));
        Iterator it3 = list.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next2 = it3.next();
            if (Intrinsics.areEqual(((SlotAdjustment) next2).getSlotId(), str)) {
                obj = next2;
                break;
            }
        }
        SlotAdjustment slotAdjustment2 = (SlotAdjustment) obj;
        if (slotAdjustment2 == null || slotAdjustment2.getAdjustmentDataList() == null) {
            new ArrayList();
        }
    }
}
