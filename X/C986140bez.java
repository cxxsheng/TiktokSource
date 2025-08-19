package X;

import android.util.LruCache;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.exp.LifeMallPreRenderExp;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C986140bez implements InterfaceC986310bfG<C992170boi> {
    public final LifeMallPreRenderExp LIZ;
    public final RecyclerView.RecycledViewPool LIZIZ;
    public final Map<C986290bfE, C986200bf5> LIZJ;

    public final void LIZIZ() {
        synchronized (this) {
            Iterator it = ((LinkedHashMap) this.LIZJ).values().iterator();
            while (it.hasNext()) {
                ((C986200bf5) it.next()).evictAll();
            }
        }
    }

    public final List<RecyclerView.ViewHolder> LIZLLL() {
        Object obj;
        Collection<C986250bfA> collectionValues;
        RecyclerView.ViewHolder viewHolder;
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((LinkedHashMap) this.LIZJ).values().iterator();
            while (it.hasNext()) {
                Map<C986360bfL<C992170boi>, C986250bfA> mapSnapshot = ((C986200bf5) it.next()).snapshot();
                if (mapSnapshot != null && (collectionValues = mapSnapshot.values()) != null) {
                    Iterator<T> it2 = collectionValues.iterator();
                    while (it2.hasNext()) {
                        C986370bfM c986370bfM = ((C986250bfA) it2.next()).LIZJ;
                        if (c986370bfM != null && (viewHolder = c986370bfM.LIZ) != null) {
                            arrayList.add(viewHolder);
                        }
                    }
                }
            }
            Result.m1866constructorimpl(arrayList);
            obj = arrayList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.per1.scr21.fee182", "gpre16ca", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = null;
        }
        return (List) obj2;
    }

    public final List<Integer> LIZJ(C986290bfE templateKey) {
        Map<C986360bfL<C992170boi>, C986250bfA> mapSnapshot;
        boolean z;
        Intrinsics.checkNotNullParameter(templateKey, "templateKey");
        synchronized (this) {
            C986200bf5 c986200bf5 = (C986200bf5) ((LinkedHashMap) this.LIZJ).get(templateKey);
            if (c986200bf5 != null && (mapSnapshot = c986200bf5.snapshot()) != null) {
                Collection<C986250bfA> collectionValues = mapSnapshot.values();
                ArrayList arrayList = new ArrayList();
                for (Object obj : collectionValues) {
                    C986250bfA c986250bfA = (C986250bfA) obj;
                    if (c986250bfA.LIZ() && c986250bfA.LIZ != -1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Integer.valueOf(((C986250bfA) it.next()).LIZ));
                }
                return CollectionsKt___CollectionsKt.sorted(arrayList2);
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    public final C986250bfA LJ(C986290bfE templateKey, C986360bfL<C992170boi> dataKey) {
        C986250bfA c986250bfARemove;
        Intrinsics.checkNotNullParameter(templateKey, "templateKey");
        Intrinsics.checkNotNullParameter(dataKey, "dataKey");
        synchronized (this) {
            C986200bf5 c986200bf5 = (C986200bf5) ((LinkedHashMap) this.LIZJ).get(templateKey);
            if (c986200bf5 != null && (c986250bfARemove = c986200bf5.remove(dataKey)) != null) {
                if (c986250bfARemove.LIZ()) {
                    return c986250bfARemove;
                }
            }
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C986140bez(LifeMallPreRenderExp config, C986330bfI c986330bfI) {
        List<C967670bBC> listLJIIIZ;
        Object next;
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = c986330bfI;
        this.LIZJ = new LinkedHashMap();
        List<C986290bfE> list = config.LJIIIIZZ;
        if (list != null) {
            for (C986290bfE templateKey : list) {
                Map<C986290bfE, C986200bf5> map = this.LIZJ;
                final RecyclerView.RecycledViewPool recycledViewPool = this.LIZIZ;
                LifeMallPreRenderExp lifeMallPreRenderExp = this.LIZ;
                lifeMallPreRenderExp.getClass();
                Intrinsics.checkNotNullParameter(templateKey, "templateKey");
                final int iLIZJ = 0;
                if (lifeMallPreRenderExp.LIZJ.containsKey(templateKey)) {
                    Integer num = (Integer) ((LinkedHashMap) lifeMallPreRenderExp.LIZJ).get(templateKey);
                    if (num != null) {
                        iLIZJ = num.intValue();
                    }
                } else {
                    C967650bBA c967650bBALIZ = lifeMallPreRenderExp.LIZ();
                    if (c967650bBALIZ != null && (listLJIIIZ = c967650bBALIZ.LJIIIZ()) != null) {
                        Iterator<T> it = listLJIIIZ.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                C967670bBC c967670bBC = (C967670bBC) next;
                                if (Intrinsics.areEqual(c967670bBC.LIZIZ(), templateKey.LIZ) && Intrinsics.areEqual(c967670bBC.LIZ(), templateKey.LIZIZ)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        C967670bBC c967670bBC2 = (C967670bBC) next;
                        if (c967670bBC2 != null) {
                            lifeMallPreRenderExp.LIZJ.put(templateKey, Integer.valueOf(c967670bBC2.LIZJ()));
                            iLIZJ = c967670bBC2.LIZJ();
                        }
                    }
                }
                map.put(templateKey, new LruCache<C986360bfL<C992170boi>, C986250bfA>(recycledViewPool, iLIZJ) { // from class: X.0bf5
                    public final RecyclerView.RecycledViewPool LIZ;

                    {
                        super(iLIZJ);
                        this.LIZ = recycledViewPool;
                    }

                    @Override // android.util.LruCache
                    public final void entryRemoved(boolean z, C986360bfL<C992170boi> c986360bfL, C986250bfA c986250bfA, C986250bfA c986250bfA2) {
                        Integer numValueOf;
                        C986370bfM c986370bfM;
                        C992170boi c992170boi;
                        C986360bfL<C992170boi> c986360bfL2 = c986360bfL;
                        C986250bfA c986250bfA3 = c986250bfA;
                        if (z) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("预渲染池子淘汰了");
                            sb.append(c986250bfA3);
                            sb.append("[数据为");
                            RecyclerView.ViewHolder viewHolder = null;
                            if (c986360bfL2 != null && (c992170boi = c986360bfL2.LIZIZ) != null) {
                                numValueOf = Integer.valueOf(c992170boi.hashCode());
                            } else {
                                numValueOf = null;
                            }
                            sb.append(numValueOf);
                            sb.append(']');
                            C986020ben.LIZ(StringBuilderCache.release(sb));
                            RecyclerView.RecycledViewPool recycledViewPool2 = this.LIZ;
                            if (recycledViewPool2 != null) {
                                if (c986250bfA3 != null && (c986370bfM = c986250bfA3.LIZJ) != null) {
                                    viewHolder = c986370bfM.LIZ;
                                }
                                recycledViewPool2.putRecycledView(viewHolder);
                            }
                        }
                    }
                });
            }
        }
    }

    @Override // X.InterfaceC986310bfG
    public final C986320bfH LIZ(C986290bfE templateKey, C986360bfL<C992170boi> key, C986250bfA renderCard) {
        Intrinsics.checkNotNullParameter(templateKey, "templateKey");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(renderCard, "renderCard");
        synchronized (this) {
            if (!renderCard.LIZ()) {
                return new C986320bfH(false, null);
            }
            C986200bf5 c986200bf5 = (C986200bf5) ((LinkedHashMap) this.LIZJ).get(templateKey);
            if (c986200bf5 == null) {
                return new C986320bfH(false, null);
            }
            return new C986320bfH(true, c986200bf5.put(key, renderCard));
        }
    }
}
