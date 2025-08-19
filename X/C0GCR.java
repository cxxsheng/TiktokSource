package X;

import Y.AComparatorS788S0100000_1;
import Y.AContinuationS298S0200000_9;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.repository.internals.categorical.HotEffectLocalCache;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS20S0010000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* renamed from: X.0GCR, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GCR {
    public static final void LIZ(PanelInfoModel panelInfoModel, boolean z, boolean z2, boolean z3, boolean z4) {
        List<Effect> effects;
        ArrayList arrayList;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        Integer numValueOf;
        int iIntValue5;
        int iIntValue6;
        int iIntValue7;
        Integer num;
        Object next;
        CategoryEffectModel categoryEffectModel;
        if (z && (categoryEffectModel = panelInfoModel.getCategoryEffectModel()) != null) {
            categoryEffectModel.setCache(true);
        }
        CategoryEffectModel categoryEffectModel2 = panelInfoModel.getCategoryEffectModel();
        if (categoryEffectModel2 != null) {
            HotEffectLocalCache hotEffectLocalCache = HotEffectLocalCache.LIZ;
            CategoryEffectModel categoryEffectModel3 = panelInfoModel.getCategoryEffectModel();
            if (categoryEffectModel3 != null) {
                effects = categoryEffectModel3.getEffects();
            } else {
                effects = null;
            }
            synchronized (hotEffectLocalCache) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                if (z2) {
                    HotEffectLocalCache.HotEffectLocalCacheModel hotEffectLocalCacheModelLIZIZ = HotEffectLocalCache.LIZIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("add hot cache size: ");
                    sb.append(hotEffectLocalCacheModelLIZIZ.getCacheEffects().size());
                    StringBuilderCache.release(sb);
                    arrayList2.addAll(hotEffectLocalCacheModelLIZIZ.getCacheEffects());
                }
                int iIntValue8 = 0;
                if (effects != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("add old cache size: ");
                    sb2.append(effects.size());
                    StringBuilderCache.release(sb2);
                    for (Effect effect : effects) {
                        if (!arrayList2.isEmpty()) {
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(((Effect) it.next()).getEffectId(), effect.getEffectId())) {
                                    break;
                                }
                            }
                        }
                        arrayList2.add(effect);
                    }
                }
                Map map = MapsKt__MapsKt.toMap(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(arrayList2), new ALambdaS20S0010000_9(z3, 11)));
                if (arrayList2.size() > 1) {
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList2, new AComparatorS788S0100000_1(map, 2));
                }
                if (z4 && (!arrayList2.isEmpty()) && (num = (Integer) map.get(((Effect) CollectionsKt___CollectionsKt.first((List) arrayList2)).getEffectId())) != null && num.intValue() == 2) {
                    Iterator it2 = arrayList2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            Integer num2 = (Integer) map.get(((Effect) next).getEffectId());
                            if (num2 != null && num2.intValue() == 1) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    Effect effect2 = (Effect) next;
                    if (effect2 != null) {
                        arrayList2.remove(effect2);
                        arrayList2.add(0, effect2);
                    }
                }
                arrayList = new ArrayList();
                Iterator it3 = arrayList2.iterator();
                int i = 0;
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Effect effect3 = (Effect) next2;
                    if (i < 30) {
                        arrayList.add(effect3);
                    } else {
                        Integer num3 = (Integer) map.get(effect3.getEffectId());
                        if (num3 != null && num3.intValue() == 3) {
                            arrayList.add(effect3);
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("stop add index: ");
                            sb3.append(i);
                            StringBuilderCache.release(sb3);
                        }
                    }
                    i = i2;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    Effect effect4 = (Effect) it4.next();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("mergeLocalCache  effect:");
                    sb4.append(effect4.getName());
                    sb4.append(" score:");
                    Integer num4 = (Integer) map.get(effect4.getEffectId());
                    if (num4 != null) {
                        iIntValue4 = num4.intValue();
                    } else {
                        iIntValue4 = 0;
                    }
                    sb4.append(iIntValue4);
                    sb4.append(" music:");
                    List<String> music = effect4.getMusic();
                    if (music != null) {
                        numValueOf = Integer.valueOf(music.size());
                    } else {
                        numValueOf = null;
                    }
                    sb4.append(numValueOf);
                    StringBuilderCache.release(sb4);
                    Integer num5 = (Integer) map.get(effect4.getEffectId());
                    if (num5 != null) {
                        iIntValue5 = num5.intValue();
                    } else {
                        iIntValue5 = 0;
                    }
                    Integer numValueOf2 = Integer.valueOf(iIntValue5);
                    Integer num6 = (Integer) map.get(effect4.getEffectId());
                    if (num6 != null) {
                        iIntValue6 = num6.intValue();
                    } else {
                        iIntValue6 = 0;
                    }
                    Integer num7 = (Integer) linkedHashMap.get(Integer.valueOf(iIntValue6));
                    if (num7 != null) {
                        iIntValue7 = num7.intValue();
                    } else {
                        iIntValue7 = 0;
                    }
                    linkedHashMap.put(numValueOf2, Integer.valueOf(iIntValue7 + 1));
                }
                Integer num8 = (Integer) linkedHashMap.get(3);
                if (num8 != null) {
                    iIntValue = num8.intValue();
                } else {
                    iIntValue = 0;
                }
                Integer num9 = (Integer) linkedHashMap.get(2);
                if (num9 != null) {
                    iIntValue2 = num9.intValue();
                } else {
                    iIntValue2 = 0;
                }
                Integer num10 = (Integer) linkedHashMap.get(1);
                if (num10 != null) {
                    iIntValue3 = num10.intValue();
                } else {
                    iIntValue3 = 0;
                }
                Integer num11 = (Integer) linkedHashMap.get(0);
                if (num11 != null) {
                    iIntValue8 = num11.intValue();
                }
                HotEffectLocalCache.LJI = new C0GCS(iIntValue, iIntValue2, iIntValue3, iIntValue8);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("mergeLocalCache size:");
                sb5.append(arrayList.size());
                sb5.append(" dur:");
                sb5.append(System.currentTimeMillis() - jCurrentTimeMillis);
                StringBuilderCache.release(sb5);
            }
            categoryEffectModel2.setEffects(arrayList);
        }
    }

    public static final void LIZIZ(final PanelInfoModel panelInfoModel, final boolean z, IFetchPanelInfoListener iFetchPanelInfoListener, final boolean z2, final boolean z3, final boolean z4, boolean z5) {
        if (z5) {
            Task.callInBackground(new Callable() { // from class: X.0GCQ
                public final /* synthetic */ boolean f = false;

                @Override // java.util.concurrent.Callable
                public final Object call() throws InterruptedException {
                    C0GCR.LIZ(panelInfoModel, z, z2, z3, z4);
                    if (this.f) {
                        Thread.sleep(8000L);
                    }
                    return 0;
                }
            }).continueWith(new AContinuationS298S0200000_9(iFetchPanelInfoListener, panelInfoModel, 5), Task.UI_THREAD_EXECUTOR);
        } else {
            LIZ(panelInfoModel, z, z2, z3, z4);
            iFetchPanelInfoListener.onSuccess(panelInfoModel);
        }
    }
}
