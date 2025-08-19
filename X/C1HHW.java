package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.notes.BubbleShowInterval;
import com.ss.android.ugc.aweme.closefriends.notes.BubbleStrategyInterval;
import com.ss.android.ugc.aweme.closefriends.notes.bubble.StrategyID;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HHW, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HHW {
    public static final PublishSubject<C1HHU> LIZ;
    public static final List<C1HHY> LIZIZ;
    public static final ConcurrentHashMap<String, C1HHX> LIZJ;
    public static List<C958870ax0> LIZLLL;
    public static long LJ;

    static {
        PublishSubject<C1HHU> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LIZ = publishSubjectCreate;
        LIZIZ = CollectionsKt__CollectionsJVMKt.listOf(new C1HHY() { // from class: X.1HHT
            {
                StrategyID strategyID = StrategyID.UNKNOWN;
            }

            public static void LIZIZ(List list) {
                PublishSubject<C1HHU> publishSubject = C1HHW.LIZ;
                C1HHW.LIZ.onNext(new C1HHU(new C2024307pe((List<String>) list), StrategyID.COLOR_RING, true, System.currentTimeMillis()));
            }

            @Override // X.C1HHY
            public final boolean LIZ(C0UV9 entity) {
                String str;
                Intrinsics.checkNotNullParameter(entity, "entity");
                List<C958870ax0> list = entity.LIZ;
                Integer num = null;
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        C958870ax0 c958870ax0 = (C958870ax0) obj;
                        if (c958870ax0 != null && c958870ax0.LIZIZ == 2) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C958870ax0 c958870ax02 = (C958870ax0) it.next();
                        if (c958870ax02 != null) {
                            str = c958870ax02.LIZ;
                        } else {
                            str = null;
                        }
                        arrayList2.add(str);
                    }
                    if (!arrayList2.isEmpty()) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList2.subList(0, Math.min(arrayList2.size(), 1)));
                        Keva keva = C1233390i5m.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("recent_click_");
                        sb.append(AccountProxyService.userService().getCurUserId());
                        long j = keva.getLong(StringBuilderCache.release(sb), 0L);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("recent_show");
                        sb2.append(AccountProxyService.userService().getCurUserId());
                        long j2 = keva.getLong(StringBuilderCache.release(sb2), 0L);
                        Integer numValueOf = Integer.valueOf(((Number) BubbleShowInterval.LIZ.getValue()).intValue());
                        if (numValueOf.intValue() < 0) {
                            numValueOf = null;
                        }
                        Integer numValueOf2 = Integer.valueOf(((Number) BubbleStrategyInterval.LIZ.getValue()).intValue());
                        if (numValueOf2.intValue() >= 0) {
                            num = numValueOf2;
                        }
                        if (j2 == 0) {
                            LIZIZ(listFilterNotNull);
                            return true;
                        }
                        if (C1HHW.LIZJ()) {
                            LIZIZ(listFilterNotNull);
                            return true;
                        }
                        if (numValueOf == null || jCurrentTimeMillis - j2 < numValueOf.intValue() * 1000 || num == null || jCurrentTimeMillis - j < num.intValue() * 1000) {
                            return false;
                        }
                        LIZIZ(listFilterNotNull);
                        return true;
                    }
                }
                PublishSubject<C1HHU> publishSubject = C1HHW.LIZ;
                C1HHW.LIZ.onNext(new C1HHU(new C2024307pe(0), StrategyID.COLOR_RING, 8));
                return false;
            }
        });
        LIZJ = new ConcurrentHashMap<>();
        LJ = -1L;
        C1853500yDx.LIZIZ.LJIILJJIL(new InterfaceC1788980wXt() { // from class: X.1HHV
            @Override // X.InterfaceC1788980wXt
            public final void onChanged() {
                Object obj;
                PublishSubject<C1HHU> publishSubject = C1HHW.LIZ;
                List<C1788930wXo> list = C1853500yDx.LIZIZ.LJIILLIIL();
                Intrinsics.checkNotNullParameter(list, "list");
                for (C1788930wXo c1788930wXo : list) {
                    List<C958870ax0> list2 = C1HHW.LIZLLL;
                    if (list2 != null) {
                        Iterator<T> it = list2.iterator();
                        while (true) {
                            obj = null;
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            C958870ax0 c958870ax0 = (C958870ax0) next;
                            if (c958870ax0 != null) {
                                obj = c958870ax0.LIZ;
                            }
                            if (Intrinsics.areEqual(obj, c1788930wXo.LIZ)) {
                                obj = next;
                                break;
                            }
                        }
                        C958870ax0 c958870ax02 = (C958870ax0) obj;
                        if (c958870ax02 != null) {
                            c958870ax02.LIZIZ = c1788930wXo.LIZJ;
                        }
                    }
                }
                Iterator<T> it2 = C1HHW.LIZIZ.iterator();
                while (it2.hasNext()) {
                    ((C1HHY) it2.next()).LIZ(new C0UV9(C1HHW.LIZLLL));
                }
            }
        });
    }

    public static void LIZ() {
        Iterator<Map.Entry<String, C1HHX>> it = LIZJ.entrySet().iterator();
        while (it.hasNext()) {
            if (System.currentTimeMillis() - it.next().getValue().LIZLLL > 5000) {
                it.remove();
            }
        }
    }

    public static boolean LIZJ() {
        LIZ();
        ConcurrentHashMap<String, C1HHX> concurrentHashMap = LIZJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, C1HHX> entry : concurrentHashMap.entrySet()) {
            if (entry.getValue().LIZIZ) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return !linkedHashMap.isEmpty();
    }

    public static C1HHX LIZIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        LIZ();
        ConcurrentHashMap<String, C1HHX> concurrentHashMap = LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uid);
        sb.append("_message");
        return concurrentHashMap.get(StringBuilderCache.release(sb));
    }

    public static void LIZLLL(String uid, C1HHX state) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(state, "state");
        ConcurrentHashMap<String, C1HHX> concurrentHashMap = LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uid);
        sb.append("_message");
        concurrentHashMap.put(StringBuilderCache.release(sb), state);
        if (state.LIZIZ) {
            long j = state.LJ;
            if (j != LJ) {
                Keva keva = C1233390i5m.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("recent_show");
                sb2.append(AccountProxyService.userService().getCurUserId());
                keva.storeLong(StringBuilderCache.release(sb2), j);
                LJ = state.LJ;
            }
        }
    }
}
