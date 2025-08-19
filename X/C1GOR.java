package X;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.adtracker.model.C2STrackEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GOR, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GOR implements C1GOQ {
    public final List<C1GOO> LIZ;

    @Override // X.C1GOQ
    public final C1GOU getRequest() {
        throw new UnsupportedOperationException("do not call");
    }

    @Override // X.C1GOQ
    public final C1GNM LIZ(C1GOU c1gou) {
        final List<C1GOO> list = this.LIZ;
        return new C1GOQ(list) { // from class: X.1GON
            public C1GOU LIZ;
            public int LIZIZ = 0;
            public final List<C1GOO> LIZJ;

            @Override // X.C1GOQ
            public final C1GOU getRequest() {
                return this.LIZ;
            }

            {
                this.LIZJ = list;
            }

            @Override // X.C1GOQ
            public final C1GNM LIZ(C1GOU c1gou2) {
                if (c1gou2 == null) {
                    return C1GNM.LIZ(new IllegalArgumentException("null request"), null);
                }
                List<C1GOO> list2 = this.LIZJ;
                if (list2 != null && !list2.isEmpty()) {
                    if (this.LIZIZ >= this.LIZJ.size()) {
                        return C1GNM.LIZ(new IllegalArgumentException("interceptors index out of bound"), c1gou2);
                    }
                    C1GOO c1goo = this.LIZJ.get(this.LIZIZ);
                    if (c1goo == null) {
                        return C1GNM.LIZ(new IllegalArgumentException("null interceptor"), c1gou2);
                    }
                    this.LIZ = c1gou2;
                    this.LIZIZ++;
                    return c1goo.LIZ(this);
                }
                return C1GNM.LIZ(new IllegalArgumentException("no interceptor in the chain"), null);
            }
        }.LIZ(c1gou);
    }

    public C1GOR(final C2335661GOb c2335661GOb, C1GOW c1gow) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1GOP(c2335661GOb) { // from class: X.1GOX
            @Override // X.C1GOP
            public final C1GNM LIZJ(C1GNM c1gnm) throws JSONException {
                C1GOU c1gou;
                if (c1gnm != null && (c1gou = c1gnm.LJ) != null) {
                    C2STrackEvent c2STrackEvent = c1gou.LJ;
                    int i = c1gnm.LIZ;
                    String str = c1gou.LIZIZ;
                    long j = c1gnm.LIZLLL;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.putOpt("http_msg", c1gnm.LIZIZ);
                        Throwable th = c1gnm.LJFF;
                        if (th != null) {
                            jSONObject.putOpt("http_err_class", th.getClass().getCanonicalName());
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ad.tracker_c2s.n.int17.MacroAndLogInterceptor", "createResExtra", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("track_url_list", str).put("track_status", i).put("local_time_ms", j).put("is_retry", c2STrackEvent.LJIIIZ).putOpt("ad_extra_data", jSONObject);
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.ad.adtracker.uti.EventV3Util", "onTrackFinally", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    C2335691GOe.LIZ("track_url", c2STrackEvent, jSONObject2);
                }
                return c1gnm;
            }

            @Override // X.C1GOP, X.C1GOO
            public final C1GNM LIZ(C1GOQ c1goq) {
                JSONObject jSONObject;
                long j;
                String str;
                Map<String, List<String>> map;
                List<String> list;
                C2STrackEvent c2STrackEvent;
                long jUptimeMillis = SystemClock.uptimeMillis();
                C1GNM c1gnmLIZ = super.LIZ(c1goq);
                C1GOY c1goyLIZIZ = C1GOY.LIZIZ();
                long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                c1goyLIZIZ.getClass();
                if (c1gnmLIZ != null) {
                    int i = c1gnmLIZ.LIZ;
                    try {
                        new JSONObject().put("cost", jUptimeMillis2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.ad.adtracker.mon.bas12", "generateCostObj", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    C1GOU c1gou = c1gnmLIZ.LJ;
                    if (c1gou != null && (c2STrackEvent = c1gou.LJ) != null) {
                        if (c2STrackEvent.LIZLLL) {
                            j = c2STrackEvent.LIZJ;
                        } else {
                            j = c2STrackEvent.LJ;
                        }
                        jSONObject = c2STrackEvent.LJII;
                        str = c2STrackEvent.LJI;
                    } else {
                        jSONObject = null;
                        j = -1;
                        str = null;
                    }
                    try {
                        jSONObject2.put("cid", j);
                        jSONObject2.putOpt("ad_extra_data", jSONObject);
                        jSONObject2.putOpt("log_extra", str);
                        C1783580wPB.LIZ(c1gnmLIZ.LJFF, jSONObject2);
                        if (c1gou != null) {
                            jSONObject2.put("method", c1gou.LIZJ);
                        }
                        int i2 = c1gnmLIZ.LIZ;
                        if (i2 < 200 || i2 >= 300) {
                            if (c1gou != null) {
                                jSONObject2.put("url", c1gou.LIZIZ);
                            }
                            if (i == 302 && (map = c1gnmLIZ.LIZJ) != null && map.containsKey("Location") && (list = map.get("Location")) != null && !list.isEmpty()) {
                                jSONObject2.putOpt("url_302", list.get(0));
                            }
                        }
                        if (c1gou != null) {
                            jSONObject2.put("host", Uri.parse(c1gou.LIZIZ).getHost());
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.ad.tracker_c2s.C2STrackerMonitor", "monitorNetworkRequestStatus", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    C1GOZ.LIZ();
                }
                return c1gnmLIZ;
            }

            @Override // X.C1GOP
            public final C1GOU LIZIZ(C1GOU c1gou) {
                String strLIZ;
                C2STrackEvent c2STrackEvent = c1gou.LJ;
                String strReplace = c1gou.LIZIZ;
                try {
                    Map<String, String> mapLIZ = C2335871GOw.LIZ(strReplace, c2STrackEvent.LIZLLL);
                    if (mapLIZ != null) {
                        String strValueOf = String.valueOf(c2STrackEvent.LJIIIIZZ);
                        if (mapLIZ.containsKey("__TS__")) {
                            mapLIZ.put("__TS__", strValueOf);
                        }
                        if (mapLIZ.containsKey("{TS}")) {
                            mapLIZ.put("{TS}", strValueOf);
                        }
                    }
                    for (String str : mapLIZ.keySet()) {
                        String str2 = mapLIZ.get(str);
                        if (!TextUtils.isEmpty(str2)) {
                            strReplace = strReplace.replace(str, str2);
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ad.tracker_c2s.n.int17.MacroAndLogInterceptor", "interceptRequest", "java/lang/Throwable", ProfileManager.VERSION);
                    th.getMessage();
                }
                AbstractC2335701GOf abstractC2335701GOf = C2335721GOh.LJIIJJI().LJI;
                C1GOV c1gov = c1gou.LIZ;
                if (abstractC2335701GOf != null) {
                    strLIZ = abstractC2335701GOf.LIZ();
                } else {
                    strLIZ = "";
                }
                String strLIZ2 = C0H87.LIZ(strLIZ);
                if (!TextUtils.isEmpty(strLIZ2)) {
                    StringBuilder sb = new StringBuilder();
                    for (char c : strLIZ2.toCharArray()) {
                        if (c >= ' ' && c != 127) {
                            sb.append(c);
                        }
                    }
                    strLIZ2 = sb.toString();
                }
                c1gov.getClass();
                if (!TextUtils.isEmpty("User-Agent") && !TextUtils.isEmpty(strLIZ2)) {
                    if (c1gov.LIZJ == null) {
                        c1gov.LIZJ = new HashMap();
                    }
                    List listSingletonList = Collections.singletonList(strLIZ2);
                    if (!TextUtils.isEmpty("User-Agent") && listSingletonList != null && !listSingletonList.isEmpty()) {
                        if (c1gov.LIZJ == null) {
                            c1gov.LIZJ = new HashMap();
                        }
                        ((HashMap) c1gov.LIZJ).put("User-Agent", listSingletonList);
                    }
                }
                c1gov.LIZ = strReplace;
                return new C1GOU(c1gov);
            }
        });
        arrayList.add(new C1GOP(c2335661GOb) { // from class: X.1GOT
            @Override // X.C1GOP
            public final C1GOU LIZIZ(C1GOU c1gou) {
                String strReplace = c1gou.LIZIZ;
                Map<String, String> map = c1gou.LJ.LJIIJJI;
                if (map == null) {
                    return c1gou;
                }
                try {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        if (strReplace.contains(entry.getKey())) {
                            String strLIZJ = C0H87.LIZJ(entry.getValue());
                            if (!TextUtils.isEmpty(strLIZJ)) {
                                strReplace = strReplace.replace(entry.getKey(), strLIZJ);
                            }
                        }
                    }
                    C1GOV c1gov = c1gou.LIZ;
                    c1gov.LIZ = strReplace;
                    return new C1GOU(c1gov);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ad.tracker_c2s.n.int17.ContextMacroInterceptor", "interceptRequest", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return c1gou;
                }
            }
        });
        C20317814Vh c20317814Vh = C2335721GOh.LJIIJJI().LIZJ;
        if (c20317814Vh != null && c20317814Vh.LIZIZ) {
            arrayList.add(new C1GOP(c2335661GOb) { // from class: X.1GNI
                public static final ArrayList<String> LIZIZ = CollectionsKt__CollectionsKt.arrayListOf("__TS__", "{TS}", "__UA__", "{UA}");

                @Override // X.C1GOP
                public final C1GOU LIZIZ(C1GOU c1gou) {
                    String str;
                    if (c1gou != null) {
                        String url = c1gou.LIZIZ;
                        Iterator<String> it = LIZIZ.iterator();
                        while (true) {
                            str = null;
                            if (!it.hasNext()) {
                                break;
                            }
                            String next = it.next();
                            Intrinsics.checkExpressionValueIsNotNull(url, "url");
                            if (StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) next, false, 2, (Object) null)) {
                                str = next;
                                break;
                            }
                        }
                        String str2 = str;
                        if (str2 != null && str2.length() != 0) {
                            C21720219sj.LIZ.execute(new Runnable(c1gou, str2) { // from class: X.18N2
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Set<AbstractC1033140csn> set = C21720319sk.LIZ;
                                }
                            });
                        }
                    }
                    Intrinsics.checkExpressionValueIsNotNull(c1gou, "super.interceptRequest(request)");
                    return c1gou;
                }
            });
        }
        this.LIZ = arrayList;
        arrayList.add(c1gow);
    }
}
