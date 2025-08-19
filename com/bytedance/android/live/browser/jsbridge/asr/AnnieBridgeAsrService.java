package com.bytedance.android.live.browser.jsbridge.asr;

import X.C1618370s6i;
import X.C1E4S;
import X.C1E4Z;
import X.InterfaceC1429040nBL;
import X.InterfaceC1618390s6k;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.asr.AnnieBridgeAsrService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.gson.ILiveGsonService;
import com.bytedance.android.live.network.api.IMiddlewareNetworkService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.mammon.audiosdk.SAMICore;
import com.mammon.audiosdk.SAMICoreCallBackListener;
import com.mammon.audiosdk.enums.SAMICoreCallBackEventType;
import com.mammon.audiosdk.enums.SAMICoreDataType;
import com.mammon.audiosdk.enums.SAMICoreIdentify;
import com.mammon.audiosdk.enums.SAMICorePropertyId;
import com.mammon.audiosdk.enums.SAMICoreTokenType;
import com.mammon.audiosdk.structures.SAMICoreAsrContextCreateParameter;
import com.mammon.audiosdk.structures.SAMICoreAudioBin;
import com.mammon.audiosdk.structures.SAMICoreBlock;
import com.mammon.audiosdk.structures.SAMICoreServerEvent;
import com.mammon.audiosdk.structures.SAMICoreWebSocketConnectionEvent;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated(message = "不支持 LLM 能力，请使用 AnnieBridgeAsrWithLLMService 代替")
/* loaded from: classes27.dex */
public final class AnnieBridgeAsrService implements C1E4Z {
    public SAMICore LIZ;
    public InterfaceC1618390s6k LIZIZ;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(257));
    public final C1618370s6i LIZLLL = new SAMICoreCallBackListener() { // from class: X.0s6i
        @Override // com.mammon.audiosdk.SAMICoreCallBackListener
        public final void onMessageReceived(SAMICoreCallBackEventType sAMICoreCallBackEventType, SAMICoreBlock sAMICoreBlock) {
            int i;
            SAMICoreServerEvent sAMICoreServerEvent;
            Object[] objArr;
            SAMICoreServerEvent sAMICoreServerEvent2;
            String str;
            List<C1618380s6j> list;
            String str2;
            Object[] objArr2;
            SAMICoreServerEvent sAMICoreServerEvent3;
            Object[] objArr3;
            SAMICoreWebSocketConnectionEvent sAMICoreWebSocketConnectionEvent;
            Object[] objArr4;
            if (sAMICoreCallBackEventType == null) {
                i = -1;
            } else {
                i = C1618460s6r.LIZ[sAMICoreCallBackEventType.ordinal()];
            }
            Object objFirstOrNull = null;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                AnnieBridgeAsrService annieBridgeAsrService = this.LIZ;
                                annieBridgeAsrService.getClass();
                                if (sAMICoreBlock != null && (objArr4 = sAMICoreBlock.audioData) != null) {
                                    objFirstOrNull = ArraysKt___ArraysKt.firstOrNull(objArr4);
                                }
                                if ((objFirstOrNull instanceof SAMICoreWebSocketConnectionEvent) && (sAMICoreWebSocketConnectionEvent = (SAMICoreWebSocketConnectionEvent) objFirstOrNull) != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("onSocketStateChanged:");
                                    sb.append(sAMICoreWebSocketConnectionEvent.state);
                                    ALogger.d("AnnieBridgeAsrService", StringBuilderCache.release(sb));
                                    InterfaceC1618390s6k interfaceC1618390s6k = annieBridgeAsrService.LIZIZ;
                                    if (interfaceC1618390s6k != null) {
                                        interfaceC1618390s6k.LIZ(sAMICoreWebSocketConnectionEvent.state);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        AnnieBridgeAsrService annieBridgeAsrService2 = this.LIZ;
                        annieBridgeAsrService2.getClass();
                        if (sAMICoreBlock != null && (objArr3 = sAMICoreBlock.audioData) != null && objArr3.length != 0) {
                            objFirstOrNull = objArr3[0];
                        }
                        if ((objFirstOrNull instanceof SAMICoreServerEvent) && (sAMICoreServerEvent3 = (SAMICoreServerEvent) objFirstOrNull) != null) {
                            InterfaceC1618390s6k interfaceC1618390s6k2 = annieBridgeAsrService2.LIZIZ;
                            if (interfaceC1618390s6k2 != null) {
                                String statusText = sAMICoreServerEvent3.statusText;
                                Intrinsics.checkNotNullExpressionValue(statusText, "statusText");
                                interfaceC1618390s6k2.LJ(statusText);
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("event:");
                            sb2.append(sAMICoreServerEvent3.event);
                            sb2.append(", status_code:");
                            sb2.append(sAMICoreServerEvent3.statusCode);
                            sb2.append(", status_text: ");
                            sb2.append(sAMICoreServerEvent3.statusText);
                            sb2.append(", task_id:");
                            sb2.append(sAMICoreServerEvent3.taskId);
                            sb2.append(", message_id:");
                            sb2.append(sAMICoreServerEvent3.messageId);
                            ALogger.e("AnnieBridgeAsrService", StringBuilderCache.release(sb2));
                            return;
                        }
                        InterfaceC1618390s6k interfaceC1618390s6k3 = annieBridgeAsrService2.LIZIZ;
                        if (interfaceC1618390s6k3 != null) {
                            interfaceC1618390s6k3.LJ("Failed to parse asr error message");
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("ASR Failed Error: ");
                        sb3.append(GsonProtectorUtils.toJson(((ILiveGsonService) annieBridgeAsrService2.LIZJ.getValue()).get(), sAMICoreBlock));
                        ALogger.e("AnnieBridgeAsrService", StringBuilderCache.release(sb3));
                        return;
                    }
                    InterfaceC1618390s6k interfaceC1618390s6k4 = this.LIZ.LIZIZ;
                    if (interfaceC1618390s6k4 == null) {
                        return;
                    }
                    interfaceC1618390s6k4.LIZLLL();
                    return;
                }
                AnnieBridgeAsrService annieBridgeAsrService3 = this.LIZ;
                annieBridgeAsrService3.getClass();
                if (sAMICoreBlock != null && (objArr2 = sAMICoreBlock.audioData) != null && objArr2.length != 0) {
                    objFirstOrNull = objArr2[0];
                }
                if ((objFirstOrNull instanceof SAMICoreServerEvent) && (sAMICoreServerEvent2 = (SAMICoreServerEvent) objFirstOrNull) != null && (str = sAMICoreServerEvent2.textMsg) != null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Receive Asr Result:");
                    sb4.append(str);
                    ALogger.d("AnnieBridgeAsrService", StringBuilderCache.release(sb4));
                    C1618400s6l c1618400s6l = (C1618400s6l) GsonProtectorUtils.fromJson(((ILiveGsonService) annieBridgeAsrService3.LIZJ.getValue()).get(), str, C1618400s6l.class);
                    if (c1618400s6l != null && (list = c1618400s6l.LIZ) != null && list.size() > 0 && (str2 = list.get(0).LIZ) != null && str2.length() > 0) {
                        InterfaceC1618390s6k interfaceC1618390s6k5 = annieBridgeAsrService3.LIZIZ;
                        if (interfaceC1618390s6k5 == null) {
                            return;
                        }
                        interfaceC1618390s6k5.LIZJ(str2, list.get(0).LIZLLL);
                        return;
                    }
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("ASR GetResult Error: ");
                sb5.append(GsonProtectorUtils.toJson(((ILiveGsonService) annieBridgeAsrService3.LIZJ.getValue()).get(), sAMICoreBlock));
                ALogger.e("AnnieBridgeAsrService", StringBuilderCache.release(sb5));
                return;
            }
            AnnieBridgeAsrService annieBridgeAsrService4 = this.LIZ;
            annieBridgeAsrService4.getClass();
            if (sAMICoreBlock != null && (objArr = sAMICoreBlock.audioData) != null && objArr.length != 0) {
                objFirstOrNull = objArr[0];
            }
            if ((objFirstOrNull instanceof SAMICoreServerEvent) && (sAMICoreServerEvent = (SAMICoreServerEvent) objFirstOrNull) != null) {
                InterfaceC1618390s6k interfaceC1618390s6k6 = annieBridgeAsrService4.LIZIZ;
                if (interfaceC1618390s6k6 != null) {
                    interfaceC1618390s6k6.LIZIZ();
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("onAsrStarted---event:");
                sb6.append(sAMICoreServerEvent.event);
                sb6.append(", status_code:");
                sb6.append(sAMICoreServerEvent.statusCode);
                sb6.append(", status_text: ");
                sb6.append(sAMICoreServerEvent.statusText);
                sb6.append(", task_id:");
                sb6.append(sAMICoreServerEvent.taskId);
                sb6.append(", message_id:");
                sb6.append(sAMICoreServerEvent.messageId);
                ALogger.d("AnnieBridgeAsrService", StringBuilderCache.release(sb6));
                return;
            }
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("onAsrStarted error: ");
            sb7.append(GsonProtectorUtils.toJson(((ILiveGsonService) annieBridgeAsrService4.LIZJ.getValue()).get(), sAMICoreBlock));
            ALogger.e("AnnieBridgeAsrService", StringBuilderCache.release(sb7));
        }
    };

    @Override // X.C1E4Z
    public final void LJJI() {
        SAMICore sAMICore = this.LIZ;
        if (sAMICore != null) {
            if (sAMICore.getHandle() != 0) {
                sAMICore.setListener(null);
                ALogger.d("AnnieBridgeAsrService", "stopping sami handle");
                int iSAMICoreSetProperty = sAMICore.SAMICoreSetProperty(SAMICorePropertyId.SAMICorePropertyId_ASR_Online_Force_Finish, null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("force result: ");
                sb.append(iSAMICoreSetProperty);
                ALogger.d("AnnieBridgeAsrService", StringBuilderCache.release(sb));
                int iSAMICoreDestroyHandle = sAMICore.SAMICoreDestroyHandle();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("destroy result: ");
                sb2.append(iSAMICoreDestroyHandle);
                ALogger.d("AnnieBridgeAsrService", StringBuilderCache.release(sb2));
                ALogger.d("AnnieBridgeAsrService", "stopped sami handle");
            }
            this.LIZ = null;
        }
    }

    @Override // X.C1E4Z
    public final void LLFII(byte[] pcmData) {
        Intrinsics.checkNotNullParameter(pcmData, "pcmData");
        SAMICore sAMICore = this.LIZ;
        if (sAMICore != null && sAMICore.getHandle() != 0) {
            SAMICoreBlock sAMICoreBlock = new SAMICoreBlock();
            sAMICoreBlock.dataType = SAMICoreDataType.SAMICoreDataType_AudioBin;
            SAMICoreAudioBin sAMICoreAudioBin = new SAMICoreAudioBin();
            sAMICoreAudioBin.audioData = (byte[]) pcmData.clone();
            sAMICoreBlock.audioData = new SAMICoreAudioBin[]{sAMICoreAudioBin};
            sAMICoreBlock.numberAudioData = 1;
            sAMICore.SAMICoreProcess(sAMICoreBlock, null);
        }
    }

    @Override // X.C1E4Z
    public final boolean LJJLIIIJL(String appId, int i, int i2, C1E4S callbackListener) throws JSONException {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String sessionKey;
        Object next;
        String value;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(callbackListener, "callbackListener");
        this.LIZIZ = callbackListener;
        LJJI();
        if (this.LIZ == null) {
            this.LIZ = new SAMICore();
        }
        SAMICore sAMICore = this.LIZ;
        if (sAMICore == null) {
            return false;
        }
        if (sAMICore.getHandle() == 0) {
            ALogger.d("AnnieBridgeAsrService", "start to create handle");
            sAMICore.setListener(this.LIZLLL);
            JSONObject jSONObject = new JSONObject();
            InterfaceC1429040nBL interfaceC1429040nBL = (InterfaceC1429040nBL) ServiceManager.getService(InterfaceC1429040nBL.class);
            if (interfaceC1429040nBL != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://");
                sb.append(((IMiddlewareNetworkService) ServiceManager.LJIIJ(IMiddlewareNetworkService.class)).getHostDomain());
                Map<String, String> mapM2 = interfaceC1429040nBL.M2(StringBuilderCache.release(sb));
                if (mapM2 != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, String> entry : mapM2.entrySet()) {
                        String key = entry.getKey();
                        if (key != null && key.length() != 0 && (value = entry.getValue()) != null && value.length() != 0) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    Iterator it = linkedHashMap.keySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (StringsKt__StringsJVMKt.equals((String) next, "X-Tt-Token", true)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    Object obj = "";
                    if (next != null) {
                        Object obj2 = linkedHashMap.get(next);
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        jSONObject.put("x-tt-token", obj2);
                    }
                    Iterator it2 = linkedHashMap.keySet().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (StringsKt__StringsJVMKt.equals((String) next2, "sdk-version", true)) {
                            if (next2 != null) {
                                Object obj3 = linkedHashMap.get(next2);
                                if (obj3 != null) {
                                    obj = obj3;
                                }
                                jSONObject.put("sdk-version", obj);
                            }
                        }
                    }
                }
            }
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (sessionKey = iMiddlewareUserCenterUser.getSessionKey()) != null && sessionKey.length() > 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sessionid=");
                sb2.append(sessionKey);
                jSONObject.put("cookie", StringBuilderCache.release(sb2));
            }
            jSONObject.put("passport-auth", "session");
            SAMICoreAsrContextCreateParameter sAMICoreAsrContextCreateParameter = new SAMICoreAsrContextCreateParameter();
            sAMICoreAsrContextCreateParameter.url = "wss://sami.bytedance.com/internal/api/v1/ws";
            sAMICoreAsrContextCreateParameter.appKey = appId;
            sAMICoreAsrContextCreateParameter.tokenType = SAMICoreTokenType.TOKEN_TO_C_D;
            sAMICoreAsrContextCreateParameter.token = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            sAMICoreAsrContextCreateParameter.format = "pcm";
            sAMICoreAsrContextCreateParameter.sampleRate = 16000;
            sAMICoreAsrContextCreateParameter.channel = 1;
            sAMICoreAsrContextCreateParameter.sos_silence_timeout = i;
            sAMICoreAsrContextCreateParameter.eos_silence_timeout = i2;
            int iSAMICoreCreateHandleByIdentify = sAMICore.SAMICoreCreateHandleByIdentify(SAMICoreIdentify.SAMICoreIdentify_Streaming_ASR_Online, sAMICoreAsrContextCreateParameter);
            if (iSAMICoreCreateHandleByIdentify == 0) {
                ALogger.d("AnnieBridgeAsrService", "succeed to create handle");
                return true;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("failed to create handle, ret ");
            sb3.append(iSAMICoreCreateHandleByIdentify);
            ALogger.e("AnnieBridgeAsrService", StringBuilderCache.release(sb3));
            return false;
        }
        ALogger.d("AnnieBridgeAsrService", "handle is existed");
        return true;
    }
}
