package X;

import android.webkit.WebResourceResponse;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.0poU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1530190poU implements InterfaceC1530200poV {
    public static volatile C1530190poU LIZIZ;
    public final Set<InterfaceC1530200poV> LIZ = new LinkedHashSet();

    public static C1530190poU LIZIZ() {
        if (LIZIZ == null) {
            synchronized (C1530190poU.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C1530190poU();
                }
            }
        }
        return LIZIZ;
    }

    public final void LIZ(C1555350qT4 c1555350qT4) {
        synchronized (this) {
            this.LIZ.add(c1555350qT4);
        }
    }

    @Override // X.InterfaceC1530200poV
    public final WebResourceResponse intercept(String str) {
        HashSet hashSet = new HashSet();
        synchronized (this) {
            hashSet.addAll(this.LIZ);
        }
        WebResourceResponse webResourceResponseIntercept = null;
        if (hashSet.isEmpty()) {
            return null;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext() && (webResourceResponseIntercept = ((InterfaceC1530200poV) it.next()).intercept(str)) == null) {
        }
        return webResourceResponseIntercept;
    }
}
