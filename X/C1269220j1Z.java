package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.ReferenceQueue;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import leakcanary.KeyedWeakReference;

/* renamed from: X.0j1Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1269220j1Z {
    public final Set<InterfaceC1269260j1d> LIZ = new LinkedHashSet();
    public final Map<String, KeyedWeakReference> LIZIZ = new LinkedHashMap();
    public final ReferenceQueue<Object> LIZJ = new ReferenceQueue<>();
    public final InterfaceC1269250j1c LIZLLL;
    public final Function0<Boolean> LJ;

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

    public final synchronized int LIZIZ() {
        int i;
        LIZJ();
        Map<String, KeyedWeakReference> map = this.LIZIZ;
        i = 0;
        if (!map.isEmpty()) {
            Iterator it = ((LinkedHashMap) map).entrySet().iterator();
            i = 0;
            while (it.hasNext()) {
                if (((KeyedWeakReference) ((Map.Entry) it.next()).getValue()).getRetainedUptimeMillis() != -1) {
                    i++;
                }
            }
        }
        return i;
    }

    public final synchronized void LIZ(long j) {
        Map<String, KeyedWeakReference> map = this.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (((KeyedWeakReference) entry.getValue()).getWatchUptimeMillis() <= j) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((KeyedWeakReference) it.next()).clear();
        }
        ((LinkedHashMap) this.LIZIZ).keySet().removeAll(linkedHashMap.keySet());
    }

    public final synchronized void LIZLLL(Object obj) {
        Map<String, KeyedWeakReference> map = this.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            Object obj2 = ((KeyedWeakReference) entry.getValue()).get();
            if (obj2 != null && Intrinsics.areEqual(obj2, obj)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            this.LIZIZ.remove((String) it.next());
        }
    }

    public final synchronized void LJ(Object obj) {
        String strRelease;
        String strRelease2;
        if (!this.LJ.invoke().booleanValue()) {
            return;
        }
        LIZJ();
        final String string = UUID.randomUUID().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID()\n        .toString()");
        KeyedWeakReference keyedWeakReference = new KeyedWeakReference(obj, string, "", this.LIZLLL.uptimeMillis(), this.LIZJ);
        InterfaceC1269410j1s interfaceC1269410j1s = C1269180j1V.LIZ;
        if (interfaceC1269410j1s != null) {
            StringBuilder sb = new StringBuilder("Watching ");
            if (obj instanceof Class) {
                strRelease = obj.toString();
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("instance of ");
                sb2.append(obj.getClass().getName());
                strRelease = StringBuilderCache.release(sb2);
            }
            sb.append(strRelease);
            if ("".length() > 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" named ");
                sb3.append("");
                strRelease2 = StringBuilderCache.release(sb3);
            } else {
                strRelease2 = "";
            }
            sb.append(strRelease2);
            sb.append(" with key ");
            sb.append(string);
            interfaceC1269410j1s.d(sb.toString());
        }
        this.LIZIZ.put(string, keyedWeakReference);
        ExecutorC1269210j1Y.a.execute(new Runnable() { // from class: X.0j1a
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1269220j1Z c1269220j1Z = this.a;
                String str = string;
                synchronized (c1269220j1Z) {
                    c1269220j1Z.LIZJ();
                    KeyedWeakReference keyedWeakReference2 = (KeyedWeakReference) ((LinkedHashMap) c1269220j1Z.LIZIZ).get(str);
                    if (keyedWeakReference2 != null) {
                        keyedWeakReference2.setRetainedUptimeMillis(c1269220j1Z.LIZLLL.uptimeMillis());
                        Iterator<InterfaceC1269260j1d> it = c1269220j1Z.LIZ.iterator();
                        while (it.hasNext()) {
                            it.next().onObjectRetained();
                        }
                    }
                }
            }
        });
    }

    public C1269220j1Z(C1269170j1U c1269170j1U, Function0 function0) {
        this.LIZLLL = c1269170j1U;
        this.LJ = function0;
    }
}
