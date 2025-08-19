package X;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostLiveService;
import com.bytedance.android.gamecp.hybrid_impl.jsb.GameGetExplainCardEnterRoomDataResultModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0PKI, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PKI extends AbstractC667270Pze<C0PKK, GameGetExplainCardEnterRoomDataResultModel> {
    public static JsonObject LJIIIIZZ(List list) throws JSONException {
        Object liveSettingsValue;
        Object objCreateFailure;
        Object objCreateFailure2;
        JSONObject jSONObject = new JSONObject();
        IHostLiveService liveService = HostProxy.getHostService().getLiveService();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C0PKL c0pkl = (C0PKL) it.next();
                String strLIZ = c0pkl.LIZ();
                if (strLIZ != null) {
                    String strLIZIZ = c0pkl.LIZIZ();
                    if (!Intrinsics.areEqual(strLIZIZ, "int") && !Intrinsics.areEqual(strLIZIZ, "double")) {
                        if (Intrinsics.areEqual(c0pkl.LIZIZ(), "bool")) {
                            liveSettingsValue = liveService.getLiveSettingsValue(strLIZ, Boolean.FALSE);
                        } else if (Intrinsics.areEqual(c0pkl.LIZIZ(), "string")) {
                            liveSettingsValue = liveService.getLiveSettingsValue(strLIZ, "");
                        } else {
                            liveSettingsValue = null;
                            if (Intrinsics.areEqual(c0pkl.LIZIZ(), "object")) {
                                String str = "{}";
                                String str2 = (String) liveService.getLiveSettingsValue(strLIZ, "{}");
                                if (str2 != null) {
                                    str = str2;
                                }
                                try {
                                    objCreateFailure2 = new JSONObject(str);
                                    Result.m1866constructorimpl(objCreateFailure2);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.a.g.hyb.js.GameGetExplainCardEnterRoomDataMethod", "con1tjob", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure2 = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure2);
                                }
                                if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                                    liveSettingsValue = objCreateFailure2;
                                }
                            } else if (Intrinsics.areEqual(c0pkl.LIZIZ(), "array")) {
                                String str3 = "[]";
                                String str4 = (String) liveService.getLiveSettingsValue(strLIZ, "[]");
                                if (str4 != null) {
                                    str3 = str4;
                                }
                                try {
                                    objCreateFailure = new JSONArray(str3);
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.b.a.g.hyb.js.GameGetExplainCardEnterRoomDataMethod", "con1tjar", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th2);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                                    liveSettingsValue = objCreateFailure;
                                }
                            }
                        }
                    } else {
                        liveSettingsValue = liveService.getLiveSettingsValue(strLIZ, 0);
                    }
                    jSONObject.put(strLIZ, liveSettingsValue);
                }
            }
        }
        JsonObject asJsonObject = GsonProtectorUtils.parse(new JsonParser(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).getAsJsonObject();
        Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
        return asJsonObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0117 A[Catch: all -> 0x0139, TryCatch #1 {all -> 0x0139, blocks: (B:44:0x010b, B:46:0x0117), top: B:71:0x010b }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v47, types: [T, com.google.gson.JsonObject] */
    /* JADX WARN: Type inference failed for: r0v63, types: [T, com.google.gson.JsonObject] */
    /* JADX WARN: Type inference failed for: r0v66, types: [T, com.google.gson.JsonObject] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [T, com.google.gson.JsonObject] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v4, types: [X.0PKI] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(java.lang.Object r30, com.bytedance.ies.web.jsbridge2.CallContext r31) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0PKI.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
    }

    public static void LJIIIZ(long j, String str, String str2) {
        InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
        if (interfaceC19606011gV != null) {
            interfaceC19606011gV.reportJsbInvokeEvent(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("jsbName", "game.getExplainCardEnterRoomData"), TuplesKt.to("status", str), TuplesKt.to(MiPushCommandMessage.KEY_REASON, str2), TuplesKt.to("jsbDuration", String.valueOf(SystemClock.elapsedRealtime() - j))));
        }
    }
}
