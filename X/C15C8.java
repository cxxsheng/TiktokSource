package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.ss.android.ugc.aweme.poi.virgo.VirgoCharacterType;
import com.ss.android.ugc.aweme.poi.virgo.VirgoStrategyType;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.15C8, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15C8 implements InterfaceC1125120fH9 {
    public final InterfaceC20528815El LIZ;
    public final Map<VirgoStrategyType, C15C9> LIZIZ;

    public C15C8(final C20528915Em charManager) {
        Intrinsics.checkNotNullParameter(charManager, "charManager");
        this.LIZ = charManager;
        this.LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(VirgoStrategyType.Opti, new C15C9(charManager) { // from class: X.15Mf
            public final C19901712n6 LIZJ;
            public final C2382031I6k LIZLLL;
            public final C505130Jki LJ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(charManager);
                Intrinsics.checkNotNullParameter(charManager, "charactersManager");
                this.LIZJ = new C19901712n6();
                this.LIZLLL = new C2382031I6k();
                this.LJ = new C505130Jki();
            }

            @Override // com.ss.android.ugc.aweme.virgo.strategy.base.BaseStrategyResultChangedListener
            public final LiveData<Object> LIZ(String key) {
                Character ch;
                char cCharValue;
                Intrinsics.checkNotNullParameter(key, "key");
                C2382031I6k c2382031I6k = this.LIZLLL;
                C19901712n6 c19901712n6 = this.LIZJ;
                c19901712n6.getClass();
                ArrayList arrayList = new ArrayList();
                List<String> list = c19901712n6.LIZIZ.get(key);
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        C02Q1 c02q1 = c19901712n6.LIZ.get(it.next());
                        if (c02q1 != null) {
                            arrayList.add(c02q1);
                        }
                    }
                }
                new InterfaceC20528715Ek() { // from class: X.15Ej
                    @Override // X.InterfaceC20528715Ek
                    public final <T> T LIZJ(String key2, T t2, VirgoCharacterType virgoCharacterType) {
                        Intrinsics.checkNotNullParameter(key2, "key");
                        return (T) this.LIZ.LIZIZ.LIZJ(key2, t2, virgoCharacterType);
                    }
                };
                c2382031I6k.getClass();
                for (C02Q1 c02q12 : CollectionsKt___CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: X.02Q2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t2, T t3) {
                        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C02Q1) t2).LIZIZ), Integer.valueOf(((C02Q1) t3).LIZIZ));
                    }
                })) {
                    List<C07G7> list2 = c02q12.LIZJ;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator<T> it2 = list2.iterator();
                    if (!it2.hasNext()) {
                        Map matchResultList = MapsKt__MapsKt.toMap(arrayList2);
                        String expression = c02q12.LIZLLL;
                        Intrinsics.checkNotNullParameter(matchResultList, "matchResultList");
                        Intrinsics.checkNotNullParameter(expression, "expression");
                        String strReplace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(expression, "&&", "&", false, 4, (Object) null), "||", "|", false, 4, (Object) null);
                        ArrayDeque arrayDeque = new ArrayDeque();
                        ArrayDeque arrayDeque2 = new ArrayDeque();
                        int length = strReplace$default.length();
                        for (int i = 0; i < length; i++) {
                            char cCharAt = strReplace$default.charAt(i);
                            if (!Character.isUpperCase(cCharAt) && !Character.isLowerCase(cCharAt)) {
                                if (cCharAt == '(') {
                                    arrayDeque.push(Character.valueOf(cCharAt));
                                } else if (cCharAt != ')') {
                                    if (C20549115Mg.LIZIZ(cCharAt) > 0) {
                                        while (!arrayDeque.isEmpty()) {
                                            Character ch2 = (Character) arrayDeque.peek();
                                            if (ch2 != null) {
                                                cCharValue = ch2.charValue();
                                            } else {
                                                cCharValue = '*';
                                            }
                                            if (C20549115Mg.LIZIZ(cCharValue) < C20549115Mg.LIZIZ(cCharAt)) {
                                                break;
                                            }
                                            Object objPop = arrayDeque.pop();
                                            Intrinsics.checkNotNullExpressionValue(objPop, "pop(...)");
                                            C20549115Mg.LIZ(arrayDeque2, ((Character) objPop).charValue());
                                        }
                                        arrayDeque.push(Character.valueOf(cCharAt));
                                    }
                                } else {
                                    while (!arrayDeque.isEmpty() && ((ch = (Character) arrayDeque.peek()) == null || ch.charValue() != '(')) {
                                        Object objPop2 = arrayDeque.pop();
                                        Intrinsics.checkNotNullExpressionValue(objPop2, "pop(...)");
                                        C20549115Mg.LIZ(arrayDeque2, ((Character) objPop2).charValue());
                                    }
                                    arrayDeque.pop();
                                }
                            } else {
                                arrayDeque2.push(matchResultList.get(String.valueOf(cCharAt)));
                            }
                        }
                        while (!arrayDeque.isEmpty()) {
                            Object objPop3 = arrayDeque.pop();
                            Intrinsics.checkNotNullExpressionValue(objPop3, "pop(...)");
                            C20549115Mg.LIZ(arrayDeque2, ((Character) objPop3).charValue());
                        }
                        Object objPop4 = arrayDeque2.pop();
                        Intrinsics.checkNotNullExpressionValue(objPop4, "pop(...)");
                        if (((Boolean) objPop4).booleanValue()) {
                            Object value = null;
                            C505130Jki c505130Jki = this.LJ;
                            c505130Jki.getClass();
                            if (((ConcurrentHashMap) c505130Jki.LIZ).containsKey(key)) {
                                LiveData liveData = (LiveData) ((ConcurrentHashMap) c505130Jki.LIZ).get(key);
                                Object obj = c02q12.LJ.get(key);
                                if (obj != null) {
                                    if (liveData != null) {
                                        value = liveData.getValue();
                                    }
                                    if (!Intrinsics.areEqual(value, obj) && liveData != null) {
                                        liveData.setValue(obj);
                                    }
                                }
                            } else {
                                Object obj2 = c02q12.LJ.get(key);
                                if (obj2 != null) {
                                    ((ConcurrentHashMap) c505130Jki.LIZ).put(key, new MutableLiveData(obj2));
                                }
                            }
                            C505130Jki c505130Jki2 = this.LJ;
                            c505130Jki2.getClass();
                            return (LiveData) ((ConcurrentHashMap) c505130Jki2.LIZ).get(key);
                        }
                    } else {
                        Object next = it2.next();
                        Map<String, InterfaceC2382001I6h> map = c2382031I6k.LIZ;
                        next.getClass();
                        ((LinkedHashMap) map).get(null);
                        throw null;
                    }
                }
                return null;
            }

            @Override // X.InterfaceC1125120fH9
            public final Map<String, Object> LIZIZ(String key, VirgoStrategyType type) {
                Object value;
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(type, "type");
                LiveData<Object> liveDataLIZ = LIZ(key);
                if (liveDataLIZ != null) {
                    value = liveDataLIZ.getValue();
                } else {
                    value = null;
                }
                return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(key, value));
            }
        }), TuplesKt.to(VirgoStrategyType.Smart, new C15C9(charManager) { // from class: X.15CA
            public final IStrategyService LIZJ;
            public final Map<String, LiveData<Object>> LIZLLL;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(charManager);
                Intrinsics.checkNotNullParameter(charManager, "charactersManager");
                this.LIZJ = (IStrategyService) ServiceManager.getService(IStrategyService.class);
                this.LIZLLL = new LinkedHashMap();
            }

            @Override // com.ss.android.ugc.aweme.virgo.strategy.base.BaseStrategyResultChangedListener
            public final LiveData<Object> LIZ(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                if (this.LIZLLL.containsKey(key)) {
                    return (LiveData) ((LinkedHashMap) this.LIZLLL).get(key);
                }
                IStrategyService iStrategyService = this.LIZJ;
                if (iStrategyService != null) {
                    LiveData<Object> factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, key, new Object(), false, false, 12, null);
                    if (factor$default != null) {
                        this.LIZLLL.put(key, factor$default);
                    }
                    return factor$default;
                }
                return null;
            }

            @Override // X.InterfaceC1125120fH9
            public final Map<String, Object> LIZIZ(String key, VirgoStrategyType type) {
                Object value;
                LiveData factor$default;
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(type, "type");
                IStrategyService iStrategyService = this.LIZJ;
                if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, key, new Object(), false, false, 12, null)) != null) {
                    value = factor$default.getValue();
                } else {
                    value = null;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(key, value);
                return linkedHashMap;
            }
        }));
    }

    @Override // X.InterfaceC1125120fH9
    public final Map<String, Object> LIZIZ(String key, VirgoStrategyType type) {
        Map<String, Object> mapLIZIZ;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        C15C9 c15c9 = this.LIZIZ.get(type);
        if (c15c9 == null || (mapLIZIZ = c15c9.LIZIZ(key, type)) == null) {
            return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(key, null));
        }
        return mapLIZIZ;
    }
}
