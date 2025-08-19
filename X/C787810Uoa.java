package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Uoa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C787810Uoa {
    public static final HashMap<ConvertPageType, List<WeakReference<InterfaceC787820Uob>>> LIZ = new HashMap<>();
    public static final ConcurrentHashMap<Integer, Long> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Integer, Long> LIZJ = new ConcurrentHashMap<>();

    @JvmStatic
    public static final synchronized void LIZIZ(int i) {
        LIZIZ.put(Integer.valueOf(i), Long.valueOf(System.currentTimeMillis()));
    }

    @JvmStatic
    public static final synchronized void LIZ(int i) {
        long jLongValue;
        ConcurrentHashMap<Integer, Long> concurrentHashMap = LIZJ;
        Long l = concurrentHashMap.get(Integer.valueOf(i));
        if (l != null) {
            long jLongValue2 = l.longValue();
            Long l2 = LIZIZ.get(Integer.valueOf(i));
            if (l2 != null) {
                jLongValue = l2.longValue();
            } else {
                jLongValue = 0;
            }
            concurrentHashMap.put(Integer.valueOf(i), Long.valueOf(jLongValue2 + (System.currentTimeMillis() - jLongValue)));
        }
    }

    @JvmStatic
    public static final synchronized void LJII(InterfaceC787820Uob interfaceC787820Uob) {
        if (interfaceC787820Uob == null) {
            return;
        }
        for (Map.Entry<ConvertPageType, List<WeakReference<InterfaceC787820Uob>>> entry : LIZ.entrySet()) {
            HashMap<ConvertPageType, List<WeakReference<InterfaceC787820Uob>>> map = LIZ;
            ConvertPageType key = entry.getKey();
            List<WeakReference<InterfaceC787820Uob>> value = entry.getValue();
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (Object obj : value) {
                if (z) {
                    arrayList.add(obj);
                } else if (!Intrinsics.areEqual(((WeakReference) obj).get(), interfaceC787820Uob)) {
                    arrayList.add(obj);
                    z = true;
                }
            }
            map.put(key, CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
        }
    }

    @JvmStatic
    public static final synchronized void LIZJ(int i, ConvertPageType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        LIZLLL(i, type, null);
    }

    @JvmStatic
    public static final synchronized void LJ(int i, ConvertPageType type) {
        Unit unit;
        Intrinsics.checkNotNullParameter(type, "type");
        Long l = LIZJ.get(Integer.valueOf(i));
        if (l != null) {
            long jLongValue = l.longValue();
            List<WeakReference<InterfaceC787820Uob>> list = LIZ.get(type);
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    try {
                        InterfaceC787820Uob interfaceC787820Uob = (InterfaceC787820Uob) ((WeakReference) it.next()).get();
                        if (interfaceC787820Uob != null) {
                            interfaceC787820Uob.Gg(i, jLongValue, type);
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.ba.con53", "olea1con1pag", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                LIZJ.remove(Integer.valueOf(i));
                return;
            }
            LIZJ.remove(Integer.valueOf(i));
            return;
        }
    }

    @JvmStatic
    public static final synchronized void LJFF(InterfaceC787820Uob interfaceC787820Uob, List<? extends ConvertPageType> convertTypes) {
        Intrinsics.checkNotNullParameter(convertTypes, "convertTypes");
        if (interfaceC787820Uob == null) {
            return;
        }
        for (ConvertPageType convertPageType : convertTypes) {
            HashMap<ConvertPageType, List<WeakReference<InterfaceC787820Uob>>> map = LIZ;
            if (map.get(convertPageType) == null) {
                map.put(convertPageType, new ArrayList());
            }
            List<WeakReference<InterfaceC787820Uob>> list = map.get(convertPageType);
            boolean z = false;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((WeakReference) it.next()).get(), interfaceC787820Uob)) {
                        z = true;
                    }
                }
                if (!z) {
                }
            }
            List<WeakReference<InterfaceC787820Uob>> list2 = LIZ.get(convertPageType);
            if (list2 != null) {
                list2.add(new WeakReference<>(interfaceC787820Uob));
            }
        }
    }

    @JvmStatic
    public static final synchronized void LIZLLL(int i, ConvertPageType type, JSONObject jSONObject) {
        Unit unit;
        Intrinsics.checkNotNullParameter(type, "type");
        LIZJ.put(Integer.valueOf(i), 0L);
        List<WeakReference<InterfaceC787820Uob>> list = LIZ.get(type);
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                try {
                    InterfaceC787820Uob interfaceC787820Uob = (InterfaceC787820Uob) ((WeakReference) it.next()).get();
                    if (interfaceC787820Uob != null) {
                        interfaceC787820Uob.S1(i, type);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.ba.con53", "oencon1pag", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }
}
