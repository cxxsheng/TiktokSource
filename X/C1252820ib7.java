package X;

import android.app.Activity;
import android.content.pm.ActivityInfo;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.RouteMonitorManager;
import com.ss.android.ugc.route_monitor.api.RouteResult;
import com.ss.android.ugc.route_monitor.impl.PresetStageEnum;
import com.ss.android.ugc.route_monitor.utils.Logger;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ib7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252820ib7 extends AbstractC1253030ibS {
    public volatile boolean LIZ;
    public long LIZIZ;
    public long LIZJ;
    public String LIZLLL;
    public long LJ;
    public String LJFF;
    public RouteResult LJI;
    public final LinkedList<InterfaceC784310Uiw> LJII;
    public int LJIIIIZZ;
    public String LJIIIZ;
    public volatile boolean LJIIJ;
    public long LJIIJJI;
    public final List<String> LJIIL;
    public final List<C1251840iZX> LJIILIIL;
    public volatile boolean LJIILJJIL;
    public long LJIILL;
    public long LJIILLIIL;
    public final Map<String, Boolean> LJIIZILJ;
    public final Map<String, Boolean> LJIJ;
    public final HashMap<String, Object> LJIJI;
    public boolean LJIJJ;
    public final C1252830ib8 LJIJJLI;
    public final Map<String, Object> LJIL;
    public final C1251250iYa<InterfaceC1253050ibU> LJJ;
    public final String LJJI;
    public C1251120iYN LJJIFFI;
    public volatile AbstractC1253150ibe LJJII;

    @Override // X.AbstractC1253030ibS
    public final long LIZLLL() {
        return this.LJ;
    }

    @Override // X.AbstractC1253030ibS
    public final String LJ() {
        return this.LJFF;
    }

    @Override // X.AbstractC1253030ibS
    public final List<InterfaceC784310Uiw> LIZJ() {
        return CollectionsKt___CollectionsKt.toList(this.LJII);
    }

    @Override // X.AbstractC1253030ibS
    public final void LJFF() throws JSONException {
        this.LJIILL = SystemClock.uptimeMillis();
        LJIL(RouteResult.SUCCEED);
        C1250900iY1.LIZ().LJJI(this);
        LJIJJ(false);
    }

    public final String LJIILIIL() {
        String strRelease;
        synchronized (this.LJII) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stage_");
            sb.append(this.LJII.size());
            strRelease = StringBuilderCache.release(sb);
        }
        return strRelease;
    }

    public final List<C1251840iZX> LJIIJJI() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        for (C1251840iZX c1251840iZX : this.LJIILIIL) {
            if (!linkedHashSet.contains(Integer.valueOf(c1251840iZX.LIZ))) {
                linkedHashSet.add(Integer.valueOf(c1251840iZX.LIZ));
                arrayList.add(c1251840iZX);
            }
        }
        return arrayList;
    }

    public final void LJIJJLI() throws JSONException {
        this.LJIILLIIL = SystemClock.uptimeMillis();
        C1250900iY1.LIZ().LJJI(this);
        C1252910ibG c1252910ibG = C1252910ibG.LJ;
        JSONObject jSONObjectLJIIL = LJIIL();
        long j = this.LJIILL;
        jSONObjectLJIIL.put("stay_time", Math.max(this.LJIILLIIL, j) - j);
        c1252910ibG.LJII("route_monitor_page_stay_time", jSONObjectLJIIL);
        C1252660iar.LIZ(this);
    }

    public final void LJJI() {
        if (RouteMonitorManager.LJIIJJI.LJ().LJIILL().LJIIJ) {
            LJII(new C1253070ibW(LJIILIIL(), "", PresetStageEnum.DEFAULT_TIMEOUT_END));
        }
        LJJ();
        LJIJJ(true);
    }

    public final void LJJIFFI() throws JSONException {
        if (!this.LIZ) {
            return;
        }
        C1252910ibG c1252910ibG = C1252910ibG.LJ;
        String str = this.LJJI;
        JSONObject jSONObjectLJIIL = LJIIL();
        c1252910ibG.getClass();
        if (!TextUtils.isEmpty(str)) {
            c1252910ibG.LIZLLL.execute(new RunnableC1253000ibP(c1252910ibG, str, jSONObjectLJIIL, new Throwable()));
        }
    }

    public final void LJIIJ() {
        AbstractC1253150ibe abstractC1253150ibe = this.LJJII;
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deeplinkEnd() called, routeMonitorModeData = ");
        sb.append(abstractC1253150ibe);
        logger.i("SingleRouteStack", StringBuilderCache.release(sb));
        if (abstractC1253150ibe instanceof C1253110iba) {
            LJII(new C1253070ibW(LJIILIIL(), "", PresetStageEnum.DEEPLINK_END));
            this.LJIIJ = true;
            if (((ConcurrentHashMap) this.LJIJ).get(this.LJJI) == null) {
                ((ConcurrentHashMap) this.LJIJ).put(this.LJJI, Boolean.valueOf(C1250900iY1.LIZ().LJIJJLI(this)));
            }
            LJJIII();
        }
    }

    public final String LJIILJJIL() {
        AbstractC1253150ibe abstractC1253150ibe = this.LJJII;
        if (abstractC1253150ibe instanceof C1253110iba) {
            List<String> deeplinkPendingStartActivityList = this.LJIIL;
            Intrinsics.checkExpressionValueIsNotNull(deeplinkPendingStartActivityList, "deeplinkPendingStartActivityList");
            if (!(!deeplinkPendingStartActivityList.isEmpty())) {
                return null;
            }
            List<String> deeplinkPendingStartActivityList2 = this.LJIIL;
            Intrinsics.checkExpressionValueIsNotNull(deeplinkPendingStartActivityList2, "deeplinkPendingStartActivityList");
            return (String) CollectionsKt___CollectionsKt.last((List) deeplinkPendingStartActivityList2);
        }
        if (abstractC1253150ibe instanceof C1252890ibE) {
            return ((C1252890ibE) abstractC1253150ibe).LIZIZ;
        }
        if (abstractC1253150ibe instanceof C1252880ibD) {
            List<C1251840iZX> listLJIIJJI = LJIIJJI();
            int i = ((C1252880ibD) abstractC1253150ibe).LIZIZ;
            if (i <= 0) {
                return null;
            }
            ArrayList arrayList = (ArrayList) listLJIIJJI;
            if (arrayList.size() < i) {
                return null;
            }
            return ((C1251840iZX) arrayList.get(i - 1)).LIZIZ;
        }
        if (!(abstractC1253150ibe instanceof C1252870ibC)) {
            return null;
        }
        List<C1251840iZX> listLJIIJJI2 = LJIIJJI();
        if (!(!listLJIIJJI2.isEmpty()) || ((ArrayList) listLJIIJJI2).size() < ((C1252870ibC) abstractC1253150ibe).LIZIZ) {
            return null;
        }
        return ((C1251840iZX) CollectionsKt___CollectionsKt.last((List) listLJIIJJI2)).LIZIZ;
    }

    public final boolean LJIILLIIL() {
        AbstractC1253150ibe abstractC1253150ibe = this.LJJII;
        if (abstractC1253150ibe instanceof C1253110iba) {
            if (this.LJIIJ) {
                List<String> list = this.LJIIL;
                if (!list.isEmpty() && list.size() <= this.LJIILIIL.size()) {
                    String str = (String) CollectionsKt___CollectionsKt.lastOrNull((List) list);
                    Iterator<C1251840iZX> it = this.LJIILIIL.iterator();
                    while (it.hasNext()) {
                        if (C1250900iY1.LIZ().LIZ(it.next().LIZIZ, str)) {
                            return true;
                        }
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        if (abstractC1253150ibe instanceof C1252890ibE) {
            List<C1251840iZX> list2 = this.LJIILIIL;
            String str2 = ((C1252890ibE) abstractC1253150ibe).LIZIZ;
            int size = list2.size();
            for (int i = 0; i < size; i++) {
                if (C1250900iY1.LIZ().LIZ(list2.get((size - 1) - i).LIZIZ, str2)) {
                    return true;
                }
            }
            return false;
        }
        if (abstractC1253150ibe instanceof C1252880ibD) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<C1251840iZX> it2 = this.LJIILIIL.iterator();
            while (it2.hasNext()) {
                linkedHashSet.add(Integer.valueOf(it2.next().LIZ));
            }
            if (linkedHashSet.size() >= ((C1252880ibD) abstractC1253150ibe).LIZIZ) {
                return true;
            }
            return false;
        }
        if (!(abstractC1253150ibe instanceof C1252870ibC)) {
            return false;
        }
        List<C1251840iZX> list3 = this.LJIILIIL;
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator<C1251840iZX> it3 = list3.iterator();
        while (it3.hasNext()) {
            linkedHashSet2.add(Integer.valueOf(it3.next().LIZ));
        }
        if (linkedHashSet2.size() >= ((C1252870ibC) abstractC1253150ibe).LIZIZ) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ() {
        /*
            r11 = this;
            com.ss.android.ugc.route_monitor.RouteMonitorManager r0 = com.ss.android.ugc.route_monitor.RouteMonitorManager.LJIIJJI
            X.0ib1 r0 = r0.LJ()
            X.0ibx r0 = r0.LJIILL()
            boolean r0 = r0.LJIIJ
            if (r0 == 0) goto L33
            java.lang.String r10 = r11.LJIILJJIL()
            boolean r9 = r11.LJIILLIIL()
            boolean r8 = r11.LJIJ(r10)
            boolean r7 = r11.LJIILL(r10)
            X.0ib8 r6 = r11.LJIJJLI
            monitor-enter(r6)
            boolean r0 = r6.LIZLLL     // Catch: java.lang.Throwable -> L30
            r1 = 1
            if (r0 != 0) goto L36
            long r4 = r6.LJFF     // Catch: java.lang.Throwable -> L30
            r2 = 0
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 != 0) goto L36
            r0 = 1
            goto L37
        L30:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        L33:
            com.ss.android.ugc.route_monitor.api.RouteResult r4 = com.ss.android.ugc.route_monitor.api.RouteResult.FAIL_TIMEOUT
            goto L3c
        L36:
            r0 = 0
        L37:
            monitor-exit(r6)
            if (r0 == 0) goto L57
            com.ss.android.ugc.route_monitor.api.RouteResult r4 = com.ss.android.ugc.route_monitor.api.RouteResult.FAIL_TIMEOUT_BY_USER_ALWAYS_BACKGROUND
        L3c:
            com.ss.android.ugc.route_monitor.utils.Logger r3 = com.ss.android.ugc.route_monitor.utils.Logger.LIZJ
            java.lang.String r2 = "SingleRouteStack"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "timeout result "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.i(r2, r0)
            r11.LJIL(r4)
            return
        L57:
            boolean r0 = r11.LJIJJ
            if (r0 == 0) goto L5e
            com.ss.android.ugc.route_monitor.api.RouteResult r4 = com.ss.android.ugc.route_monitor.api.RouteResult.FAIL_TIMEOUT_BY_SESSION_INTERRUPTION
            goto L3c
        L5e:
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            if (r0 == 0) goto L6f
            X.0ib8 r0 = r11.LJIJJLI
            int r0 = r0.LJFF()
            if (r0 <= r1) goto L6f
            com.ss.android.ugc.route_monitor.api.RouteResult r4 = com.ss.android.ugc.route_monitor.api.RouteResult.FAIL_TIMEOUT_BY_UNKNOWN_UNDERTAKE_PAGE
            goto L3c
        L6f:
            X.0ibe r0 = r11.LJJII
            boolean r0 = r0 instanceof X.C1253110iba
            if (r0 == 0) goto L84
            boolean r0 = r11.LJIIJ
            if (r0 != 0) goto L84
            X.0ib8 r0 = r11.LJIJJLI
            int r0 = r0.LJFF()
            if (r0 <= r1) goto L84
            com.ss.android.ugc.route_monitor.api.RouteResult r4 = com.ss.android.ugc.route_monitor.api.RouteResult.FAIL_TIMEOUT_BY_NOT_CALL_DEEPLINK_END
            goto L3c
        L84:
            if (r9 == 0) goto L98
            if (r8 == 0) goto L8d
            if (r7 == 0) goto La3
            com.ss.android.ugc.route_monitor.api.RouteResult r4 = com.ss.android.ugc.route_monitor.api.RouteResult.FAIL_TIMEOUT_BY_UNMET_BUSINESS_CONDITION
            goto L3c
        L8d:
            X.0ib8 r0 = r11.LJIJJLI
            int r0 = r0.LJFF()
            if (r0 <= r1) goto La3
            com.ss.android.ugc.route_monitor.api.RouteResult r4 = com.ss.android.ugc.route_monitor.api.RouteResult.FAIL_TIMEOUT_BY_MISS_UNDERTAKE_PAGE_VIEW_SHOW
            goto L3c
        L98:
            X.0ib8 r0 = r11.LJIJJLI
            int r0 = r0.LJFF()
            if (r0 <= r1) goto La3
            com.ss.android.ugc.route_monitor.api.RouteResult r4 = com.ss.android.ugc.route_monitor.api.RouteResult.FAIL_TIMEOUT_BY_NOT_REACHED_UNDERTAKE_PAGE
            goto L3c
        La3:
            X.0ib8 r0 = r11.LJIJJLI
            boolean r0 = r0.LJII()
            if (r0 == 0) goto Lae
            com.ss.android.ugc.route_monitor.api.RouteResult r4 = com.ss.android.ugc.route_monitor.api.RouteResult.FAIL_TIMEOUT_BY_USER_ENTER_BACKGROUND
            goto L3c
        Lae:
            com.ss.android.ugc.route_monitor.api.RouteResult r4 = com.ss.android.ugc.route_monitor.api.RouteResult.FAIL_TIMEOUT
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1252820ib7.LJJ():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIII() {
        /*
            r7 = this;
            boolean r1 = r7.LJIILLIIL()
            com.ss.android.ugc.route_monitor.utils.Logger r6 = com.ss.android.ugc.route_monitor.utils.Logger.LIZJ
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "canReportSucceedEnd() called, session="
            r2.append(r0)
            java.lang.String r0 = r7.LJJI
            r2.append(r0)
            java.lang.String r0 = " ,\nisStopRecordActivity="
            r2.append(r0)
            boolean r0 = r7.LJIIJ
            r2.append(r0)
            java.lang.String r0 = ",\npendingStartActivityList="
            r2.append(r0)
            java.util.List<java.lang.String> r0 = r7.LJIIL
            r2.append(r0)
            java.lang.String r0 = ",\nstartedActivityList="
            r2.append(r0)
            java.util.List<X.0iZX> r0 = r7.LJIILIIL
            r2.append(r0)
            java.lang.String r0 = ",\nmonitorModeData="
            r2.append(r0)
            X.0ibe r0 = r7.LJJII
            r2.append(r0)
            java.lang.String r0 = ",\nisReachUndertakePage="
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r5 = "SingleRouteStack"
            r6.i(r5, r0)
            if (r1 == 0) goto La1
            long r3 = r7.LJIIJJI
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L5d
            long r0 = android.os.SystemClock.uptimeMillis()
            r7.LJIIJJI = r0
        L5d:
            java.lang.String r2 = r7.LJIILJJIL()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "canReportSucceedEnd called, got undertakePageName="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6.i(r5, r0)
            if (r2 == 0) goto La1
            boolean r0 = r7.LJIILL(r2)
            if (r0 != 0) goto La1
            boolean r2 = r7.LJIJ(r2)
        L80:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "tryHandleViewShow() called, canRecordSucceedEnd = "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6.i(r5, r0)
            if (r2 == 0) goto La0
            long r3 = r7.LJ
            long r1 = r7.LIZIZ
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto La3
            r7.LJJI()
        La0:
            return
        La1:
            r2 = 0
            goto L80
        La3:
            X.0ib1 r0 = X.C1250900iY1.LIZ()
            r0.LJJI(r7)
            r7.LJFF()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1252820ib7.LJJIII():void");
    }

    public final JSONObject LJIIL() throws JSONException {
        boolean z;
        boolean z2;
        long jCurrentTimeMillis;
        boolean zLJIIZILJ;
        Uri uri;
        Object scheme;
        Object host;
        Object path;
        JSONObject jSONObject;
        boolean z3 = false;
        if (this.LJ > this.LIZIZ) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            LJJ();
        }
        if (this.LJFF.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            List<C1251840iZX> startedActivityList = this.LJIILIIL;
            Intrinsics.checkExpressionValueIsNotNull(startedActivityList, "startedActivityList");
            if (!startedActivityList.isEmpty()) {
                List<C1251840iZX> startedActivityList2 = this.LJIILIIL;
                Intrinsics.checkExpressionValueIsNotNull(startedActivityList2, "startedActivityList");
                String str = ((C1251840iZX) CollectionsKt___CollectionsKt.last((List) startedActivityList2)).LIZIZ;
                if (str == null) {
                    str = "";
                }
                this.LJFF = str;
            }
        }
        if (this.LIZLLL.length() == 0) {
            z3 = true;
        }
        Object queryParameter = null;
        if (z3) {
            String strLIZIZ = C1251150iYQ.LIZIZ(null);
            if (strLIZIZ == null) {
                strLIZIZ = C1251150iYQ.LIZIZ(null);
            }
            this.LIZLLL = strLIZIZ;
        }
        List<C1251840iZX> listLJIIJJI = LJIIJJI();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIJJI, 10));
        Iterator it = ((ArrayList) listLJIIJJI).iterator();
        while (it.hasNext()) {
            arrayList.add(((C1251840iZX) it.next()).LIZIZ);
        }
        JSONObject jSONObject2 = new JSONObject();
        RouteMonitorManager routeMonitorManager = RouteMonitorManager.LJIIJJI;
        String str2 = this.LJJI;
        routeMonitorManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1250900iY1.LIZ().LJIIIIZZ());
        sb.append('_');
        sb.append(str2);
        jSONObject2.put("session", StringBuilderCache.release(sb));
        if (routeMonitorManager.LJ().LJIILL().LJIIL) {
            jCurrentTimeMillis = System.currentTimeMillis() - Math.abs(SystemClock.uptimeMillis() - this.LIZJ);
        } else {
            jCurrentTimeMillis = this.LIZJ;
        }
        jSONObject2.put("time_stamp", jCurrentTimeMillis);
        if (routeMonitorManager.LJ().LJIILL().LJIIJ) {
            zLJIIZILJ = this.LJIJJLI.LJ;
        } else {
            zLJIIZILJ = C1253220ibl.LJIIZILJ();
        }
        jSONObject2.put("is_foreground", zLJIIZILJ);
        jSONObject2.put("cost_time", this.LJ);
        jSONObject2.put("report_reason", 1);
        jSONObject2.put("route_monitor_mode", this.LJJII.toString());
        jSONObject2.put("route_result_code", this.LJI.getErrorCode());
        jSONObject2.put("route_result_msg", this.LJI.getErrorMsg());
        jSONObject2.put("biz_error_code", this.LJIIIIZZ);
        jSONObject2.put("biz_error_msg", this.LJIIIZ);
        if (this.LJI.isSucceed()) {
            C1250900iY1.LIZ().LJJI(this);
        }
        C1251120iYN c1251120iYN = this.LJJIFFI;
        String str3 = c1251120iYN.LJ;
        try {
            uri = Uri.parse(str3);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.ut.RouteMonitorUtilsKt", "parseUriSafety", "java/lang/Throwable", ProfileManager.VERSION);
            uri = null;
        }
        jSONObject2.put("open_url", str3);
        jSONObject2.put("real_url", c1251120iYN.LIZIZ());
        Object obj = "";
        if (uri == null || (scheme = uri.getScheme()) == null) {
            scheme = "";
        }
        jSONObject2.put("scheme", scheme);
        if (uri == null || (host = uri.getHost()) == null) {
            host = "";
        }
        jSONObject2.put("host", host);
        if (uri == null || (path = uri.getPath()) == null) {
            path = "";
        }
        jSONObject2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
        jSONObject2.put("cold_boot", c1251120iYN.LIZJ);
        String str4 = c1251120iYN.LIZ.LIZ;
        Locale locale = Locale.ROOT;
        Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.ROOT");
        if (str4 != null) {
            Object lowerCase = str4.toLowerCase(locale);
            Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            jSONObject2.put("launch_mode", lowerCase);
            jSONObject2.put("referrer", c1251120iYN.LIZIZ);
            jSONObject2.put("from_route_out_session", c1251120iYN.LIZLLL);
            jSONObject2.put("first_component_name", c1251120iYN.LJII);
            jSONObject2.put("first_component_type", c1251120iYN.LJIIIIZZ);
            jSONObject2.put("to_page", this.LJFF);
            if (uri != null) {
                if (!uri.isHierarchical()) {
                    uri = null;
                }
                if (uri != null) {
                    queryParameter = uri.getQueryParameter("gd_label");
                }
                if (queryParameter != null) {
                    obj = queryParameter;
                }
            }
            jSONObject2.put("gd_label", obj);
            jSONObject2.put("undertake_page_process", this.LIZLLL);
            synchronized (this.LJII) {
                LinkedList<InterfaceC784310Uiw> linkedList = this.LJII;
                jSONObject = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                for (IndexedValue indexedValue : CollectionsKt___CollectionsKt.withIndex(linkedList)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("stage_");
                    sb2.append(indexedValue.getIndex());
                    jSONObject.put(StringBuilderCache.release(sb2), ((InterfaceC784310Uiw) indexedValue.getValue()).LIZLLL());
                    String describe = ((InterfaceC784310Uiw) indexedValue.getValue()).getDescribe();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("stage_");
                    sb3.append(indexedValue.getIndex());
                    jSONObject3.put(describe, StringBuilderCache.release(sb3));
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("stage_");
                sb4.append(linkedList.size() - 1);
                jSONObject3.put("last_describe_stage", StringBuilderCache.release(sb4));
                jSONObject.put("stage_describe_map", jSONObject3);
            }
            jSONObject2.put("combine_stages", jSONObject);
            List<String> deeplinkPendingStartActivityList = this.LJIIL;
            Intrinsics.checkExpressionValueIsNotNull(deeplinkPendingStartActivityList, "deeplinkPendingStartActivityList");
            jSONObject2.put("pending_start_activity_list", CollectionsKt___CollectionsKt.toList(deeplinkPendingStartActivityList));
            jSONObject2.put("launched_activity_list", arrayList);
            jSONObject2.put("app_status", this.LJIJJLI.LJIIJJI());
            LJIIZILJ(arrayList, jSONObject2);
            for (Map.Entry<String, Object> entry : this.LJIJI.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (!jSONObject2.has(key)) {
                    jSONObject2.put(key, value);
                } else {
                    Logger logger = Logger.LIZJ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("first level map key name dup with current key: ");
                    sb5.append(key);
                    logger.w("SingleRouteStack", StringBuilderCache.release(sb5));
                }
            }
            return jSONObject2;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    @Override // X.AbstractC1253030ibS
    public final void LIZIZ(InterfaceC1253050ibU interfaceC1253050ibU) {
        this.LJJ.LIZ(interfaceC1253050ibU);
    }

    public final void LJI(Map<String, ? extends Object> map) {
        ((ConcurrentHashMap) this.LJIL).putAll(map);
    }

    public final void LJIJI(InterfaceC1253050ibU interfaceC1253050ibU) {
        this.LJJ.LIZJ(interfaceC1253050ibU);
    }

    public final void LJJIIJ(ActivityInfo activityInfo) {
        String str = activityInfo.name;
        if (str == null) {
            str = "";
        }
        this.LJFF = str;
        String strLIZIZ = activityInfo.processName;
        if (strLIZIZ == null) {
            strLIZIZ = C1251150iYQ.LIZIZ(null);
        }
        this.LIZLLL = strLIZIZ;
    }

    @Override // X.AbstractC1253030ibS
    public final boolean LIZ(C958940ax7 c958940ax7) {
        if (this.LJIILJJIL) {
            return false;
        }
        final String strLJIILIIL = LJIILIIL();
        final String str = c958940ax7.LIZ;
        final String str2 = c958940ax7.LIZIZ;
        AbstractC1253060ibV abstractC1253060ibV = new AbstractC1253060ibV(strLJIILIIL, str, str2) { // from class: X.0ibX
            {
                this.LIZIZ = str;
                this.LJ = str2;
            }
        };
        Map<String, Object> map = c958940ax7.LIZJ;
        if (map != null) {
            ((ConcurrentHashMap) abstractC1253060ibV.LJII).putAll(map);
        }
        return LJII(abstractC1253060ibV);
    }

    public final boolean LJIIIZ(Activity activity) {
        if (LJIILLIIL() && C1250900iY1.LIZ().LIZ(LJIILJJIL(), activity.getClass().getName()) && this.LJIILJJIL && this.LJI.isSucceed()) {
            return true;
        }
        return false;
    }

    public final boolean LJIILL(String str) {
        if (str == null) {
            return false;
        }
        Object obj = ((ConcurrentHashMap) this.LJIIZILJ).get(str);
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(obj, bool)) {
            if (!Intrinsics.areEqual(((ConcurrentHashMap) this.LJIJ).get(this.LJJI), bool)) {
                return false;
            }
        }
        return true;
    }

    public final void LJIL(final RouteResult routeResult) throws JSONException {
        RouteResult routeResult2 = this.LJI;
        this.LJI = routeResult;
        this.LJIILJJIL = true;
        if (routeResult2 != routeResult) {
            LJJIFFI();
        }
        this.LJJ.LIZIZ(new InterfaceC1251260iYb<InterfaceC1253050ibU>() { // from class: X.0ibO
            @Override // X.InterfaceC1251260iYb
            public final void LIZ(InterfaceC454280Hkt interfaceC454280Hkt) {
                ((InterfaceC1253050ibU) interfaceC454280Hkt).LJIIL(routeResult, this);
            }
        });
        C1251250iYa c1251250iYaLIZIZ = C1252660iar.LIZIZ();
        if (c1251250iYaLIZIZ == null) {
            Intrinsics.throwNpe();
        }
        c1251250iYaLIZIZ.LIZIZ(new InterfaceC1251260iYb<InterfaceC1253100ibZ>() { // from class: X.0ibN
            @Override // X.InterfaceC1251260iYb
            public final void LIZ(InterfaceC454280Hkt interfaceC454280Hkt) {
                ((InterfaceC1253100ibZ) interfaceC454280Hkt).onRouteMonitorEnd(routeResult, this);
            }
        });
    }

    public final void LJJII(AbstractC1253150ibe abstractC1253150ibe) {
        if (!Intrinsics.areEqual(this.LJJII, abstractC1253150ibe)) {
            this.LJJII = abstractC1253150ibe;
            if (abstractC1253150ibe instanceof C1253120ibb) {
                C1252660iar.LIZ(this);
                return;
            }
            if (abstractC1253150ibe instanceof C1252890ibE) {
                String str = ((C1252890ibE) abstractC1253150ibe).LIZIZ;
                if (str == null) {
                    str = "";
                }
                this.LJFF = str;
            }
            LJJIII();
        }
    }

    public final boolean LJII(final AbstractC1253060ibV abstractC1253060ibV) {
        if (this.LJIILJJIL) {
            return false;
        }
        synchronized (this.LJII) {
            if (!this.LJII.isEmpty()) {
                InterfaceC784310Uiw last = this.LJII.getLast();
                last.LIZ(abstractC1253060ibV.LIZJ - last.getTimestamp());
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            abstractC1253060ibV.LJI = jUptimeMillis - this.LIZJ;
            this.LJII.add(abstractC1253060ibV);
            this.LJJ.LIZIZ(new InterfaceC1251260iYb<InterfaceC1253050ibU>() { // from class: X.0ibL
                @Override // X.InterfaceC1251260iYb
                public final void LIZ(InterfaceC454280Hkt interfaceC454280Hkt) {
                    ((InterfaceC1253050ibU) interfaceC454280Hkt).LJIIJJI(abstractC1253060ibV, this.LIZ);
                }
            });
            this.LJ = jUptimeMillis - this.LIZJ;
            if (abstractC1253060ibV instanceof C1253070ibW) {
            }
            LJJIFFI();
        }
        return true;
    }

    public final boolean LJIIIIZZ(Activity activity) {
        if (this.LJJII instanceof C1253110iba) {
            RouteMonitorManager routeMonitorManager = RouteMonitorManager.LJIIJJI;
            routeMonitorManager.getClass();
            String name = activity.getClass().getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "activity::class.java.name");
            if (!routeMonitorManager.LJ().LJIIL().contains(name) && !routeMonitorManager.LJIILIIL(activity)) {
                synchronized (this.LJII) {
                    Iterator<InterfaceC784310Uiw> itDescendingIterator = this.LJII.descendingIterator();
                    Intrinsics.checkExpressionValueIsNotNull(itDescendingIterator, "allStageList.descendingIterator()");
                    while (itDescendingIterator.hasNext()) {
                        InterfaceC784310Uiw next = itDescendingIterator.next();
                        if (!(next instanceof C1253070ibW) || (((C1253070ibW) next).LJIIIIZZ != PresetStageEnum.DEEPLINK_ACTIVITY_ON_CREATE_END && ((!this.LJJIFFI.LJFF() || ((C1253070ibW) next).LJIIIIZZ != PresetStageEnum.PUSH_ACTIVITY_ON_CREATE_END) && ((C1253070ibW) next).LJIIIIZZ != PresetStageEnum.DEEPLINK_END))) {
                        }
                    }
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    public final boolean LJIJ(String str) {
        synchronized (this.LJII) {
            Iterator<InterfaceC784310Uiw> itDescendingIterator = this.LJII.descendingIterator();
            Intrinsics.checkExpressionValueIsNotNull(itDescendingIterator, "allStageList.descendingIterator()");
            while (itDescendingIterator.hasNext()) {
                InterfaceC784310Uiw next = itDescendingIterator.next();
                if (C1250900iY1.LIZ().LIZ(next.LIZJ(), str)) {
                    PresetStageEnum presetStageEnum = null;
                    if (!(next instanceof C1253070ibW)) {
                        next = null;
                    }
                    C1253070ibW c1253070ibW = (C1253070ibW) next;
                    if (c1253070ibW != null) {
                        presetStageEnum = c1253070ibW.LJIIIIZZ;
                    }
                    if (presetStageEnum == PresetStageEnum.TRANSITION_PAGE_ON_VIEW_SHOW) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJ(boolean r8) {
        /*
            r7 = this;
            java.util.List<X.0iZX> r0 = r7.LJIILIIL
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L71
            X.0ibe r0 = r7.LJJII
            boolean r0 = r0 instanceof X.C1253130ibc
            if (r0 != 0) goto L71
            X.0ib8 r6 = r7.LJIJJLI
            monitor-enter(r6)
            java.util.ArrayList<X.0ibM> r0 = r6.LIZ     // Catch: java.lang.Throwable -> L6e
            java.lang.Object r0 = kotlin.collections.CollectionsKt.lastOrNull(r0)     // Catch: java.lang.Throwable -> L6e
            X.0ibM r0 = (X.C1252970ibM) r0     // Catch: java.lang.Throwable -> L6e
            r5 = 1
            if (r0 == 0) goto L25
            long r3 = r0.LIZ     // Catch: java.lang.Throwable -> L6e
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L25
            goto L27
        L25:
            r0 = 0
            goto L28
        L27:
            r0 = 1
        L28:
            monitor-exit(r6)
            if (r0 == 0) goto L30
            r6.LIZIZ = r5
            r6.LIZJ(r5)
        L30:
            com.ss.android.ugc.route_monitor.utils.Logger r2 = com.ss.android.ugc.route_monitor.utils.Logger.LIZJ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "reportPageStack() called with: session = "
            r1.append(r0)
            java.lang.String r0 = r7.LJJI
            r1.append(r0)
            java.lang.String r0 = " ,removeStack = "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = " ,routeStack = "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "RouteStackManager"
            r2.i(r0, r1)
            java.lang.String r3 = r7.LJJI
            X.0ibG r2 = X.C1252910ibG.LJ
            org.json.JSONObject r1 = r7.LJIIL()
            java.lang.String r0 = "route_monitor_result"
            r2.LJIIIZ(r3, r0, r1)
            if (r8 == 0) goto L6d
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0ib7> r0 = X.C1252660iar.LIZ
            r0.remove(r3)
        L6d:
            return
        L6e:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        L71:
            com.ss.android.ugc.route_monitor.utils.Logger r3 = com.ss.android.ugc.route_monitor.utils.Logger.LIZJ
            java.lang.String r2 = "SingleRouteStack"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "try report return session = "
            r1.append(r0)
            java.lang.String r0 = r7.LJJI
            r1.append(r0)
            java.lang.String r0 = ",monitorModeData = "
            r1.append(r0)
            X.0ibe r0 = r7.LJJII
            r1.append(r0)
            java.lang.String r0 = ", startActivityList = "
            r1.append(r0)
            java.util.List<X.0iZX> r0 = r7.LJIILIIL
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.i(r2, r0)
            X.C1252660iar.LIZ(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1252820ib7.LJIJJ(boolean):void");
    }

    public C1252820ib7(String str, C1251120iYN c1251120iYN) {
        C1253130ibc c1253130ibc = C1253130ibc.LIZIZ;
        this.LJJI = str;
        this.LJJIFFI = c1251120iYN;
        this.LJJII = c1253130ibc;
        this.LIZ = true;
        this.LIZIZ = 15000L;
        this.LIZJ = SystemClock.uptimeMillis();
        this.LIZLLL = "";
        this.LJFF = "";
        this.LJI = RouteResult.UNDEFINED;
        this.LJII = new LinkedList<>();
        this.LJIIIZ = "";
        this.LJIIL = Collections.synchronizedList(new ArrayList());
        this.LJIILIIL = Collections.synchronizedList(new ArrayList());
        this.LJIIZILJ = new ConcurrentHashMap();
        this.LJIJ = new ConcurrentHashMap();
        this.LJIJI = new HashMap<>();
        this.LJIJJLI = new C1252830ib8();
        this.LJIL = new ConcurrentHashMap();
        this.LJJ = new C1251250iYa<>();
    }

    public final void LJIIZILJ(List list, JSONObject jSONObject) throws JSONException {
        long j;
        int size;
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry : ((ConcurrentHashMap) this.LJIL).entrySet()) {
            jSONObject2.put((String) entry.getKey(), entry.getValue());
        }
        long j2 = this.LJIIJJI;
        long jUptimeMillis = -1;
        if (j2 == 0) {
            j = -1;
        } else {
            j = j2 - this.LIZJ;
            jUptimeMillis = SystemClock.uptimeMillis() - this.LJIIJJI;
        }
        String strLJIILJJIL = LJIILJJIL();
        boolean zLJIILL = LJIILL(strLJIILJJIL);
        jSONObject2.put("undertake_page_name", strLJIILJJIL);
        jSONObject2.put("open_to_undertake_page_duration", j);
        jSONObject2.put("reach_undertake_page_to_end_duration", jUptimeMillis);
        jSONObject2.put("is_business_custom_success", zLJIILL);
        jSONObject2.put("bg_dur", this.LJIJJLI.LIZIZ());
        C1252830ib8 c1252830ib8 = this.LJIJJLI;
        synchronized (c1252830ib8) {
            size = c1252830ib8.LIZ.size();
        }
        jSONObject2.put("enter_bg_cnt", size);
        jSONObject2.put("mock_enter_fg", this.LJIJJLI.LJIIIZ());
        jSONObject2.put("initial_in_fg", this.LJIJJLI.LJIIIIZZ());
        jSONObject2.put("first_switch_dur", this.LJIJJLI.LIZLLL());
        jSONObject2.put("last_switch_dur", this.LJIJJLI.LJ());
        jSONObject2.put("launch_act_size", this.LJIJJLI.LJFF());
        ArrayList arrayList = (ArrayList) list;
        int size2 = arrayList.size();
        boolean z = true;
        if (size2 > 1) {
            int i = size2 - 1;
            for (int i2 = 0; i2 < i; i2++) {
                if (C1250900iY1.LIZ().LJIJ((String) arrayList.get(i2))) {
                    break;
                }
            }
            z = false;
        } else {
            z = false;
        }
        jSONObject2.put("travel_extra_main_page", z);
        jSONObject.put("extras", jSONObject2);
    }
}
