package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1H51, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H51 {
    public static final C1H51 LJFF = new C1H51();
    public static final C2335921GPb LJI = new AbstractC2335911GPa() { // from class: X.1GPb
    };
    public final AtomicReference<AbstractC2335911GPa> LIZ = new AtomicReference<>();
    public final AtomicReference<C1H59> LIZIZ = new AtomicReference<>();
    public final AtomicReference<AbstractC2356061H4n> LIZJ = new AtomicReference<>();
    public final AtomicReference<C1H58> LIZLLL = new AtomicReference<>();
    public final AtomicReference<C1H5A> LJ = new AtomicReference<>();

    /* JADX WARN: Multi-variable type inference failed */
    public final C1H58 LIZ() {
        if (this.LIZLLL.get() == null) {
            Object objLIZLLL = LIZLLL(C1H58.class, System.getProperties());
            if (objLIZLLL == null) {
                AtomicReference<C1H58> atomicReference = this.LIZLLL;
                C1H58 c1h58 = new C1H58() { // from class: X.1H56
                };
                while (!atomicReference.compareAndSet(null, c1h58) && atomicReference.get() == null) {
                }
            } else {
                AtomicReference<C1H58> atomicReference2 = this.LIZLLL;
                while (!atomicReference2.compareAndSet(null, objLIZLLL) && atomicReference2.get() == null) {
                }
            }
        }
        return this.LIZLLL.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AbstractC2335911GPa LIZIZ() {
        if (this.LIZ.get() == null) {
            Object objLIZLLL = LIZLLL(AbstractC2335911GPa.class, System.getProperties());
            if (objLIZLLL == null) {
                AtomicReference<AbstractC2335911GPa> atomicReference = this.LIZ;
                C2335921GPb c2335921GPb = LJI;
                while (!atomicReference.compareAndSet(null, c2335921GPb) && atomicReference.get() == null) {
                }
            } else {
                AtomicReference<AbstractC2335911GPa> atomicReference2 = this.LIZ;
                while (!atomicReference2.compareAndSet(null, objLIZLLL) && atomicReference2.get() == null) {
                }
            }
        }
        return this.LIZ.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1H59 LIZJ() {
        if (this.LIZIZ.get() == null) {
            Object objLIZLLL = LIZLLL(C1H59.class, System.getProperties());
            if (objLIZLLL == null) {
                AtomicReference<C1H59> atomicReference = this.LIZIZ;
                C1H57 c1h57 = new C1H59() { // from class: X.1H57
                };
                while (!atomicReference.compareAndSet(null, c1h57) && atomicReference.get() == null) {
                }
            } else {
                AtomicReference<C1H59> atomicReference2 = this.LIZIZ;
                while (!atomicReference2.compareAndSet(null, objLIZLLL) && atomicReference2.get() == null) {
                }
            }
        }
        return this.LIZIZ.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1H5A LJ() {
        if (this.LJ.get() == null) {
            Object objLIZLLL = LIZLLL(C1H5A.class, System.getProperties());
            if (objLIZLLL == null) {
                AtomicReference<C1H5A> atomicReference = this.LJ;
                C1H5A c1h5a = C1H5A.LIZ;
                while (!atomicReference.compareAndSet(null, c1h5a) && atomicReference.get() == null) {
                }
            } else {
                AtomicReference<C1H5A> atomicReference2 = this.LJ;
                while (!atomicReference2.compareAndSet(null, objLIZLLL) && atomicReference2.get() == null) {
                }
            }
        }
        return this.LJ.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AbstractC2356061H4n LJFF() {
        if (this.LIZJ.get() == null) {
            Object objLIZLLL = LIZLLL(AbstractC2356061H4n.class, System.getProperties());
            if (objLIZLLL == null) {
                AtomicReference<AbstractC2356061H4n> atomicReference = this.LIZJ;
                C2356051H4m c2356051H4m = C2356051H4m.LIZ;
                while (!atomicReference.compareAndSet(null, c2356051H4m) && atomicReference.get() == null) {
                }
            } else {
                AtomicReference<AbstractC2356061H4n> atomicReference2 = this.LIZJ;
                while (!atomicReference2.compareAndSet(null, objLIZLLL) && atomicReference2.get() == null) {
                }
            }
        }
        return this.LIZJ.get();
    }

    public static Object LIZLLL(Class<?> cls, Properties properties) {
        Properties properties2 = (Properties) properties.clone();
        String simpleName = cls.getSimpleName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rxjava.plugin.");
        sb.append(simpleName);
        sb.append(".implementation");
        String property = properties2.getProperty(StringBuilderCache.release(sb));
        if (property == null) {
            Iterator it = properties2.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String string = entry.getKey().toString();
                if (string.startsWith("rxjava.plugin.") && string.endsWith(".class") && simpleName.equals(entry.getValue().toString())) {
                    String strSubstring = string.substring(0, string.length() - 6).substring(14);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("rxjava.plugin.");
                    sb2.append(strSubstring);
                    sb2.append(".impl");
                    String strRelease = StringBuilderCache.release(sb2);
                    property = properties2.getProperty(strRelease);
                    if (property == null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Implementing class declaration for ");
                        sb3.append(simpleName);
                        sb3.append(" missing: ");
                        sb3.append(strRelease);
                        throw new IllegalStateException(StringBuilderCache.release(sb3));
                    }
                }
            }
        }
        if (property != null) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(property).asSubclass(cls).newInstance();
            } catch (ClassCastException e) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(simpleName);
                sb4.append(" implementation is not an instance of ");
                sb4.append(simpleName);
                sb4.append(": ");
                sb4.append(property);
                throw new IllegalStateException(StringBuilderCache.release(sb4), e);
            } catch (ClassNotFoundException e2) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(simpleName);
                sb5.append(" implementation class not found: ");
                sb5.append(property);
                throw new IllegalStateException(StringBuilderCache.release(sb5), e2);
            } catch (IllegalAccessException e3) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(simpleName);
                sb6.append(" implementation not able to be accessed: ");
                sb6.append(property);
                throw new IllegalStateException(StringBuilderCache.release(sb6), e3);
            } catch (InstantiationException e4) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(simpleName);
                sb7.append(" implementation not able to be instantiated: ");
                sb7.append(property);
                throw new IllegalStateException(StringBuilderCache.release(sb7), e4);
            }
        }
        return null;
    }
}
