package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.02Dn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C594802Dn extends C19948612uf implements InterfaceC594602Dl {
    public static final /* synthetic */ int f = 0;
    public final ConcurrentHashMap<String, C19948612uf> b = new ConcurrentHashMap<>();
    public Set<String> c = SetsKt__SetsKt.emptySet();
    public final ArrayList<InterfaceC594602Dl> d = new ArrayList<>();
    public Map<String, ? extends ArrayList<InterfaceC594602Dl>> e = MapsKt__MapsKt.emptyMap();

    @Override // X.InterfaceC594602Dl
    public final Set<String> LIZ() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LJIILIIL() {
        final HashSet hashSet = new HashSet();
        final HashMap map = new HashMap();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        synchronized (this.d) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            Runnable runnable = new Runnable() { // from class: X.02Dk
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.String] */
                @Override // java.lang.Runnable
                public final void run() {
                    Iterator<InterfaceC594602Dl> it = this.d.iterator();
                    while (it.hasNext()) {
                        InterfaceC594602Dl next = it.next();
                        objectRef.element = next.toString();
                        Set<String> setLIZ = next.LIZ();
                        hashSet.addAll(setLIZ);
                        for (String str : setLIZ) {
                            if (map.get(str) == null) {
                                map.put(str, new ArrayList());
                            }
                            ArrayList arrayList = (ArrayList) map.get(str);
                            if (arrayList != null) {
                                arrayList.add(next);
                            }
                        }
                    }
                    booleanRef.element = true;
                }
            };
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handle updateListenAppLogEvents handListener: ");
            sb.append((String) objectRef.element);
            C20012013Br.LIZ(runnable, StringBuilderCache.release(sb));
        }
        if (booleanRef.element) {
            this.e = map;
            this.c = hashSet;
        }
    }

    public C19948612uf LJIIL(String groupName) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        return this.b.get(groupName);
    }

    public final void LJIIJ(InterfaceC594602Dl listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.d) {
            if (this.d.contains(listener)) {
                return;
            }
            this.d.add(listener);
            LJIILIIL();
        }
    }

    public final void LJIIJJI(String groupName, C19948612uf producer) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(producer, "producer");
        this.b.put(groupName, producer);
    }

    @Override // X.InterfaceC594602Dl
    public final void LIZIZ(final String event, final C19948512ue params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        ArrayList<InterfaceC594602Dl> arrayList = this.e.get(event);
        if (arrayList != null) {
            Iterator<InterfaceC594602Dl> it = arrayList.iterator();
            while (it.hasNext()) {
                final InterfaceC594602Dl next = it.next();
                Runnable runnable = new Runnable() { // from class: X.02Dm
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        next.LIZIZ(event, params);
                    }
                };
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handle app log listener:");
                sb.append(next);
                sb.append(" event:");
                sb.append(event);
                C20012013Br.LIZ(runnable, StringBuilderCache.release(sb));
            }
        }
    }
}
