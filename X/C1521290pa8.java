package X;

import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.bdp.live.livecontainer.base.ILivePluginInstance;
import com.bytedance.bdp.live.livecontainer.base.ILivePluginMessageChannel$ILivePluginMessageCallback;
import com.bytedance.bdp.live.livecontainer.base.ILivePluginMessageChannel$ILivePluginMessageHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.Environment;
import com.bytedance.ies.web.jsbridge2.IDataConverter;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pa8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1521290pa8 implements ILivePluginMessageChannel$ILivePluginMessageHandler {
    public final C1521300pa9 LIZ;
    public ILivePluginInstance LIZIZ;
    public final JsBridge2 LIZJ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0paA] */
    public C1521290pa8(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        final C1521300pa9 c1521300pa9 = new C1521300pa9(context, new InterfaceC1521350paE() { // from class: X.0paA
            @Override // X.InterfaceC1521350paE
            public final void LIZ(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                int iOptInt = params.optInt("eventId", 0);
                C1465310o7q.LJFF("PluginJsBridgeAdapter", "post js message, event id: ", Integer.valueOf(iOptInt), ", params:", params);
                ILivePluginInstance iLivePluginInstance = this.LIZ.LIZIZ;
                if (iLivePluginInstance != null) {
                    iLivePluginInstance.postJsMessage(iOptInt, params, null);
                }
            }
        });
        this.LIZ = c1521300pa9;
        AbstractC1520060pY9 abstractC1520060pY9 = new AbstractC1520060pY9() { // from class: X.0pa6
            @Override // X.AbstractC1520060pY9
            public final View LIZIZ() {
                return c1521300pa9.getHybridView();
            }
        };
        C1520300pYX c1520300pYX = JsBridge2.LJI;
        Environment environment = new Environment(abstractC1520060pY9);
        environment.LJFF = context;
        environment.LIZJ = c1521300pa9;
        environment.setDebug(false);
        environment.setShouldFlattenData(true);
        environment.setJsObjectName("OpenPlatformMiniGameJsbridge");
        environment.disableAllPermissionCheck();
        environment.setDataConverter(new IDataConverter() { // from class: X.01kF
            @Override // com.bytedance.ies.web.jsbridge2.IDataConverter
            public final <T> String toRawData(T value) {
                Intrinsics.checkNotNullParameter(value, "value");
                Class<?> cls = value.getClass();
                if (!Intrinsics.areEqual(cls, JsonObject.class) && !Intrinsics.areEqual(cls, JsonArray.class)) {
                    if (Intrinsics.areEqual(cls, String.class)) {
                        return value.toString();
                    }
                    String json = GsonProtectorUtils.toJson(GsonHelper.get(), value);
                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                    return json;
                }
                return value.toString();
            }

            @Override // com.bytedance.ies.web.jsbridge2.IDataConverter
            public final <T> T fromRawData(String data, Type type) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(type, "type");
                T t2 = (T) GsonProtectorUtils.fromJson(GsonHelper.get(), data, type);
                Intrinsics.checkNotNullExpressionValue(t2, "fromJson(...)");
                return t2;
            }
        });
        environment.enablePermissionCheck(false);
        environment.LJIIJJI = "webcast";
        JsBridge2 jsBridge2Build = environment.build();
        Intrinsics.checkNotNullExpressionValue(jsBridge2Build, "build(...)");
        this.LIZJ = jsBridge2Build;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [X.0paB] */
    @Override // com.bytedance.bdp.live.livecontainer.base.ILivePluginMessageChannel$ILivePluginMessageHandler
    public final void onJsMessage(int i, JSONObject jSONObject, final ILivePluginMessageChannel$ILivePluginMessageCallback iLivePluginMessageChannel$ILivePluginMessageCallback) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (jSONObject == null || !jSONObject.optBoolean("__liveOpenPlatform", false)) {
            return;
        }
        String str = "";
        String eventName = jSONObject.optString("eventName", "");
        C1465310o7q.LJFF("PluginJsBridgeAdapter", "onJsMessage, event id: ", Integer.valueOf(i), ", name: ", eventName);
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            Js2JavaCall.Builder builder = Js2JavaCall.builder();
            builder.setMethodName(eventName);
            if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "{}";
            }
            builder.setParams(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            builder.setCallbackId(String.valueOf(i));
            builder.setNamespace("webcast");
            Js2JavaCall call = builder.build();
            C1521300pa9 c1521300pa9 = this.LIZ;
            Intrinsics.checkNotNull(call);
            String eventId = String.valueOf(i);
            Intrinsics.checkNotNull(eventName);
            ?? r2 = new InterfaceC1521350paE(iLivePluginMessageChannel$ILivePluginMessageCallback) { // from class: X.0paB
                public final ILivePluginMessageChannel$ILivePluginMessageCallback LIZ;

                {
                    this.LIZ = iLivePluginMessageChannel$ILivePluginMessageCallback;
                }

                @Override // X.InterfaceC1521350paE
                public final void LIZ(JSONObject params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    int iOptInt = params.optInt("eventId", 0);
                    int iOptInt2 = params.optInt(MiPushCommandMessage.KEY_RESULT_CODE);
                    String strOptString = params.optString("eventName");
                    if (iOptInt2 == 0) {
                        ILivePluginMessageChannel$ILivePluginMessageCallback iLivePluginMessageChannel$ILivePluginMessageCallback2 = this.LIZ;
                        if (iLivePluginMessageChannel$ILivePluginMessageCallback2 != null) {
                            iLivePluginMessageChannel$ILivePluginMessageCallback2.onSuccess(iOptInt, params);
                            return;
                        }
                        return;
                    }
                    ILivePluginMessageChannel$ILivePluginMessageCallback iLivePluginMessageChannel$ILivePluginMessageCallback3 = this.LIZ;
                    if (iLivePluginMessageChannel$ILivePluginMessageCallback3 == null) {
                        return;
                    }
                    iLivePluginMessageChannel$ILivePluginMessageCallback3.onError(iOptInt, params, new Throwable(strOptString));
                }
            };
            c1521300pa9.getClass();
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(eventId, "eventId");
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            c1521300pa9.LJIILL.put(eventId, new C1521330paC(eventName, r2));
            c1521300pa9.LJIILJJIL(call);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.ope.mi.plu19", "ojsme", "java/lang/Throwable", ProfileManager.VERSION);
            C1521340paD c1521340paD = new C1521340paD();
            if (eventName != null) {
                str = eventName;
            }
            c1521340paD.LIZ.put("eventName", str);
            c1521340paD.LIZ.put("eventId", i);
            c1521340paD.LIZ.put(MiPushCommandMessage.KEY_RESULT_CODE, -1);
            c1521340paD.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "数据解析错误，响应小游戏失败");
            if (iLivePluginMessageChannel$ILivePluginMessageCallback != null) {
                iLivePluginMessageChannel$ILivePluginMessageCallback.onError(i, c1521340paD.LIZ, new Throwable(eventName));
            }
        }
    }
}
