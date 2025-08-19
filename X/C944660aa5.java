package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.exception.NetworkErrorException;
import com.bytedance.android.live.core.monitor.LiveMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.core.monitor.trace.base.TraceMonitorConfig;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aa5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C944660aa5 extends C944720aaB {
    @Override // X.C944720aaB
    public final LiveMonitor LIZ() {
        final LiveMonitor liveMonitorLIZ = super.LIZ();
        Intrinsics.checkNotNull(liveMonitorLIZ);
        return new LiveMonitor(liveMonitorLIZ) { // from class: X.0aNV
            public final LiveMonitor LJIIIIZZ;

            @Override // com.bytedance.android.live.core.monitor.LiveMonitor
            public final void LIZ() throws JSONException {
                LiveMonitor liveMonitor;
                String str;
                String userId;
                String string;
                Room roomK6;
                String userId2;
                Boolean bool = NewBroadcastMonitor.LIZ;
                if (NewBroadcastMonitor.LJIIIIZZ(this.LJIIIIZZ.LIZ)) {
                    this.LJIIIIZZ.LIZ();
                }
                if (new SSettingKey<Boolean>() { // from class: X.0Opr
                    {
                        Boolean bool2 = Boolean.TRUE;
                    }
                }.getValue().booleanValue() && (str = (liveMonitor = this.LJIIIIZZ).LIZ) != null) {
                    String str2 = (String) ((LinkedHashMap) NewBroadcastMonitor.LJI).get(str);
                    if (str2 == null) {
                        str2 = "start_broadcast";
                    }
                    Object obj = ((LinkedHashMap) NewBroadcastMonitor.LJFF).get(str);
                    String str3 = "";
                    if (obj == null) {
                        obj = "";
                    }
                    C929660aBt c929660aBtLIZ = C929670aBu.LIZ(str, str2);
                    InterfaceC944590aZy interfaceC944590aZy = NewBroadcastMonitor.LIZIZ;
                    if (interfaceC944590aZy == null || (userId = interfaceC944590aZy.getUserId()) == null) {
                        userId = "";
                    }
                    c929660aBtLIZ.LJII = userId;
                    InterfaceC944590aZy interfaceC944590aZy2 = NewBroadcastMonitor.LIZIZ;
                    if (interfaceC944590aZy2 != null && (userId2 = interfaceC944590aZy2.getUserId()) != null) {
                        str3 = userId2;
                    }
                    c929660aBtLIZ.LJIIIIZZ = str3;
                    InterfaceC944590aZy interfaceC944590aZy3 = NewBroadcastMonitor.LIZIZ;
                    JSONObject jSONObject = null;
                    if (interfaceC944590aZy3 != null && (roomK6 = interfaceC944590aZy3.k6()) != null) {
                        string = Long.valueOf(roomK6.getId()).toString();
                    } else {
                        string = null;
                    }
                    c929660aBtLIZ.LJI = string;
                    c929660aBtLIZ.LIZJ = NewBroadcastMonitor.LIZLLL;
                    c929660aBtLIZ.LIZIZ(obj, "stage");
                    c929660aBtLIZ.LJ = "webcast_client_broadcast";
                    JSONObject jSONObject2 = liveMonitor.LIZJ;
                    c929660aBtLIZ.LIZLLL = jSONObject2.optString("log_id");
                    String strOptString = jSONObject2.optString("err_msg");
                    Intrinsics.checkNotNull(strOptString);
                    if (strOptString.length() > 0) {
                        c929660aBtLIZ.LJIIJ = strOptString;
                    } else {
                        c929660aBtLIZ.LJIIJ = jSONObject2.optString("status_msg");
                    }
                    jSONObject2.put("trace_event_type", str);
                    String strOptString2 = jSONObject2.optString("room_id");
                    Intrinsics.checkNotNull(strOptString2);
                    if (strOptString2.length() > 0) {
                        c929660aBtLIZ.LJI = strOptString2;
                    }
                    JSONObject jSONObject3 = liveMonitor.LIZLLL;
                    if (jSONObject3 != null) {
                        c929660aBtLIZ.LJIIIZ = Integer.valueOf(jSONObject3.optInt("status_code", 0));
                    }
                    if (C936890aNY.LIZ.getValue().booleanValue()) {
                        if (C1925007Zd.LIZ.getValue().booleanValue()) {
                            List<String> list = C936850aNU.LIZ;
                            C2237351Cao traceMeta = c929660aBtLIZ.LIZ();
                            JSONObject jSONObject4 = liveMonitor.LIZLLL;
                            JSONObject jSONObject5 = liveMonitor.LJ;
                            JSONObject jSONObject6 = liveMonitor.LIZJ;
                            Intrinsics.checkNotNullParameter(traceMeta, "traceMeta");
                            if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                                TraceMonitorConfig traceMonitorConfig = C914880Zo3.LIZ;
                                TraceMonitor.LJI(traceMeta, jSONObject4, jSONObject5, jSONObject6);
                                return;
                            }
                            String str4 = (String) ((LinkedHashMap) NewBroadcastMonitor.LJIIJ).get(traceMeta.LIZ);
                            if (!Intrinsics.areEqual(C936850aNU.LIZLLL, str4)) {
                                C936850aNU.LIZJ();
                            }
                            if (NewBroadcastMonitor.LJIIIIZZ(traceMeta.LIZ)) {
                                if (jSONObject6 != null) {
                                    jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject6));
                                }
                            } else {
                                jSONObject = jSONObject6;
                            }
                            if (str4 != null && str4.length() > 0) {
                                if (jSONObject6 != null) {
                                    C936850aNU.LJII = jSONObject6;
                                }
                                C936850aNU.LIZLLL = str4;
                                if (jSONObject != null) {
                                    Iterator<T> it = C936850aNU.LIZ.iterator();
                                    while (it.hasNext()) {
                                        jSONObject.remove((String) it.next());
                                    }
                                    jSONObject.remove("trace_event_type");
                                }
                                C936850aNU.LJI = traceMeta;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(C936850aNU.LJIIIIZZ);
                                sb.append('_');
                                sb.append(traceMeta.LIZ);
                                String strRelease = StringBuilderCache.release(sb);
                                Map<String, C936880aNX> map = C936850aNU.LJFF;
                                C936880aNX c936880aNX = new C936880aNX();
                                c936880aNX.LIZ = jSONObject4;
                                c936880aNX.LIZIZ = jSONObject5;
                                c936880aNX.LIZJ = jSONObject;
                                Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                                map.put(strRelease, c936880aNX);
                                int i = C936850aNU.LJIIIIZZ + 1;
                                C936850aNU.LJIIIIZZ = i;
                                if (i < 10) {
                                    return;
                                }
                                C936850aNU.LIZJ();
                                return;
                            }
                            C936850aNU.LIZ(traceMeta, jSONObject4, jSONObject5, jSONObject);
                            return;
                        }
                        List<String> list2 = C936850aNU.LIZ;
                        C2237351Cao traceMeta2 = c929660aBtLIZ.LIZ();
                        JSONObject jSONObject7 = liveMonitor.LIZLLL;
                        JSONObject jSONObject8 = liveMonitor.LJ;
                        JSONObject jSONObject9 = liveMonitor.LIZJ;
                        Intrinsics.checkNotNullParameter(traceMeta2, "traceMeta");
                        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                            TraceMonitorConfig traceMonitorConfig2 = C914880Zo3.LIZ;
                            TraceMonitor.LJI(traceMeta2, jSONObject7, jSONObject8, jSONObject9);
                            return;
                        }
                        String str5 = (String) ((LinkedHashMap) NewBroadcastMonitor.LJIIJ).get(traceMeta2.LIZ);
                        if (!Intrinsics.areEqual(C936850aNU.LIZLLL, str5)) {
                            C936850aNU.LIZJ();
                        }
                        if (jSONObject9 != null) {
                            jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject9));
                        }
                        if (str5 != null && str5.length() > 0) {
                            if (jSONObject9 != null) {
                                C936850aNU.LJII = jSONObject9;
                            }
                            C936850aNU.LIZLLL = str5;
                            if (jSONObject != null) {
                                Iterator<T> it2 = C936850aNU.LIZ.iterator();
                                while (it2.hasNext()) {
                                    jSONObject.remove((String) it2.next());
                                }
                                jSONObject.remove("trace_event_type");
                            }
                            C936850aNU.LJI = traceMeta2;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(C936850aNU.LJIIIIZZ);
                            sb2.append('_');
                            sb2.append(traceMeta2.LIZ);
                            String strRelease2 = StringBuilderCache.release(sb2);
                            Map<String, JSONObject> map2 = C936850aNU.LJ;
                            JSONObject jSONObject10 = new JSONObject();
                            jSONObject10.put("timestamp", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss_SSS", Locale.CHINA).format(Long.valueOf(System.currentTimeMillis())));
                            jSONObject10.put("metric", jSONObject8);
                            jSONObject10.put("category", jSONObject7);
                            if (jSONObject != null) {
                                jSONObject10.put(MiPushMessage.KEY_EXTRA, jSONObject);
                            }
                            map2.put(strRelease2, jSONObject10);
                            int i2 = C936850aNU.LJIIIIZZ + 1;
                            C936850aNU.LJIIIIZZ = i2;
                            if (i2 < 10) {
                                return;
                            }
                            C936850aNU.LIZJ();
                            return;
                        }
                        C936850aNU.LIZ(traceMeta2, jSONObject7, jSONObject8, jSONObject);
                        return;
                    }
                    C2237351Cao traceMeta3 = c929660aBtLIZ.LIZ();
                    JSONObject jSONObject11 = liveMonitor.LIZLLL;
                    JSONObject jSONObject12 = liveMonitor.LJ;
                    JSONObject jSONObject13 = liveMonitor.LIZJ;
                    TraceMonitorConfig traceMonitorConfig3 = C914880Zo3.LIZ;
                    Intrinsics.checkNotNullParameter(traceMeta3, "traceMeta");
                    TraceMonitor.LJI(traceMeta3, jSONObject11, jSONObject12, jSONObject13);
                }
            }

            {
                Intrinsics.checkNotNullParameter(liveMonitorLIZ, "liveMonitor");
                this.LJIIIIZZ = liveMonitorLIZ;
            }
        };
    }

    public final void LJIILL(Throwable th) {
        int errorCode;
        if (th == null) {
            return;
        }
        if (th instanceof CustomApiServerException) {
            CustomApiServerException customApiServerException = (CustomApiServerException) th;
            LJIIIIZZ(customApiServerException.getXTtLogId(), "log_id");
            LJIILIIL(customApiServerException.getErrorCode());
            LJIIIIZZ(customApiServerException.getErrorMsg(), "err_msg");
            LJIIIIZZ(customApiServerException.getMessage(), "err_msg_detail");
            return;
        }
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            LJIILIIL(apiServerException.getErrorCode());
            LJIIIIZZ(apiServerException.getErrorMsg(), "err_msg");
            LJIIIIZZ(apiServerException.getMessage(), "err_msg_detail");
            return;
        }
        if (th instanceof ApiException) {
            ApiException apiException = (ApiException) th;
            if (apiException.getErrorCode() != 0) {
                errorCode = apiException.getErrorCode();
            } else {
                errorCode = -998;
            }
            LJIILIIL(errorCode);
            LJIIIIZZ("api exception", "err_msg");
            LJIIIIZZ(apiException.getMessage(), "err_msg_detail");
            return;
        }
        if (th instanceof NetworkErrorException) {
            NetworkErrorException networkErrorException = (NetworkErrorException) th;
            int i = networkErrorException.statusCode;
            if (i == 0) {
                i = -997;
            }
            LJIILIIL(i);
            LJIIIIZZ("network error", "err_msg");
            LJIIIIZZ(networkErrorException.getMessage(), "err_msg_detail");
            return;
        }
        if (th instanceof NetworkNotAvailabeException) {
            NetworkNotAvailabeException networkNotAvailabeException = (NetworkNotAvailabeException) th;
            LJIILIIL(networkNotAvailabeException.getCronetInternalErrorCode());
            LJIIIIZZ("network not available", "err_msg");
            LJIIIIZZ(networkNotAvailabeException.getMessage(), "err_msg_detail");
            return;
        }
        LJIILIIL(-999);
        LJIIIIZZ(th.getClass().getSimpleName(), "err_msg");
        LJIIIIZZ(th.getMessage(), "err_msg_detail");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C944660aa5(String serviceName, LiveTracingMonitor.EventModule eventModule) {
        super(serviceName, eventModule);
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
    }
}
