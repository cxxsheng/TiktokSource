package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.NameMobActionMask;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.SequenceMobProviderConfigData;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.bean.FixSizeThreadSafeLinkedHashMap;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.03T1, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03T1 implements InterfaceC888303Sk<Integer> {
    public final CopyOnWriteArrayList<C809502zC> LIZ;
    public final ConcurrentHashMap<String, C03T6> LIZIZ;

    @Override // X.InterfaceC888303Sk
    public final List<C809502zC> LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC888303Sk
    public final Collection<InterfaceC888203Sj<Integer>> LIZIZ() {
        Collection<C03T6> collectionValues = this.LIZIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return collectionValues;
    }

    @Override // X.InterfaceC888303Sk
    public final InterfaceC888203Sj<Integer> LIZJ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.LIZIZ.get(name);
    }

    public C03T1(SequenceMobProviderConfigData[] config) {
        Intrinsics.checkNotNullParameter(config, "config");
        CopyOnWriteArrayList<C809502zC> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        for (final SequenceMobProviderConfigData sequenceMobProviderConfigData : config) {
            copyOnWriteArrayList.add(new C809502zC(sequenceMobProviderConfigData.LIZJ(), new C036U() { // from class: X.03T4
                @Override // X.C036U
                public final Object LIZ(Object obj, Object obj2) {
                    Integer num;
                    int iIntValue;
                    Integer num2;
                    if (obj == null) {
                        return obj2;
                    }
                    if (obj instanceof Integer) {
                        num = (Integer) obj;
                    } else {
                        num = null;
                    }
                    int iIntValue2 = 0;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if ((obj2 instanceof Integer) && (num2 = (Integer) obj2) != null) {
                        iIntValue2 = num2.intValue();
                    }
                    return Integer.valueOf(iIntValue | iIntValue2);
                }

                @Override // X.C036U
                public final Object LIZIZ(Aweme aweme, String tab) {
                    Intrinsics.checkNotNullParameter(tab, "tab");
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    C03T6 c03t6 = this.LIZ.LIZIZ.get(sequenceMobProviderConfigData.LIZJ());
                    if (c03t6 != null) {
                        return c03t6.LIZIZ(aweme.getAid());
                    }
                    return null;
                }
            }));
        }
        this.LIZ = copyOnWriteArrayList;
        ConcurrentHashMap<String, C03T6> concurrentHashMap = new ConcurrentHashMap<>();
        for (final SequenceMobProviderConfigData sequenceMobProviderConfigData2 : config) {
            concurrentHashMap.put(sequenceMobProviderConfigData2.LIZJ(), new C03T6(sequenceMobProviderConfigData2) { // from class: X.03T9
                public final FixSizeThreadSafeLinkedHashMap<String, Integer> LIZ;
                public final ConcurrentHashMap<String, NameMobActionMask> LIZIZ;

                @Override // X.InterfaceC888203Sj
                public final void LIZ() {
                }

                @Override // X.InterfaceC888203Sj
                public final FixSizeThreadSafeLinkedHashMap getData() {
                    return this.LIZ;
                }

                {
                    Intrinsics.checkNotNullParameter(sequenceMobProviderConfigData2, "config");
                    this.LIZ = new FixSizeThreadSafeLinkedHashMap<>(30, 0.75f, false);
                    ConcurrentHashMap<String, NameMobActionMask> concurrentHashMap2 = new ConcurrentHashMap<>();
                    for (NameMobActionMask nameMobActionMask : sequenceMobProviderConfigData2.LIZ()) {
                        concurrentHashMap2.put(nameMobActionMask.LIZ(), nameMobActionMask);
                    }
                    this.LIZIZ = concurrentHashMap2;
                }

                @Override // X.InterfaceC888203Sj
                public final Integer LIZIZ(String str) {
                    int iIntValue = 0;
                    if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                        Integer num = this.LIZ.get(str);
                        if (num != null) {
                            iIntValue = num.intValue();
                        }
                        return Integer.valueOf(iIntValue);
                    }
                    return 0;
                }

                @Override // X.InterfaceC888203Sj
                public final boolean LIZLLL(String event, JSONObject jSONObject) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (jSONObject != null && this.LIZIZ.get(event) != null) {
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC888203Sj
                public final void LIZJ(String event, JSONObject jSONObject) {
                    NameMobActionMask nameMobActionMask;
                    String strOptString;
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (jSONObject == null || (nameMobActionMask = this.LIZIZ.get(event)) == null || (strOptString = jSONObject.optString(nameMobActionMask.LIZJ())) == null || StringsKt__StringsKt.isBlank(strOptString)) {
                        return;
                    }
                    Map<String, String[]> mapLIZIZ = nameMobActionMask.LIZIZ();
                    int iIntValue = 0;
                    if (!mapLIZIZ.isEmpty()) {
                        for (Map.Entry<String, String[]> entry : mapLIZIZ.entrySet()) {
                            if (!ArraysKt___ArraysKt.contains(entry.getValue(), jSONObject.optString(entry.getKey()))) {
                                return;
                            }
                        }
                    }
                    int iLIZLLL = nameMobActionMask.LIZLLL();
                    Integer num = this.LIZ.get(strOptString);
                    FixSizeThreadSafeLinkedHashMap<String, Integer> fixSizeThreadSafeLinkedHashMap = this.LIZ;
                    if (num != null) {
                        iIntValue = num.intValue();
                    }
                    fixSizeThreadSafeLinkedHashMap.put(strOptString, Integer.valueOf(iLIZLLL | iIntValue));
                }
            });
        }
        this.LIZIZ = concurrentHashMap;
    }
}
