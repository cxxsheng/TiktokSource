package X;

import com.bytedance.ies.tools.prefetch.IConfigProvider;
import com.bytedance.ies.tools.prefetch.IMonitor;
import com.bytedance.ies.tools.prefetch.UriWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.02L5, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02L5 implements C02LB {
    public boolean LIZ;
    public boolean LIZJ;
    public final Executor LJ;
    public final IConfigProvider LJFF;
    public final IMonitor LJI;
    public final ConcurrentHashMap<String, C02L6> LIZIZ = new ConcurrentHashMap<>();
    public String LIZLLL = "";

    @Override // X.C02LB
    public final void updateConfig(final IConfigProvider iConfigProvider) {
        this.LJ.execute(new Runnable() { // from class: X.02L8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<String> configString;
                C02L5 c02l5 = this.a;
                IConfigProvider iConfigProvider2 = iConfigProvider;
                if (iConfigProvider2 == null || (configString = iConfigProvider2.getConfigString()) == null) {
                    configString = this.a.LJFF.getConfigString();
                }
                c02l5.LJ.execute(new C02L9(c02l5, configString));
            }
        });
    }

    public final void LIZJ(final Function0<Unit> function0) {
        if (this.LIZ) {
            function0.invoke();
        } else {
            this.LJ.execute(new Runnable() { // from class: X.02L7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ.clear();
                    C02L5 c02l5 = this.a;
                    c02l5.LJ.execute(new C02L9(c02l5, c02l5.LJFF.getConfigString()));
                    this.a.LIZ = true;
                    C617602Mh.LIZIZ("ConfigManager initialized successfully.");
                    function0.invoke();
                }
            });
        }
    }

    @Override // X.C02LB
    public final Pair<Collection<C02N3>, SortedMap<String, String>> LIZ(String str) {
        Pair<Collection<C02N3>, SortedMap<String, String>> pair;
        Map<String, List<String>> map;
        Iterator<Map.Entry<String, C02L6>> it = this.LIZIZ.entrySet().iterator();
        while (true) {
            pair = null;
            if (!it.hasNext()) {
                break;
            }
            C02L6 value = it.next().getValue();
            if (!value.LJ.isEmpty() && (map = value.LIZIZ) != null && map.containsKey(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[occasion:");
                sb.append(str);
                sb.append("] match_occasion:");
                sb.append(str);
                C617602Mh.LIZ(StringBuilderCache.release(sb));
                C5753026a c5753026a = value.LIZJ;
                if (c5753026a != null) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    List<String> list = map.get(str);
                    if (list != null) {
                        Iterator<T> it2 = list.iterator();
                        while (it2.hasNext()) {
                            Pair<List<String>, SortedMap<String, String>> pairLIZ = c5753026a.LIZ(str, new UriWrapper((String) it2.next()));
                            if (pairLIZ != null) {
                                arrayList2.addAll(pairLIZ.getFirst());
                            }
                        }
                    }
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        C02N3 c02n3 = value.LJ.get(it3.next());
                        if (c02n3 != null) {
                            arrayList.add(c02n3);
                        }
                    }
                    pair = new Pair<>(arrayList, null);
                    if (!pair.getFirst().isEmpty()) {
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        return pair;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014a  */
    @Override // X.C02LB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.util.Collection<X.C02N3>, java.util.SortedMap<java.lang.String, java.lang.String>> LIZIZ(com.bytedance.ies.tools.prefetch.UriWrapper r19) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C02L5.LIZIZ(com.bytedance.ies.tools.prefetch.UriWrapper):kotlin.Pair");
    }

    public C02L5(Executor executor, IConfigProvider iConfigProvider, IMonitor iMonitor) {
        this.LJ = executor;
        this.LJFF = iConfigProvider;
        this.LJI = iMonitor;
    }
}
