package X;

import android.app.Activity;
import android.os.Process;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.BdTuringConfig;
import com.bytedance.bdturing.EventReport;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WMa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826090WMa {
    public static volatile C826090WMa LJI;
    public static final List<C826120WMd> LJII = new LinkedList();
    public static final List<C826110WMc> LJIIIIZZ = new LinkedList();
    public static final List<C826110WMc> LJIIIZ = new LinkedList();
    public static final Map<String, C826130WMe> LJIIJ = new ConcurrentHashMap();
    public static long LJIIJJI;
    public static long LJIIL;
    public int LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public long LJ;
    public boolean LJFF;

    public static C826090WMa LIZJ() {
        if (LJI == null) {
            synchronized (C826090WMa.class) {
                if (LJI == null) {
                    LJI = new C826090WMa();
                }
            }
        }
        return LJI;
    }

    public static String LIZ() {
        Activity topActivity;
        BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
        if (bdTuringConfig != null && (topActivity = bdTuringConfig.getTopActivity()) != null) {
            return topActivity.getClass().getName();
        }
        try {
            return ((C826120WMd) ((LinkedList) LJII).get(((LinkedList) r1).size() - 1)).LIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.senseless.PageTracer", "getCurrentPageName", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public static JSONObject LJFF() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("init_pid", LJIIJJI);
            jSONObject.put("pid", Process.myPid());
            jSONObject.put("init_time", LJIIL);
            jSONObject.put("life_cycle_register_time", C461630Hwk.LJ);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.senseless.PageTracer", "getRuntimeInfo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public static JSONObject LIZIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("page_history_count", ((LinkedList) LJII).size());
            jSONObject.put("touch_event_count", ((LinkedList) LJIIIIZZ).size());
            jSONObject.put("first_touch_event_count", ((LinkedList) LJIIIZ).size());
            jSONObject.put("page_profile_count", ((ConcurrentHashMap) LJIIJ).size());
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.senseless.PageTracer", "getDataProfile", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public final void LJI() {
        boolean zOptBoolean;
        try {
            if (this.LJFF) {
                return;
            }
            JSONObject jSONObjectLIZ = C0WLI.LIZ();
            boolean zOptBoolean2 = false;
            if (jSONObjectLIZ != null) {
                zOptBoolean = jSONObjectLIZ.optBoolean("collect_touch_event_pre", false);
            } else {
                zOptBoolean = false;
            }
            this.LIZJ = zOptBoolean;
            JSONObject jSONObjectLIZ2 = C0WLI.LIZ();
            if (jSONObjectLIZ2 != null) {
                zOptBoolean2 = jSONObjectLIZ2.optBoolean("collect_page_history_pre", false);
            }
            this.LIZLLL = zOptBoolean2;
            this.LJFF = true;
            LJIIJJI = Process.myPid();
            LJIIL = System.currentTimeMillis();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.senseless.PageTracer", "in", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static JSONArray LIZLLL() throws JSONException {
        JSONObject jSONObject;
        List<C826120WMd> list = LJII;
        if (list == null || list.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        int i = 0;
        while (true) {
            LinkedList linkedList = (LinkedList) LJII;
            if (i < linkedList.size()) {
                C826120WMd c826120WMd = (C826120WMd) linkedList.get(i);
                if (c826120WMd != null) {
                    if (i == linkedList.size() - 1 && c826120WMd.LIZLLL == null) {
                        C826130WMe c826130WMe = (C826130WMe) ((ConcurrentHashMap) LJIIJ).get(LIZ());
                        if (c826130WMe != null) {
                            C826110WMc c826110WMc = c826130WMe.LJFF;
                            if (c826110WMc != null) {
                                c826120WMd.LIZLLL = c826110WMc.LIZ();
                            }
                            C826110WMc c826110WMc2 = c826130WMe.LJI;
                            if (c826110WMc2 != null) {
                                c826120WMd.LJ = c826110WMc2.LIZ();
                            }
                            C826110WMc c826110WMc3 = c826130WMe.LJII;
                            if (c826110WMc3 != null) {
                                c826120WMd.LJFF = c826110WMc3.LIZ();
                            }
                            C826110WMc c826110WMc4 = c826130WMe.LJIIIIZZ;
                            if (c826110WMc4 != null) {
                                c826120WMd.LJI = c826110WMc4.LIZ();
                            }
                        }
                    }
                    try {
                        jSONObject = new JSONObject();
                    } catch (Exception e) {
                        e = e;
                        jSONObject = null;
                    }
                    try {
                        jSONObject.put("id", c826120WMd.LIZ);
                        jSONObject.put("et", c826120WMd.LIZIZ);
                        jSONObject.put("lt", c826120WMd.LIZJ);
                        C826110WMc c826110WMc5 = c826120WMd.LIZLLL;
                        if (c826110WMc5 != null) {
                            jSONObject.put("down", c826110WMc5.LIZIZ());
                        }
                        C826110WMc c826110WMc6 = c826120WMd.LJ;
                        if (c826110WMc6 != null) {
                            jSONObject.put("up", c826110WMc6.LIZIZ());
                        }
                        C826110WMc c826110WMc7 = c826120WMd.LJFF;
                        if (c826110WMc7 != null) {
                            jSONObject.put("move_1", c826110WMc7.LIZIZ());
                        }
                        C826110WMc c826110WMc8 = c826120WMd.LJI;
                        if (c826110WMc8 != null) {
                            jSONObject.put("move_2", c826110WMc8.LIZIZ());
                        }
                    } catch (Exception e2) {
                        e = e2;
                        CatcherTrace.reportThrowable(e, "c.b.bdt.senseless.PageRecord", "tjobj", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        jSONArray.put(jSONObject);
                        i++;
                    }
                    jSONArray.put(jSONObject);
                }
                i++;
            } else {
                return jSONArray;
            }
        }
    }

    public static JSONArray LJ() throws JSONException {
        int i;
        JSONArray jSONArray = new JSONArray();
        Map<String, C826130WMe> map = LJIIJ;
        if (map != null) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
            if (!concurrentHashMap.isEmpty()) {
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    C826130WMe c826130WMe = (C826130WMe) ((ConcurrentHashMap) LJIIJ).get(it.next());
                    if (c826130WMe != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("index", c826130WMe.LIZJ);
                            jSONObject.put("ts", c826130WMe.LIZ);
                            jSONObject.put("name", c826130WMe.LIZIZ);
                            if (c826130WMe.LIZLLL != null) {
                                JSONObject jSONObject2 = new JSONObject();
                                if (c826130WMe.LIZLLL.booleanValue()) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                jSONObject2.put("success", i);
                                jSONObject2.put("ts", c826130WMe.LJ);
                                jSONObject.put("touch_hook", jSONObject2);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.bdt.senseless.PageProfile", "tj", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        jSONArray.put(jSONObject);
                    }
                }
            }
        }
        return jSONArray;
    }

    public static void LJIIIIZZ(C826130WMe c826130WMe) {
        if (!TextUtils.isEmpty(c826130WMe.LIZIZ)) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LJIIJ;
            if (concurrentHashMap.size() > 80) {
                return;
            }
            concurrentHashMap.put(c826130WMe.LIZIZ, c826130WMe);
        }
    }

    public static JSONArray LJIIIZ(List list) {
        JSONArray jSONArray = new JSONArray();
        if (list != null && !list.isEmpty()) {
            int i = 0;
            while (true) {
                LinkedList linkedList = (LinkedList) list;
                if (i >= linkedList.size()) {
                    break;
                }
                jSONArray.put(((C826110WMc) linkedList.get(i)).LIZIZ());
                i++;
            }
        }
        return jSONArray;
    }

    public final void LJII(Activity activity) throws JSONException {
        InvocationHandler invocationHandler;
        if (activity == null || !this.LIZJ) {
            return;
        }
        String name = activity.getClass().getName();
        C826130WMe c826130WMe = (C826130WMe) ((ConcurrentHashMap) LJIIJ).get(name);
        if (c826130WMe == null) {
            c826130WMe = new C826130WMe(name, r0.size());
            LJIIIIZZ(c826130WMe);
        }
        try {
            final Window.Callback callback = activity.getWindow().getCallback();
            if (callback == null) {
                return;
            }
            if ((callback instanceof Proxy) && (invocationHandler = Proxy.getInvocationHandler(callback)) != null && (invocationHandler instanceof C0WMZ)) {
                return;
            }
            activity.getWindow().setCallback((Window.Callback) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(callback.getClass().getClassLoader(), new Class[]{Window.Callback.class}, new InvocationHandler(callback) { // from class: X.0WMZ
                public final Window.Callback a;

                {
                    this.a = callback;
                }

                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    try {
                        if ("dispatchTouchEvent".equals(method.getName()) && objArr != null && objArr.length > 0) {
                            Object obj2 = objArr[0];
                            if (obj2 instanceof MotionEvent) {
                                C826090WMa.LIZJ().onDispatchTouchEvent((MotionEvent) obj2);
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bdt.senseless.TouchEventProxy", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.a, objArr);
                }
            }));
            c826130WMe.LIZLLL = Boolean.TRUE;
            c826130WMe.LJ = System.currentTimeMillis();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.senseless.PageTracer", "replaceWindowCallback", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            c826130WMe.LIZLLL = Boolean.FALSE;
            c826130WMe.LJ = System.currentTimeMillis();
            String message = e.getMessage();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("key", "touch_intercept_fail");
                jSONObject.put("custom", message);
                EventReport.onEvent("turing_verify_sdk", jSONObject, null);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.bdt.EventReport", "hookTouchFail", "org/json/JSONException", ProfileManager.VERSION);
                C0WBP.LIZIZ(e2);
            }
        }
    }

    public void onDispatchTouchEvent(MotionEvent motionEvent) {
        if (this.LIZJ) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.LJ;
            if (jCurrentTimeMillis == j) {
                return;
            }
            long j2 = jCurrentTimeMillis - j;
            int actionMasked = motionEvent.getActionMasked();
            if (2 == actionMasked && j2 < 33.0d) {
                return;
            }
            this.LJ = jCurrentTimeMillis;
            C826110WMc c826110WMc = new C826110WMc();
            c826110WMc.LIZIZ = actionMasked;
            c826110WMc.LIZJ = motionEvent.getX();
            c826110WMc.LIZLLL = motionEvent.getY();
            c826110WMc.LJ = motionEvent.getTouchMajor();
            c826110WMc.LJFF = motionEvent.getPressure();
            c826110WMc.LIZ = jCurrentTimeMillis;
            LinkedList linkedList = (LinkedList) LJIIIZ;
            if (linkedList.size() < 100) {
                linkedList.add(c826110WMc);
            } else if (1 == actionMasked && linkedList.size() == 100) {
                linkedList.add(c826110WMc);
            }
            C826130WMe c826130WMe = (C826130WMe) ((ConcurrentHashMap) LJIIJ).get(LIZ());
            if (c826130WMe != null) {
                if (actionMasked == 0) {
                    c826130WMe.LJFF = c826110WMc;
                    c826130WMe.LJII = null;
                    c826130WMe.LJIIIIZZ = null;
                } else if (1 == actionMasked) {
                    c826130WMe.LJI = c826110WMc;
                } else if (2 == actionMasked) {
                    C826110WMc c826110WMc2 = c826130WMe.LJII;
                    if (c826110WMc2 == null) {
                        c826130WMe.LJII = c826110WMc;
                    } else if (c826130WMe.LJIIIIZZ == null && c826110WMc.LIZ - c826110WMc2.LIZ > 50) {
                        c826130WMe.LJIIIIZZ = c826110WMc;
                    }
                }
            }
            LinkedList linkedList2 = (LinkedList) LJIIIIZZ;
            if (linkedList2.size() >= 600) {
                linkedList2.remove(0);
            }
            linkedList2.add(c826110WMc);
        }
    }
}
