package X;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.gamedetail.page.root.GameDetailPreRequestUtil;
import com.bytedance.android.gamecp.business.gamedetail.page.root.NetUnavailableException;
import com.bytedance.android.gamecp.business.gamedetail.util.GameDetailNetDispatchForceUtil;
import com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.Pair;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.internal.ALambdaS215S1100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11km, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19632511km {
    /* JADX WARN: Type inference failed for: r1v3, types: [X.11ks] */
    public static C19633011kr LIZIZ(Bundle bundle) {
        final C19633011kr c19633011kr = new C19633011kr();
        GameCPLogger.LIZJ("AudienceGameDetailRequest", "开始并发请求");
        C19619511ig launchParams = C19622211j7.LIZ(bundle, true);
        c19633011kr.LIZ = launchParams;
        final InterfaceC19635711lI interfaceC19635711lI = null;
        final C19632911kq c19632911kq = new C19632911kq(launchParams, ProfileManager.VERSION, null, 4);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        c19633011kr.LIZIZ = C19635611lH.LIZ(c19632911kq, new InterfaceC19635711lI<Pair<? extends JSONObject, ? extends C19626811jr>>() { // from class: X.11lE
            @Override // X.InterfaceC19635711lI
            public final void LIZ(C19632911kq params) {
                Intrinsics.checkNotNullParameter(params, "params");
                GameDetailNetDispatchForceUtil.LIZ.LIZ();
                InterfaceC19635711lI<Pair<JSONObject, C19626811jr>> interfaceC19635711lI2 = interfaceC19635711lI;
                if (interfaceC19635711lI2 != null) {
                    interfaceC19635711lI2.LIZ(params);
                }
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [T, X.11lW] */
            @Override // X.InterfaceC19635711lI
            public final void LIZJ(C19632911kq params) {
                Intrinsics.checkNotNullParameter(params, "params");
                Ref.ObjectRef<C19637111lW> objectRef2 = objectRef;
                String str = c19632911kq.LIZ.LJJIJ;
                if (str == null) {
                    str = "";
                }
                objectRef2.element = new C19637111lW(str);
                C19637111lW c19637111lW = objectRef.element;
                if (c19637111lW != null) {
                    FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
                    FMPMonitorTracker.LJIIIZ(SystemClock.elapsedRealtime(), c19637111lW.LIZ, "net_begin", "net_duration", false);
                }
                InterfaceC19635711lI<Pair<JSONObject, C19626811jr>> interfaceC19635711lI2 = interfaceC19635711lI;
                if (interfaceC19635711lI2 != null) {
                    interfaceC19635711lI2.LIZJ(params);
                }
            }

            @Override // X.InterfaceC19635711lI
            public final void LJ(C19632911kq params, String str) {
                String str2;
                Intrinsics.checkNotNullParameter(params, "params");
                C19637111lW c19637111lW = objectRef.element;
                if (c19637111lW != null) {
                    if (str == null) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    FMPMonitorTracker.LIZ(FMPMonitorTracker.LIZ, c19637111lW.LIZ, "net_log_id", str2, false, 24);
                    FMPMonitorTracker.LJII(SystemClock.elapsedRealtime(), c19637111lW.LIZ, "net_begin");
                    FMPMonitorTracker.LJIIIZ(SystemClock.elapsedRealtime(), c19637111lW.LIZ, "json_begin", "json_duration", false);
                }
                InterfaceC19635711lI<Pair<JSONObject, C19626811jr>> interfaceC19635711lI2 = interfaceC19635711lI;
                if (interfaceC19635711lI2 != null) {
                    interfaceC19635711lI2.LJ(params, str);
                }
            }

            @Override // X.InterfaceC19636111lM
            public final void LJFF(C19632911kq params, Object obj) {
                Intrinsics.checkNotNullParameter(params, "params");
                C19637111lW c19637111lW = objectRef.element;
                if (c19637111lW != null) {
                    FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
                    FMPMonitorTracker.LJII(SystemClock.elapsedRealtime(), c19637111lW.LIZ, "dispatch_begin");
                }
                InterfaceC19635711lI<Pair<JSONObject, C19626811jr>> interfaceC19635711lI2 = interfaceC19635711lI;
                if (interfaceC19635711lI2 != null) {
                    interfaceC19635711lI2.LJFF(params, obj);
                }
            }

            @Override // X.InterfaceC19636111lM
            public final void LIZIZ(C19632911kq params, Throwable th) {
                Throwable th2;
                String str;
                Intrinsics.checkNotNullParameter(params, "params");
                C19637111lW c19637111lW = objectRef.element;
                if (c19637111lW != null) {
                    if (th == null) {
                        th2 = new Throwable();
                    } else {
                        th2 = th;
                    }
                    if (!(th2 instanceof NetUnavailableException)) {
                        if (th2 instanceof JSONException) {
                            str = "json_error";
                        } else {
                            str = "net_error";
                        }
                        FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
                        FMPMonitorTracker.LJII(SystemClock.elapsedRealtime(), c19637111lW.LIZ, "net_begin");
                        FMPMonitorTracker.LIZ(fMPMonitorTracker, c19637111lW.LIZ, "net_error_code", String.valueOf(C19713611xr.LIZ(th2)), true, 16);
                        FMPMonitorTracker.LIZ(fMPMonitorTracker, c19637111lW.LIZ, "net_error_msg", String.valueOf(C19713611xr.LIZLLL(th2)), true, 16);
                        fMPMonitorTracker.LJIILLIIL(c19637111lW.LIZ, str);
                    }
                }
                InterfaceC19635711lI<Pair<JSONObject, C19626811jr>> interfaceC19635711lI2 = interfaceC19635711lI;
                if (interfaceC19635711lI2 != null) {
                    interfaceC19635711lI2.LIZIZ(params, th);
                }
            }

            @Override // X.InterfaceC19635711lI
            public final Pair<? extends JSONObject, ? extends C19626811jr> LIZLLL(C19632911kq params, Object obj) throws JSONException {
                Pair<JSONObject, C19626811jr> pair;
                Intrinsics.checkNotNullParameter(params, "params");
                InterfaceC19635711lI<Pair<JSONObject, C19626811jr>> interfaceC19635711lI2 = interfaceC19635711lI;
                C19638211lh c19638211lhLIZJ = null;
                if (interfaceC19635711lI2 == null || (pair = interfaceC19635711lI2.LIZLLL(params, obj)) == null) {
                    JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(obj);
                    if (jSONObjectAnyToJSONObject.has("data")) {
                        String string = JSONObjectProtectorUtils.getString(jSONObjectAnyToJSONObject, "data");
                        if (!TextUtils.isEmpty(string)) {
                            JSONObject jSONObject = new JSONObject(string);
                            C19626811jr c19626811jrLIZ = C19632511km.LIZ(params, jSONObject);
                            if (c19626811jrLIZ != null) {
                                c19638211lhLIZJ = c19626811jrLIZ.LIZJ();
                            }
                            C19619511ig launchParams2 = c19632911kq.LIZ;
                            Intrinsics.checkNotNullParameter(launchParams2, "launchParams");
                            if (c19638211lhLIZJ != null) {
                                c19638211lhLIZJ.LJIIIIZZ = Intrinsics.areEqual(c19638211lhLIZJ.LJII(), Boolean.TRUE);
                            }
                            pair = new Pair<>(jSONObject, c19626811jrLIZ);
                        } else {
                            throw new JSONException("response data.data.content == null");
                        }
                    } else {
                        throw new JSONException("response data.data == null");
                    }
                }
                C19637111lW c19637111lW = objectRef.element;
                if (c19637111lW != null) {
                    FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
                    FMPMonitorTracker.LJII(SystemClock.elapsedRealtime(), c19637111lW.LIZ, "json_begin");
                    FMPMonitorTracker.LJIIIZ(SystemClock.elapsedRealtime(), c19637111lW.LIZ, "dispatch_begin", "dispatch_duration", true);
                }
                GameDetailNetDispatchForceUtil.LIZ.LIZIZ();
                return pair;
            }
        });
        c19633011kr.LIZJ = C19635611lH.LIZ(new C19632911kq(launchParams, "2", null, 4), new InterfaceC19635711lI<JSONObject>() { // from class: X.11lD
            @Override // X.InterfaceC19635711lI
            public final void LIZ(C19632911kq params) {
                Intrinsics.checkNotNullParameter(params, "params");
                InterfaceC19635711lI<JSONObject> interfaceC19635711lI2 = interfaceC19635711lI;
                if (interfaceC19635711lI2 != null) {
                    interfaceC19635711lI2.LIZ(params);
                }
            }

            @Override // X.InterfaceC19635711lI
            public final void LIZJ(C19632911kq params) {
                Intrinsics.checkNotNullParameter(params, "params");
                String str = params.LIZ.LJJIJ;
                if (str != null) {
                    FMPMonitorTracker.LJIIIZ(SystemClock.elapsedRealtime(), str, "custom_page_net_begin", "custom_page_net_duration", true);
                }
                InterfaceC19635711lI<JSONObject> interfaceC19635711lI2 = interfaceC19635711lI;
                if (interfaceC19635711lI2 != null) {
                    interfaceC19635711lI2.LIZJ(params);
                }
            }

            @Override // X.InterfaceC19636111lM
            public final void LIZIZ(C19632911kq params, Throwable th) {
                Intrinsics.checkNotNullParameter(params, "params");
                String str = params.LIZ.LJJIJ;
                if (str != null) {
                    FMPMonitorTracker.LJII(SystemClock.elapsedRealtime(), str, "custom_page_dispatch_begin");
                }
                InterfaceC19635711lI<JSONObject> interfaceC19635711lI2 = interfaceC19635711lI;
                if (interfaceC19635711lI2 != null) {
                    interfaceC19635711lI2.LIZIZ(params, th);
                }
            }

            @Override // X.InterfaceC19636111lM
            public final void LJFF(C19632911kq params, Object obj) {
                Intrinsics.checkNotNullParameter(params, "params");
                String str = params.LIZ.LJJIJ;
                if (str != null) {
                    FMPMonitorTracker.LJII(SystemClock.elapsedRealtime(), str, "custom_page_dispatch_begin");
                }
                InterfaceC19635711lI<JSONObject> interfaceC19635711lI2 = interfaceC19635711lI;
                if (interfaceC19635711lI2 != null) {
                    interfaceC19635711lI2.LJFF(params, obj);
                }
            }

            @Override // X.InterfaceC19635711lI
            public final void LJ(C19632911kq params, String str) {
                String str2;
                Intrinsics.checkNotNullParameter(params, "params");
                String str3 = params.LIZ.LJJIJ;
                if (str3 != null) {
                    FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
                    FMPMonitorTracker.LJII(SystemClock.elapsedRealtime(), str3, "custom_page_net_begin");
                    if (str == null) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    FMPMonitorTracker.LIZ(fMPMonitorTracker, str3, "custom_page_net_log_id", str2, false, 24);
                }
                InterfaceC19635711lI<JSONObject> interfaceC19635711lI2 = interfaceC19635711lI;
                if (interfaceC19635711lI2 != null) {
                    interfaceC19635711lI2.LJ(params, str);
                }
            }

            @Override // X.InterfaceC19635711lI
            public final JSONObject LIZLLL(C19632911kq params, Object obj) {
                JSONObject jSONObjectOptJSONObject;
                Intrinsics.checkNotNullParameter(params, "params");
                String str = params.LIZ.LJJIJ;
                if (str != null) {
                    FMPMonitorTracker.LJIIIZ(SystemClock.elapsedRealtime(), str, "custom_page_json_begin", "custom_page_json_duration", true);
                }
                InterfaceC19635711lI<JSONObject> interfaceC19635711lI2 = interfaceC19635711lI;
                if (interfaceC19635711lI2 == null || (jSONObjectOptJSONObject = interfaceC19635711lI2.LIZLLL(params, obj)) == null) {
                    jSONObjectOptJSONObject = new JSONObject(JSONObjectProtectorUtils.getString(FastJSONObject.anyToJSONObject(obj), "data")).optJSONObject("structure");
                }
                String str2 = params.LIZ.LJJIJ;
                if (str2 != null) {
                    FMPMonitorTracker.LJII(SystemClock.elapsedRealtime(), str2, "custom_page_json_begin");
                    FMPMonitorTracker.LJIIIZ(SystemClock.elapsedRealtime(), str2, "custom_page_dispatch_begin", "custom_page_dispatch_duration", true);
                }
                return jSONObjectOptJSONObject;
            }
        });
        boolean z = GameDetailPreRequestUtil.LIZ;
        ?? r1 = new InterfaceC19633711ky() { // from class: X.11ks
            @Override // X.InterfaceC19633711ky
            public final void LIZIZ(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.InterfaceC19633711ky
            public final void LIZ(C19633411kv cacheData) {
                Intrinsics.checkNotNullParameter(cacheData, "cacheData");
                C19633011kr c19633011kr2 = c19633011kr;
                c19633011kr2.LIZLLL = cacheData;
                C19619511ig c19619511ig = c19633011kr2.LIZ;
                if (c19619511ig != null) {
                    c19619511ig.LJJLJLI = cacheData;
                }
            }
        };
        Intrinsics.checkNotNullParameter(launchParams, "launchParams");
        C19633311ku c19633311ku = new C19633311ku(launchParams, r1);
        if (!GameDetailPreRequestUtil.LJIIIZ) {
            GameDetailPreRequestUtil.LJIIIZ("缓存读取 null, isEnableCache() = false");
            c19633311ku.LIZIZ("switch is close");
            return c19633011kr;
        }
        if (!launchParams.LJJIJL) {
            GameDetailPreRequestUtil.LJIIIZ("缓存读取 null, isEnableCacheData = false");
            c19633311ku.LIZIZ("resource not support cache");
            return c19633011kr;
        }
        C19633411kv c19633411kvLJII = GameDetailPreRequestUtil.LJII(GameDetailPreRequestUtil.LJFF(launchParams));
        if (c19633411kvLJII != null) {
            GameDetailPreRequestUtil.LJIIIZ("命中内存缓存， 资源ID");
            c19633311ku.LIZ(c19633411kvLJII);
            return c19633011kr;
        }
        String strLJ = GameDetailPreRequestUtil.LJ(launchParams);
        C19633411kv c19633411kvLJII2 = GameDetailPreRequestUtil.LJII(strLJ);
        if (c19633411kvLJII2 != null) {
            GameDetailPreRequestUtil.LJIIIZ("命中内存缓存");
            c19633311ku.LIZ(c19633411kvLJII2);
            return c19633011kr;
        }
        ThreadsKt.thread$default(false, false, null, null, 0, new ALambdaS215S1100000_39(strLJ, c19633311ku, 19), 31, null);
        return c19633011kr;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d9 A[Catch: all -> 0x01ed, TryCatch #1 {all -> 0x01ed, blocks: (B:45:0x00c7, B:47:0x00d9, B:51:0x00e6, B:53:0x00ec, B:55:0x00f2, B:56:0x00fd, B:58:0x011a, B:60:0x0123, B:62:0x0129, B:65:0x0131), top: B:115:0x00c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C19626811jr LIZ(X.C19632911kq r16, org.json.JSONObject r17) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19632511km.LIZ(X.11kq, org.json.JSONObject):X.11jr");
    }
}
