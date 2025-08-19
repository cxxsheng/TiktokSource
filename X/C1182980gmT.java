package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.helper.SearchRequestMonitorHelper;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gmT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1182980gmT {
    public static long LIZIZ;
    public static int LIZLLL;
    public static boolean LJ;
    public static final TransmitHandler LJFF;
    public static final long LJI;
    public static final C1182980gmT LIZ = new C1182980gmT();
    public static final C1183000gmV LIZJ = new C1183000gmV();

    public static void LJIIJ() {
        LJ = true;
    }

    public static long LIZJ() {
        return LJI;
    }

    public static C1183000gmV LIZLLL() {
        return LIZJ;
    }

    public static int LJ() {
        return LIZLLL;
    }

    public static TransmitHandler LJFF() {
        return LJFF;
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchResultShowEventTracker_<clinit>_mainHandler");
        LJFF = transmitHandler;
        LJI = C997103oM.LIZ.LJIIIIZZ;
    }

    public static void LJII(C1183050gma sceneKey) {
        Intrinsics.checkNotNullParameter(sceneKey, "sceneKey");
        LIZJ.LIZJ(sceneKey);
    }

    public static SearchResultShowEvent LJIIIZ(C1183050gma c1183050gma) {
        if (c1183050gma != null) {
            SearchResultShowEvent searchResultShowEventLIZ = LIZJ.LIZ(c1183050gma);
            if (searchResultShowEventLIZ == null) {
                return C1178380gf3.LIZIZ;
            }
            return searchResultShowEventLIZ;
        }
        return C1178380gf3.LIZIZ;
    }

    public static void LIZ(C1183050gma sceneKey) {
        Intrinsics.checkNotNullParameter(sceneKey, "sceneKey");
        SearchResultShowEvent searchResultShowEventLJIIIZ = LJIIIZ(sceneKey);
        searchResultShowEventLJIIIZ.LJIILIIL("cancelWhenPageDestroy");
        searchResultShowEventLJIIIZ.LJI();
    }

    @Deprecated(message = "just for intermediate")
    public static SearchResultShowEvent LJIIIIZZ(SearchResultParam searchResultParam) {
        if (searchResultParam != null) {
            return LJIIIZ(new C1183050gma(searchResultParam.fragmentCode));
        }
        return C1178380gf3.LIZIZ;
    }

    public static void LIZIZ(C1183050gma c1183050gma) {
        final SearchResultShowEvent searchResultShowEventLIZ;
        if (c1183050gma != null && (searchResultShowEventLIZ = LIZJ.LIZ(c1183050gma)) != null && searchResultShowEventLIZ.LIZIZ != 0 && searchResultShowEventLIZ.LJJLIIIJJI != -1) {
            Lazy<SearchRequestMonitorHelper> lazy = SearchRequestMonitorHelper.LIZIZ;
            SearchRequestMonitorHelper searchRequestMonitorHelperLIZ = C1183060gmb.LIZ();
            if (searchRequestMonitorHelperLIZ != null) {
                searchRequestMonitorHelperLIZ.LIZ(searchResultShowEventLIZ);
            }
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                SearchResultShowEvent.LJJIII(searchResultShowEventLIZ);
            } else {
                LJFF.post(new Runnable() { // from class: X.0gmd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SearchResultShowEvent.LJJIII(searchResultShowEventLIZ);
                    }
                });
            }
        }
    }

    public static C1167510gNW LJI(InterfaceC1167540gNZ interfaceC1167540gNZ) {
        BaseHttpRequestInfo requestInfo;
        if (SearchTool.LJIIIZ()) {
            if (interfaceC1167540gNZ == null || (requestInfo = interfaceC1167540gNZ.getRequestInfo()) == null) {
                return null;
            }
            return (C1167510gNW) GsonProtectorUtils.fromJson(InterfaceC1167540gNZ.LLZIL, requestInfo.requestLog, C1167510gNW.class);
        }
        if (interfaceC1167540gNZ == null) {
            return null;
        }
        return interfaceC1167540gNZ.getRequestLog();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0049 A[PHI: r1
      0x0049: PHI (r1v1 com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent) = 
      (r1v0 com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent)
      (r1v3 com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent)
     binds: [B:10:0x003a, B:12:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent LJIILIIL(X.C1183050gma r7) {
        /*
            r6 = this;
            java.lang.String r0 = "sceneKey"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0gmV r4 = X.C1182980gmT.LIZJ
            r4.getClass()
            X.0gma r5 = X.C1178380gf3.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r5)
            if (r0 != 0) goto L36
            java.util.Map<X.0gma, com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent> r0 = r4.LIZIZ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r3 = r0.get(r7)
            com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent r3 = (com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent) r3
            if (r3 == 0) goto L36
            r3.LJIJ()
            java.lang.String r0 = "canceled by new request."
            r3.LJIILIIL(r0)
            com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent r0 = X.C1178380gf3.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L36
            long r1 = java.lang.System.currentTimeMillis()
            r0 = 0
            r3.LJJII(r1, r0)
        L36:
            com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent r1 = r4.LIZ(r7)
            if (r1 != 0) goto L49
            r3 = 6
            r2 = 0
            r0 = 0
            r6.getClass()
            com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent r1 = LJIIJJI(r3, r7, r2, r0)
            if (r1 == 0) goto L56
        L49:
            com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent r0 = r4.LIZ
            if (r0 == 0) goto L56
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r5)
            if (r0 != 0) goto L56
            r4.LIZIZ(r7, r1)
        L56:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1182980gmT.LJIILIIL(X.0gma):com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent");
    }

    public static SearchResultShowEvent LJIIJJI(int i, C1183050gma c1183050gma, Long l, long j) {
        long jCurrentTimeMillis;
        C1183050gma c1183050gma2;
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        long j2 = jCurrentTimeMillis - LIZIZ;
        LIZIZ = jCurrentTimeMillis;
        if (j2 < 1000) {
            return null;
        }
        C0Z71.LIZIZ("SearchResultShowEventTrackerNew");
        if (c1183050gma == null) {
            c1183050gma2 = C1178380gf3.LIZ;
        } else {
            c1183050gma2 = c1183050gma;
        }
        SearchResultShowEvent searchResultShowEvent = new SearchResultShowEvent(c1183050gma2);
        searchResultShowEvent.LIZLLL = j;
        searchResultShowEvent.LIZIZ = jCurrentTimeMillis;
        searchResultShowEvent.LJI = 0L;
        searchResultShowEvent.LJJJLL = i;
        C1183000gmV c1183000gmV = LIZJ;
        if (c1183050gma == null) {
            c1183050gma = C1178380gf3.LIZ;
        }
        c1183000gmV.LIZIZ(c1183050gma, searchResultShowEvent);
        searchResultShowEvent.LJLLILLLL = NetworkStateManager.getInstance().getNetworkType();
        searchResultShowEvent.LJLLJ = C120C.LIZ.LIZIZ();
        NetworkUtils.NetworkType networkType = searchResultShowEvent.LJLLILLLL;
        NetworkUtils.NetworkType networkType2 = NetworkUtils.NetworkType.NONE;
        if (networkType == networkType2 || networkType == networkType2) {
            searchResultShowEvent.LJJLIIIJJI = 1;
            searchResultShowEvent.LJJLIIIJL = 1;
            searchResultShowEvent.LJJLIIIJJIZ = "NO_NETWORK";
        }
        return searchResultShowEvent;
    }
}
