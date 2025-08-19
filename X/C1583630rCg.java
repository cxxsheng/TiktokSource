package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddleWareHostEmoji;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.RecommendShortcutEmoji;
import com.bytedance.android.livesdk.interactivity.service.emoji.recent.EmojiLocalRecentManager;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rCg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1583630rCg {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList, java.util.List] */
    @JvmStatic
    public static final List<BaseEmoji> LIZ(int i) {
        RecommendShortcutEmoji recommendShortcutEmojiLIZ;
        ArrayList arrayList;
        ?? arrayList2;
        List<BaseEmoji> arrayList3;
        long jLIZLLL;
        List<C2467109es> list;
        InterfaceC1162204Zt<RecommendShortcutEmoji> interfaceC1162204ZtOw;
        InterfaceC1583400rCJ interfaceC1583400rCJLJ = C1578090r3k.LJ();
        if (interfaceC1583400rCJLJ == null || (interfaceC1162204ZtOw = interfaceC1583400rCJLJ.Ow()) == null || (recommendShortcutEmojiLIZ = interfaceC1162204ZtOw.getValue()) == null) {
            recommendShortcutEmojiLIZ = InterfaceC1584170rDY.LJIIIIZZ.LIZ();
        }
        C791050Uto value = null;
        if (recommendShortcutEmojiLIZ != null && (list = recommendShortcutEmojiLIZ.a) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (C2467109es c2467109es : list) {
                arrayList.add(new C791100Utt(c2467109es.a, c2467109es.b));
            }
        } else {
            arrayList = null;
        }
        IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
        if (iMiddlewareHostBusiness != null) {
            arrayList2 = iMiddlewareHostBusiness.getRecommendEmojiList();
        } else {
            arrayList2 = 0;
        }
        EmojiLocalRecentManager emojiLocalRecentManager = EmojiLocalRecentManager.LIZ;
        IMiddlewareHostBusiness iMiddlewareHostBusiness2 = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
        int i2 = 0;
        if (iMiddlewareHostBusiness2 != null && iMiddlewareHostBusiness2.isEnablePersonalRecommend() && new SettingKey<Boolean>() { // from class: X.082d
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && arrayList != null && !arrayList.isEmpty()) {
            EmojiLocalRecentManager.LIZJ();
            final LinkedHashMap<String, C791050Uto> linkedHashMap = EmojiLocalRecentManager.LJFF;
            if (linkedHashMap == null) {
                arrayList2 = CollectionsKt__CollectionsKt.emptyList();
            } else {
                for (Map.Entry<String, C791050Uto> entry : linkedHashMap.entrySet()) {
                    if (value == null || entry.getValue().LIZLLL() > value.LIZLLL()) {
                        value = entry.getValue();
                    }
                }
                C791050Uto c791050Uto = value;
                if (c791050Uto != null) {
                    jLIZLLL = c791050Uto.LIZLLL();
                } else {
                    jLIZLLL = 0;
                }
                final long jMax = Math.max(1L, jLIZLLL);
                final HashMap map = new HashMap();
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C791100Utt c791100Utt = (C791100Utt) it.next();
                        String str = c791100Utt.LIZ;
                        if (str != null) {
                            map.put(str, c791100Utt);
                        }
                    }
                }
                arrayList2 = new ArrayList();
                EmojiLocalRecentManager emojiLocalRecentManager2 = EmojiLocalRecentManager.LIZ;
                arrayList2.addAll(EmojiLocalRecentManager.LIZ());
                C791060Utp value2 = new SettingKey<C791060Utp>() { // from class: X.0Utq
                    {
                        new C791060Utp();
                        new C791060Utp();
                    }
                }.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                final C791060Utp c791060Utp = value2;
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList2, new Comparator() { // from class: X.0Uts
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        int i3;
                        BaseEmoji baseEmoji = (BaseEmoji) obj;
                        BaseEmoji baseEmoji2 = (BaseEmoji) obj2;
                        C791050Uto c791050Uto2 = linkedHashMap.get(baseEmoji.getDescription());
                        if (c791050Uto2 == null) {
                            c791050Uto2 = new C791050Uto(baseEmoji.getDescription(), 0L, new ArrayList());
                        }
                        C791100Utt c791100Utt2 = map.get(baseEmoji.getDescription());
                        int i4 = 1;
                        if (c791100Utt2 != null) {
                            i3 = c791100Utt2.LIZIZ;
                        } else {
                            i3 = 1;
                        }
                        float fLIZ = c791050Uto2.LIZ(jMax, i3, c791060Utp);
                        C791050Uto c791050Uto3 = linkedHashMap.get(baseEmoji2.getDescription());
                        if (c791050Uto3 == null) {
                            c791050Uto3 = new C791050Uto(baseEmoji2.getDescription(), 0L, new ArrayList());
                        }
                        C791100Utt c791100Utt3 = map.get(baseEmoji2.getDescription());
                        if (c791100Utt3 != null) {
                            i4 = c791100Utt3.LIZIZ;
                        }
                        float fLIZ2 = c791050Uto3.LIZ(jMax, i4, c791060Utp);
                        baseEmoji.recommendScore = fLIZ;
                        baseEmoji2.recommendScore = fLIZ2;
                        return -Float.compare(fLIZ, fLIZ2);
                    }
                });
            }
        } else {
            if (arrayList2 == 0 || ((!arrayList2.isEmpty()) && arrayList2.size() > 8 && (arrayList2 = arrayList2.subList(0, 8)) == 0)) {
                arrayList2 = new ArrayList();
                for (C791050Uto c791050Uto2 : EmojiLocalRecentManager.LIZIZ()) {
                    C1585110rF4 c1585110rF4LIZ = C1585110rF4.LIZ();
                    String strLIZIZ = c791050Uto2.LIZIZ();
                    c1585110rF4LIZ.LIZ.getClass();
                    IMiddleWareHostEmoji iMiddleWareHostEmoji = (IMiddleWareHostEmoji) ServiceManager.getService(IMiddleWareHostEmoji.class);
                    if (iMiddleWareHostEmoji != null) {
                        arrayList3 = iMiddleWareHostEmoji.loadAllBaseEmoji();
                    } else {
                        arrayList3 = new ArrayList<>();
                    }
                    Iterator<BaseEmoji> it2 = arrayList3.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            BaseEmoji next = it2.next();
                            if (strLIZIZ.equals(next.getDescription())) {
                                arrayList2.add(next);
                                break;
                            }
                        }
                    }
                }
            }
            for (Object obj : arrayList2) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                BaseEmoji baseEmoji = (BaseEmoji) obj;
                baseEmoji.isLatestUseEmoji = true;
                baseEmoji.position = i2;
                BaseEmoji baseEmoji2 = (BaseEmoji) ((HashMap) EmojiLocalRecentManager.LIZLLL).get(baseEmoji.getDescription());
                if (baseEmoji2 != null) {
                    baseEmoji.recommendScore = baseEmoji2.recommendScore;
                }
                i2 = i3;
            }
        }
        return CollectionsKt___CollectionsKt.take(arrayList2, i);
    }
}
