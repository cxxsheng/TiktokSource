package X;

import com.ss.android.ugc.aweme.emoji.elfemoji.ElfEmojiDataManager;
import com.ss.android.ugc.aweme.emoji.elfemoji.ElfEmojiResponse;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.model.Author;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.store.model.response.ResourcesListAggregationResponse;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vIX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1741020vIX {
    public static final C1741020vIX LIZ = new C1741020vIX();
    public static final LinkedHashMap<Resources, List<Emoji>> LIZIZ = new LinkedHashMap<>();
    public static final LinkedList<Resources> LIZJ = new LinkedList<>();
    public static final Set<InterfaceC1742070vKE> LIZLLL = new LinkedHashSet();
    public static boolean LJ;

    public final synchronized LinkedList<Resources> LIZIZ() {
        LinkedList<Resources> linkedList;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(LIZJ);
        linkedList = new LinkedList<>();
        linkedList.addAll(linkedHashSet);
        return linkedList;
    }

    static {
        InterfaceC1740140vH7 interfaceC1740140vH7 = new InterfaceC1740140vH7() { // from class: X.0vIY
            @Override // X.InterfaceC1740140vH7
            public final void LJ(List<String> list, List<String> list2) {
            }

            @Override // X.InterfaceC1740140vH7
            public final void LJFF(HashMap<String, LinkedHashMap<Resources, List<Emoji>>> map) {
            }

            @Override // X.InterfaceC1740140vH7
            public final void LIZ(int i, Resources resources, List<Emoji> list) {
                if (list != null && (!list.isEmpty()) && resources != null) {
                    synchronized (this) {
                        C1741020vIX.LIZIZ.put(resources, list);
                        Iterator<InterfaceC1742070vKE> it = C1741020vIX.LIZLLL.iterator();
                        while (it.hasNext()) {
                            it.next().LIZ(new C1740410vHY(new C1741410vJA(CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(resources.getId())))));
                        }
                    }
                }
            }
        };
        C1741050vIa c1741050vIaLIZJ = C1741050vIa.LIZJ();
        if (!((ArrayList) c1741050vIaLIZJ.LIZ).contains(interfaceC1740140vH7)) {
            ((ArrayList) c1741050vIaLIZJ.LIZ).add(interfaceC1740140vH7);
        }
    }

    public final void LIZLLL() {
        LinkedList<Resources> linkedList = LIZJ;
        if (!linkedList.isEmpty()) {
            return;
        }
        List<Resources> listLIZ = C1740370vHU.LIZ("STORE");
        if (!listLIZ.isEmpty()) {
            IMLog.i("EmoticonSourceManager", "加载系列表情本地缓存数据ResourcesList");
            synchronized (this) {
                LIZIZ.clear();
                linkedList.clear();
                linkedList.addAll(listLIZ);
            }
            LJ = true;
        }
    }

    public final void LJFF(InterfaceC1742070vKE observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Set<InterfaceC1742070vKE> set = LIZLLL;
        set.remove(observer);
        synchronized (this) {
            if (set.size() == 0) {
                IMLog.i("EmoticonSourceManager", "清理本地商店表情缓存数据");
                LIZIZ.clear();
            }
        }
    }

    public final synchronized void LJI(Resources resources) {
        if (resources == null) {
            return;
        }
        LinkedHashMap<Resources, List<Emoji>> linkedHashMap = LIZIZ;
        if (linkedHashMap.containsKey(resources)) {
            linkedHashMap.remove(resources);
        }
        LIZJ.remove(resources);
        EventBusWrapper.post(new C1741860vJt(resources.getId(), 2));
    }

    public final synchronized void LIZ(Resources resources) {
        if (resources == null) {
            return;
        }
        resources.setType("STORE");
        LinkedHashMap<Resources, List<Emoji>> linkedHashMap = LIZIZ;
        if (!linkedHashMap.containsKey(resources)) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (resources.getStickerType() != 19 && resources.getStickerType() != 18) {
            } else {
                List<Emoji> stickerList = resources.getStickerList();
                if (stickerList == null) {
                    stickerList = CollectionsKt__CollectionsKt.emptyList();
                }
            }
            linkedHashMap2.putAll(linkedHashMap);
            linkedHashMap.clear();
            linkedHashMap.putAll(linkedHashMap2);
        }
        LIZJ.add(0, resources);
        EventBusWrapper.post(new C1741860vJt(resources.getId(), 1));
    }

    public final void LJII(LinkedHashMap<Resources, List<Emoji>> linkedHashMap) {
        LinkedList<Resources> linkedList;
        synchronized (this) {
            LinkedHashMap<Resources, List<Emoji>> linkedHashMap2 = LIZIZ;
            linkedHashMap2.clear();
            linkedHashMap2.putAll(linkedHashMap);
            linkedList = LIZJ;
            linkedList.clear();
            linkedList.addAll(linkedHashMap.keySet());
        }
        LJ = true;
        IMLog.i("EmoticonSourceManager", "聚合接口更新商店表情缓存数据");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedList, 10));
        Iterator<Resources> it = linkedList.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(it.next().getId()));
        }
        List list = CollectionsKt___CollectionsKt.toList(arrayList);
        Iterator<InterfaceC1742070vKE> it2 = LIZLLL.iterator();
        while (it2.hasNext()) {
            it2.next().LIZ(new C1740410vHY(new C1741410vJA(list)));
        }
    }

    public final synchronized int LJ(ResourcesListAggregationResponse resourcesListAggregationResponse, boolean z) {
        int i;
        boolean z2;
        List<Emoji> listLIZIZ;
        String secUid;
        List<Resources> arrayList = new ArrayList<>();
        if (z) {
            IMLog.i("handleResourcesData success type");
            if (resourcesListAggregationResponse == null || (arrayList = resourcesListAggregationResponse.getStoreList()) == null) {
                arrayList = CollectionsKt__CollectionsKt.emptyList();
            }
            Iterator<Resources> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().setType("STORE");
            }
            C1740370vHU.LIZIZ(arrayList);
            if (!arrayList.isEmpty()) {
                C1737220vCP.LIZ(arrayList);
            }
            i = 1;
        } else {
            List<Resources> listLIZ = C1740370vHU.LIZ("STORE");
            if (!listLIZ.isEmpty()) {
                arrayList = listLIZ;
                i = 2;
            } else {
                i = -1;
            }
        }
        IMLog.i("handleResourcesData type = STORE size = " + arrayList.size());
        if (i != -1 && (!arrayList.isEmpty())) {
            LinkedHashMap<Resources, List<Emoji>> linkedHashMap = new LinkedHashMap<>();
            for (Resources resources : arrayList) {
                if (resources.getStickerType() != 19 && resources.getStickerType() != 18) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                Long convShortId = null;
                if (z2) {
                    List<Emoji> stickerList = resources.getStickerList();
                    if (stickerList != null && (!stickerList.isEmpty())) {
                        for (Emoji emoji : stickerList) {
                            Author author = emoji.getAuthor();
                            if (author != null) {
                                secUid = author.getSecUid();
                            } else {
                                secUid = null;
                            }
                            emoji.setAuthorId(secUid);
                        }
                    }
                    listLIZIZ = resources.getStickerList();
                    if (listLIZIZ == null) {
                        listLIZIZ = new ArrayList<>();
                    }
                } else {
                    listLIZIZ = C1737220vCP.LIZIZ("STORE", resources);
                }
                if (resourcesListAggregationResponse != null) {
                    convShortId = resourcesListAggregationResponse.getConvShortId();
                }
                LIZJ(true, resources.getStickerType(), convShortId);
                linkedHashMap.put(resources, listLIZIZ);
            }
            LJII(linkedHashMap);
        }
        return i;
    }

    public static void LIZJ(boolean z, int i, Long l) {
        ElfEmojiResponse elfEmojiResponseLIZJ;
        if (l != null && z && ElfEmojiDataManager.LJII(Integer.valueOf(i))) {
            long jLongValue = l.longValue();
            if (!ElfEmojiDataManager.LJI(jLongValue)) {
                IMLog2.LJIIJ(IMModuleTag.IM_ELF_EMOJI, "recoverDataFromLocal: cache invalid", null);
            } else {
                if (ElfEmojiDataManager.LIZ.containsKey(Long.valueOf(jLongValue)) || (elfEmojiResponseLIZJ = new C1741620vJV().LIZJ(jLongValue)) == null) {
                    return;
                }
                ElfEmojiDataManager.LIZIZ(jLongValue, elfEmojiResponseLIZJ);
                IIMInternalService.Companion.getClass();
                C1844710xzm.LIZ().getMiscService().forceRefreshActionBar();
            }
        }
    }
}
