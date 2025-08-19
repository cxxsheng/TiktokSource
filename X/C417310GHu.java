package X;

import Y.AComparatorS63S0000000_9;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryInfo;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.toolbar.AILivePhotoEditToolbarExperiment;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GHu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417310GHu {
    public static final String LIZIZ(AigcGenerationStruct aigcGenerationStruct) {
        C416940GGj c416940GGjLIZIZ;
        String regenerateLastTaskId = aigcGenerationStruct.getRegenerateLastTaskId();
        if (regenerateLastTaskId == null) {
            C0GH0 c0gh0LIZIZ = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aiCreationQueueService().getRetryController().LIZIZ();
            AigcRetryInfo retryDetailImpl = aigcGenerationStruct.getRetryDetailImpl();
            if (retryDetailImpl != null) {
                c416940GGjLIZIZ = C416950GGk.LIZIZ(retryDetailImpl);
            } else {
                c416940GGjLIZIZ = null;
            }
            return c0gh0LIZIZ.LIZJ(c416940GGjLIZIZ, null).LJIIIZ;
        }
        return regenerateLastTaskId;
    }

    public static final List LIZ(String fetchFrom, List list) {
        long jLongValue;
        long jLongValue2;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(fetchFrom, "fetchFrom");
        if (!Intrinsics.areEqual(fetchFrom, "record_list")) {
            AILivePhotoEditToolbarExperiment aILivePhotoEditToolbarExperiment = AILivePhotoEditToolbarExperiment.LIZ;
            if (AILivePhotoEditToolbarExperiment.LIZIZ()) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (StringExtKt.isNotNullOrEmpty(LIZIZ((AigcGenerationStruct) obj))) {
                        arrayList.add(obj);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    String strLIZIZ = LIZIZ((AigcGenerationStruct) next);
                    Object arrayList2 = linkedHashMap.get(strLIZIZ);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(strLIZIZ, arrayList2);
                    }
                    ((List) arrayList2).add(next);
                }
                Collection collectionValues = linkedHashMap.values();
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = collectionValues.iterator();
                while (it2.hasNext()) {
                    Iterator it3 = ((List) it2.next()).iterator();
                    if (it3.hasNext()) {
                        Object next2 = it3.next();
                        if (it3.hasNext()) {
                            Long createTimeImpl = ((AigcGenerationStruct) next2).getCreateTimeImpl();
                            if (createTimeImpl != null) {
                                jLongValue = createTimeImpl.longValue();
                            } else {
                                jLongValue = -1;
                            }
                            do {
                                Object next3 = it3.next();
                                Long createTimeImpl2 = ((AigcGenerationStruct) next3).getCreateTimeImpl();
                                if (createTimeImpl2 != null) {
                                    jLongValue2 = createTimeImpl2.longValue();
                                } else {
                                    jLongValue2 = -1;
                                }
                                if (jLongValue < jLongValue2) {
                                    next2 = next3;
                                    jLongValue = jLongValue2;
                                }
                            } while (it3.hasNext());
                        }
                        if (next2 != null) {
                            arrayList3.add(next2);
                        }
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : list) {
                    String strLIZIZ2 = LIZIZ((AigcGenerationStruct) obj2);
                    if (strLIZIZ2 == null || strLIZIZ2.length() == 0) {
                        arrayList4.add(obj2);
                    }
                }
                ArrayList arrayList5 = new ArrayList();
                Iterator it4 = arrayList4.iterator();
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    AigcGenerationStruct aigcGenerationStruct = (AigcGenerationStruct) next4;
                    if (!arrayList3.isEmpty()) {
                        Iterator it5 = arrayList3.iterator();
                        while (it5.hasNext()) {
                            if (Intrinsics.areEqual(LIZIZ((AigcGenerationStruct) it5.next()), aigcGenerationStruct.m807getTaskIdImpl())) {
                                break;
                            }
                        }
                    }
                    arrayList5.add(next4);
                }
                return CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.plus((Collection) arrayList3, (Iterable) arrayList5), new AComparatorS63S0000000_9(10));
            }
        }
        return list;
    }
}
