package X;

import com.bytedance.lightleakcananry.leakcanary.KeyedWeakReference;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0isY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1263630isY {
    public final Set<InterfaceC1263590isU> LIZ = new LinkedHashSet();
    public final Map<String, KeyedWeakReference> LIZIZ = new LinkedHashMap();
    public final ReferenceQueue<Object> LIZJ = new ReferenceQueue<>();
    public int LIZLLL;
    public int LJ;
    public final Function0<Boolean> LJFF;

    public final void LIZJ() {
        while (true) {
            KeyedWeakReference keyedWeakReference = (KeyedWeakReference) this.LIZJ.poll();
            if (keyedWeakReference != null) {
                this.LIZIZ.remove(keyedWeakReference.getKey());
            } else {
                return;
            }
        }
    }

    public final synchronized List<Object> LIZIZ() {
        ArrayList arrayList;
        LIZJ();
        arrayList = new ArrayList();
        Iterator it = ((LinkedHashMap) this.LIZIZ).values().iterator();
        while (it.hasNext()) {
            Object obj = ((KeyedWeakReference) it.next()).get();
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final synchronized void LIZ(C1263570isS c1263570isS) {
        this.LIZ.add(c1263570isS);
    }

    public final synchronized void LIZLLL(Object obj) {
        LJ(obj);
    }

    public final synchronized void LJ(Object obj) {
        Long lValueOf;
        if (!this.LJFF.invoke().booleanValue()) {
            return;
        }
        LIZJ();
        final String string = UUID.randomUUID().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID()\n        .toString()");
        this.LIZIZ.put(string, new KeyedWeakReference(obj, string, "", System.currentTimeMillis(), this.LIZJ));
        InterfaceC1263650isa interfaceC1263650isa = C1263660isb.LIZ;
        if (interfaceC1263650isa != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key ");
            sb.append(string);
            sb.append(" time ");
            KeyedWeakReference keyedWeakReference = (KeyedWeakReference) ((LinkedHashMap) this.LIZIZ).get(string);
            if (keyedWeakReference != null) {
                lValueOf = Long.valueOf(keyedWeakReference.getRetainedUTCMillis());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            StringBuilderCache.release(sb);
            interfaceC1263650isa.d();
        }
        ExecutorC1263700isf.a.execute(new Runnable() { // from class: X.0isV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1263630isY c1263630isY = this.a;
                String str = string;
                synchronized (c1263630isY) {
                    c1263630isY.LIZJ();
                    KeyedWeakReference keyedWeakReference2 = (KeyedWeakReference) ((LinkedHashMap) c1263630isY.LIZIZ).get(str);
                    if (keyedWeakReference2 != null) {
                        keyedWeakReference2.setRetainedUTCMillis(System.currentTimeMillis());
                        Iterator<InterfaceC1263590isU> it = c1263630isY.LIZ.iterator();
                        while (it.hasNext()) {
                            it.next().LIZ(keyedWeakReference2);
                        }
                    }
                }
            }
        });
    }

    public C1263630isY(C1263670isc c1263670isc, Function0 function0) {
        this.LJFF = function0;
    }
}
