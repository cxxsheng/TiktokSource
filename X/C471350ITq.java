package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.0ITq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471350ITq {
    public static volatile C471350ITq LIZ;
    public static final Keva LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("plugin_version_record_keva_repo", 1);
    public static final Map<String, Set<String>> LIZJ = new ConcurrentHashMap();
    public static final Set<String> LIZLLL = new CopyOnWriteArraySet();
    public static final Set<String> LJ = new CopyOnWriteArraySet();
    public static final Set<String> LJFF = new CopyOnWriteArraySet();

    public C471350ITq() {
        for (Map.Entry<String, ?> entry : LIZIZ.getAll().entrySet()) {
            if (entry.getValue() instanceof HashSet) {
                HashSet hashSet = new HashSet();
                Iterator it = ((HashSet) entry.getValue()).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof String) {
                        hashSet.add(next);
                    }
                }
                ((ConcurrentHashMap) LIZJ).put(entry.getKey(), hashSet);
            } else if (entry.getValue() instanceof String[]) {
                HashSet hashSet2 = new HashSet();
                Collections.addAll(hashSet2, (Object[]) entry.getValue());
                ((ConcurrentHashMap) LIZJ).put(entry.getKey(), hashSet2);
            }
        }
    }
}
