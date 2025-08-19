package X;

import X.C465480I7b;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.monitor.NearbyBaseMonitorType;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I7b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C465480I7b<T extends C465480I7b<T>> implements InterfaceC976370bPE<T> {
    public final String LIZ;
    public final NearbyBaseMonitorType LIZIZ;
    public final Map<String, String> LIZJ;
    public final Map<String, String> LIZLLL;
    public final Map<String, String> LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("metricParameters: \n");
        sb.append(this.LIZLLL);
        sb.append("\ncategoryParameters: ");
        sb.append(this.LIZJ);
        sb.append("\nextraLogParameters: ");
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC976370bPE
    public void report() {
        int i = C976870bQ2.LIZIZ[this.LIZIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    Schedulers.io().scheduleDirect(new Runnable(this) { // from class: X.0H1h
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ C465480I7b<C465480I7b<Object>> a;

                        {
                            this.a = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            try {
                                JSONObject jSONObject = new JSONObject();
                                for (Map.Entry entry : ((HashMap) this.a.LIZJ).entrySet()) {
                                    jSONObject.put((String) entry.getKey(), (String) entry.getValue());
                                }
                                JSONObject jSONObject2 = new JSONObject();
                                for (Map.Entry entry2 : ((HashMap) this.a.LIZLLL).entrySet()) {
                                    jSONObject2.put((String) entry2.getKey(), (String) entry2.getValue());
                                }
                                JSONObject jSONObject3 = new JSONObject();
                                for (Map.Entry entry3 : ((HashMap) this.a.LJ).entrySet()) {
                                    jSONObject3.put((String) entry3.getKey(), (String) entry3.getValue());
                                }
                                ApmAgent.monitorEvent(this.a.LIZ, jSONObject, jSONObject2, jSONObject3);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas1.mon.NearbyBaseMonitorEvent$reportToSlardar$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    });
                    Schedulers.io().scheduleDirect(new Runnable(this) { // from class: X.0H1i
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ C465480I7b<C465480I7b<Object>> a;

                        {
                            this.a = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            try {
                                JSONObject jSONObject = new JSONObject();
                                for (Map.Entry entry : ((HashMap) this.a.LIZJ).entrySet()) {
                                    jSONObject.put((String) entry.getKey(), (String) entry.getValue());
                                }
                                for (Map.Entry entry2 : ((HashMap) this.a.LIZLLL).entrySet()) {
                                    jSONObject.put((String) entry2.getKey(), (String) entry2.getValue());
                                }
                                C1002310c54.LIZLLL(this.a.LIZ, jSONObject);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas1.mon.NearbyBaseMonitorEvent$reportToTea$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    });
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            Schedulers.io().scheduleDirect(new Runnable(this) { // from class: X.0H1h
                public CallbackRunnable _d_p;
                public final /* synthetic */ C465480I7b<C465480I7b<Object>> a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        for (Map.Entry entry : ((HashMap) this.a.LIZJ).entrySet()) {
                            jSONObject.put((String) entry.getKey(), (String) entry.getValue());
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        for (Map.Entry entry2 : ((HashMap) this.a.LIZLLL).entrySet()) {
                            jSONObject2.put((String) entry2.getKey(), (String) entry2.getValue());
                        }
                        JSONObject jSONObject3 = new JSONObject();
                        for (Map.Entry entry3 : ((HashMap) this.a.LJ).entrySet()) {
                            jSONObject3.put((String) entry3.getKey(), (String) entry3.getValue());
                        }
                        ApmAgent.monitorEvent(this.a.LIZ, jSONObject, jSONObject2, jSONObject3);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas1.mon.NearbyBaseMonitorEvent$reportToSlardar$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            });
            return;
        }
        Schedulers.io().scheduleDirect(new Runnable(this) { // from class: X.0H1i
            public CallbackRunnable _d_p;
            public final /* synthetic */ C465480I7b<C465480I7b<Object>> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                try {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry entry : ((HashMap) this.a.LIZJ).entrySet()) {
                        jSONObject.put((String) entry.getKey(), (String) entry.getValue());
                    }
                    for (Map.Entry entry2 : ((HashMap) this.a.LIZLLL).entrySet()) {
                        jSONObject.put((String) entry2.getKey(), (String) entry2.getValue());
                    }
                    C1002310c54.LIZLLL(this.a.LIZ, jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas1.mon.NearbyBaseMonitorEvent$reportToTea$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
    }

    @Override // X.InterfaceC976370bPE
    public final /* bridge */ /* synthetic */ C465480I7b LIZ(Map map, NearbyMonitorParameterType nearbyMonitorParameterType) {
        LIZLLL(map, nearbyMonitorParameterType);
        return this;
    }

    public C465480I7b(String eventName, NearbyBaseMonitorType type) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = eventName;
        this.LIZIZ = type;
        this.LIZJ = new HashMap();
        this.LIZLLL = new HashMap();
        this.LJ = new HashMap();
    }

    public final void LIZLLL(Map parameters, NearbyMonitorParameterType type) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C976870bQ2.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ((HashMap) this.LJ).putAll(parameters);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                ((HashMap) this.LIZJ).putAll(parameters);
            }
        } else {
            ((HashMap) this.LIZLLL).putAll(parameters);
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.basic.monitor.NearbyBaseMonitorEvent");
    }

    @Override // X.InterfaceC976370bPE
    public final /* bridge */ /* synthetic */ C465480I7b LIZIZ(String str, String str2, NearbyMonitorParameterType nearbyMonitorParameterType) {
        LIZJ(str, str2, nearbyMonitorParameterType);
        return this;
    }

    public final void LIZJ(String key, String str, NearbyMonitorParameterType type) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C976870bQ2.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ((HashMap) this.LJ).put(key, str);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                ((HashMap) this.LIZJ).put(key, str);
            }
        } else {
            ((HashMap) this.LIZLLL).put(key, str);
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.basic.monitor.NearbyBaseMonitorEvent");
    }
}
