package X;

import android.util.LruCache;
import com.bytedance.android.ad.poketto.PokettoConfigProvider;
import com.bytedance.android.ad.poketto.util.LogExtra;
import com.bytedance.news.common.service.manager.ServiceManager;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1GMu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2335331GMu implements InterfaceC2335381GMz {
    public final Set<C2335181GMf> LIZ = new LinkedHashSet();
    public final Set<C2335181GMf> LIZIZ = new LinkedHashSet();
    public final C1GN1 LIZJ = new LruCache<C2335181GMf, InterfaceC2335271GMo>() { // from class: X.1GN1
        {
            super(60);
        }

        @Override // android.util.LruCache
        public final void entryRemoved(boolean z, C2335181GMf c2335181GMf, InterfaceC2335271GMo interfaceC2335271GMo, InterfaceC2335271GMo interfaceC2335271GMo2) {
            if (c2335181GMf != null && interfaceC2335271GMo2 == null) {
                this.LIZ.LIZ.remove(c2335181GMf);
                this.LIZ.LIZIZ.add(c2335181GMf);
            }
        }
    };

    @Override // X.InterfaceC2335381GMz
    public final <V extends InterfaceC2335271GMo> C2335251GMm<V> LIZ(long j, String str) {
        C2335181GMf c2335181GMf;
        char c;
        C2335181GMf next;
        C2335181GMf.LJ.getClass();
        if (j <= 0) {
            c2335181GMf = C2335181GMf.LIZLLL;
        } else {
            LogExtra.LIZLLL.getClass();
            c2335181GMf = new C2335181GMf(j, LogExtra.LIZIZ(str), LogExtra.LIZ(str));
        }
        if (c2335181GMf.LIZ == 0) {
            c = 0;
        } else if (c2335181GMf.LIZIZ != -1 && !Intrinsics.areEqual(c2335181GMf.LIZJ, "")) {
            c = 65535;
        } else {
            c = 1;
        }
        if (c == 65535) {
            if (Intrinsics.areEqual(c2335181GMf, C2335181GMf.LIZLLL)) {
                C2335251GMm<V> c2335251GMm = C2335251GMm.LIZLLL;
                if (c2335251GMm != null) {
                    return c2335251GMm;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.ad.poketto.cache.CacheItem<V>");
            }
            InterfaceC2335271GMo interfaceC2335271GMo = get(c2335181GMf);
            if (!(interfaceC2335271GMo instanceof InterfaceC2335271GMo)) {
                interfaceC2335271GMo = null;
            }
            InterfaceC2335271GMo interfaceC2335271GMo2 = interfaceC2335271GMo;
            if (interfaceC2335271GMo2 != null) {
                return new C2335251GMm<>(c2335181GMf, interfaceC2335271GMo2, 0);
            }
            if (c2335181GMf.LIZ()) {
                if (!c2335181GMf.LIZ()) {
                    next = c2335181GMf;
                } else {
                    Iterator<C2335181GMf> it = this.LIZ.iterator();
                    while (it.hasNext()) {
                        next = it.next();
                        C2335181GMf c2335181GMf2 = next;
                        c2335181GMf2.getClass();
                        if (Intrinsics.areEqual(c2335181GMf2, c2335181GMf) || c2335181GMf2.LIZ == c2335181GMf.LIZ) {
                            if (next == null) {
                                C2335181GMf.LJ.getClass();
                                next = C2335181GMf.LIZLLL;
                            }
                        }
                    }
                    C2335181GMf.LJ.getClass();
                    next = C2335181GMf.LIZLLL;
                }
                InterfaceC2335271GMo interfaceC2335271GMo3 = get(next);
                if (!(interfaceC2335271GMo3 instanceof InterfaceC2335271GMo)) {
                    interfaceC2335271GMo3 = null;
                }
                InterfaceC2335271GMo interfaceC2335271GMo4 = interfaceC2335271GMo3;
                if (interfaceC2335271GMo4 != null) {
                    return new C2335251GMm<>(c2335181GMf, interfaceC2335271GMo4, 0);
                }
            }
            if (this.LIZIZ.contains(c2335181GMf)) {
                return new C2335251GMm<>(c2335181GMf, null, 2);
            }
            return new C2335251GMm<>(c2335181GMf, null, 1);
        }
        ((PokettoConfigProvider) ServiceManager.getService(PokettoConfigProvider.class)).provideCommonParams();
        int i = C1GN0.LIZ;
        new JSONObject();
        throw null;
    }
}
