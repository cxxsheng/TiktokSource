package X;

import com.bytedance.applog.priority.PriorityCallback;
import com.bytedance.applog.priority.original.DatabasePool;
import com.bytedance.applog.priority.original.Model$EventType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19mO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21680919mO implements InterfaceC21680119mG {
    public final C21681519mU a;
    public final InterfaceC21679819mD b;
    public final PriorityCallback c;
    public final InterfaceC21680819mN d;
    public final AtomicBoolean e;
    public long f;
    public final AtomicBoolean g;

    @Override // X.InterfaceC21680119mG
    public final int LIZJ() {
        return this.a.LIZJ;
    }

    @Override // X.InterfaceC21680119mG
    public final int LIZLLL() {
        return this.a.LIZ;
    }

    @Override // X.InterfaceC21680119mG
    public final void destroy() {
        this.e.set(false);
    }

    @Override // X.InterfaceC21680119mG
    public final void flush() {
        this.f = 0L;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Group-");
        sb.append(this.a.LJ.LIZJ);
        sb.append('-');
        sb.append(this.a.LIZ);
        sb.append('-');
        sb.append(this.a.LIZJ);
        sb.append('s');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC21680119mG
    public final boolean LIZ(long j) {
        if (!this.e.get()) {
            return false;
        }
        if (this.a.LIZJ > 0 && this.f > j) {
            return false;
        }
        return true;
    }

    public static boolean LJFF(HashMap map, JSONObject jSONObject) {
        String string;
        for (Map.Entry entry : map.entrySet()) {
            Intrinsics.checkNotNullExpressionValue(entry, "kvs.entries");
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (!Intrinsics.areEqual(jSONObject.optString(str), value)) {
                Object objOpt = jSONObject.opt(str);
                if (objOpt != null) {
                    string = objOpt.toString();
                } else {
                    string = null;
                }
                if (!Intrinsics.areEqual(string, value)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x01c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJ(com.bytedance.applog.priority.PriorityHttpResponse r9, java.util.Map<X.C21681819mX, ? extends org.json.JSONObject> r10) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21680919mO.LJ(com.bytedance.applog.priority.PriorityHttpResponse, java.util.Map):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x023a, code lost:
    
        r3 = r17.b;
        r0 = new java.lang.Object[1];
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0242, code lost:
    
        r0[0] = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0244, code lost:
    
        r3.LIZIZ("{} send log success and no more events", r0);
     */
    @Override // X.InterfaceC21680119mG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C21679319m8 r18, long r19) {
        /*
            Method dump skipped, instructions count: 604
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21680919mO.LIZIZ(X.19m8, long):void");
    }

    public final boolean LJI(Model$EventType eventType, String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.a.LJI.contains(eventType.getAlias())) {
            return false;
        }
        if (this.a.LJFF == null) {
            return true;
        }
        if (Model$EventType.V3 != eventType) {
            return false;
        }
        if ((!r1.LIZ.isEmpty()) && this.a.LJFF.LIZ.contains(event)) {
            return true;
        }
        if (jSONObject == null) {
            return false;
        }
        if (!this.a.LJFF.LIZIZ.isEmpty()) {
            List<List<String>> list = this.a.LJFF.LIZIZ.get(event);
            if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((List) it.next()).iterator();
                    while (it2.hasNext()) {
                        if (!jSONObject.has((String) it2.next())) {
                            break;
                        }
                    }
                    return true;
                }
            }
            List<List<String>> list2 = this.a.LJFF.LIZIZ.get("*");
            if (list2 != null && (!(list2 instanceof Collection) || !list2.isEmpty())) {
                Iterator<T> it3 = list2.iterator();
                while (it3.hasNext()) {
                    Iterator it4 = ((List) it3.next()).iterator();
                    while (it4.hasNext()) {
                        if (!jSONObject.has((String) it4.next())) {
                            break;
                        }
                    }
                    return true;
                }
            }
        }
        if (!this.a.LJFF.LIZJ.isEmpty()) {
            List<HashMap<String, String>> list3 = this.a.LJFF.LIZJ.get(event);
            if (list3 != null && (!(list3 instanceof Collection) || !list3.isEmpty())) {
                Iterator<T> it5 = list3.iterator();
                while (it5.hasNext()) {
                    if (LJFF((HashMap) it5.next(), jSONObject)) {
                        return true;
                    }
                }
            }
            List<HashMap<String, String>> list4 = this.a.LJFF.LIZJ.get("*");
            if (list4 != null && (!(list4 instanceof Collection) || !list4.isEmpty())) {
                Iterator<T> it6 = list4.iterator();
                while (it6.hasNext()) {
                    if (LJFF((HashMap) it6.next(), jSONObject)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public C21680919mO(DatabasePool databasePool, C21681519mU config, InterfaceC21679819mD logger, PriorityCallback callback) {
        Intrinsics.checkNotNullParameter(databasePool, "databasePool");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = config;
        this.b = logger;
        this.c = callback;
        this.d = databasePool.LIZ(config.LJ.LIZJ);
        this.e = new AtomicBoolean(true);
        this.g = new AtomicBoolean(false);
    }
}
