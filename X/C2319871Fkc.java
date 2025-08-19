package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mira.Mira;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mira.plugin.Plugin;
import com.bytedance.morpheus.mira.MiraMorpheusHelper;
import com.bytedance.morpheus.mira.download.PreDownloadManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.plugin.mira.AwemeMorpheusAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Fkc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2319871Fkc extends C2319901Fkf {
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1FkY] */
    public static synchronized void LIZ(AwemeMorpheusAdapter awemeMorpheusAdapter) {
        if (C2319901Fkf.LIZLLL) {
            return;
        }
        C2319901Fkf.LIZJ = awemeMorpheusAdapter;
        C2319901Fkf.LIZIZ = awemeMorpheusAdapter.LJII();
        C2319901Fkf.LIZ = new Object() { // from class: X.1FkY
            {
                final C459470HtG c459470HtGLIZ = C459470HtG.LIZ();
                synchronized (c459470HtGLIZ) {
                    if (!c459470HtGLIZ.LIZ) {
                        ((CopyOnWriteArrayList) C459140Hsj.LIZIZ().LIZ).add(new InterfaceC459150Hsk() { // from class: X.0HtF
                            @Override // X.InterfaceC459150Hsk
                            public void onPluginEvent(int i, String str, int i2, long j, Throwable th, long j2) {
                                if (i >= 22000 && i < 22999 && (th instanceof Exception)) {
                                    ((HashMap) c459470HtGLIZ.LIZJ).put(str, th);
                                }
                                C2319741FkP.LIZ().getClass();
                                C2319741FkP.LIZJ.LIZJ(i, str, i2, j, -1, th, j2, -1, null, null);
                            }
                        });
                        c459470HtGLIZ.LIZ = true;
                    }
                }
                Mira.LIZ(C2319901Fkf.LIZJ.LJII(), null);
                Mira.LIZLLL();
                if (C440040H7f.LIZJ(C2319901Fkf.LIZIZ) || C440040H7f.LIZLLL(C2319901Fkf.LIZIZ)) {
                    List<Plugin> listLJII = C458010Hqu.LIZIZ().LJII();
                    HashMap map = new HashMap();
                    Iterator it = ((ArrayList) listLJII).iterator();
                    while (it.hasNext()) {
                        Plugin plugin = (Plugin) it.next();
                        switch (plugin.n) {
                            case 2:
                                String str = plugin.a;
                                map.put(str, new C2320001Fkp(str, plugin.c, 4));
                                break;
                            case 3:
                            case 6:
                                MiraLogger.LIZ("mira/morpheus", String.format("LIFE_RESOLVE_FAILED name = %s ", plugin.a));
                                String str2 = plugin.a;
                                C2320001Fkp c2320001Fkp = new C2320001Fkp(str2, plugin.c, 6);
                                c2320001Fkp.LJI = -100;
                                map.put(str2, c2320001Fkp);
                                break;
                            case 4:
                            case 5:
                            case 7:
                            case 8:
                                String str3 = plugin.a;
                                map.put(str3, new C2320001Fkp(str3, plugin.c, 5));
                                break;
                            default:
                                String str4 = plugin.a;
                                map.put(str4, new C2320001Fkp(str4, plugin.c, 1));
                                break;
                        }
                    }
                    ((HashMap) C2320021Fkr.LIZ().LIZJ).putAll(map);
                    MiraMorpheusHelper.LIZIZ();
                    ((CopyOnWriteArrayList) C2320021Fkr.LIZ().LIZIZ).add(new InterfaceC2320041Fkt() { // from class: X.1Fku
                        @Override // X.InterfaceC2320041Fkt
                        public final void LIZ(C2320001Fkp c2320001Fkp2) {
                            Exception exc;
                            MiraLogger.LIZ("mira/morpheus", String.format("setupStatus name = %s , status = %d", c2320001Fkp2.LIZ, Integer.valueOf(c2320001Fkp2.LIZJ)));
                            if (c2320001Fkp2.LIZJ == 6 && (exc = c2320001Fkp2.LJIIIIZZ) != null) {
                                MiraLogger.LIZ("mira/morpheus", String.format("setupStatus ERROR name = %s , error = %s", c2320001Fkp2.LIZ, exc.toString()));
                            }
                            if (!C2319901Fkf.LIZJ.LIZIZ()) {
                                C2320081Fkx.LIZIZ().LIZ.put(c2320001Fkp2.LIZ, Integer.valueOf(c2320001Fkp2.LIZJ));
                            }
                        }
                    });
                }
                if (C440040H7f.LIZJ(C2319901Fkf.LIZIZ)) {
                    final C2319461Fjx c2319461FjxLIZ = C2319461Fjx.LIZ();
                    Application applicationLJII = C2319901Fkf.LIZJ.LJII();
                    c2319461FjxLIZ.getClass();
                    applicationLJII.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.1Fjy
                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityCreated(Activity activity, Bundle bundle) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityDestroyed(Activity activity) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityPaused(Activity activity) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityResumed(Activity activity) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityStopped(Activity activity) {
                            C2319461Fjx c2319461Fjx = c2319461FjxLIZ;
                            int i = c2319461Fjx.LIZ - 1;
                            c2319461Fjx.LIZ = i;
                            if (i == 0) {
                                c2319461Fjx.LIZIZ = true;
                                Iterator it2 = ((ArrayList) c2319461Fjx.LIZJ).iterator();
                                while (it2.hasNext()) {
                                    ((InterfaceC2319481Fjz) it2.next()).LIZJ();
                                }
                            }
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityStarted(Activity activity) {
                            C2319461Fjx c2319461Fjx = c2319461FjxLIZ;
                            if (c2319461Fjx.LIZ == 0) {
                                c2319461Fjx.LIZIZ = false;
                                if (!c2319461Fjx.LIZLLL) {
                                    Iterator it2 = ((ArrayList) c2319461Fjx.LIZJ).iterator();
                                    while (it2.hasNext()) {
                                        ((InterfaceC2319481Fjz) it2.next()).LIZIZ();
                                    }
                                    c2319461FjxLIZ.LIZLLL = true;
                                }
                                Iterator it3 = ((ArrayList) c2319461FjxLIZ.LIZJ).iterator();
                                while (it3.hasNext()) {
                                    ((InterfaceC2319481Fjz) it3.next()).LIZ();
                                }
                            }
                            c2319461FjxLIZ.LIZ++;
                        }
                    });
                    final C2320111Fl0 c2320111Fl0LJ = C2320111Fl0.LJ();
                    c2320111Fl0LJ.getClass();
                    c2320111Fl0LJ.LIZ = C2319901Fkf.LIZJ.LJII();
                    AbstractC2320241FlD abstractC2320241FlD = C2319901Fkf.LIZJ;
                    abstractC2320241FlD.getClass();
                    if (true ^ (abstractC2320241FlD instanceof AwemeMorpheusAdapter)) {
                        ((ArrayList) C2319461Fjx.LIZ().LIZJ).add(new InterfaceC2319481Fjz() { // from class: X.1Fk7
                            @Override // X.InterfaceC2319481Fjz
                            public final void LIZJ() {
                            }

                            @Override // X.InterfaceC2319481Fjz
                            public final void LIZIZ() {
                                c2320111Fl0LJ.LJIIIIZZ(1800L);
                            }

                            @Override // X.InterfaceC2319481Fjz
                            public final void LIZ() {
                                C2320111Fl0 c2320111Fl0 = c2320111Fl0LJ;
                                if (c2320111Fl0.LIZ != null) {
                                    MiraLogger.LIZ(C2320111Fl0.LJIIIZ, "asyncFetchPlugins start");
                                    C2320111Fl0.LJIIJ.execute(new RunnableC2320091Fky(c2320111Fl0));
                                }
                            }
                        });
                    }
                    PreDownloadManager.getInstance().initPrePlugins();
                    C2319741FkP c2319741FkPLIZ = C2319741FkP.LIZ();
                    c2319741FkPLIZ.getClass();
                    JSONArray jSONArray = new JSONArray();
                    Iterator it2 = ((ArrayList) C458010Hqu.LIZIZ().LJII()).iterator();
                    while (it2.hasNext()) {
                        Plugin plugin2 = (Plugin) it2.next();
                        if (plugin2.n >= 4) {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.putOpt("plugin_name", plugin2.a);
                                jSONObject.putOpt("version_code", Integer.valueOf(plugin2.c));
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.morpheus.mir.rep7.PluginReportManager", "reportInstalledPlugin", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            jSONArray.put(jSONObject);
                        }
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C2319741FkP.LIZJ.LIZIZ(jSONArray, jCurrentTimeMillis);
                    c2319741FkPLIZ.LIZ = jCurrentTimeMillis;
                }
            }
        };
        C2319901Fkf.LIZLLL = true;
    }
}
