package X;

import X.InterfaceC379220En7;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eo3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379800Eo3<T extends InterfaceC379220En7> implements InterfaceC379560Enf<T>, InterfaceC379770Eo0<T> {
    public final UCTable LIZ;
    public final ConcurrentHashMap<String, T> LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public Function1<? super Integer, Unit> LJ;

    @Override // X.InterfaceC379560Enf
    public final boolean isLoaded() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC379390EnO
    public final int LJIIL() {
        if (this.LIZJ) {
            return this.LIZIZ.size();
        }
        return 0;
    }

    @Override // X.InterfaceC379560Enf
    public final Object LIZIZ() {
        if (this.LIZJ) {
            ConcurrentHashMap<String, T> concurrentHashMap = this.LIZIZ;
            Result.m1866constructorimpl(concurrentHashMap);
            return concurrentHashMap;
        }
        Object objCreateFailure = ResultKt.createFailure(new RuntimeException("memory cache not loaded"));
        Result.m1866constructorimpl(objCreateFailure);
        return objCreateFailure;
    }

    @Override // X.InterfaceC379390EnO
    public final Object LJIIJ() {
        if (this.LIZJ) {
            List<T> listLIZLLL = LIZLLL();
            Result.m1866constructorimpl(listLIZLLL);
            return listLIZLLL;
        }
        Object objCreateFailure = ResultKt.createFailure(new RuntimeException("memory cache not loaded"));
        Result.m1866constructorimpl(objCreateFailure);
        return objCreateFailure;
    }

    public final void LJIILJJIL() {
        boolean z = !this.LIZIZ.isEmpty();
        this.LIZIZ.clear();
        if (z) {
            LJIILIIL();
        }
    }

    @Override // X.InterfaceC379390EnO
    public final List<T> LIZLLL() {
        ConcurrentHashMap<String, T> concurrentHashMap = this.LIZIZ;
        ArrayList arrayList = new ArrayList(concurrentHashMap.size());
        Iterator<Map.Entry<String, T>> it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        return arrayList;
    }

    public final void LJIILIIL() {
        if (!this.LIZJ) {
            return;
        }
        int size = this.LIZIZ.size();
        if (this.LIZLLL != size) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("memory_cache , ");
            sb.append(this.LIZ);
            sb.append(" notify count change ");
            sb.append(size);
            C379350EnK.LJI(StringBuilderCache.release(sb));
            Function1<? super Integer, Unit> function1 = this.LJ;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(size));
            }
        }
        this.LIZLLL = size;
    }

    @Override // X.InterfaceC379770Eo0
    public final boolean LIZ(List<? extends T> list) {
        return C379760Enz.LIZJ(this, list);
    }

    @Override // X.InterfaceC379770Eo0
    public final boolean LJIIIIZZ(Function1<? super List<? extends T>, Unit> function1) {
        this.LIZIZ.clear();
        LJIILIIL();
        return true;
    }

    @Override // X.InterfaceC379390EnO
    public final Object query(String str) {
        ConcurrentHashMap<String, T> concurrentHashMap = this.LIZIZ;
        if (str == null) {
            str = "";
        }
        return concurrentHashMap.get(str);
    }

    public C379800Eo3(UCTable table) {
        Intrinsics.checkNotNullParameter(table, "table");
        this.LIZ = table;
        this.LIZIZ = new ConcurrentHashMap<>();
        this.LIZLLL = -1;
    }

    @Override // X.InterfaceC379390EnO
    public final Object LJ(String whereSelector) {
        Intrinsics.checkNotNullParameter(whereSelector, "whereSelector");
        Integer numValueOf = Integer.valueOf(LJIIL());
        Result.m1866constructorimpl(numValueOf);
        return numValueOf;
    }

    @Override // X.InterfaceC379390EnO
    public final Object LJIIJJI(List<String> list) {
        if (this.LIZJ) {
            Map<String, T> mapLJII = LJII(list);
            Result.m1866constructorimpl(mapLJII);
            return mapLJII;
        }
        Object objCreateFailure = ResultKt.createFailure(new RuntimeException("memory cache not loaded"));
        Result.m1866constructorimpl(objCreateFailure);
        return objCreateFailure;
    }

    @Override // X.InterfaceC379390EnO
    public final Map<String, T> LJII(List<String> list) {
        if (list != null && !list.isEmpty()) {
            ConcurrentHashMap<String, T> concurrentHashMap = this.LIZIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, T> entry : concurrentHashMap.entrySet()) {
                if (list.contains(entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return linkedHashMap;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // X.InterfaceC379770Eo0
    public final boolean LJI(List<String> list, Function1<? super List<? extends T>, Unit> function1) {
        return C379760Enz.LIZ(this, list, function1);
    }

    @Override // X.InterfaceC379770Eo0
    public final boolean LIZJ(List<? extends T> items, C378650EmC param) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(param, "param");
        int size = this.LIZIZ.size();
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            InterfaceC379220En7 interfaceC379220En7 = (InterfaceC379220En7) it.next();
            this.LIZIZ.put(interfaceC379220En7.getPrimaryKey(), interfaceC379220En7);
        }
        if (size != this.LIZIZ.size()) {
            LJIILIIL();
            return true;
        }
        return true;
    }

    @Override // X.InterfaceC379770Eo0
    public final boolean LJFF(List<? extends T> items, C378650EmC param) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(param, "param");
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            InterfaceC379220En7 interfaceC379220En7 = (InterfaceC379220En7) it.next();
            if (this.LIZIZ.get(interfaceC379220En7.getPrimaryKey()) != null) {
                this.LIZIZ.put(interfaceC379220En7.getPrimaryKey(), interfaceC379220En7);
            }
        }
        return true;
    }

    @Override // X.InterfaceC379770Eo0
    public final boolean LJIIIZ(List<String> primaryKeys, C378650EmC param, Function1<? super List<? extends T>, Unit> function1) {
        Intrinsics.checkNotNullParameter(primaryKeys, "primaryKeys");
        Intrinsics.checkNotNullParameter(param, "param");
        int size = this.LIZIZ.size();
        Iterator<T> it = primaryKeys.iterator();
        while (it.hasNext()) {
            this.LIZIZ.remove(it.next());
        }
        if (size != this.LIZIZ.size()) {
            LJIILIIL();
            return true;
        }
        return true;
    }
}
