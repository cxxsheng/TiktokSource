package X;

import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import androidx.startup.StartupException;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0W3w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C821370W3w {
    public static volatile C821370W3w LIZLLL;
    public static final Object LJ = new Object();
    public final Context LIZJ;
    public final Set<Class<? extends InterfaceC813740VpJ<?>>> LIZIZ = new HashSet();
    public final Map<Class<?>, Object> LIZ = new HashMap();

    public C821370W3w(Context context) {
        this.LIZJ = context.getApplicationContext();
    }

    public static C821370W3w LIZJ(Context context) {
        if (LIZLLL == null) {
            synchronized (LJ) {
                if (LIZLLL == null) {
                    LIZLLL = new C821370W3w(context);
                }
            }
        }
        return LIZLLL;
    }

    public final void LIZ(Bundle bundle) {
        String string = this.LIZJ.getString(R.string.__res_0x7f1105ef);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
                        if (InterfaceC813740VpJ.class.isAssignableFrom(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName)) {
                            ((HashSet) this.LIZIZ).add(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
                        }
                    }
                }
                Iterator it = ((HashSet) this.LIZIZ).iterator();
                while (it.hasNext()) {
                    LIZIZ((Class) it.next(), hashSet);
                }
            } catch (ClassNotFoundException e) {
                throw new StartupException(e);
            }
        }
    }

    public final <T> T LIZIZ(Class<? extends InterfaceC813740VpJ<?>> cls, Set<Class<?>> set) {
        T t2;
        if (C1272500j6r.LIZ()) {
            try {
                Trace.beginSection(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        HashSet hashSet = (HashSet) set;
        if (!hashSet.contains(cls)) {
            if (!((HashMap) this.LIZ).containsKey(cls)) {
                hashSet.add(cls);
                try {
                    InterfaceC813740VpJ<?> interfaceC813740VpJNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    List<Class<? extends InterfaceC813740VpJ<?>>> listDependencies = interfaceC813740VpJNewInstance.dependencies();
                    if (!listDependencies.isEmpty()) {
                        for (Class<? extends InterfaceC813740VpJ<?>> cls2 : listDependencies) {
                            if (!((HashMap) this.LIZ).containsKey(cls2)) {
                                LIZIZ(cls2, set);
                            }
                        }
                    }
                    t2 = (T) interfaceC813740VpJNewInstance.create(this.LIZJ);
                    hashSet.remove(cls);
                    ((HashMap) this.LIZ).put(cls, t2);
                } catch (Throwable th) {
                    throw new StartupException(th);
                }
            } else {
                t2 = (T) ((HashMap) this.LIZ).get(cls);
            }
            return t2;
        }
        throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
    }
}
