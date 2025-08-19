package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.network.NetworkWrapper;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* renamed from: X.14wu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20472114wu {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final String str, final String str2, final int i, final JSONObject jSONObject, final InterfaceC20472414wx interfaceC20472414wx, final boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uploadTime, token = ");
        sb.append(str);
        sb.append(", key = ");
        sb.append(str2);
        sb.append(", reportInterval = ");
        sb.append(i);
        sb.append(", isRetry = ");
        sb.append(z);
        LuckyDogLogger.d("LuckyTaskTimerReqManager", StringBuilderCache.release(sb));
        LuckyDogApiConfigManager.INSTANCE.execute(new Runnable() { // from class: X.14wv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strRelease;
                int iOptInt;
                C20486614zF c20486614zFLIZ;
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("task_token", str);
                    jSONObject2.put("key", str2);
                    jSONObject2.put("report_interval", i);
                    String strBody = NetworkWrapper.executePostAddTag("https://polaris.zijieapi.com/luckycat/crossover/v:version/get_timer_widget/", jSONObject2, true).body();
                    iOptInt = -1;
                    if (!TextUtils.isEmpty(strBody)) {
                        JSONObject jSONObject3 = new JSONObject(strBody);
                        iOptInt = jSONObject3.optInt("err_no", -1);
                        if (iOptInt == 0) {
                            JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("data");
                            Gson gson = new Gson();
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                            if (jSONObjectOptJSONObject != null) {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                            }
                            C20472314ww c20472314ww = (C20472314ww) gson.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C20472314ww.class);
                            if (jSONObject != null && c20472314ww != null && (c20486614zFLIZ = c20472314ww.LIZ()) != null && c20486614zFLIZ.LJIIIZ() != null) {
                                Uri.Builder builderBuildUpon = Uri.parse(c20472314ww.LIZ().LJIIIZ()).buildUpon();
                                Iterator<String> itKeys = jSONObject.keys();
                                Intrinsics.checkExpressionValueIsNotNull(itKeys, "reflowSchemaExtra.keys()");
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    String string = JSONObjectProtectorUtils.getString(jSONObject, next);
                                    if (string != null) {
                                        builderBuildUpon.appendQueryParameter(next, string);
                                    }
                                }
                                c20472314ww.LIZ().LJIILJJIL(builderBuildUpon.build().toString());
                            }
                            interfaceC20472414wx.LIZ(c20472314ww);
                            return;
                        }
                        strRelease = jSONObject3.optString("err_tips");
                        Intrinsics.checkExpressionValueIsNotNull(strRelease, "res.optString(\"err_tips\")");
                    } else {
                        strRelease = "response is empty";
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.tasktimer.LuckyTaskTimerReqManager$getTimerPendant$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("throw ");
                    sb2.append(th.getMessage());
                    strRelease = StringBuilderCache.release(sb2);
                    iOptInt = -2;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("getTimePendant callback errCode = ");
                sb3.append(iOptInt);
                sb3.append(", errMsg = ");
                sb3.append(strRelease);
                LuckyDogLogger.i("LuckyTaskTimerReqManager", StringBuilderCache.release(sb3));
                if (!z && iOptInt != 19010) {
                    LuckyDogLogger.i("LuckyTaskTimerReqManager", "retry getTimePendant");
                    C20472114wu.LIZ(str, str2, i, jSONObject, interfaceC20472414wx, true);
                } else {
                    LuckyDogLogger.i("LuckyTaskTimerReqManager", "getTimePendant callback");
                    interfaceC20472414wx.onFail(iOptInt, strRelease);
                }
            }
        });
    }

    public static void LIZIZ(final String str, final long j, final int i, final int i2, final String str2, final String str3, final InterfaceC20471914ws interfaceC20471914ws, final boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uploadTime, token = ");
        sb.append(str);
        sb.append(", uniqueId = ");
        sb.append(j);
        sb.append(", isRetry = ");
        sb.append(z);
        LuckyDogLogger.d("LuckyTaskTimerReqManager", StringBuilderCache.release(sb));
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        LuckyDogApiConfigManager.INSTANCE.execute(new Runnable() { // from class: X.14wr
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.String] */
            /* JADX WARN: Type inference failed for: r1v15, types: [T, java.lang.Object, java.lang.String] */
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("namespace", str2);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("token", str);
                    jSONObject.put("unique_id", j);
                    jSONObject.put("current_times", i);
                    jSONObject.put("task_token_type", i2);
                    jSONObject.put("reward_biz_extra", str3);
                    String str4 = (String) NetworkWrapper.LIZJ("https://polaris.zijieapi.com/luckycat/crossover/v:version/task_center_ack_time/", linkedHashMap, jSONObject).body();
                    if (!TextUtils.isEmpty(str4)) {
                        JSONObject jSONObject2 = new JSONObject(str4);
                        int iOptInt = jSONObject2.optInt("err_no", -1);
                        if (iOptInt == 0) {
                            jSONObject2.optJSONObject("data");
                            interfaceC20471914ws.onSuccess();
                            return;
                        } else {
                            intRef.element = iOptInt;
                            Ref.ObjectRef objectRef2 = objectRef;
                            ?? OptString = jSONObject2.optString("err_tips");
                            Intrinsics.checkExpressionValueIsNotNull(OptString, "res.optString(\"err_tips\")");
                            objectRef2.element = OptString;
                        }
                    } else {
                        intRef.element = -1;
                        objectRef.element = "response is empty";
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.tasktimer.LuckyTaskTimerReqManager$uploadTimer$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    intRef.element = -2;
                    Ref.ObjectRef objectRef3 = objectRef;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("throw ");
                    sb2.append(th.getMessage());
                    objectRef3.element = StringBuilderCache.release(sb2);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("uploadTime callback errCode = ");
                sb3.append(intRef.element);
                sb3.append(", errMsg = ");
                sb3.append((String) objectRef.element);
                LuckyDogLogger.i("LuckyTaskTimerReqManager", StringBuilderCache.release(sb3));
                if (!z && intRef.element != 19011) {
                    LuckyDogLogger.i("LuckyTaskTimerReqManager", "retry uploadTimer");
                    C20472114wu.LIZIZ(str, j, i, i2, str2, str3, interfaceC20471914ws, true);
                } else {
                    LuckyDogLogger.i("LuckyTaskTimerReqManager", "uploadTime callback");
                    interfaceC20471914ws.onFail(intRef.element, (String) objectRef.element);
                }
            }
        });
    }
}
