package X;

import com.ss.android.ugc.aweme.juggle.cache.BaseFeatureCacheService;
import com.ss.android.ugc.aweme.juggle.cache.BaseResultCacheService;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1F1h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304261F1h {
    public static final ReentrantLock LIZ = new ReentrantLock();
    public static final HashMap<Integer, InterfaceC2304241F1f<?>> LIZIZ = new HashMap<>();
    public static final HashMap<Integer, InterfaceC2304251F1g<?>> LIZJ = new HashMap<>();

    static {
        LIZLLL(new BaseFeatureCacheService<C1FIR>() { // from class: X.1F1p
            @Override // X.InterfaceC2304241F1f
            public final int LIZ() {
                return 15;
            }

            @Override // X.InterfaceC2304241F1f
            public final int getType() {
                return 2;
            }
        });
        LIZLLL(new BaseFeatureCacheService<JSONObject>() { // from class: X.1F1n
            @Override // X.InterfaceC2304241F1f
            public final int LIZ() {
                return 15;
            }

            @Override // X.InterfaceC2304241F1f
            public final int getType() {
                return 1;
            }
        });
        LIZLLL(new BaseFeatureCacheService<JSONObject>() { // from class: X.1F1m
            @Override // X.InterfaceC2304241F1f
            public final int LIZ() {
                return 15;
            }

            @Override // X.InterfaceC2304241F1f
            public final int getType() {
                return 3;
            }
        });
        LJ(new BaseResultCacheService<InterfaceC20278614Gf>() { // from class: X.1F1o
            @Override // X.InterfaceC2304251F1g
            public final int LIZ() {
                return 30;
            }

            @Override // X.InterfaceC2304251F1g
            public final int getType() {
                return 5;
            }
        });
        LJ(new BaseResultCacheService<Integer>() { // from class: X.1F1l
            @Override // X.InterfaceC2304251F1g
            public final int LIZ() {
                return 30;
            }

            @Override // X.InterfaceC2304251F1g
            public final int getType() {
                return 6;
            }
        });
        LJ(new BaseResultCacheService<Set<? extends C1FN8>>() { // from class: X.1F1i
            @Override // X.InterfaceC2304251F1g
            public final int LIZ() {
                return 15;
            }

            @Override // X.InterfaceC2304251F1g
            public final int getType() {
                return 4;
            }
        });
    }

    public static void LIZLLL(BaseFeatureCacheService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        LIZIZ.put(Integer.valueOf(service.getType()), service);
    }

    public static void LJ(BaseResultCacheService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        LIZJ.put(Integer.valueOf(service.getType()), service);
    }

    public static Object LIZIZ(int i, String key) {
        Object objLIZJ;
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC2304251F1g<?> interfaceC2304251F1g = LIZJ.get(Integer.valueOf(i));
        if (interfaceC2304251F1g == null || (objLIZJ = interfaceC2304251F1g.LIZJ(key)) == null) {
            return null;
        }
        return objLIZJ;
    }

    public static void LIZJ(final int i, Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        HashMap<Integer, InterfaceC2304251F1g<?>> map = LIZJ;
        InterfaceC2304251F1g<?> interfaceC2304251F1g = map.get(Integer.valueOf(i));
        if (interfaceC2304251F1g == null) {
            try {
                ReentrantLock reentrantLock = LIZ;
                reentrantLock.lock();
                interfaceC2304251F1g = map.get(Integer.valueOf(i));
                if (interfaceC2304251F1g == null) {
                    interfaceC2304251F1g = new BaseResultCacheService<Object>() { // from class: X.1F1k
                        @Override // X.InterfaceC2304251F1g
                        public final int LIZ() {
                            return 5;
                        }

                        @Override // X.InterfaceC2304251F1g
                        public final int getType() {
                            return i;
                        }
                    };
                    map.put(Integer.valueOf(i), interfaceC2304251F1g);
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                LIZ.unlock();
                throw th;
            }
        }
        interfaceC2304251F1g.LIZIZ(obj, key);
    }

    public static Object LIZ(final int i, String key, List source, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(source, "source");
        if (!z) {
            return C411900Fyj.LIZ(i, source);
        }
        HashMap<Integer, InterfaceC2304241F1f<?>> map = LIZIZ;
        InterfaceC2304241F1f<?> interfaceC2304241F1f = map.get(Integer.valueOf(i));
        if (interfaceC2304241F1f == null) {
            try {
                ReentrantLock reentrantLock = LIZ;
                reentrantLock.lock();
                interfaceC2304241F1f = map.get(Integer.valueOf(i));
                if (interfaceC2304241F1f == null) {
                    interfaceC2304241F1f = new BaseFeatureCacheService<Object>() { // from class: X.1F1j
                        @Override // X.InterfaceC2304241F1f
                        public final int LIZ() {
                            return 5;
                        }

                        @Override // X.InterfaceC2304241F1f
                        public final int getType() {
                            return i;
                        }
                    };
                    map.put(Integer.valueOf(i), interfaceC2304241F1f);
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                LIZ.unlock();
                throw th;
            }
        }
        Object objLIZIZ = interfaceC2304241F1f.LIZIZ(key, source);
        if (objLIZIZ == null) {
            return null;
        }
        return objLIZIZ;
    }
}
