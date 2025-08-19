package X;

import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoActionModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.ies.ugc.aweme.dito.view.DitoLoadMoreModel;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.model.PoiPureAwemeFeedModel;
import com.ss.android.ugc.aweme.poi.model.feed.PoiAwemeFeedResponse;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.166Q, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C166Q {
    public static final Map<String, AbstractC1023460cdB<?, ?>> LIZ = new LinkedHashMap();
    public static final Map<String, String> LIZIZ = new LinkedHashMap();
    public static final Map<String, C166T> LIZJ = new LinkedHashMap();
    public static final Map<String, String> LIZLLL = new LinkedHashMap();

    @JvmStatic
    public static final void LIZIZ(DitoViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        String strValueOf = String.valueOf(viewModel.hashCode());
        LIZ.remove(strValueOf);
        LIZJ.remove(strValueOf);
        LIZIZ.remove(strValueOf);
    }

    public static List LIZ(DitoViewModel ditoViewModel) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = DitoExtUtilsKt.LJFF(ditoViewModel).iterator();
        while (it.hasNext()) {
            BaseDitoModel baseDitoModel = (BaseDitoModel) it.next();
            if ((baseDitoModel instanceof C2263808nB) || (baseDitoModel instanceof C166S)) {
                Object objLIZJ = baseDitoModel.LIZJ();
                if ((objLIZJ instanceof Aweme) && objLIZJ != null) {
                    arrayList.add(objLIZJ);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.List] */
    @JvmStatic
    public static final void LIZLLL(DitoViewModel viewModel) {
        Object next;
        boolean z;
        PoiPureAwemeFeedModel poiPureAwemeFeedModel;
        PoiPureAwemeFeedModel poiPureAwemeFeedModel2;
        PoiPureAwemeFeedModel poiPureAwemeFeedModel3;
        C166O c166o;
        PoiPureAwemeFeedModel poiPureAwemeFeedModel4;
        PoiUgcFeedItem poiUgcFeedItem;
        List<UrlModel> images;
        PoiPureAwemeFeedModel poiPureAwemeFeedModel5;
        PoiAwemeFeedResponse data;
        C2262708n0 c2262708n0;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        String strValueOf = String.valueOf(viewModel.hashCode());
        if (!LIZ.containsKey(strValueOf)) {
        }
        Object obj = ((LinkedHashMap) LIZIZ).get(strValueOf);
        Iterator it = DitoExtUtilsKt.LJFF(viewModel).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((BaseDitoModel) next).LIZIZ.LIZIZ, obj)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        BaseDitoModel baseDitoModel = (BaseDitoModel) next;
        if ((baseDitoModel instanceof DitoLoadMoreModel) && (c2262708n0 = (C2262708n0) baseDitoModel.LIZJ()) != null && c2262708n0.LIZJ()) {
            z = true;
        } else {
            z = false;
        }
        String str = (String) ((LinkedHashMap) LIZLLL).get(strValueOf);
        if (str == null) {
            return;
        }
        switch (str.hashCode()) {
            case -1073383128:
                if (str.equals("poi_collect_mix_tab")) {
                    Object obj2 = ((LinkedHashMap) LIZ).get(strValueOf);
                    if ((obj2 instanceof PoiPureAwemeFeedModel) && (poiPureAwemeFeedModel5 = (PoiPureAwemeFeedModel) obj2) != null) {
                        List<? extends Aweme> listLIZ = C207531162s.LIZ(viewModel);
                        if (z && (data = poiPureAwemeFeedModel5.getData()) != null) {
                            if (((ArrayList) listLIZ).size() == data.getAwemes().size()) {
                                C166T c166t = (C166T) ((LinkedHashMap) LIZJ).get(String.valueOf(viewModel.hashCode()));
                                if (c166t != null) {
                                    c166t.loadMore();
                                    break;
                                }
                            }
                        }
                        poiPureAwemeFeedModel5.LJIJJ(listLIZ, z);
                        poiPureAwemeFeedModel5.LJIIZILJ();
                        break;
                    }
                }
                break;
            case -1048804820:
                if (str.equals("poi_ugc_flow_feed")) {
                    List<BaseDitoModel<?>> listLJFF = DitoExtUtilsKt.LJFF(viewModel);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : listLJFF) {
                        if (obj3 instanceof C1909120zff) {
                            arrayList.add(obj3);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        BaseDitoModel baseDitoModel2 = (BaseDitoModel) next2;
                        PoiUgcFeedItem poiUgcFeedItem2 = (PoiUgcFeedItem) baseDitoModel2.LIZJ();
                        if (poiUgcFeedItem2 != null && poiUgcFeedItem2.getAwemeInfo() != null && ((poiUgcFeedItem = (PoiUgcFeedItem) baseDitoModel2.LIZJ()) == null || (images = poiUgcFeedItem.getImages()) == null || images.isEmpty())) {
                            arrayList2.add(next2);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        Object objLIZJ = ((BaseDitoModel) it3.next()).LIZJ();
                        Intrinsics.checkNotNull(objLIZJ);
                        Aweme awemeInfo = ((PoiUgcFeedItem) objLIZJ).getAwemeInfo();
                        Intrinsics.checkNotNull(awemeInfo);
                        arrayList3.add(awemeInfo);
                    }
                    Object obj4 = ((LinkedHashMap) LIZ).get(strValueOf);
                    if ((obj4 instanceof PoiPureAwemeFeedModel) && (poiPureAwemeFeedModel4 = (PoiPureAwemeFeedModel) obj4) != null) {
                        poiPureAwemeFeedModel4.LJIJJ(arrayList3, z);
                        poiPureAwemeFeedModel4.LJIIZILJ();
                        break;
                    }
                }
                break;
            case -118853018:
                if (str.equals("poi_coi_page")) {
                    List<BaseDitoModel<?>> listLJFF2 = DitoExtUtilsKt.LJFF(viewModel);
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj5 : listLJFF2) {
                        if (obj5 instanceof C1909100zfd) {
                            arrayList4.add(obj5);
                        }
                    }
                    ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                    Iterator it4 = arrayList4.iterator();
                    while (it4.hasNext()) {
                        Object objLIZJ2 = ((BaseDitoModel) it4.next()).LIZJ();
                        Intrinsics.checkNotNull(objLIZJ2);
                        arrayList5.add(objLIZJ2);
                    }
                    Object obj6 = ((LinkedHashMap) LIZ).get(strValueOf);
                    if ((obj6 instanceof C166O) && (c166o = (C166O) obj6) != null) {
                        c166o.LJIL(arrayList5, z);
                        c166o.resetLoadingStatus(null);
                        List<InterfaceC410620Fwf> list = c166o.mNotifyListeners;
                        if (list != null && c166o.d != null) {
                            Iterator<InterfaceC410620Fwf> it5 = list.iterator();
                            while (it5.hasNext()) {
                                it5.next().onSuccess();
                            }
                            break;
                        }
                    }
                }
                break;
            case 311300393:
                if (str.equals("collection_poi")) {
                    List<BaseDitoModel<?>> listLJFF3 = DitoExtUtilsKt.LJFF(viewModel);
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj7 : listLJFF3) {
                        if (obj7 instanceof C943603fj) {
                            arrayList6.add(obj7);
                        }
                    }
                    ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList6, 10));
                    Iterator it6 = arrayList6.iterator();
                    while (it6.hasNext()) {
                        Object objLIZJ3 = ((BaseDitoModel) it6.next()).LIZJ();
                        Intrinsics.checkNotNull(objLIZJ3);
                        Aweme awemeLIZ = ((C207532162t) objLIZJ3).LIZ();
                        Intrinsics.checkNotNull(awemeLIZ);
                        arrayList7.add(awemeLIZ);
                    }
                    Object obj8 = ((LinkedHashMap) LIZ).get(strValueOf);
                    if ((obj8 instanceof PoiPureAwemeFeedModel) && (poiPureAwemeFeedModel3 = (PoiPureAwemeFeedModel) obj8) != null) {
                        poiPureAwemeFeedModel3.LJIJJ(arrayList7, z);
                        poiPureAwemeFeedModel3.LJIIZILJ();
                        break;
                    }
                }
                break;
            case 452151140:
                if (str.equals("poi_page")) {
                    List<BaseDitoModel<?>> listLJFF4 = DitoExtUtilsKt.LJFF(viewModel);
                    ArrayList arrayList8 = new ArrayList();
                    for (Object obj9 : listLJFF4) {
                        if (obj9 instanceof C1908970zfQ) {
                            arrayList8.add(obj9);
                        }
                    }
                    ArrayList arrayList9 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList8, 10));
                    Iterator it7 = arrayList8.iterator();
                    while (it7.hasNext()) {
                        Object objLIZJ4 = ((BaseDitoModel) it7.next()).LIZJ();
                        Intrinsics.checkNotNull(objLIZJ4);
                        arrayList9.add(objLIZJ4);
                    }
                    boolean zIsEmpty = arrayList9.isEmpty();
                    ArrayList arrayListLIZ = arrayList9;
                    if (zIsEmpty) {
                        arrayListLIZ = LIZ(viewModel);
                    }
                    Object obj10 = ((LinkedHashMap) LIZ).get(strValueOf);
                    if ((obj10 instanceof PoiPureAwemeFeedModel) && (poiPureAwemeFeedModel2 = (PoiPureAwemeFeedModel) obj10) != null) {
                        poiPureAwemeFeedModel2.LJIJJ(arrayListLIZ, z);
                        poiPureAwemeFeedModel2.LJIIZILJ();
                        break;
                    }
                }
                break;
            case 765165435:
                if (str.equals("poi_collect_video_like_tab")) {
                    Object obj11 = ((LinkedHashMap) LIZ).get(strValueOf);
                    if ((obj11 instanceof PoiPureAwemeFeedModel) && (poiPureAwemeFeedModel = (PoiPureAwemeFeedModel) obj11) != null) {
                        poiPureAwemeFeedModel.LJIJJ(C207531162s.LIZ(viewModel), z);
                        poiPureAwemeFeedModel.LJIIZILJ();
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r0v47, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v49, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [T, java.util.ArrayList] */
    @JvmStatic
    public static final void LIZJ(String type, final BaseDitoModel<?> model) {
        C1910320zhb c1910320zhbPrevious;
        Object next;
        final BaseDitoModel baseDitoModel;
        List<C1910320zhb> list;
        String subType;
        boolean z;
        Aweme awemeLIZ;
        PoiUgcFeedItem poiUgcFeedItem;
        List<UrlModel> images;
        C2262708n0 c2262708n0;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(model, "model");
        final String strValueOf = String.valueOf(model.LIZ.hashCode());
        Map<String, AbstractC1023460cdB<?, ?>> map = LIZ;
        if (map.containsKey(strValueOf)) {
            C562600LvD.LIZ = (AbstractC1023460cdB) ((LinkedHashMap) map).get(strValueOf);
            return;
        }
        LIZLLL.put(strValueOf, type);
        C1910320zhb c1910320zhb = model.LIZIZ.LIZJ;
        if (c1910320zhb == null) {
            baseDitoModel = null;
        } else {
            C1910320zhb c1910320zhb2 = c1910320zhb.LIZJ;
            if (c1910320zhb2 != null && (list = c1910320zhb2.LIZLLL) != null) {
                ListIterator<C1910320zhb> listIterator = list.listIterator(list.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        c1910320zhbPrevious = listIterator.previous();
                        DitoNode ditoNode = c1910320zhbPrevious.LIZ;
                        if (ditoNode != null) {
                            subType = ditoNode.getSubType();
                        } else {
                            subType = null;
                        }
                        if (Intrinsics.areEqual(subType, "default_load_more")) {
                            break;
                        }
                    } else {
                        c1910320zhbPrevious = null;
                        break;
                    }
                }
            } else {
                c1910320zhbPrevious = null;
            }
            Iterator<T> it = DitoExtUtilsKt.LJFF(model.LIZ).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((BaseDitoModel) next).LIZIZ, c1910320zhbPrevious)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            baseDitoModel = (BaseDitoModel) next;
        }
        C166T c166t = new C166T() { // from class: X.166R
            @Override // X.C166T
            public final void loadMore() {
                List<DitoActionModel> actions;
                BaseDitoModel<?> baseDitoModel2 = baseDitoModel;
                if (baseDitoModel2 != null) {
                    String str = strValueOf;
                    BaseDitoModel<?> baseDitoModel3 = model;
                    C166Q.LIZIZ.put(str, baseDitoModel2.LIZIZ.LIZIZ);
                    DitoViewModel ditoViewModel = baseDitoModel3.LIZ;
                    DitoNode ditoNode2 = baseDitoModel2.LIZIZ.LIZ;
                    if (ditoNode2 != null) {
                        actions = ditoNode2.getActions("loadMore");
                    } else {
                        actions = null;
                    }
                    DitoViewModel.LIZJ(ditoViewModel, actions, null, null, null, null, 30);
                }
            }
        };
        if ((baseDitoModel instanceof DitoLoadMoreModel) && (c2262708n0 = (C2262708n0) baseDitoModel.LIZJ()) != null && c2262708n0.LIZJ()) {
            z = true;
        } else {
            z = false;
        }
        switch (type.hashCode()) {
            case -1073383128:
                if (!type.equals("poi_collect_mix_tab")) {
                    return;
                }
                break;
            case -1048804820:
                if (!type.equals("poi_ugc_flow_feed") || !(model instanceof C1909120zff)) {
                    return;
                }
                List<BaseDitoModel<?>> listLJFF = DitoExtUtilsKt.LJFF(model.LIZ);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLJFF) {
                    if (obj instanceof C1909120zff) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    BaseDitoModel baseDitoModel2 = (BaseDitoModel) next2;
                    PoiUgcFeedItem poiUgcFeedItem2 = (PoiUgcFeedItem) baseDitoModel2.LIZJ();
                    if (poiUgcFeedItem2 != null && poiUgcFeedItem2.getAwemeInfo() != null && ((poiUgcFeedItem = (PoiUgcFeedItem) baseDitoModel2.LIZJ()) == null || (images = poiUgcFeedItem.getImages()) == null || images.isEmpty())) {
                        arrayList2.add(next2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    Object objLIZJ = ((BaseDitoModel) it3.next()).LIZJ();
                    Intrinsics.checkNotNull(objLIZJ);
                    Aweme awemeInfo = ((PoiUgcFeedItem) objLIZJ).getAwemeInfo();
                    Intrinsics.checkNotNull(awemeInfo);
                    arrayList3.add(awemeInfo);
                }
                PoiPureAwemeFeedModel poiPureAwemeFeedModel = new PoiPureAwemeFeedModel();
                poiPureAwemeFeedModel.LJIJJ(arrayList3, z);
                poiPureAwemeFeedModel.l = c166t;
                C562600LvD.LIZ = poiPureAwemeFeedModel;
                LIZ.put(strValueOf, poiPureAwemeFeedModel);
                LIZJ.put(strValueOf, c166t);
                return;
            case -118853018:
                if (!type.equals("poi_coi_page") || !(model instanceof C1909100zfd)) {
                    return;
                }
                List<BaseDitoModel<?>> listLJFF2 = DitoExtUtilsKt.LJFF(model.LIZ);
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : listLJFF2) {
                    if (obj2 instanceof C1909100zfd) {
                        arrayList4.add(obj2);
                    }
                }
                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                Iterator it4 = arrayList4.iterator();
                while (it4.hasNext()) {
                    Object objLIZJ2 = ((BaseDitoModel) it4.next()).LIZJ();
                    Intrinsics.checkNotNull(objLIZJ2);
                    arrayList5.add(objLIZJ2);
                }
                C166O c166o = new C166O();
                c166o.LJIL(arrayList5, z);
                c166o.d = c166t;
                C562600LvD.LIZ = c166o;
                LIZ.put(strValueOf, c166o);
                LIZJ.put(strValueOf, c166t);
                return;
            case 311300393:
                if (!type.equals("collection_poi") || !(model instanceof C943603fj)) {
                    return;
                }
                List<BaseDitoModel<?>> listLJFF3 = DitoExtUtilsKt.LJFF(model.LIZ);
                ArrayList arrayList6 = new ArrayList();
                for (Object obj3 : listLJFF3) {
                    if (obj3 instanceof C943603fj) {
                        arrayList6.add(obj3);
                    }
                }
                ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList6, 10));
                Iterator it5 = arrayList6.iterator();
                while (it5.hasNext()) {
                    C207532162t c207532162t = (C207532162t) ((BaseDitoModel) it5.next()).LIZJ();
                    if (c207532162t != null) {
                        awemeLIZ = c207532162t.LIZ();
                    } else {
                        awemeLIZ = null;
                    }
                    Intrinsics.checkNotNull(awemeLIZ);
                    arrayList7.add(awemeLIZ);
                }
                PoiPureAwemeFeedModel poiPureAwemeFeedModel2 = new PoiPureAwemeFeedModel();
                poiPureAwemeFeedModel2.LJIJJ(arrayList7, z);
                poiPureAwemeFeedModel2.l = c166t;
                C562600LvD.LIZ = poiPureAwemeFeedModel2;
                LIZ.put(strValueOf, poiPureAwemeFeedModel2);
                LIZJ.put(strValueOf, c166t);
                return;
            case 452151140:
                if (!type.equals("poi_page")) {
                    return;
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if (model instanceof C1908970zfQ) {
                    List<BaseDitoModel<?>> listLJFF4 = DitoExtUtilsKt.LJFF(model.LIZ);
                    ArrayList arrayList8 = new ArrayList();
                    for (Object obj4 : listLJFF4) {
                        if (obj4 instanceof C1908970zfQ) {
                            arrayList8.add(obj4);
                        }
                    }
                    ?? arrayList9 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList8, 10));
                    Iterator it6 = arrayList8.iterator();
                    while (it6.hasNext()) {
                        Object objLIZJ3 = ((BaseDitoModel) it6.next()).LIZJ();
                        Intrinsics.checkNotNull(objLIZJ3);
                        arrayList9.add(objLIZJ3);
                    }
                    objectRef.element = arrayList9;
                }
                if (model instanceof C2263808nB) {
                    objectRef.element = LIZ(model.LIZ);
                }
                if (model instanceof C166S) {
                    objectRef.element = LIZ(model.LIZ);
                }
                List list2 = (List) objectRef.element;
                if (list2 != null) {
                    Iterator it7 = list2.iterator();
                    while (it7.hasNext()) {
                        AwemeService.LJIJI().LLIIIZ((Aweme) it7.next());
                    }
                }
                PoiPureAwemeFeedModel poiPureAwemeFeedModel3 = new PoiPureAwemeFeedModel();
                poiPureAwemeFeedModel3.LJIJJ((List) objectRef.element, z);
                poiPureAwemeFeedModel3.l = c166t;
                C562600LvD.LIZ = poiPureAwemeFeedModel3;
                LIZ.put(strValueOf, poiPureAwemeFeedModel3);
                LIZJ.put(strValueOf, c166t);
                return;
            case 765165435:
                if (!type.equals("poi_collect_video_like_tab")) {
                    return;
                }
                break;
            default:
                return;
        }
        PoiPureAwemeFeedModel poiPureAwemeFeedModel4 = new PoiPureAwemeFeedModel();
        poiPureAwemeFeedModel4.LJIJJ(C207531162s.LIZ(model.LIZ), z);
        poiPureAwemeFeedModel4.l = c166t;
        C562600LvD.LIZ = poiPureAwemeFeedModel4;
        LIZ.put(strValueOf, poiPureAwemeFeedModel4);
        LIZJ.put(strValueOf, c166t);
    }
}
