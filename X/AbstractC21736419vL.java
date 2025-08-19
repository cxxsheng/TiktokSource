package X;

import bytedance.jvm.time.zone.ZoneRules;
import bytedance.jvm.time.zone.ZoneRulesException;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.19vL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public abstract class AbstractC21736419vL {
    public static final CopyOnWriteArrayList<AbstractC21736419vL> LIZ;
    public static final ConcurrentMap<String, AbstractC21736419vL> LIZIZ;
    public static volatile Set<String> LIZJ;

    public abstract ZoneRules LIZIZ(String str);

    public abstract Set<String> LIZJ();

    static {
        CopyOnWriteArrayList<AbstractC21736419vL> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        LIZ = copyOnWriteArrayList;
        LIZIZ = new ConcurrentHashMap(512, 0.75f, 2);
        final ArrayList arrayList = new ArrayList();
        AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: X.19vJ
            @Override // java.security.PrivilegedAction
            public final Object run() {
                String property = System.getProperty("java.time.zone.DefaultZoneRulesProvider");
                if (property != null) {
                    try {
                        AbstractC21736419vL abstractC21736419vL = (AbstractC21736419vL) AbstractC21736419vL.class.cast(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(property, true, AbstractC21736419vL.class.getClassLoader()).newInstance());
                        AbstractC21736419vL.LIZLLL(abstractC21736419vL);
                        arrayList.add(abstractC21736419vL);
                        return null;
                    } catch (Exception e) {
                        throw new Error(e);
                    }
                }
                AbstractC21736419vL.LIZLLL(new AbstractC21736419vL() { // from class: X.19vK
                    public final Set<String> LIZLLL;

                    @Override // X.AbstractC21736419vL
                    public final Set<String> LIZJ() {
                        return this.LIZLLL;
                    }

                    {
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        for (String str : TimeZone.getAvailableIDs()) {
                            linkedHashSet.add(str);
                        }
                        this.LIZLLL = Collections.unmodifiableSet(linkedHashSet);
                    }

                    @Override // X.AbstractC21736419vL
                    public final ZoneRules LIZIZ(String str) {
                        if (this.LIZLLL.contains(str)) {
                            return new ZoneRules(TimeZone.getTimeZone(str));
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Not a built-in time zone: ");
                        sb.append(str);
                        throw new ZoneRulesException(StringBuilderCache.release(sb));
                    }
                });
                return null;
            }
        });
        copyOnWriteArrayList.addAll(arrayList);
    }

    public static void LIZLLL(AbstractC21736419vL abstractC21736419vL) {
        Objects.requireNonNull(abstractC21736419vL, "provider");
        synchronized (AbstractC21736419vL.class) {
            for (String str : abstractC21736419vL.LIZJ()) {
                Objects.requireNonNull(str, "zoneId");
                if (((AbstractC21736419vL) ((ConcurrentHashMap) LIZIZ).putIfAbsent(str, abstractC21736419vL)) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unable to register zone as one already registered with that ID: ");
                    sb.append(str);
                    sb.append(", currently loading from provider: ");
                    sb.append(abstractC21736419vL);
                    throw new ZoneRulesException(StringBuilderCache.release(sb));
                }
            }
            LIZJ = Collections.unmodifiableSet(new HashSet(((ConcurrentHashMap) LIZIZ).keySet()));
        }
        LIZ.add(abstractC21736419vL);
    }

    public static ZoneRules LIZ(String str, boolean z) {
        Objects.requireNonNull(str, "zoneId");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ;
        AbstractC21736419vL abstractC21736419vL = (AbstractC21736419vL) concurrentHashMap.get(str);
        if (abstractC21736419vL == null) {
            if (concurrentHashMap.isEmpty()) {
                throw new ZoneRulesException("No time-zone data files registered");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unknown time-zone ID: ");
            sb.append(str);
            throw new ZoneRulesException(StringBuilderCache.release(sb));
        }
        return abstractC21736419vL.LIZIZ(str);
    }
}
