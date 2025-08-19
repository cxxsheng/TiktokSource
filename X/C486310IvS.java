package X;

import android.app.Application;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.event.BdpEventService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.util.TimeMeter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IvS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C486310IvS {
    public final String LIZ;
    public final List<AbstractC486350IvW> LIZIZ;

    public static SharedPreferences LIZ() {
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        if (hostApplication == null) {
            return null;
        }
        return C0JRY.LIZIZ(hostApplication, "mp_events_prefs");
    }

    public final void LIZIZ() {
        List<C486300IvR> listEmptyList;
        SharedPreferences sharedPreferencesLIZ;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            AbstractC486350IvW abstractC486350IvW = (AbstractC486350IvW) it.next();
            if (((ArrayList) abstractC486350IvW.LIZ).isEmpty()) {
                listEmptyList = Collections.emptyList();
            } else {
                listEmptyList = abstractC486350IvW.LIZ;
            }
            if (listEmptyList != null && !listEmptyList.isEmpty()) {
                arrayList.addAll(listEmptyList);
            }
            if (abstractC486350IvW.LIZIZ != null && (sharedPreferencesLIZ = LIZ()) != null) {
                sharedPreferencesLIZ.edit().clear().apply();
            }
            ((ArrayList) abstractC486350IvW.LIZ).clear();
        }
        LIZJ(arrayList);
        ((ArrayList) this.LIZIZ).clear();
    }

    public final void LIZLLL(C486300IvR c486300IvR) {
        SharedPreferences sharedPreferencesLIZ = LIZ();
        if (sharedPreferencesLIZ != null) {
            sharedPreferencesLIZ.edit().putString(C486390Iva.LIZ(this.LIZ, c486300IvR), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c486300IvR.LIZIZ)).apply();
        }
    }

    public C486310IvS(String str) {
        this.LIZ = str;
        ArrayList arrayList = new ArrayList();
        this.LIZIZ = arrayList;
        arrayList.add(new AbstractC486350IvW(this) { // from class: X.0IvU
            public String LIZJ;

            {
                super(this);
                this.LIZJ = "";
            }

            @Override // X.AbstractC486350IvW
            public final void LIZJ(C486300IvR c486300IvR) throws JSONException {
                if (TextUtils.isEmpty(c486300IvR.LIZIZ.optString("result_type", ""))) {
                    AbstractC486350IvW.LIZLLL(c486300IvR.LIZIZ, "result_type", "cancel");
                }
                if (!c486300IvR.LIZIZ.has("duration")) {
                    AbstractC486350IvW.LIZLLL(c486300IvR.LIZIZ, "duration", 0);
                }
                if (!c486300IvR.LIZIZ.has("total_duration")) {
                    AbstractC486350IvW.LIZLLL(c486300IvR.LIZIZ, "total_duration", 0);
                }
                if (!c486300IvR.LIZIZ.has("load_state")) {
                    AbstractC486350IvW.LIZLLL(c486300IvR.LIZIZ, "load_state", "host_process_unknown");
                }
                if (TextUtils.isEmpty(c486300IvR.LIZIZ.optString("error_msg", ""))) {
                    AbstractC486350IvW.LIZLLL(c486300IvR.LIZIZ, "error_msg", "process killed");
                }
                if (TextUtils.isEmpty(c486300IvR.LIZIZ.optString("load_image", ""))) {
                    AbstractC486350IvW.LIZLLL(c486300IvR.LIZIZ, "load_image", "no_image");
                }
                super.LIZJ(c486300IvR);
            }

            @Override // X.AbstractC486350IvW
            public final boolean LIZIZ(C486300IvR c486300IvR) throws JSONException {
                JSONObject jSONObject;
                if (!c486300IvR.LIZJ && "mp_load_start".equals(c486300IvR.LIZ)) {
                    try {
                        jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c486300IvR.LIZIZ));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.ev.rem3.del.del6", "h", "org/json/JSONException", ProfileManager.VERSION);
                        AppBrandLogger.eWithThrowable("tmg_DelegateLoadResult", "49411_build load_result json exp!", e);
                        jSONObject = new JSONObject();
                        C482950Iq2.LIZ(c486300IvR.LIZIZ, jSONObject);
                    }
                    try {
                        jSONObject.put("result_type", "cancel").put("load_type", "").put("error_msg", "process killed").put("load_state", "host_process_unknown");
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.mi.me.m.ev.rem3.del.del6", "h", "org/json/JSONException", ProfileManager.VERSION);
                        AppBrandLogger.eWithThrowable("tmg_DelegateLoadResult", "49411_put load_result json exp!", e2);
                    }
                    C486300IvR c486300IvR2 = new C486300IvR("mp_load_result", jSONObject, false);
                    LIZJ(c486300IvR2);
                    LIZ(c486300IvR2);
                    return false;
                }
                if (!"mp_load_result".equals(c486300IvR.LIZ)) {
                    return false;
                }
                JSONObject jSONObject2 = c486300IvR.LIZIZ;
                if (jSONObject2 != null) {
                    String strOptString = jSONObject2.optString("mp_id");
                    if (c486300IvR.LIZIZ.optString("render_type").equals("cloud")) {
                        this.LIZJ = strOptString;
                    } else if (!TextUtils.isEmpty(strOptString) && strOptString.equals(this.LIZJ)) {
                        return false;
                    }
                }
                if (c486300IvR.LIZJ) {
                    LIZJ(c486300IvR);
                    LJFF(c486300IvR);
                    return true;
                }
                return !LJ(c486300IvR);
            }
        });
        arrayList.add(new AbstractC486350IvW(this) { // from class: X.0IvV
            {
                super(this);
            }

            @Override // X.AbstractC486350IvW
            public final void LIZJ(C486300IvR c486300IvR) throws JSONException {
                AbstractC486350IvW.LIZLLL(c486300IvR.LIZIZ, "result_type", "cancel");
                if (!c486300IvR.LIZIZ.has("duration")) {
                    AbstractC486350IvW.LIZLLL(c486300IvR.LIZIZ, "duration", 0);
                }
                if (TextUtils.isEmpty(c486300IvR.LIZIZ.optString("error_msg", ""))) {
                    AbstractC486350IvW.LIZLLL(c486300IvR.LIZIZ, "error_msg", "process killed");
                }
                super.LIZJ(c486300IvR);
            }

            @Override // X.AbstractC486350IvW
            public final boolean LIZIZ(C486300IvR c486300IvR) throws JSONException {
                JSONObject jSONObject;
                if (!c486300IvR.LIZJ && "mp_page_load_start".equals(c486300IvR.LIZ)) {
                    try {
                        jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c486300IvR.LIZIZ));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.ev.rem3.del.del5", "h", "org/json/JSONException", ProfileManager.VERSION);
                        AppBrandLogger.eWithThrowable("DelegatePageLoadResult", "build page_load_result json exp!", e);
                        jSONObject = new JSONObject();
                    }
                    C482950Iq2.LIZ(c486300IvR.LIZIZ, jSONObject);
                    try {
                        jSONObject.put("page_path", c486300IvR.LIZIZ.optString("page_path", "")).put("result_type", "cancel").put("duration", 0).put("error_msg", "process killed");
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.mi.me.m.ev.rem3.del.del5", "h", "org/json/JSONException", ProfileManager.VERSION);
                        AppBrandLogger.eWithThrowable("DelegatePageLoadResult", "49411_put load_result json exp!", e2);
                    }
                    C486300IvR c486300IvR2 = new C486300IvR("mp_page_load_result", jSONObject, false);
                    LIZJ(c486300IvR2);
                    LIZ(c486300IvR2);
                    return false;
                }
                if (!"mp_page_load_result".equals(c486300IvR.LIZ)) {
                    return false;
                }
                if (c486300IvR.LIZJ) {
                    LIZJ(c486300IvR);
                    LJFF(c486300IvR);
                    return true;
                }
                return !LJ(c486300IvR);
            }
        });
        arrayList.add(new AbstractC486350IvW(this) { // from class: X.0IvY
            {
                super(this);
            }

            @Override // X.AbstractC486350IvW
            public final boolean LIZIZ(C486300IvR c486300IvR) {
                if (!"load_detail".equals(c486300IvR.LIZ)) {
                    return false;
                }
                if (c486300IvR.LIZJ) {
                    LIZJ(c486300IvR);
                    if (((ArrayList) this.LIZ).contains(c486300IvR)) {
                        LJFF(c486300IvR);
                        return true;
                    }
                    LIZ(c486300IvR);
                    return true;
                }
                boolean zLJ = LJ(c486300IvR);
                if (c486300IvR.LIZIZ.optInt("load_type", 1) != 0) {
                    return false;
                }
                return !zLJ;
            }
        });
        arrayList.add(new AbstractC486350IvW(this) { // from class: X.0IvZ
            {
                super(this);
            }

            @Override // X.AbstractC486350IvW
            public final boolean LIZIZ(C486300IvR c486300IvR) {
                if (!"stay_page".equals(c486300IvR.LIZ)) {
                    return false;
                }
                if (c486300IvR.LIZJ) {
                    LIZJ(c486300IvR);
                    if (((ArrayList) this.LIZ).contains(c486300IvR)) {
                        LJFF(c486300IvR);
                        return true;
                    }
                    LIZ(c486300IvR);
                    return true;
                }
                return !LJ(c486300IvR);
            }
        });
        arrayList.add(new AbstractC486350IvW(this) { // from class: X.0IvX
            public volatile boolean LIZJ;
            public volatile boolean LIZLLL;

            {
                super(this);
            }

            @Override // X.AbstractC486350IvW
            public final boolean LIZIZ(C486300IvR c486300IvR) throws JSONException {
                boolean z;
                if (!c486300IvR.LIZJ && "mp_load_start".equals(c486300IvR.LIZ)) {
                    this.LIZLLL = true;
                    if (this.LIZJ) {
                        if (this.LIZJ && this.LIZLLL) {
                            this.LIZJ = false;
                            this.LIZLLL = false;
                        }
                    } else if ("micro_app".equals(c486300IvR.LIZIZ.optString("_param_for_special"))) {
                        z = true;
                    }
                    z = false;
                } else {
                    z = false;
                }
                if (z) {
                    JSONObject jSONObject = new JSONObject();
                    C482950Iq2.LIZ(c486300IvR.LIZIZ, jSONObject);
                    try {
                        jSONObject.put("total_duration", 0).put("result_type", "cancel").put("error_msg", "process killed");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.ev.rem3.del.del15", "h", "org/json/JSONException", ProfileManager.VERSION);
                        AppBrandLogger.eWithThrowable("DelegateLoadDomReady", "mp_load_dom_ready json exp!", e);
                    }
                    C486300IvR c486300IvR2 = new C486300IvR("mp_load_domready", jSONObject, false);
                    LIZJ(c486300IvR2);
                    LIZ(c486300IvR2);
                    return false;
                }
                if ("mp_load_domready".equals(c486300IvR.LIZ)) {
                    this.LIZJ = true;
                    if (this.LIZJ && this.LIZLLL) {
                        this.LIZJ = false;
                        this.LIZLLL = false;
                    }
                    if (c486300IvR.LIZJ) {
                        LIZJ(c486300IvR);
                        LJFF(c486300IvR);
                        return true;
                    }
                    if (((ArrayList) this.LIZ).size() > 0) {
                        return !LJ(c486300IvR);
                    }
                }
                return false;
            }
        });
        arrayList.add(new AbstractC486350IvW(this) { // from class: X.0IvT
            {
                super(this);
            }

            @Override // X.AbstractC486350IvW
            public final boolean LIZIZ(C486300IvR c486300IvR) throws JSONException {
                List<C486300IvR> listEmptyList;
                C486300IvR c486300IvR2;
                List<C486300IvR> listEmptyList2;
                C486300IvR c486300IvR3;
                JSONObject jSONObject;
                if (!c486300IvR.LIZJ && "mp_launch".equals(c486300IvR.LIZ)) {
                    BdpLogger.d("tmg_DelegateLaunchResult", "find  mp_launch event first !!");
                    long jOptLong = c486300IvR.LIZIZ.optLong("duration", 0L);
                    try {
                        jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c486300IvR.LIZIZ));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.ev.rem3.del.del8", "h", "org/json/JSONException", ProfileManager.VERSION);
                        AppBrandLogger.eWithThrowable("tmg_DelegateLaunchResult", "49411_build load_result json exp!", e);
                        jSONObject = new JSONObject();
                        C482950Iq2.LIZ(c486300IvR.LIZIZ, jSONObject);
                    }
                    try {
                        jSONObject.put("is_real_launch", 0).put("is_req_failed", 0).put("is_after_auth", 0).put("duration", jOptLong).put("auth_req_duration", TimeMeter.currentMillis());
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.mi.me.m.ev.rem3.del.del8", "h", "org/json/JSONException", ProfileManager.VERSION);
                        AppBrandLogger.eWithThrowable("tmg_DelegateLaunchResult", "49411_put load_result json exp!", e2);
                    }
                    C486300IvR c486300IvR4 = new C486300IvR("mp_launch_result", jSONObject, false);
                    LIZJ(c486300IvR4);
                    LIZ(c486300IvR4);
                    return false;
                }
                if ("mp_launch_result".equals(c486300IvR.LIZ)) {
                    String strOptString = c486300IvR.LIZIZ.optString("mp_id", "");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strOptString);
                    sb.append("  mp_launch_result event   innerHandled: ");
                    sb.append(c486300IvR.LIZJ);
                    BdpLogger.d("tmg_DelegateLaunchResult", StringBuilderCache.release(sb));
                    if (((ArrayList) this.LIZ).isEmpty()) {
                        listEmptyList2 = Collections.emptyList();
                    } else {
                        listEmptyList2 = this.LIZ;
                    }
                    ArrayList arrayList2 = new ArrayList(listEmptyList2);
                    int iIndexOf = arrayList2.indexOf(c486300IvR);
                    if (iIndexOf == -1) {
                        c486300IvR3 = null;
                    } else {
                        c486300IvR3 = (C486300IvR) arrayList2.get(iIndexOf);
                    }
                    if (c486300IvR3 == null) {
                        c486300IvR3 = c486300IvR;
                    } else {
                        if (c486300IvR.LIZIZ.has("is_real_launch")) {
                            AbstractC486350IvW.LIZLLL(c486300IvR3.LIZIZ, "is_real_launch", Integer.valueOf(c486300IvR.LIZIZ.optInt("is_real_launch")));
                        }
                        if (c486300IvR.LIZIZ.has("is_req_failed")) {
                            AbstractC486350IvW.LIZLLL(c486300IvR3.LIZIZ, "is_req_failed", Integer.valueOf(c486300IvR.LIZIZ.optInt("is_req_failed")));
                        }
                        if (c486300IvR.LIZIZ.has("login_type")) {
                            AbstractC486350IvW.LIZLLL(c486300IvR3.LIZIZ, "login_type", Integer.valueOf(c486300IvR.LIZIZ.optInt("login_type")));
                        }
                        if (c486300IvR.LIZIZ.has("is_after_auth")) {
                            AbstractC486350IvW.LIZLLL(c486300IvR3.LIZIZ, "is_after_auth", Integer.valueOf(c486300IvR.LIZIZ.optInt("is_after_auth")));
                        }
                        if (c486300IvR.LIZIZ.has("intercept_type")) {
                            AbstractC486350IvW.LIZLLL(c486300IvR3.LIZIZ, "intercept_type", c486300IvR.LIZIZ.optString("intercept_type"));
                        }
                        LIZJ(c486300IvR3);
                    }
                    if (c486300IvR.LIZJ) {
                        LJFF(c486300IvR3);
                        return true;
                    }
                    LJI(c486300IvR, c486300IvR3);
                    int iOptInt = c486300IvR.LIZIZ.optInt("is_real_launch", 0);
                    if (iOptInt == 0) {
                        c486300IvR.LIZIZ.remove("is_after_auth");
                        c486300IvR.LIZIZ.remove("login_type");
                    } else if (iOptInt == 1) {
                        c486300IvR.LIZIZ.remove("intercept_type");
                        LIZ(new C486300IvR("mp_real_launch", c486300IvR.LIZIZ, false));
                    }
                    LIZJ(c486300IvR);
                    return !LJ(c486300IvR);
                }
                if (!"mp_real_launch".equals(c486300IvR.LIZ)) {
                    return false;
                }
                String strOptString2 = c486300IvR.LIZIZ.optString("mp_id", "");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strOptString2);
                sb2.append("  real_result event   innerHandled: ");
                sb2.append(c486300IvR.LIZJ);
                BdpLogger.d("tmg_DelegateLaunchResult", StringBuilderCache.release(sb2));
                if (((ArrayList) this.LIZ).isEmpty()) {
                    listEmptyList = Collections.emptyList();
                } else {
                    listEmptyList = this.LIZ;
                }
                ArrayList arrayList3 = new ArrayList(listEmptyList);
                int iIndexOf2 = arrayList3.indexOf(c486300IvR);
                if (iIndexOf2 == -1) {
                    c486300IvR2 = null;
                } else {
                    c486300IvR2 = (C486300IvR) arrayList3.get(iIndexOf2);
                }
                LJ(c486300IvR2);
                LJI(c486300IvR, c486300IvR2);
                if (c486300IvR2 == null) {
                    return true;
                }
                return false;
            }

            public static void LJI(C486300IvR c486300IvR, C486300IvR c486300IvR2) throws JSONException {
                if (c486300IvR2 != null) {
                    if (!c486300IvR.LIZIZ.has("is_real_launch") && "mp_launch_result".equals(c486300IvR.LIZ)) {
                        AbstractC486350IvW.LIZLLL(c486300IvR.LIZIZ, "is_real_launch", Integer.valueOf(c486300IvR2.LIZIZ.optInt("is_real_launch")));
                    }
                    if (!c486300IvR.LIZIZ.has("is_req_failed")) {
                        AbstractC486350IvW.LIZLLL(c486300IvR.LIZIZ, "is_req_failed", Integer.valueOf(c486300IvR2.LIZIZ.optInt("is_req_failed")));
                    }
                    if (!c486300IvR.LIZIZ.has("login_type")) {
                        AbstractC486350IvW.LIZLLL(c486300IvR.LIZIZ, "login_type", Integer.valueOf(c486300IvR2.LIZIZ.optInt("login_type")));
                    }
                    if (!c486300IvR.LIZIZ.has("is_after_auth")) {
                        AbstractC486350IvW.LIZLLL(c486300IvR.LIZIZ, "is_after_auth", Integer.valueOf(c486300IvR2.LIZIZ.optInt("is_after_auth")));
                    }
                    if (!c486300IvR.LIZIZ.has("intercept_type") && "mp_launch_result".equals(c486300IvR.LIZ)) {
                        AbstractC486350IvW.LIZLLL(c486300IvR.LIZIZ, "intercept_type", c486300IvR2.LIZIZ.optString("intercept_type"));
                    }
                    AbstractC486350IvW.LIZLLL(c486300IvR.LIZIZ, "duration", Long.valueOf(c486300IvR2.LIZIZ.optLong("duration", 0L)));
                    long jOptLong = c486300IvR2.LIZIZ.optLong("auth_req_duration");
                    if ("mp_launch_result".equals(c486300IvR.LIZ)) {
                        jOptLong = TimeMeter.nowDiff(jOptLong);
                    }
                    AbstractC486350IvW.LIZLLL(c486300IvR.LIZIZ, "auth_req_duration", Long.valueOf(jOptLong));
                }
            }
        });
        StringBuilder sb = StringBuilderCache.get();
        sb.append("49411_AbsInnerLogHandler: ");
        sb.append(str);
        AppBrandLogger.d("InnerEventHandler", StringBuilderCache.release(sb));
    }

    public static void LIZJ(List<C486300IvR> list) {
        ArrayList arrayList = (ArrayList) list;
        if (!arrayList.isEmpty()) {
            BdpEventService bdpEventService = (BdpEventService) BdpManager.getInst().getService(BdpEventService.class);
            if (bdpEventService == null) {
                AppBrandLogger.d("InnerEventHandler", "report: null handler");
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C486300IvR c486300IvR = (C486300IvR) it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("report: ");
                sb.append(c486300IvR);
                AppBrandLogger.d("InnerEventHandler", StringBuilderCache.release(sb));
                String str = c486300IvR.LIZ;
                JSONObject jSONObject = c486300IvR.LIZIZ;
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                if (!TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
                    try {
                        bdpEventService.sendEventV3(str, new JSONObject(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.ev.rem3.inn14", "r", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }
    }
}
