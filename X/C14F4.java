package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.GeneralLabelStruct;
import com.ss.ugc.aweme.LabelCandidate;
import com.ss.ugc.aweme.LabelContainer;
import com.ss.ugc.aweme.LabelDataMap;
import com.ss.ugc.aweme.StaticLabelInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14F4, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14F4 {
    public static final void LIZIZ(GeneralLabelStruct generalLabelStruct) {
        Intrinsics.checkNotNullParameter(generalLabelStruct, "<this>");
        List<LabelCandidate> list = generalLabelStruct.candidates;
        if (list != null && !(list instanceof CopyOnWriteArrayList)) {
            generalLabelStruct.candidates = new CopyOnWriteArrayList(list);
        }
    }

    public static final LabelContainer LIZJ(Aweme aweme) {
        List<LabelContainer> list;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        StaticLabelInfo staticLabelInfoLJ = LJ(aweme);
        if (staticLabelInfoLJ != null && (list = staticLabelInfoLJ.containers) != null) {
            return (LabelContainer) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        }
        return null;
    }

    public static final boolean LJFF(Aweme aweme) {
        List<LabelCandidate> list;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        GeneralLabelStruct generalLabelStruct = aweme.generalLabel;
        if (generalLabelStruct != null && (list = generalLabelStruct.candidates) != null && (!list.isEmpty())) {
            return true;
        }
        return false;
    }

    public static final Map LIZLLL(Aweme aweme) {
        List<LabelDataMap> list;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        StaticLabelInfo staticLabelInfoLJ = LJ(aweme);
        if (staticLabelInfoLJ != null && (list = staticLabelInfoLJ.dataMap) != null) {
            ArrayList arrayList = new ArrayList();
            for (LabelDataMap labelDataMap : list) {
                linkedHashMap.put(labelDataMap.key, labelDataMap.data);
                arrayList.add(Unit.INSTANCE);
            }
        }
        return linkedHashMap;
    }

    public static final StaticLabelInfo LJ(Aweme aweme) {
        List<LabelCandidate> list;
        Object next;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        GeneralLabelStruct generalLabelStruct = aweme.generalLabel;
        if (generalLabelStruct == null || (list = generalLabelStruct.candidates) == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((LabelCandidate) next).businessId, "recommend_follow_reason")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        LabelCandidate labelCandidate = (LabelCandidate) next;
        if (labelCandidate == null) {
            return null;
        }
        return labelCandidate.staticLabel;
    }

    public static final void LIZ(Aweme aweme, LabelCandidate labelCandidate) {
        List<LabelCandidate> list;
        List<LabelCandidate> list2;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        GeneralLabelStruct generalLabelStruct = aweme.generalLabel;
        if (generalLabelStruct == null) {
            GeneralLabelStruct generalLabelStruct2 = new GeneralLabelStruct();
            generalLabelStruct2.strategy = 1;
            generalLabelStruct2.candidates = new CopyOnWriteArrayList();
            aweme.generalLabel = generalLabelStruct2;
        } else {
            generalLabelStruct.strategy = 1;
            LIZIZ(generalLabelStruct);
            GeneralLabelStruct generalLabelStruct3 = aweme.generalLabel;
            if (generalLabelStruct3 != null && (list = generalLabelStruct3.candidates) != null) {
                list.clear();
            }
        }
        GeneralLabelStruct generalLabelStruct4 = aweme.generalLabel;
        if (generalLabelStruct4 != null) {
            LIZIZ(generalLabelStruct4);
        }
        GeneralLabelStruct generalLabelStruct5 = aweme.generalLabel;
        if (generalLabelStruct5 != null && (list2 = generalLabelStruct5.candidates) != null) {
            list2.add(labelCandidate);
        }
    }

    public static final boolean LJI(Aweme aweme, String str) {
        GeneralLabelStruct generalLabelStruct;
        List<LabelCandidate> list;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (str != null && str.length() != 0 && (generalLabelStruct = aweme.generalLabel) != null && (list = generalLabelStruct.candidates) != null) {
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((LabelCandidate) it.next()).businessId, str)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static final void LJII(Aweme aweme, String str) {
        List<LabelCandidate> list;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (str != null && str.length() != 0 && LJI(aweme, str)) {
            GeneralLabelStruct generalLabelStruct = aweme.generalLabel;
            if (generalLabelStruct != null) {
                LIZIZ(generalLabelStruct);
            }
            GeneralLabelStruct generalLabelStruct2 = aweme.generalLabel;
            if (generalLabelStruct2 != null && (list = generalLabelStruct2.candidates) != null) {
                for (LabelCandidate labelCandidate : list) {
                    if (Intrinsics.areEqual(labelCandidate.businessId, str)) {
                        list.remove(labelCandidate);
                    }
                }
            }
        }
    }
}
