package X;

import Y.AConsumerS133S0100000_46;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.common.repo.DspRepository;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaResource;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS139S0101000_40;
import kotlin.jvm.internal.ALambdaS143S0101000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ahd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2190621Ahd extends C1363370lTQ {
    public Integer d;
    public boolean e;
    public final List<C2190641Ahf> h;
    public final MutableLiveData<Boolean> i;
    public final MutableLiveData<Boolean> j;
    public final MutableLiveData<Integer> k;
    public final MutableLiveData<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Boolean> f4584m;
    public final MutableLiveData<Boolean> n;
    public final MutableLiveData<Boolean> o;
    public final Set<String> p;
    public Disposable q;
    public List<C2190651Ahg> r;
    public final MutableLiveData<Integer> s;

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList<C2194521Anv> f4585t;
    public final List<MDMediaStruct> u;
    public final List<NetMediaResource> v;
    public long w;
    public Long x;
    public String c = "";
    public final MutableLiveData<Long> f = new MutableLiveData<>();
    public final MutableLiveData<List<C2190641Ahf>> g = new MutableLiveData<>();

    public final boolean al1() {
        if ((!this.p.isEmpty()) && this.p.size() == this.h.size()) {
            return true;
        }
        return false;
    }

    public final List<C2190641Ahf> Zk1() {
        ArrayList arrayList;
        synchronized (this.h) {
            List<C2190641Ahf> list = this.h;
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (this.p.contains(((C2190641Ahf) obj).LIZIZ.getId())) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public C2190621Ahd() {
        List<C2190641Ahf> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        this.h = listSynchronizedList;
        this.i = new MutableLiveData<>();
        this.j = new MutableLiveData<>();
        this.k = new MutableLiveData<>();
        this.l = new MutableLiveData<>();
        this.f4584m = new MutableLiveData<>(Boolean.TRUE);
        this.n = new MutableLiveData<>();
        this.o = new MutableLiveData<>();
        this.p = new LinkedHashSet();
        this.s = new MutableLiveData<>();
        this.f4585t = new ArrayList<>();
        List<MDMediaStruct> listSynchronizedList2 = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList2, "synchronizedList(...)");
        this.u = listSynchronizedList2;
        List<NetMediaResource> listSynchronizedList3 = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList3, "synchronizedList(...)");
        this.v = listSynchronizedList3;
    }

    public final List<C2190651Ahg> Yk1() {
        int i;
        ArrayList arrayList = new ArrayList();
        synchronized (this.h) {
            List<C2190641Ahf> list = this.h;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C2190651Ahg c2190651Ahg = ((C2190641Ahf) it.next()).LIZ;
                arrayList2.add(new Pair(c2190651Ahg, Integer.valueOf(c2190651Ahg.LJ)));
            }
            arrayList.addAll(arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(arrayList);
        if (arrayList3.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList3, new Comparator() { // from class: X.02Bt
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues((Integer) ((Pair) t2).getSecond(), (Integer) ((Pair) t3).getSecond());
                }
            });
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size - 1 && Intrinsics.areEqual(((Pair) arrayList3.get(i2)).getFirst(), ((Pair) arrayList.get(i2)).getFirst())) {
            i2++;
        }
        while (true) {
            i = size - 1;
            if (i <= i2 || !Intrinsics.areEqual(((Pair) arrayList3.get(i)).getFirst(), ((Pair) arrayList.get(i)).getFirst())) {
                break;
            }
            size--;
        }
        if (i <= i2) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (Intrinsics.areEqual(this.c, "kTempMusicPlaylistID")) {
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((Pair) it2.next()).getFirst());
            }
            return arrayList4;
        }
        List listSubList = arrayList.subList(i2, size);
        Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSubList, 10));
        Iterator it3 = listSubList.iterator();
        while (it3.hasNext()) {
            arrayList5.add(((Pair) it3.next()).getFirst());
        }
        return arrayList5;
    }

    public final void bl1() {
        long jLongValue;
        Boolean value = this.f4584m.getValue();
        Boolean bool = Boolean.FALSE;
        if (!Intrinsics.areEqual(value, bool)) {
            Integer value2 = this.k.getValue();
            if (value2 == null || value2.intValue() != 1) {
                Boolean value3 = this.i.getValue();
                Boolean bool2 = Boolean.TRUE;
                if (!Intrinsics.areEqual(value3, bool2) && !Intrinsics.areEqual(this.j.getValue(), bool2)) {
                    this.h.clear();
                    this.u.clear();
                    this.v.clear();
                    Disposable disposable = this.q;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    this.j.postValue(bool2);
                    this.l.postValue(bool);
                    this.w = System.currentTimeMillis();
                    this.x = null;
                    int i = 0;
                    if (Intrinsics.areEqual(this.c, "kTempMusicPlaylistID")) {
                        List<C2187861AdB> value4 = C2188011AdQ.LIZLLL.getValue();
                        if (value4 != null) {
                            ArrayList arrayList = new ArrayList();
                            Iterator<T> it = value4.iterator();
                            while (it.hasNext()) {
                                C2190641Ahf c2190641AhfLIZIZ = C2190631Ahe.LIZIZ(((C2187861AdB) it.next()).LIZIZ);
                                if (c2190641AhfLIZIZ != null) {
                                    arrayList.add(c2190641AhfLIZIZ);
                                }
                            }
                            ArrayList<C2194521Anv> arrayList2 = this.f4585t;
                            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                arrayList3.add(((C2190641Ahf) it2.next()).LIZIZ);
                            }
                            arrayList2.addAll(arrayList3);
                            ArrayList<C2194521Anv> arrayList4 = this.f4585t;
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = new ArrayList();
                            Iterator<C2194521Anv> it3 = arrayList4.iterator();
                            while (it3.hasNext()) {
                                C2194521Anv next = it3.next();
                                String id = next.getId();
                                if (!arrayList6.contains(id)) {
                                    arrayList5.add(next);
                                    arrayList6.add(id);
                                }
                            }
                            List<C2190641Ahf> list = this.h;
                            ArrayList arrayList7 = new ArrayList();
                            Iterator it4 = arrayList5.iterator();
                            while (it4.hasNext()) {
                                C2190641Ahf c2190641AhfLIZIZ2 = C2190631Ahe.LIZIZ((C2194521Anv) it4.next());
                                if (c2190641AhfLIZIZ2 != null) {
                                    C2190651Ahg c2190651Ahg = c2190641AhfLIZIZ2.LIZ;
                                    if (c2190651Ahg != null) {
                                        c2190651Ahg.LJ = i;
                                        i++;
                                    }
                                    arrayList7.add(c2190641AhfLIZIZ2);
                                }
                            }
                            list.addAll(arrayList7);
                            this.x = Long.valueOf(i);
                            MutableLiveData<Boolean> mutableLiveData = this.j;
                            Boolean bool3 = Boolean.FALSE;
                            mutableLiveData.postValue(bool3);
                            this.l.postValue(bool3);
                            this.g.postValue(this.h);
                            this.f4584m.postValue(bool3);
                            String str = this.c;
                            Long l = this.x;
                            if (l != null) {
                                jLongValue = l.longValue();
                            } else {
                                jLongValue = -1;
                            }
                            MusicLoggerUtil.LJJJJZI(1L, jLongValue, str, System.currentTimeMillis() - this.w, true);
                            return;
                        }
                        return;
                    }
                    el1(0, 0L);
                }
            }
        }
    }

    public final void gl1(boolean z) {
        this.p.clear();
        synchronized (this.h) {
            Iterator<T> it = this.h.iterator();
            while (it.hasNext()) {
                ((C2190641Ahf) it.next()).LIZ.LIZLLL = z;
            }
            Set<String> set = this.p;
            List<C2190641Ahf> list = this.h;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((C2190641Ahf) obj).LIZ.LIZLLL) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((C2190641Ahf) it2.next()).LIZIZ.getId());
            }
            set.addAll(arrayList2);
        }
        this.n.postValue(Boolean.TRUE);
    }

    public final void dl1(int i, Throwable e) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(e, "e");
        this.j.postValue(Boolean.FALSE);
        this.l.postValue(Boolean.TRUE);
        String str = this.c;
        long j = i;
        Long l = this.x;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        MusicLoggerUtil.LJJJJZI(j, jLongValue, str, System.currentTimeMillis() - this.w, false);
        CrashlyticsWrapper.logException(e);
    }

    public final List fl1(int i, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = (ArrayList) list;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        while (i2 < size) {
            int iMin = Math.min(size - i2, i) + i2;
            arrayList2.add(arrayList.subList(i2, iMin));
            i2 = iMin;
        }
        return arrayList2;
    }

    public final void el1(int i, long j) {
        int iLJIILLIIL;
        boolean z;
        Integer num;
        if (i - 200 > 0) {
            dl1(i, new Exception("MusicPlaylistManageVM - Batch management first load falls into infinite loop"));
            return;
        }
        if (this.e && (num = this.d) != null && num.intValue() == 4) {
            iLJIILLIIL = C807740Vfd.LIZ().LJIILLIIL();
        } else {
            iLJIILLIIL = 550;
        }
        String str = this.c;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        Disposable disposableSubscribe = DspRepository.LJIIIZ(z, j, str, this.e, iLJIILLIIL, 202).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS143S0101000_46(this, i, 3), 52), new AConsumerS133S0100000_46((Function1) new ALambdaS139S0101000_40(this, i, 3), 52));
        this.q = disposableSubscribe;
        if (disposableSubscribe != null) {
            C2189431Afi.LIZ(disposableSubscribe, this);
        }
    }

    public final void cl1(int i, List list, boolean z) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IPlayable iPlayable = (IPlayable) it.next();
            if (this.e) {
                NetMediaType netMediaTypeLJII = C2194531Anw.LJII(iPlayable);
                MiniLunaCommonParams miniLunaCommonParamsLIZ = C2189291AfU.LIZ(this.b, DspType.MINI);
                HashMap map = new HashMap();
                map.put("group_type", C2188451Ae8.LIZ(netMediaTypeLJII));
                map.put("group_id", iPlayable.getPlayableId());
                map.put("song_id", iPlayable.getOriginalID());
                map.put("from_group_type", "playlist");
                String str = this.c;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                map.put("from_group_id", str);
                map.put("media_type", netMediaTypeLJII.getServerValue());
                map.put("status", C0IIE.LIZIZ(z));
                String requestId = iPlayable.getRequestId();
                if (requestId != null) {
                    str2 = requestId;
                }
                map.put("request_id", str2);
                MiniLunaLoggerUtil.LJIIJ(miniLunaCommonParamsLIZ, null, i, map);
                MiniLunaLoggerUtil.LJI(miniLunaCommonParamsLIZ, null, map);
            }
        }
    }
}
