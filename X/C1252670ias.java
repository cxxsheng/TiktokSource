package X;

import android.app.Activity;
import android.os.Build;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.route_monitor.ComponentType;
import com.ss.android.ugc.route_monitor.RouteMonitorManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ias, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252670ias extends C1253270ibq {
    public static List<InterfaceC1252730iay> a;
    public static List<InterfaceC1252720iax> b;
    public static volatile C1251120iYN g;
    public static int j;
    public static boolean l;

    /* renamed from: m, reason: collision with root package name */
    public static final C1252670ias f3109m = new C1252670ias();
    public static final C1252680iat c = C1252680iat.LIZ;
    public static final Object d = new Object();
    public static final List<C1252710iaw> e = new ArrayList();
    public static final long f = PageSessionHandleDelay.DEFAULT;
    public static final LinkedHashSet<C1251120iYN> h = new LinkedHashSet<>();
    public static boolean i = true;
    public static boolean k = true;

    public static List LJIL() {
        if (a == null) {
            a = Collections.synchronizedList(new ArrayList());
            C1253790icg c1253790icg = C1253790icg.LIZIZ;
            if (c1253790icg.LIZIZ()) {
                for (Object obj : c1253790icg.LIZJ()) {
                    List listLJIL = LJIL();
                    if (listLJIL == null) {
                        Intrinsics.throwNpe();
                    }
                    if (!listLJIL.contains(obj)) {
                        listLJIL.add(obj);
                    }
                }
            }
        }
        return a;
    }

    public static List LJIJJLI() {
        if (b == null) {
            b = Collections.synchronizedList(new ArrayList());
            C1253790icg c1253790icg = C1253790icg.LIZIZ;
            if (c1253790icg.LIZIZ()) {
                Iterator<T> it = c1253790icg.LJIIJ().iterator();
                while (it.hasNext()) {
                    LJIIZILJ((InterfaceC1252720iax) it.next());
                }
                if (RouteMonitorManager.LJIIJJI.LJ().LJIILL().LIZ) {
                    LJIIZILJ(C1252690iau.LIZ);
                }
            }
        }
        return b;
    }

    @Override // X.C1253270ibq, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        int i2 = j - 1;
        j = i2;
        if (i2 == 0) {
            k = true;
        }
    }

    public static void LJIIZILJ(InterfaceC1252720iax interfaceC1252720iax) {
        List listLJIJJLI = LJIJJLI();
        if (listLJIJJLI == null) {
            Intrinsics.throwNpe();
        }
        if (!listLJIJJLI.contains(interfaceC1252720iax)) {
            List listLJIJJLI2 = LJIJJLI();
            if (listLJIJJLI2 == null) {
                Intrinsics.throwNpe();
            }
            listLJIJJLI2.add(interfaceC1252720iax);
        }
    }

    public static void LJIJI(ComponentType componentType, String str) {
        synchronized (d) {
            ArrayList arrayList = (ArrayList) e;
            if (arrayList.size() >= 200 && (!arrayList.isEmpty())) {
                arrayList.remove(0);
            }
            arrayList.add(new C1252710iaw(str, componentType, SystemClock.uptimeMillis()));
        }
    }

    public static void LJJI(ComponentType componentType, C1251120iYN c1251120iYN) {
        if (Build.VERSION.SDK_INT >= 31) {
            String str = c1251120iYN.LJII;
            if (Intrinsics.areEqual(str, "com.xiaomi.mipush.sdk.PushMessageHandler") || Intrinsics.areEqual(str, "com.xiaomi.mipush.sdk.MessageHandleService")) {
                return;
            }
        }
        if (RouteMonitorManager.LJIIJJI.LJ().LJIILL().LIZ) {
            LinkedHashSet<C1251120iYN> linkedHashSet = h;
            synchronized (linkedHashSet) {
                if (linkedHashSet.size() >= 50) {
                    linkedHashSet.remove(CollectionsKt___CollectionsKt.first(linkedHashSet));
                }
                linkedHashSet.add(c1251120iYN);
            }
        } else {
            g = c1251120iYN;
        }
        LJIJI(componentType, c1251120iYN.LJII);
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x046d A[PHI: r5
      0x046d: PHI (r5v17 java.lang.String) = (r5v15 java.lang.String), (r5v25 java.lang.String) binds: [B:79:0x0246, B:81:0x024c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0248 A[PHI: r5
      0x0248: PHI (r5v25 java.lang.String) = (r5v15 java.lang.String), (r5v26 java.lang.String) binds: [B:79:0x0246, B:74:0x0238] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C1253270ibq, android.app.Application.ActivityLifecycleCallbacks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityCreated(android.app.Activity r17, android.os.Bundle r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1158
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1252670ias.onActivityCreated(android.app.Activity, android.os.Bundle):void");
    }

    public static void LJIJ(C1148920ftX c1148920ftX, boolean z, InterfaceC1252720iax interfaceC1252720iax) {
        if (c1148920ftX != null) {
            c1148920ftX.LIZ = z;
            if (interfaceC1252720iax != null) {
                ((ConcurrentHashMap) c1148920ftX.LIZJ).put("BIZ_LAUNCH_MODE_INFO_GETTER", interfaceC1252720iax.getName());
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b4, code lost:
    
        r6 = r2.LIZJ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b6, code lost:
    
        if (r6 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00be, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6, X.C1252670ias.c) == false) goto L94;
     */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0194 A[PHI: r2
      0x0194: PHI (r2v6 X.0iav) = (r2v5 X.0iav), (r2v5 X.0iav), (r2v7 X.0iav) binds: [B:85:0x0172, B:91:0x018b, B:42:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LJIJJ(android.app.Activity r11, java.lang.String r12, java.util.List r13) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1252670ias.LJIJJ(android.app.Activity, java.lang.String, java.util.List):kotlin.Pair");
    }

    public static Pair LJJ(boolean z, List list, C1251120iYN c1251120iYN, Activity activity) {
        boolean z2;
        InterfaceC1252720iax interfaceC1252720iax;
        C1148920ftX c1148920ftXLIZ;
        boolean z3 = c1251120iYN.LIZJ;
        if (z && !z3) {
            z2 = true;
        } else {
            z2 = false;
        }
        List listLJIJJLI = LJIJJLI();
        if (listLJIJJLI == null) {
            Intrinsics.throwNpe();
        }
        Iterator it = new ArrayList(listLJIJJLI).iterator();
        C1148920ftX c1148920ftXLIZ2 = null;
        while (true) {
            if (it.hasNext()) {
                interfaceC1252720iax = (InterfaceC1252720iax) it.next();
                if (z2) {
                    c1148920ftXLIZ = interfaceC1252720iax.LIZLLL(activity, c1251120iYN, list);
                } else {
                    c1148920ftXLIZ = interfaceC1252720iax.LIZ(activity, c1251120iYN, list);
                }
                if (c1148920ftXLIZ != null) {
                    break;
                }
            } else {
                interfaceC1252720iax = c;
                if (z2) {
                    interfaceC1252720iax.getClass();
                } else {
                    c1148920ftXLIZ2 = interfaceC1252720iax.LIZ(activity, c1251120iYN, list);
                }
                c1148920ftXLIZ = c1148920ftXLIZ2;
            }
        }
        LJIJ(c1148920ftXLIZ, z3, interfaceC1252720iax);
        return TuplesKt.to(c1251120iYN, c1148920ftXLIZ);
    }
}
