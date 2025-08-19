package X;

import X.C0QUU;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ilasdk.jni.Asset;
import com.bytedance.ilasdk.jni.AssetVector;
import com.bytedance.ilasdk.jni.SearchCategory;
import com.bytedance.ilasdk.jni.SearchEnterFrom;
import com.bytedance.ilasdk.jni.SearchQuery;
import com.bytedance.ilasdk.jni.SearchResultEx;
import com.bytedance.ilasdk.jni.SearchTagQuery;
import com.bytedance.ilasdk.jni.SearchTagQueryVector;
import com.bytedance.ilasdk.jni.SearchTypeEx;
import com.bytedance.ilasdk.jni.StringVector;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ybM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1868010ybM<OUTPUT extends C0QUU> implements InterfaceC526260Kdh<OUTPUT> {
    public final InterfaceC1868020ybN<OUTPUT> LIZ;
    public final C0QUY LIZIZ;
    public final Map<Class<?>, InterfaceC1868030ybO<OUTPUT, ?>> LIZJ;
    public final List<InterfaceC675730QVs<OUTPUT>> LIZLLL;
    public final List<InterfaceC1868040ybP> LJ;
    public final HashMap<String, List<OUTPUT>> LJFF;

    public final void LJIILJJIL() {
        C1868260ybl observer = new InterfaceC1868040ybP() { // from class: X.0ybl
            public static final ConcurrentHashMap<String, Long> LIZIZ = new ConcurrentHashMap<>();

            @Override // X.InterfaceC1868040ybP
            public final void LIZ(Class clz, Map result) {
                Intrinsics.checkNotNullParameter(clz, "clz");
                Intrinsics.checkNotNullParameter(result, "result");
                Long lRemove = LIZIZ.remove("people");
                if (lRemove != null) {
                    lRemove.longValue();
                    long jCurrentTimeMillis = System.currentTimeMillis() - lRemove.longValue();
                    C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("keyword: ");
                    sb.append("people");
                    sb.append(" duration:");
                    sb.append(jCurrentTimeMillis);
                    sb.append(" size:");
                    sb.append(result.size());
                    sb.append(" clz:");
                    sb.append(clz.getSimpleName());
                    c1868270ybm.LJIIL("onSearchEnd", StringBuilderCache.release(sb));
                }
            }

            @Override // X.InterfaceC1868040ybP
            public final void LIZJ(Class clz, String keyword) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                Intrinsics.checkNotNullParameter(clz, "clz");
                LIZIZ.put(keyword, Long.valueOf(System.currentTimeMillis()));
                C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("keyword:");
                sb.append(keyword);
                String msg = StringBuilderCache.release(sb);
                c1868270ybm.getClass();
                Intrinsics.checkNotNullParameter(msg, "msg");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('[');
                sb2.append("AlbumSearch");
                sb2.append(':');
                sb2.append("onSearchStart");
                sb2.append("] ");
                sb2.append(msg);
                StringBuilderCache.release(sb2);
                c1868270ybm.LIZJ();
            }

            @Override // X.InterfaceC1868040ybP
            public final void LIZIZ(Class clz, String keyword, List result) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                Intrinsics.checkNotNullParameter(clz, "clz");
                Intrinsics.checkNotNullParameter(result, "result");
                Long lRemove = LIZIZ.remove(keyword);
                if (lRemove != null) {
                    lRemove.longValue();
                    long jCurrentTimeMillis = System.currentTimeMillis() - lRemove.longValue();
                    C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("keyword: ");
                    sb.append(keyword);
                    sb.append(" duration:");
                    sb.append(jCurrentTimeMillis);
                    sb.append(" size:");
                    sb.append(((ArrayList) result).size());
                    sb.append(" clz:");
                    sb.append(clz.getSimpleName());
                    c1868270ybm.LJIIL("onSearchEnd", StringBuilderCache.release(sb));
                }
            }
        };
        Intrinsics.checkNotNullParameter(observer, "observer");
        ((ArrayList) this.LJ).add(observer);
    }

    @Override // X.InterfaceC526260Kdh
    public final void destroy() {
        ((LinkedHashMap) this.LIZJ).clear();
        ((ArrayList) this.LIZLLL).clear();
        this.LIZ.destroy();
        ((ArrayList) this.LJ).clear();
        this.LJFF.clear();
    }

    @Override // X.InterfaceC526260Kdh
    public final Map LIZIZ(C0QUS output) {
        Intrinsics.checkNotNullParameter(output, "output");
        return this.LIZ.LIZIZ(output);
    }

    public final InterfaceC1868030ybO<OUTPUT, ?> LJIILIIL(Class<?> cls) {
        InterfaceC1868030ybO<OUTPUT, ?> interfaceC1868030ybO = (InterfaceC1868030ybO) ((LinkedHashMap) this.LIZJ).get(cls);
        if (interfaceC1868030ybO != null) {
            return interfaceC1868030ybO;
        }
        return this.LIZIZ;
    }

    public final void LJIILL(InterfaceC1868030ybO<? super OUTPUT, ?> transformer) {
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        this.LIZJ.put(transformer.LIZ(), transformer);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0QUY, java.lang.Object] */
    public C1868010ybM(C1867860yb7 dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.LIZ = dataSource;
        ?? r2 = new InterfaceC1868030ybO<C0QUU, C0QUU>() { // from class: X.0QUY
            @Override // X.InterfaceC1868030ybO
            public final Class<C0QUU> LIZ() {
                return C0QUU.class;
            }

            @Override // X.InterfaceC1868030ybO
            public final Object LIZIZ(C0QUU input) {
                Intrinsics.checkNotNullParameter(input, "input");
                return input;
            }
        };
        this.LIZIZ = r2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(C0QUU.class, r2);
        this.LIZJ = linkedHashMap;
        this.LIZLLL = new ArrayList();
        this.LJ = new ArrayList();
        this.LJFF = new HashMap<>();
    }

    @Override // X.InterfaceC526260Kdh
    public final Map<String, Float> LIZ(String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        SearchTagQueryVector searchTagQueryVectorLIZ = this.LIZ.LIZ(jsonString);
        if (searchTagQueryVectorLIZ != null) {
            Iterator<SearchTagQuery> it = searchTagQueryVectorLIZ.iterator();
            while (it.hasNext()) {
                SearchTagQuery next = it.next();
                linkedHashMap.put(next.getTag_name_(), Float.valueOf(next.getProb()));
            }
        }
        return linkedHashMap;
    }

    @Override // X.InterfaceC526260Kdh
    public final <DATA> List<DATA> LIZLLL(Class<DATA> clz) {
        Intrinsics.checkNotNullParameter(clz, "clz");
        InterfaceC1868030ybO<OUTPUT, ?> interfaceC1868030ybOLJIILIIL = LJIILIIL(clz);
        Iterator it = ((ArrayList) this.LJ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1868040ybP) it.next()).LIZJ(clz, "location");
        }
        List<OUTPUT> listLJII = this.LIZ.LJII();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJII) {
            C0QUU c0quu = (C0QUU) obj;
            List<InterfaceC675730QVs<OUTPUT>> list = this.LIZLLL;
            if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
                Iterator it2 = ((ArrayList) list).iterator();
                while (it2.hasNext()) {
                    if (!(!((InterfaceC675730QVs) it2.next()).LIZ(c0quu))) {
                        break;
                    }
                }
            }
            arrayList.add(obj);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object objLIZIZ = interfaceC1868030ybOLJIILIIL.LIZIZ((C0QUU) it3.next());
            if (objLIZIZ != null) {
                arrayList2.add(objLIZIZ);
            }
        }
        Iterator it4 = ((ArrayList) this.LJ).iterator();
        while (it4.hasNext()) {
            ((InterfaceC1868040ybP) it4.next()).LIZIZ(clz, "location", arrayList2);
        }
        return arrayList2;
    }

    @Override // X.InterfaceC526260Kdh
    public final <DATA> List<DATA> LJII(Class<DATA> clz) {
        Intrinsics.checkNotNullParameter(clz, "clz");
        InterfaceC1868030ybO<OUTPUT, ?> interfaceC1868030ybOLJIILIIL = LJIILIIL(clz);
        Iterator it = ((ArrayList) this.LJ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1868040ybP) it.next()).LIZJ(clz, "category");
        }
        List<OUTPUT> listLIZLLL = this.LIZ.LIZLLL();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZLLL) {
            C0QUU c0quu = (C0QUU) obj;
            List<InterfaceC675730QVs<OUTPUT>> list = this.LIZLLL;
            if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
                Iterator it2 = ((ArrayList) list).iterator();
                while (it2.hasNext()) {
                    if (!(!((InterfaceC675730QVs) it2.next()).LIZ(c0quu))) {
                        break;
                    }
                }
            }
            arrayList.add(obj);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object objLIZIZ = interfaceC1868030ybOLJIILIIL.LIZIZ((C0QUU) it3.next());
            if (objLIZIZ != null) {
                arrayList2.add(objLIZIZ);
            }
        }
        Iterator it4 = ((ArrayList) this.LJ).iterator();
        while (it4.hasNext()) {
            ((InterfaceC1868040ybP) it4.next()).LIZIZ(clz, "category", arrayList2);
        }
        return arrayList2;
    }

    @Override // X.InterfaceC526260Kdh
    public final <DATA> List<DATA> LJIIIZ(Class<DATA> clz) {
        Intrinsics.checkNotNullParameter(clz, "clz");
        InterfaceC1868030ybO<OUTPUT, ?> interfaceC1868030ybOLJIILIIL = LJIILIIL(clz);
        Iterator it = ((ArrayList) this.LJ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1868040ybP) it.next()).LIZJ(clz, "people");
        }
        List<OUTPUT> listLJ = this.LIZ.LJ();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJ) {
            C0QUU c0quu = (C0QUU) obj;
            List<InterfaceC675730QVs<OUTPUT>> list = this.LIZLLL;
            if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
                Iterator it2 = ((ArrayList) list).iterator();
                while (it2.hasNext()) {
                    if (!(!((InterfaceC675730QVs) it2.next()).LIZ(c0quu))) {
                        break;
                    }
                }
            }
            arrayList.add(obj);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object objLIZIZ = interfaceC1868030ybOLJIILIIL.LIZIZ((C0QUU) it3.next());
            if (objLIZIZ != null) {
                arrayList2.add(objLIZIZ);
            }
        }
        Iterator it4 = ((ArrayList) this.LJ).iterator();
        while (it4.hasNext()) {
            ((InterfaceC1868040ybP) it4.next()).LIZIZ(clz, "people", arrayList2);
        }
        return arrayList2;
    }

    @Override // X.InterfaceC526260Kdh
    public final <DATA> List<DATA> LJIIL(Class<DATA> clz) {
        Intrinsics.checkNotNullParameter(clz, "clz");
        InterfaceC1868030ybO<OUTPUT, ?> interfaceC1868030ybOLJIILIIL = LJIILIIL(clz);
        Iterator it = ((ArrayList) this.LJ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1868040ybP) it.next()).LIZJ(clz, "time");
        }
        List<OUTPUT> listLJFF = this.LIZ.LJFF();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJFF) {
            C0QUU c0quu = (C0QUU) obj;
            List<InterfaceC675730QVs<OUTPUT>> list = this.LIZLLL;
            if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
                Iterator it2 = ((ArrayList) list).iterator();
                while (it2.hasNext()) {
                    if (!(!((InterfaceC675730QVs) it2.next()).LIZ(c0quu))) {
                        break;
                    }
                }
            }
            arrayList.add(obj);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object objLIZIZ = interfaceC1868030ybOLJIILIIL.LIZIZ((C0QUU) it3.next());
            if (objLIZIZ != null) {
                arrayList2.add(objLIZIZ);
            }
        }
        Iterator it4 = ((ArrayList) this.LJ).iterator();
        while (it4.hasNext()) {
            ((InterfaceC1868040ybP) it4.next()).LIZIZ(clz, "time", arrayList2);
        }
        return arrayList2;
    }

    @Override // X.InterfaceC526260Kdh
    public final List LIZJ(Class clz, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(clz, "clz");
        InterfaceC1868030ybO<OUTPUT, ?> interfaceC1868030ybOLJIILIIL = LJIILIIL(clz);
        Iterator it = ((ArrayList) this.LJ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1868040ybP) it.next()).LIZJ(clz, "people");
        }
        SearchQuery searchQuery = new SearchQuery();
        searchQuery.setSearch_type_(SearchTypeEx.SearchTypeExAll);
        searchQuery.setKeyword_(text);
        List<OUTPUT> listLJI = this.LIZ.LJI(searchQuery);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJI) {
            C0QUU c0quu = (C0QUU) obj;
            List<InterfaceC675730QVs<OUTPUT>> list = this.LIZLLL;
            if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
                Iterator it2 = ((ArrayList) list).iterator();
                while (it2.hasNext()) {
                    if (!(!((InterfaceC675730QVs) it2.next()).LIZ(c0quu))) {
                        break;
                    }
                }
            }
            arrayList.add(obj);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object objLIZIZ = interfaceC1868030ybOLJIILIIL.LIZIZ((C0QUU) it3.next());
            if (objLIZIZ != null) {
                arrayList2.add(objLIZIZ);
            }
        }
        Iterator it4 = ((ArrayList) this.LJ).iterator();
        while (it4.hasNext()) {
            ((InterfaceC1868040ybP) it4.next()).LIZIZ(clz, "people", arrayList2);
        }
        return arrayList2;
    }

    @Override // X.InterfaceC526260Kdh
    public final <DATA> List<DATA> LJ(int i, Class<DATA> clz) {
        Intrinsics.checkNotNullParameter(clz, "clz");
        InterfaceC1868030ybO<OUTPUT, ?> interfaceC1868030ybOLJIILIIL = LJIILIIL(clz);
        Iterator it = ((ArrayList) this.LJ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1868040ybP) it.next()).LIZJ(clz, "people");
        }
        SearchQuery searchQuery = new SearchQuery();
        searchQuery.setSearch_type_(SearchTypeEx.SearchTypeExFace);
        if (i != 1) {
            if (i != 2) {
                searchQuery.setEnter_from_(SearchEnterFrom.SearchEnterFromDefault);
            } else {
                searchQuery.setEnter_from_(SearchEnterFrom.SearchEnterFromAIPhoto);
            }
        } else {
            searchQuery.setEnter_from_(SearchEnterFrom.SearchEnterFromAICreation);
        }
        List<OUTPUT> listLJI = this.LIZ.LJI(searchQuery);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJI) {
            C0QUU c0quu = (C0QUU) obj;
            List<InterfaceC675730QVs<OUTPUT>> list = this.LIZLLL;
            if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
                Iterator it2 = ((ArrayList) list).iterator();
                while (it2.hasNext()) {
                    if (!(!((InterfaceC675730QVs) it2.next()).LIZ(c0quu))) {
                        break;
                    }
                }
            }
            arrayList.add(obj);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object objLIZIZ = interfaceC1868030ybOLJIILIIL.LIZIZ((C0QUU) it3.next());
            if (objLIZIZ != null) {
                arrayList2.add(objLIZIZ);
            }
        }
        Iterator it4 = ((ArrayList) this.LJ).iterator();
        while (it4.hasNext()) {
            ((InterfaceC1868040ybP) it4.next()).LIZIZ(clz, "people", arrayList2);
        }
        return arrayList2;
    }

    @Override // X.InterfaceC526260Kdh
    public final List LJIIIIZZ(Class clz, String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(clz, "clz");
        InterfaceC1868030ybO<OUTPUT, ?> interfaceC1868030ybOLJIILIIL = LJIILIIL(clz);
        Iterator it = ((ArrayList) this.LJ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1868040ybP) it.next()).LIZJ(clz, keyword);
        }
        InterfaceC1868020ybN<OUTPUT> interfaceC1868020ybN = this.LIZ;
        HashMap<String, List<OUTPUT>> map = this.LJFF;
        List<OUTPUT> listSearch = map.get(keyword);
        if (listSearch == null) {
            listSearch = interfaceC1868020ybN.search(keyword);
            map.put(keyword, listSearch);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSearch) {
            C0QUU c0quu = (C0QUU) obj;
            List<InterfaceC675730QVs<OUTPUT>> list = this.LIZLLL;
            if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
                Iterator it2 = ((ArrayList) list).iterator();
                while (it2.hasNext()) {
                    if (!(!((InterfaceC675730QVs) it2.next()).LIZ(c0quu))) {
                        break;
                    }
                }
            }
            arrayList.add(obj);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object objLIZIZ = interfaceC1868030ybOLJIILIIL.LIZIZ((C0QUU) it3.next());
            if (objLIZIZ != null) {
                arrayList2.add(objLIZIZ);
            }
        }
        Iterator it4 = ((ArrayList) this.LJ).iterator();
        while (it4.hasNext()) {
            ((InterfaceC1868040ybP) it4.next()).LIZIZ(clz, keyword, arrayList2);
        }
        return arrayList2;
    }

    @Override // X.InterfaceC526260Kdh
    public final List LJIIJ(Class clz, List keywords) {
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        Intrinsics.checkNotNullParameter(clz, "clz");
        InterfaceC1868030ybO<OUTPUT, ?> interfaceC1868030ybOLJIILIIL = LJIILIIL(clz);
        Iterator it = ((ArrayList) this.LJ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1868040ybP) it.next()).LIZJ(clz, "people");
        }
        SearchQuery searchQuery = new SearchQuery();
        searchQuery.setSearch_type_(SearchTypeEx.SearchTypeExAll);
        StringVector stringVector = new StringVector();
        Iterator it2 = keywords.iterator();
        while (it2.hasNext()) {
            stringVector.add((String) it2.next());
        }
        searchQuery.setKeywords_(stringVector);
        List<OUTPUT> listLJI = this.LIZ.LJI(searchQuery);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJI) {
            C0QUU c0quu = (C0QUU) obj;
            List<InterfaceC675730QVs<OUTPUT>> list = this.LIZLLL;
            if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
                Iterator it3 = ((ArrayList) list).iterator();
                while (it3.hasNext()) {
                    if (!(!((InterfaceC675730QVs) it3.next()).LIZ(c0quu))) {
                        break;
                    }
                }
            }
            arrayList.add(obj);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            Object objLIZIZ = interfaceC1868030ybOLJIILIIL.LIZIZ((C0QUU) it4.next());
            if (objLIZIZ != null) {
                arrayList2.add(objLIZIZ);
            }
        }
        Iterator it5 = ((ArrayList) this.LJ).iterator();
        while (it5.hasNext()) {
            ((InterfaceC1868040ybP) it5.next()).LIZIZ(clz, "people", arrayList2);
        }
        return arrayList2;
    }

    @Override // X.InterfaceC526260Kdh
    public final <DATA> Map<String, Pair<String, List<DATA>>> LJFF(String text, Integer num, int i, Class<DATA> clz) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(clz, "clz");
        InterfaceC1868030ybO<OUTPUT, ?> interfaceC1868030ybOLJIILIIL = LJIILIIL(clz);
        Iterator it = ((ArrayList) this.LJ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1868040ybP) it.next()).LIZJ(clz, "people");
        }
        SearchQuery searchQuery = new SearchQuery();
        searchQuery.setSearch_type_(C782280Uff.LIZ(num));
        searchQuery.setKeyword_(text);
        return LJIILLIIL(this.LIZ.LIZJ(searchQuery), i, interfaceC1868030ybOLJIILIIL, clz, true);
    }

    @Override // X.InterfaceC526260Kdh
    public final <DATA> Map<String, Pair<String, List<DATA>>> LJI(String json, Integer num, int i, Class<DATA> clz) {
        boolean z;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(clz, "clz");
        InterfaceC1868030ybO<OUTPUT, ?> interfaceC1868030ybOLJIILIIL = LJIILIIL(clz);
        Iterator it = ((ArrayList) this.LJ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1868040ybP) it.next()).LIZJ(clz, "people");
        }
        SearchQuery searchQuery = new SearchQuery();
        searchQuery.setSearch_type_(C782280Uff.LIZ(num));
        searchQuery.setKey_tags_json_string_(json);
        searchQuery.setMax_category_count(i);
        SearchResultEx searchResultExLIZJ = this.LIZ.LIZJ(searchQuery);
        if (num != null && num.intValue() == 4) {
            z = false;
        } else {
            z = true;
        }
        return LJIILLIIL(searchResultExLIZJ, i, interfaceC1868030ybOLJIILIIL, clz, z);
    }

    @Override // X.InterfaceC526260Kdh
    public final <DATA> Map<String, Pair<String, List<DATA>>> LJIIJJI(List<String> keywords, Integer num, int i, Class<DATA> clz) {
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        Intrinsics.checkNotNullParameter(clz, "clz");
        InterfaceC1868030ybO<OUTPUT, ?> interfaceC1868030ybOLJIILIIL = LJIILIIL(clz);
        Iterator it = ((ArrayList) this.LJ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1868040ybP) it.next()).LIZJ(clz, "people");
        }
        SearchQuery searchQuery = new SearchQuery();
        searchQuery.setSearch_type_(C782280Uff.LIZ(num));
        StringVector stringVector = new StringVector();
        Iterator<T> it2 = keywords.iterator();
        while (it2.hasNext()) {
            stringVector.add((String) it2.next());
        }
        searchQuery.setKeywords_(stringVector);
        return LJIILLIIL(this.LIZ.LIZJ(searchQuery), i, interfaceC1868030ybOLJIILIIL, clz, true);
    }

    public final <DATA> Map<String, Pair<String, List<DATA>>> LJIILLIIL(SearchResultEx searchResultEx, int i, InterfaceC1868030ybO<? super OUTPUT, ?> interfaceC1868030ybO, Class<DATA> cls, boolean z) {
        int iMin;
        Object objCreateFailure;
        boolean z2;
        String asset_id_;
        boolean z3;
        int iGetCategoriesSize = searchResultEx.GetCategoriesSize();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i2 = 10;
        if (z) {
            AssetVector asset_list_ = searchResultEx.getAsset_list_();
            Intrinsics.checkNotNullExpressionValue(asset_list_, "getAsset_list_(...)");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asset_list_, 10));
            Iterator<Asset> it = asset_list_.iterator();
            while (it.hasNext()) {
                Asset next = it.next();
                Intrinsics.checkNotNull(next);
                arrayList.add(new C0QUW(next));
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                C0QUU c0quu = (C0QUU) next2;
                List<InterfaceC675730QVs<OUTPUT>> list = this.LIZLLL;
                if ((list instanceof Collection) && ((ArrayList) list).isEmpty()) {
                    z3 = true;
                } else {
                    Iterator it3 = ((ArrayList) list).iterator();
                    while (it3.hasNext()) {
                        InterfaceC675730QVs interfaceC675730QVs = (InterfaceC675730QVs) it3.next();
                        Intrinsics.checkNotNull(c0quu, "null cannot be cast to non-null type OUTPUT of com.ss.android.ugc.aweme.album.als.search.repository.impl.DefaultILASearchRepository");
                        if (!(!interfaceC675730QVs.LIZ(c0quu))) {
                            z3 = false;
                            break;
                        }
                    }
                    z3 = true;
                }
                if (z3) {
                    arrayList2.add(next2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                C0QUU c0quu2 = (C0QUU) it4.next();
                Intrinsics.checkNotNull(c0quu2, "null cannot be cast to non-null type OUTPUT of com.ss.android.ugc.aweme.album.als.search.repository.impl.DefaultILASearchRepository");
                Object objLIZIZ = interfaceC1868030ybO.LIZIZ(c0quu2);
                if (objLIZIZ == null) {
                    objLIZIZ = null;
                }
                if (objLIZIZ != null) {
                    arrayList3.add(objLIZIZ);
                }
            }
            AssetVector asset_list_2 = searchResultEx.getAsset_list_();
            Intrinsics.checkNotNullExpressionValue(asset_list_2, "getAsset_list_(...)");
            Asset asset = (Asset) CollectionsKt___CollectionsKt.firstOrNull((List) asset_list_2);
            if (asset == null || (asset_id_ = asset.getAsset_id_()) == null) {
                asset_id_ = "";
            }
            linkedHashMap.put("全部", TuplesKt.to(asset_id_, arrayList3));
        }
        if (i > 0) {
            iMin = Math.min(i, iGetCategoriesSize);
        } else {
            iMin = iGetCategoriesSize;
        }
        C1868270ybm.LIZJ.LJIIJ("searchCategory afterSearch maxCategoryCount:" + i + ", category size:" + iGetCategoriesSize + ", limit:" + iMin);
        int i3 = 0;
        while (i3 < iMin) {
            try {
                objCreateFailure = searchResultEx.GetCategoryAtIndex(i3);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.als.sea.rep.im.DefaultILASearchRepository", "toResultMap", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1868270ybm.LIZJ.LJI("searchCategory category error instance:" + System.identityHashCode(searchResultEx), thM1869exceptionOrNullimpl);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            SearchCategory searchCategory = (SearchCategory) objCreateFailure;
            if (searchCategory != null) {
                AssetVector asset_list_3 = searchCategory.getAsset_list_();
                Intrinsics.checkNotNullExpressionValue(asset_list_3, "getAsset_list_(...)");
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asset_list_3, i2));
                Iterator<Asset> it5 = asset_list_3.iterator();
                while (it5.hasNext()) {
                    Asset next3 = it5.next();
                    Intrinsics.checkNotNull(next3);
                    arrayList4.add(new C0QUW(next3));
                }
                ArrayList arrayList5 = new ArrayList();
                Iterator it6 = arrayList4.iterator();
                while (it6.hasNext()) {
                    Object next4 = it6.next();
                    C0QUU c0quu3 = (C0QUU) next4;
                    List<InterfaceC675730QVs<OUTPUT>> list2 = this.LIZLLL;
                    if ((list2 instanceof Collection) && ((ArrayList) list2).isEmpty()) {
                        z2 = true;
                    } else {
                        Iterator it7 = ((ArrayList) list2).iterator();
                        while (it7.hasNext()) {
                            InterfaceC675730QVs interfaceC675730QVs2 = (InterfaceC675730QVs) it7.next();
                            Intrinsics.checkNotNull(c0quu3, "null cannot be cast to non-null type OUTPUT of com.ss.android.ugc.aweme.album.als.search.repository.impl.DefaultILASearchRepository");
                            if (!(!interfaceC675730QVs2.LIZ(c0quu3))) {
                                z2 = false;
                                break;
                            }
                        }
                        z2 = true;
                    }
                    if (z2) {
                        arrayList5.add(next4);
                    }
                }
                ArrayList arrayList6 = new ArrayList();
                Iterator it8 = arrayList5.iterator();
                while (it8.hasNext()) {
                    C0QUU c0quu4 = (C0QUU) it8.next();
                    Intrinsics.checkNotNull(c0quu4, "null cannot be cast to non-null type OUTPUT of com.ss.android.ugc.aweme.album.als.search.repository.impl.DefaultILASearchRepository");
                    Object objLIZIZ2 = interfaceC1868030ybO.LIZIZ(c0quu4);
                    if (objLIZIZ2 == null) {
                        objLIZIZ2 = null;
                    }
                    if (objLIZIZ2 != null) {
                        arrayList6.add(objLIZIZ2);
                    }
                }
                linkedHashMap.put(searchCategory.getCategory_name_(), TuplesKt.to(searchCategory.getCover_id(), arrayList6));
            }
            i3++;
            i2 = 10;
        }
        Iterator it9 = ((ArrayList) this.LJ).iterator();
        while (it9.hasNext()) {
            ((InterfaceC1868040ybP) it9.next()).LIZ(cls, linkedHashMap);
        }
        return linkedHashMap;
    }
}
