package com.bytedance.android.livesdk.interactivity.service.emoji.recent;

import X.C1585110rF4;
import X.C2024107pc;
import X.C791050Uto;
import X.C791080Utr;
import X.C936980aNh;
import com.bytedance.android.live.middlelayer.alog.ILiveALogService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddleWareHostEmoji;
import com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS24S0000100_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class EmojiLocalRecentManager {
    public static List<? extends BaseEmoji> LIZJ;
    public static LinkedHashMap<String, C791050Uto> LJFF;
    public static final EmojiLocalRecentManager LIZ = new EmojiLocalRecentManager();
    public static final PluginProperty<C2024107pc> LIZIZ = new PluginProperty<>("live_input_recent_emoji_data", new C2024107pc(new ArrayList()));
    public static final Map<String, BaseEmoji> LIZLLL = new HashMap();
    public static final ArrayList<String> LJ = CollectionsKt__CollectionsKt.arrayListOf("[赞]", "[玫瑰]", "[捂脸]", "[666]", "[鼓掌]", "[呲牙]", "[微笑]", "[耶]", "[爱心]");

    public static void LIZJ() {
        LinkedHashMap<String, C791050Uto> linkedHashMap;
        if (LJFF == null) {
            LJFF = new LinkedHashMap<>();
            for (C791050Uto c791050Uto : LIZIZ()) {
                String strLIZIZ = c791050Uto.LIZIZ();
                if (strLIZIZ != null && (linkedHashMap = LJFF) != null) {
                    linkedHashMap.put(strLIZIZ, c791050Uto);
                }
            }
        }
    }

    public static List LIZ() {
        List<BaseEmoji> arrayList;
        String description;
        List<? extends BaseEmoji> list = LIZJ;
        if (list == null || list.isEmpty()) {
            C1585110rF4.LIZ().LIZ.getClass();
            IMiddleWareHostEmoji iMiddleWareHostEmoji = (IMiddleWareHostEmoji) ServiceManager.getService(IMiddleWareHostEmoji.class);
            if (iMiddleWareHostEmoji != null) {
                arrayList = iMiddleWareHostEmoji.loadAllBaseEmoji();
            } else {
                arrayList = new ArrayList<>();
            }
            LIZJ = arrayList;
            ((HashMap) LIZLLL).clear();
            List<? extends BaseEmoji> list2 = LIZJ;
            if (list2 != null) {
                for (BaseEmoji baseEmoji : list2) {
                    if (baseEmoji != null && (description = baseEmoji.getDescription()) != null && description.length() != 0) {
                        ((HashMap) LIZLLL).put(baseEmoji.getDescription(), baseEmoji);
                    }
                }
            }
        }
        List<? extends BaseEmoji> list3 = LIZJ;
        if (list3 == null) {
            return new ArrayList();
        }
        return list3;
    }

    public static List LIZIZ() {
        List<C791050Uto> arrayList;
        List listLIZ = LIZ();
        try {
            arrayList = LIZIZ.LIZ().LIZ();
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.int.se.em.rec19.emo22", "glocrec5emo", "java/lang/Throwable", ProfileManager.VERSION);
            arrayList = new ArrayList<>();
        }
        if (arrayList.size() < 8) {
            List<String> listSubList = LJ.subList(0, 8 - arrayList.size());
            Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSubList, 10));
            Iterator<T> it = listSubList.iterator();
            while (it.hasNext()) {
                arrayList2.add(new C791050Uto((String) it.next(), 0L, new ArrayList()));
            }
            arrayList.addAll(arrayList2);
        }
        if (arrayList.size() < 8) {
            ILiveALogService iLiveALogServiceLJFF = C936980aNh.LJFF();
            if (iLiveALogServiceLJFF != null) {
                iLiveALogServiceLJFF.e("EmojiLocalRecentManager", "recent data is error!");
            }
            Iterator it2 = listLIZ.iterator();
            if (it2.hasNext()) {
                BaseEmoji baseEmoji = (BaseEmoji) it2.next();
                int size = 8 - arrayList.size();
                for (int i = 0; i < size; i++) {
                    C791050Uto c791050Uto = new C791050Uto(baseEmoji.getDescription(), 0L, new ArrayList());
                    if (!arrayList.contains(c791050Uto)) {
                        arrayList.add(c791050Uto);
                    }
                }
            }
        }
        return arrayList;
    }

    public static void LIZLLL(BaseEmoji emoji) {
        C791050Uto c791050Uto;
        boolean z;
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        LIZJ();
        LinkedHashMap<String, C791050Uto> linkedHashMap = LJFF;
        if (linkedHashMap == null || (c791050Uto = linkedHashMap.remove(emoji.getDescription())) == null) {
            c791050Uto = new C791050Uto(emoji.getDescription(), 0L, new ArrayList());
        }
        c791050Uto.LJ(System.currentTimeMillis());
        long jCurrentTimeMillis = System.currentTimeMillis() / 86400000;
        ArrayList<C791080Utr> arrayListLIZJ = c791050Uto.LIZJ();
        if (arrayListLIZJ != null) {
            CollectionsKt__MutableCollectionsKt.removeAll((List) arrayListLIZJ, (Function1) new ALambdaS24S0000100_19(jCurrentTimeMillis, 3));
            C791080Utr c791080Utr = (C791080Utr) CollectionsKt___CollectionsKt.lastOrNull((List) arrayListLIZJ);
            if (c791080Utr != null && c791080Utr.LIZIZ() == jCurrentTimeMillis) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                c791080Utr.LIZLLL(c791080Utr.LIZ() + 1);
            } else if (arrayListLIZJ.size() >= 7) {
                arrayListLIZJ.remove(0);
                arrayListLIZJ.add(new C791080Utr(jCurrentTimeMillis, 1L));
            } else {
                arrayListLIZJ.add(new C791080Utr(jCurrentTimeMillis, 1L));
            }
            LinkedHashMap<String, C791050Uto> linkedHashMap2 = LJFF;
            if (linkedHashMap2 != null) {
                linkedHashMap2.put(emoji.getDescription(), c791050Uto);
            }
        }
    }
}
