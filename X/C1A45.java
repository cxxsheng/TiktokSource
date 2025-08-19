package X;

import com.GlobalProxyLancet;
import com.bytedance.ecg_engine.api.context.StrictContextStorage;
import com.bytedance.ecg_engine.api.context.ThreadLocalContextStorage;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: X.1A45, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A45 {
    public static final Logger LIZ = Logger.getLogger(C1A45.class.getName());
    public static final C1A44 LIZIZ;

    static {
        C1A44 strictContextStorage;
        List<C11JY<? super C1A44, ? extends C1A44>> list;
        AtomicReference atomicReference = new AtomicReference();
        String property = System.getProperty("io.opentelemetry.context.contextStorageProvider", "");
        if ("default".equals(property)) {
            strictContextStorage = ThreadLocalContextStorage.INSTANCE;
        } else {
            ArrayList arrayList = new ArrayList();
            Iterator it = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ServiceLoaderLancet_load(C1A47.class).iterator();
            while (true) {
                if (it.hasNext()) {
                    C1A47 c1a47 = (C1A47) it.next();
                    if (c1a47.getClass().getName().equals("io.opentelemetry.sdk.testing.context.SettableContextStorageProvider")) {
                        strictContextStorage = c1a47.get();
                        break;
                    }
                    arrayList.add(c1a47);
                } else if (arrayList.isEmpty()) {
                    strictContextStorage = ThreadLocalContextStorage.INSTANCE;
                } else if (property.isEmpty()) {
                    if (arrayList.size() == 1) {
                        strictContextStorage = ((C1A47) arrayList.get(0)).get();
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Found multiple ContextStorageProvider. Set the io.opentelemetry.context.ContextStorageProvider property to the fully qualified class name of the provider to use. Falling back to default ContextStorage. Found providers: ");
                        sb.append(arrayList);
                        atomicReference.set(new IllegalStateException(StringBuilderCache.release(sb)));
                        strictContextStorage = ThreadLocalContextStorage.INSTANCE;
                    }
                } else {
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            C1A47 c1a472 = (C1A47) it2.next();
                            if (c1a472.getClass().getName().equals(property)) {
                                strictContextStorage = c1a472.get();
                                break;
                            }
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("io.opentelemetry.context.ContextStorageProvider property set but no matching class could be found, requested: ");
                            sb2.append(property);
                            sb2.append(" but found providers: ");
                            sb2.append(arrayList);
                            atomicReference.set(new IllegalStateException(StringBuilderCache.release(sb2)));
                            strictContextStorage = ThreadLocalContextStorage.INSTANCE;
                            break;
                        }
                    }
                }
            }
        }
        if (Boolean.getBoolean("io.opentelemetry.context.enableStrictContext")) {
            strictContextStorage = new StrictContextStorage(strictContextStorage);
        }
        synchronized (C1A46.LIZIZ) {
            list = C1A46.LIZ;
        }
        Iterator it3 = ((ArrayList) list).iterator();
        while (it3.hasNext()) {
            strictContextStorage = (C1A44) ((C11JY) it3.next()).apply(strictContextStorage);
        }
        LIZIZ = strictContextStorage;
        C1A46.LIZ();
        Throwable th = (Throwable) atomicReference.get();
        if (th != null) {
            LIZ.log(Level.WARNING, "ContextStorageProvider initialized failed. Using default", th);
        }
    }
}
