package X;

import android.os.Process;
import com.bytedance.apm6.foundation.context.ApmContext;
import com.bytedance.apm6.util.ListUtils;
import com.bytedance.apm6.util.timetask.AsyncTaskManagerType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.IFdCheck;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jNq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1283030jNq {
    public static final C1283030jNq LJI = new C1283030jNq();
    public C1283100jNx LIZ;
    public volatile boolean LIZIZ;
    public volatile boolean LIZJ;
    public volatile boolean LIZLLL;
    public C1283020jNp LJ;
    public IFdCheck LJFF;

    public final synchronized void LIZ() {
        C1283100jNx c1283100jNx;
        if (this.LIZLLL && (c1283100jNx = this.LIZ) != null && c1283100jNx.LIZJ && !this.LIZJ) {
            this.LIZJ = true;
            C1267510iyo c1267510iyoLIZ = C1267510iyo.LIZ(AsyncTaskManagerType.LIGHT_WEIGHT);
            final long j = this.LIZ.LIZIZ;
            c1267510iyoLIZ.LJ(new AbstractRunnableC1267520iyp(j) { // from class: X.0jNr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final boolean zIsForeground;
                    C1283030jNq c1283030jNq = this.a;
                    if (c1283030jNq.LIZ != null) {
                        InterfaceC1282620jNB interfaceC1282620jNB = (InterfaceC1282620jNB) C1283360jON.LIZ(InterfaceC1282620jNB.class);
                        final int length = 0;
                        if (interfaceC1282620jNB != null) {
                            zIsForeground = interfaceC1282620jNB.isForeground();
                        } else {
                            zIsForeground = false;
                        }
                        try {
                            length = new File("/proc/" + Process.myPid() + "/fd").listFiles().length;
                            if (length > 0 && length < c1283030jNq.LIZ.LIZ) {
                                final List list = null;
                                C1283930jPI.LIZ(new AbstractC1283080jNv(length, list, zIsForeground) { // from class: X.0jNs
                                    public final int LIZIZ;
                                    public final List<String> LIZJ;
                                    public final boolean LIZLLL;

                                    @Override // X.AbstractC1283080jNv
                                    public final JSONObject LIZJ() {
                                        return null;
                                    }

                                    @Override // X.AbstractC1283080jNv
                                    public final String LJ() {
                                        return "fd";
                                    }

                                    @Override // X.InterfaceC1283950jPK
                                    public final boolean isValid() {
                                        return true;
                                    }

                                    @Override // X.AbstractC1283080jNv
                                    public final JSONObject LIZLLL() {
                                        return C0HTA.LIZ().LIZIZ();
                                    }

                                    @Override // X.AbstractC1283080jNv
                                    public final JSONObject LIZ() throws JSONException {
                                        String string;
                                        JSONObject jSONObject = new JSONObject();
                                        try {
                                            jSONObject.put("fd_count", this.LIZIZ);
                                            if (!ListUtils.LIZIZ(this.LIZJ)) {
                                                List<String> list2 = this.LIZJ;
                                                if (list2 == null) {
                                                    string = null;
                                                } else {
                                                    StringBuilder sb = new StringBuilder();
                                                    boolean z = true;
                                                    for (String str : list2) {
                                                        if (z) {
                                                            z = false;
                                                        } else {
                                                            sb.append("\n");
                                                        }
                                                        sb.append(str.toString());
                                                    }
                                                    string = sb.toString();
                                                }
                                                jSONObject.put("fd_detail", string);
                                                return jSONObject;
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.apm6.fd.FdEvent", "createRootJSONObject", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                        return jSONObject;
                                    }

                                    @Override // X.AbstractC1283080jNv
                                    public final JSONObject LIZIZ() throws JSONException {
                                        JSONObject jSONObject;
                                        try {
                                            jSONObject = new JSONObject();
                                            jSONObject.put(Scene.SCENE_SERVICE, C0HTA.LIZ().LJ());
                                            jSONObject.put("process_name", ApmContext.getCurrentProcessName());
                                            jSONObject.put("is_main_process", ApmContext.LJIIIIZZ());
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.b.apm6.per1.ba.mo.PerfBaseEvent", "getExtraStatus", "java/lang/Throwable", ProfileManager.VERSION);
                                            jSONObject = null;
                                        }
                                        if (jSONObject == null) {
                                            try {
                                                jSONObject = new JSONObject();
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.b.apm6.fd.FdEvent", "getExtraStatus", "java/lang/Exception", ProfileManager.VERSION);
                                                return jSONObject;
                                            }
                                        }
                                        jSONObject.put("is_front", this.LIZLLL);
                                        return jSONObject;
                                    }

                                    {
                                        this.LIZIZ = length;
                                        this.LIZJ = list;
                                        this.LIZLLL = zIsForeground;
                                    }
                                });
                                return;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.apm6.fd.FdCollector", "getFdCount", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        if (c1283030jNq.LJFF == null) {
                            c1283030jNq.LJFF = (IFdCheck) ServiceManager.getService(IFdCheck.class);
                        }
                        IFdCheck iFdCheck = c1283030jNq.LJFF;
                        if (iFdCheck != null) {
                            final List<String> fdList = iFdCheck.getFdList();
                            C1283930jPI.LIZ(new AbstractC1283080jNv(length, fdList, zIsForeground) { // from class: X.0jNs
                                public final int LIZIZ;
                                public final List<String> LIZJ;
                                public final boolean LIZLLL;

                                @Override // X.AbstractC1283080jNv
                                public final JSONObject LIZJ() {
                                    return null;
                                }

                                @Override // X.AbstractC1283080jNv
                                public final String LJ() {
                                    return "fd";
                                }

                                @Override // X.InterfaceC1283950jPK
                                public final boolean isValid() {
                                    return true;
                                }

                                @Override // X.AbstractC1283080jNv
                                public final JSONObject LIZLLL() {
                                    return C0HTA.LIZ().LIZIZ();
                                }

                                @Override // X.AbstractC1283080jNv
                                public final JSONObject LIZ() throws JSONException {
                                    String string;
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put("fd_count", this.LIZIZ);
                                        if (!ListUtils.LIZIZ(this.LIZJ)) {
                                            List<String> list2 = this.LIZJ;
                                            if (list2 == null) {
                                                string = null;
                                            } else {
                                                StringBuilder sb = new StringBuilder();
                                                boolean z = true;
                                                for (String str : list2) {
                                                    if (z) {
                                                        z = false;
                                                    } else {
                                                        sb.append("\n");
                                                    }
                                                    sb.append(str.toString());
                                                }
                                                string = sb.toString();
                                            }
                                            jSONObject.put("fd_detail", string);
                                            return jSONObject;
                                        }
                                    } catch (Exception e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.apm6.fd.FdEvent", "createRootJSONObject", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return jSONObject;
                                }

                                @Override // X.AbstractC1283080jNv
                                public final JSONObject LIZIZ() throws JSONException {
                                    JSONObject jSONObject;
                                    try {
                                        jSONObject = new JSONObject();
                                        jSONObject.put(Scene.SCENE_SERVICE, C0HTA.LIZ().LJ());
                                        jSONObject.put("process_name", ApmContext.getCurrentProcessName());
                                        jSONObject.put("is_main_process", ApmContext.LJIIIIZZ());
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.apm6.per1.ba.mo.PerfBaseEvent", "getExtraStatus", "java/lang/Throwable", ProfileManager.VERSION);
                                        jSONObject = null;
                                    }
                                    if (jSONObject == null) {
                                        try {
                                            jSONObject = new JSONObject();
                                        } catch (Exception e2) {
                                            CatcherTrace.reportThrowable(e2, "c.b.apm6.fd.FdEvent", "getExtraStatus", "java/lang/Exception", ProfileManager.VERSION);
                                            return jSONObject;
                                        }
                                    }
                                    jSONObject.put("is_front", this.LIZLLL);
                                    return jSONObject;
                                }

                                {
                                    this.LIZIZ = length;
                                    this.LIZJ = fdList;
                                    this.LIZLLL = zIsForeground;
                                }
                            });
                        }
                    }
                }
            });
        }
    }

    public final synchronized void LIZIZ(C1283100jNx c1283100jNx) {
        if (c1283100jNx == null) {
            return;
        }
        this.LIZ = c1283100jNx;
        if (C1284350jPy.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateConfig:");
            sb.append(c1283100jNx);
            C1284320jPv.LIZ("APM-FD", StringBuilderCache.release(sb));
        }
        LIZ();
    }
}
