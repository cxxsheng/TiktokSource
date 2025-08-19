package Y;

import X.C1355590lGs;
import X.C1355600lGt;
import X.C1355610lGu;
import X.C1357260lJZ;
import X.C1357270lJa;
import X.C1357280lJb;
import X.C1357290lJc;
import X.C1357300lJd;
import X.C1357310lJe;
import X.C1357630lKA;
import X.C1368230lbG;
import X.C1368240lbH;
import X.C1368250lbI;
import X.C1368260lbJ;
import X.C1368280lbL;
import X.C1368290lbM;
import X.C1368400lbX;
import X.C1368750lc6;
import X.C1368780lc9;
import X.InterfaceC1368470lbe;
import com.bytedance.jedi.arch.Tuple3;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.FilterState;
import com.ss.android.ugc.aweme.filter.repository.api.util.DataFunctionsKt;
import com.ss.android.ugc.aweme.filter.repository.internal.FilterDownloadState;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.tools.infosticker.repository.api.InfoStickerState;
import com.ss.android.ugc.tools.infosticker.repository.api.ProviderStickerState;
import com.ss.android.ugc.tools.infosticker.repository.api.SearchStickerState;
import com.ss.android.ugc.tools.infosticker.repository.internal.main1.DefaultInfoStickerNewRepository;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes24.dex */
public class ACallableS124S0200000_29 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            default:
                return null;
        }
    }

    public static final Object call$3(ACallableS124S0200000_29 aCallableS124S0200000_29) {
        CommonDataState commonDataState;
        List<Effect> list = (List) aCallableS124S0200000_29.l0;
        C1357290lJc c1357290lJc = (C1357290lJc) aCallableS124S0200000_29.l1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (Effect effect : list) {
            if (C1357630lKA.LIZ(c1357290lJc.LIZIZ, effect)) {
                commonDataState = CommonDataState.DOWNLOADING;
            } else if (c1357290lJc.LIZ.LIZ(effect)) {
                commonDataState = CommonDataState.DOWNLOAD_SUCCESS;
            } else {
                commonDataState = CommonDataState.NOT_DOWNLOAD;
            }
            arrayList.add(commonDataState);
        }
        return arrayList;
    }

    public static final Object call$4(ACallableS124S0200000_29 aCallableS124S0200000_29) {
        return ((DefaultInfoStickerNewRepository) aCallableS124S0200000_29.l0).LIZLLL.LIZIZ((InfoStickerEffect) aCallableS124S0200000_29.l1, true).map(new AFunctionS462S0100000_29((Function1) new ALambdaS913S0100000_29((DefaultInfoStickerNewRepository) aCallableS124S0200000_29.l0, 1197), 28));
    }

    public static final Object call$6(ACallableS124S0200000_29 aCallableS124S0200000_29) {
        return ((C1357260lJZ) aCallableS124S0200000_29.l0).LIZIZ.LIZIZ((ProviderEffect) aCallableS124S0200000_29.l1, true).map(new AFunctionS462S0100000_29((Function1) new ALambdaS913S0100000_29((C1357260lJZ) aCallableS124S0200000_29.l0, 1198), 29));
    }

    public static final Object call$8(ACallableS124S0200000_29 aCallableS124S0200000_29) {
        return ((C1357270lJa) aCallableS124S0200000_29.l0).LIZIZ.LIZIZ((InfoStickerEffect) aCallableS124S0200000_29.l1, true).map(new AFunctionS462S0100000_29((Function1) new ALambdaS913S0100000_29((C1357270lJa) aCallableS124S0200000_29.l0, 1199), 30));
    }

    public static final Object call$0(ACallableS124S0200000_29 aCallableS124S0200000_29) {
        FilterState filterState;
        C1368280lbL c1368280lbLLIZJ;
        List<C1368780lc9> list = (List) aCallableS124S0200000_29.l0;
        C1368400lbX c1368400lbX = (C1368400lbX) aCallableS124S0200000_29.l1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (C1368780lc9 filterMeta : list) {
            c1368400lbX.LIZ.LIZ(filterMeta);
            InterfaceC1368470lbe interfaceC1368470lbe = c1368400lbX.LIZIZ;
            Intrinsics.checkNotNullParameter(interfaceC1368470lbe, "<this>");
            Intrinsics.checkNotNullParameter(filterMeta, "filterMeta");
            FilterDownloadState filterDownloadStateLIZIZ = interfaceC1368470lbe.LIZIZ(filterMeta);
            if (filterDownloadStateLIZIZ != null && (filterDownloadStateLIZIZ == FilterDownloadState.PENDING || filterDownloadStateLIZIZ == FilterDownloadState.START)) {
                filterState = FilterState.FILTER_STATE_DOWNLOADING;
            } else if (c1368400lbX.LIZJ.LJI(filterMeta)) {
                filterState = FilterState.FILTER_STATE_DOWNLOAD_SUCCESS;
            } else {
                filterState = FilterState.FILTER_STATE_NOT_DOWNLOAD;
            }
            c1368400lbX.LIZ.LIZ(filterMeta);
            if (filterState == FilterState.FILTER_STATE_DOWNLOAD_SUCCESS) {
                c1368280lbLLIZJ = c1368400lbX.LIZJ.LIZJ(filterMeta.LIZ);
            } else {
                c1368280lbLLIZJ = C1368750lc6.LIZ;
            }
            arrayList.add(new C1368230lbG(filterMeta.LIZ, filterState, c1368280lbLLIZJ.LIZ, c1368280lbLLIZJ.LIZIZ));
        }
        return arrayList;
    }

    public static final Object call$5(ACallableS124S0200000_29 aCallableS124S0200000_29) {
        InfoStickerState infoStickerState;
        List<InfoStickerEffect> list = (List) aCallableS124S0200000_29.l0;
        C1357280lJb c1357280lJb = (C1357280lJb) aCallableS124S0200000_29.l1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (InfoStickerEffect infoStickerEffect : list) {
            String strLIZ = c1357280lJb.LIZ.LIZ(infoStickerEffect);
            if (C1357630lKA.LIZ(c1357280lJb.LIZIZ, infoStickerEffect)) {
                infoStickerState = InfoStickerState.INFO_STICKER_STATE_DOWNLOADING;
            } else if (c1357280lJb.LIZ.LIZIZ(infoStickerEffect)) {
                infoStickerState = InfoStickerState.INFO_STICKER_STATE_DOWNLOAD_SUCCESS;
            } else {
                infoStickerState = InfoStickerState.INFO_STICKER_STATE_NOT_DOWNLOAD;
            }
            arrayList.add(new C1355610lGu(infoStickerState, strLIZ));
        }
        return arrayList;
    }

    public static final Object call$7(ACallableS124S0200000_29 aCallableS124S0200000_29) {
        ProviderStickerState providerStickerState;
        List<ProviderEffect> list = (List) aCallableS124S0200000_29.l0;
        C1357300lJd c1357300lJd = (C1357300lJd) aCallableS124S0200000_29.l1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (ProviderEffect providerEffect : list) {
            String strLIZ = c1357300lJd.LIZIZ.LIZ(providerEffect);
            if (C1357630lKA.LIZ(c1357300lJd.LIZ, providerEffect)) {
                providerStickerState = ProviderStickerState.PROVIDER_STICKER_STATE_DOWNLOADING;
            } else if (c1357300lJd.LIZIZ.LIZIZ(providerEffect)) {
                providerStickerState = ProviderStickerState.PROVIDER_STICKER_STATE_DOWNLOAD_SUCCESS;
            } else {
                providerStickerState = ProviderStickerState.PROVIDER_STICKER_STATE_NOT_DOWNLOAD;
            }
            arrayList.add(new C1355590lGs(providerStickerState, strLIZ));
        }
        return arrayList;
    }

    public static final Object call$9(ACallableS124S0200000_29 aCallableS124S0200000_29) {
        SearchStickerState searchStickerState;
        List<InfoStickerEffect> list = (List) aCallableS124S0200000_29.l0;
        C1357310lJe c1357310lJe = (C1357310lJe) aCallableS124S0200000_29.l1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (InfoStickerEffect infoStickerEffect : list) {
            String strLIZ = c1357310lJe.LIZ.LIZ(infoStickerEffect);
            if (C1357630lKA.LIZ(c1357310lJe.LIZIZ, infoStickerEffect)) {
                searchStickerState = SearchStickerState.SEARCH_STICKER_STICKER_DOWNLOADING;
            } else if (c1357310lJe.LIZ.LIZIZ(infoStickerEffect)) {
                searchStickerState = SearchStickerState.SEARCH_STICKER_STICKER_DOWNLOAD_SUCCESS;
            } else {
                searchStickerState = SearchStickerState.SEARCH_STICKER_STICKER_NOT_DOWNLOAD;
            }
            arrayList.add(new C1355600lGt(searchStickerState, strLIZ));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [T, java.util.ArrayList] */
    public static final Object call$2(ACallableS124S0200000_29 aCallableS124S0200000_29) {
        boolean z;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C1368240lbH c1368240lbH = (C1368240lbH) aCallableS124S0200000_29.l0;
        Map<? extends Integer, ? extends C1368230lbG> map = (Map) aCallableS124S0200000_29.l1;
        synchronized (c1368240lbH) {
            List<Tuple3<C1368780lc9, C1368230lbG, FilterBean>> list = c1368240lbH.LJII;
            ?? arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Tuple3 tuple3 = (Tuple3) it.next();
                C1368230lbG c1368230lbG = map.get(Integer.valueOf(((C1368780lc9) tuple3.LIZ).LIZ));
                if (c1368230lbG == null) {
                    int i = ((C1368780lc9) tuple3.LIZ).LIZ;
                    C1368280lbL c1368280lbL = C1368750lc6.LIZ;
                    c1368230lbG = new C1368230lbG(i, FilterState.FILTER_STATE_UNKNOWN, "", "");
                }
                A a = tuple3.LIZ;
                C c = tuple3.LIZJ;
                FilterBean filterBean = (FilterBean) c;
                C1368280lbL c1368280lbL2 = C1368750lc6.LIZ;
                Intrinsics.checkNotNullParameter(filterBean, "filterBean");
                filterBean.setFilterFilePath(c1368230lbG.LIZJ);
                filterBean.setFilterFolder(c1368230lbG.LIZLLL);
                arrayList.add(new Tuple3(a, c1368230lbG, c));
            }
            objectRef.element = arrayList;
            ((ArrayList) c1368240lbH.LJII).clear();
            ((ArrayList) c1368240lbH.LJII).addAll((Collection) objectRef.element);
            ((LinkedHashMap) c1368240lbH.LJI).clear();
            c1368240lbH.LJI.putAll(map);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterable iterable = (Iterable) objectRef.element;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : iterable) {
            if (((C1368230lbG) ((Tuple3) obj).LIZIZ).LIZIZ == FilterState.FILTER_STATE_DOWNLOAD_SUCCESS) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((Tuple3) it2.next()).LIZJ);
        }
        arrayList2.addAll(arrayList4);
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$1(ACallableS124S0200000_29 aCallableS124S0200000_29) {
        Object next;
        FilterBean filterBean;
        ArrayList arrayList = new ArrayList();
        C1368240lbH c1368240lbH = (C1368240lbH) aCallableS124S0200000_29.l0;
        C1368260lbJ c1368260lbJ = (C1368260lbJ) aCallableS124S0200000_29.l1;
        synchronized (c1368240lbH) {
            List<Tuple3<C1368780lc9, C1368230lbG, FilterBean>> list = c1368240lbH.LJII;
            Iterator<T> it = c1368260lbJ.LIZIZ.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                for (C1368780lc9 c1368780lc9 : (Iterable) pair.getSecond()) {
                    Iterator it2 = ((ArrayList) list).iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (Intrinsics.areEqual(c1368780lc9, ((Tuple3) next).LIZ)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    Tuple3 tuple3 = (Tuple3) next;
                    C1368230lbG c1368230lbG = (C1368230lbG) ((LinkedHashMap) c1368240lbH.LJI).get(Integer.valueOf(c1368780lc9.LIZ));
                    if (c1368230lbG == null) {
                        int i = c1368780lc9.LIZ;
                        C1368280lbL c1368280lbL = C1368750lc6.LIZ;
                        c1368230lbG = new C1368230lbG(i, FilterState.FILTER_STATE_UNKNOWN, "", "");
                    }
                    if (tuple3 == null || (filterBean = (FilterBean) tuple3.LIZJ) == null) {
                        filterBean = new FilterBean();
                    }
                    C1368750lc6.LIZLLL(filterBean, c1368780lc9);
                    filterBean.setFilterFilePath(c1368230lbG.LIZJ);
                    filterBean.setFilterFolder(c1368230lbG.LIZLLL);
                    C1368750lc6.LIZJ((EffectCategoryResponse) pair.getFirst(), filterBean);
                    arrayList.add(new Tuple3(c1368780lc9, c1368230lbG, filterBean));
                }
            }
            ((ArrayList) c1368240lbH.LJII).clear();
            ((ArrayList) c1368240lbH.LJII).addAll(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList2.add(((Tuple3) it3.next()).LIZJ);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            Object next2 = it4.next();
            if (((C1368230lbG) ((Tuple3) next2).LIZIZ).LIZIZ == FilterState.FILTER_STATE_DOWNLOAD_SUCCESS) {
                arrayList3.add(next2);
            }
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            arrayList4.add(((Tuple3) it5.next()).LIZJ);
        }
        C1368240lbH c1368240lbH2 = (C1368240lbH) aCallableS124S0200000_29.l0;
        List<Pair<EffectCategoryResponse, List<C1368780lc9>>> categories = ((C1368260lbJ) aCallableS124S0200000_29.l1).LIZIZ;
        c1368240lbH2.getClass();
        Intrinsics.checkNotNullParameter(categories, "categories");
        ArrayList arrayList5 = new ArrayList();
        if (!categories.isEmpty()) {
            Iterator<T> it6 = categories.iterator();
            while (it6.hasNext()) {
                Pair pair2 = (Pair) it6.next();
                ArrayList arrayList6 = new ArrayList();
                for (C1368780lc9 c1368780lc92 : (Iterable) pair2.getSecond()) {
                    Iterator it7 = arrayList2.iterator();
                    while (true) {
                        if (it7.hasNext()) {
                            Object next3 = it7.next();
                            if (C1368290lbM.LIZ((FilterBean) next3, c1368780lc92)) {
                                if (next3 != null) {
                                    arrayList6.add(next3);
                                }
                            }
                        }
                    }
                }
                if (!arrayList6.isEmpty()) {
                    arrayList5.add(TuplesKt.to(pair2.getFirst(), arrayList6));
                }
            }
        } else {
            arrayList5.add(TuplesKt.to(DataFunctionsKt.LIZJ, arrayList2));
        }
        List<Pair<EffectCategoryResponse, List<C1368780lc9>>> list2 = ((C1368260lbJ) aCallableS124S0200000_29.l1).LIZIZ;
        ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it8 = list2.iterator();
        while (it8.hasNext()) {
            arrayList7.add(((Pair) it8.next()).getFirst());
        }
        ((C1368240lbH) aCallableS124S0200000_29.l0).getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it9 = arrayList7.iterator();
        while (it9.hasNext()) {
            List<Effect> totalEffects = ((EffectCategoryResponse) it9.next()).getTotalEffects();
            if (totalEffects != null) {
                for (Effect effect : totalEffects) {
                    if (effect != null && effect.getName() != null) {
                        linkedHashMap.put(effect.getName(), effect);
                    }
                }
            }
        }
        return new C1368250lbI(arrayList2, arrayList7, arrayList5, linkedHashMap, arrayList4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS124S0200000_29(Object obj, C1368240lbH c1368240lbH, Map<Integer, C1368230lbG> map) {
        this.$t = map;
        this.l0 = obj;
        this.l1 = c1368240lbH;
    }
}
