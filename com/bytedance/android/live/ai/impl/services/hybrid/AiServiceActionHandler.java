package com.bytedance.android.live.ai.impl.services.hybrid;

import X.C0UVG;
import X.C910770ZhQ;
import X.C910830ZhW;
import X.C910900Zhd;
import X.C911390ZiQ;
import X.C911730Ziy;
import X.C911910ZjG;
import X.C912420Zk5;
import X.C912500ZkD;
import X.InterfaceC910760ZhP;
import X.InterfaceC910970Zhk;
import X.InterfaceC912220Zjl;
import X.InterfaceC912490ZkC;
import X.InterfaceC912540ZkH;
import com.bytedance.android.live.ai.api.engine.AlgorithmPackageInfo;
import com.bytedance.android.live.ai.api.engine.InferModelInfo;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class AiServiceActionHandler {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Action {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Action[] $VALUES;
        public static final Action AddPitayaAppLogEvent;
        public static final C911730Ziy Companion;
        public static final Action GetServiceStatus;
        public static final Action Predict;
        public static final Action QueryPackage;
        public static final Action RegisterMessageHandler;
        public static final Action RegisterRunEventCallback;
        public static final Action UnregisterMessageHandler;
        public static final Action UnregisterRunEventCallback;
        public static final Map<Integer, Action> valueMap;
        public final int value;

        public static EnumEntries<Action> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static Action[] values() {
            return (Action[]) $VALUES.clone();
        }

        /* JADX WARN: Type inference failed for: r0v8, types: [X.0Ziy] */
        static {
            Action action = new Action("Predict", 0, 0);
            Predict = action;
            Action action2 = new Action("RegisterMessageHandler", 1, 1);
            RegisterMessageHandler = action2;
            Action action3 = new Action("UnregisterMessageHandler", 2, 2);
            UnregisterMessageHandler = action3;
            Action action4 = new Action("RegisterRunEventCallback", 3, 3);
            RegisterRunEventCallback = action4;
            Action action5 = new Action("UnregisterRunEventCallback", 4, 4);
            UnregisterRunEventCallback = action5;
            Action action6 = new Action("GetServiceStatus", 5, 5);
            GetServiceStatus = action6;
            Action action7 = new Action("QueryPackage", 6, 6);
            QueryPackage = action7;
            Action action8 = new Action("AddPitayaAppLogEvent", 7, 7);
            AddPitayaAppLogEvent = action8;
            Action[] actionArr = {action, action2, action3, action4, action5, action6, action7, action8};
            $VALUES = actionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(actionArr);
            Companion = new Object() { // from class: X.0Ziy
            };
            Action[] actionArrValues = values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(actionArrValues.length), 16));
            for (Action action9 : actionArrValues) {
                linkedHashMap.put(Integer.valueOf(action9.value), action9);
            }
            valueMap = linkedHashMap;
        }

        public static Action valueOf(String str) {
            return (Action) Enum.valueOf(Action.class, str);
        }

        public Action(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public static void LIZ(int i, JSONObject jSONObject, final InterfaceC910970Zhk interfaceC910970Zhk) {
        int i2;
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        String strOptString7;
        Action.Companion.getClass();
        Action action = Action.valueMap.get(Integer.valueOf(i));
        boolean z = C911390ZiQ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleAction: action=");
        sb.append(i);
        sb.append(", params=");
        sb.append(jSONObject);
        C911390ZiQ.LIZ("AiServiceActionHandler", StringBuilderCache.release(sb));
        if (action == null) {
            i2 = -1;
        } else {
            i2 = C911910ZjG.LIZ[action.ordinal()];
        }
        switch (i2) {
            case -1:
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("handleAction: action=");
                sb2.append(i);
                sb2.append(" is invalid");
                C911390ZiQ.LIZIZ("AiServiceActionHandler", StringBuilderCache.release(sb2));
                if (interfaceC910970Zhk != null) {
                    interfaceC910970Zhk.LIZ(null);
                    return;
                }
                return;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                if (jSONObject != null && (strOptString7 = jSONObject.optString("businessName")) != null) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("inputParams");
                    if (jSONObjectOptJSONObject2 == null) {
                        jSONObjectOptJSONObject2 = new JSONObject();
                    }
                    int iHashCode = strOptString7.hashCode();
                    if (iHashCode != 205085749) {
                        if (iHashCode != 1247229876) {
                            if (iHashCode == 1766366343 && strOptString7.equals("aweme_live_game_predict")) {
                                C910770ZhQ c910770ZhQ = C910770ZhQ.a;
                                InterfaceC910760ZhP interfaceC910760ZhP = new InterfaceC910760ZhP() { // from class: X.0Ziv
                                    @Override // X.InterfaceC910760ZhP
                                    public final void onComplete(JSONObject predictResult) throws JSONException {
                                        Intrinsics.checkNotNullParameter(predictResult, "predictResult");
                                        JSONObject jSONObjectPutOpt = new JSONObject().putOpt("result", predictResult).putOpt("result_code", Integer.valueOf(predictResult.optInt("code", 0))).putOpt("error_msg", predictResult.optString("message", ""));
                                        InterfaceC910970Zhk interfaceC910970Zhk2 = interfaceC910970Zhk;
                                        if (interfaceC910970Zhk2 != null) {
                                            interfaceC910970Zhk2.LIZ(jSONObjectPutOpt);
                                        }
                                    }
                                };
                                c910770ZhQ.getClass();
                                C910770ZhQ.LIZIZ(jSONObjectOptJSONObject2, interfaceC910760ZhP);
                                return;
                            }
                        } else if (strOptString7.equals("live_game_push")) {
                            C910900Zhd.a.LIZIZ(jSONObjectOptJSONObject2, new InterfaceC910760ZhP() { // from class: X.0Ziw
                                @Override // X.InterfaceC910760ZhP
                                public final void onComplete(JSONObject predictResult) throws JSONException {
                                    Intrinsics.checkNotNullParameter(predictResult, "predictResult");
                                    JSONObject jSONObjectPutOpt = new JSONObject().putOpt("result", predictResult).putOpt("result_code", Integer.valueOf(predictResult.optInt("code", 0))).putOpt("error_msg", predictResult.optString("message", ""));
                                    InterfaceC910970Zhk interfaceC910970Zhk2 = interfaceC910970Zhk;
                                    if (interfaceC910970Zhk2 != null) {
                                        interfaceC910970Zhk2.LIZ(jSONObjectPutOpt);
                                    }
                                }
                            });
                            return;
                        }
                    } else if (strOptString7.equals("live_game_detail_preload")) {
                        C910830ZhW c910830ZhW = C910830ZhW.a;
                        InterfaceC910760ZhP interfaceC910760ZhP2 = new InterfaceC910760ZhP() { // from class: X.0Zix
                            @Override // X.InterfaceC910760ZhP
                            public final void onComplete(JSONObject predictResult) throws JSONException {
                                Intrinsics.checkNotNullParameter(predictResult, "predictResult");
                                JSONObject jSONObjectPutOpt = new JSONObject().putOpt("result", predictResult).putOpt("result_code", Integer.valueOf(predictResult.optInt("code", 0))).putOpt("error_msg", predictResult.optString("message", ""));
                                InterfaceC910970Zhk interfaceC910970Zhk2 = interfaceC910970Zhk;
                                if (interfaceC910970Zhk2 != null) {
                                    interfaceC910970Zhk2.LIZ(jSONObjectPutOpt);
                                }
                            }
                        };
                        c910830ZhW.getClass();
                        C910830ZhW.LIZIZ(jSONObjectOptJSONObject2, interfaceC910760ZhP2);
                        return;
                    }
                    C912500ZkD.LIZ().LIZ(strOptString7, new C0UVG(jSONObjectOptJSONObject2), new C912420Zk5(0), new InterfaceC912490ZkC() { // from class: X.0Ziu
                        @Override // X.InterfaceC912490ZkC
                        public final void LIZ(boolean z2, C912200Zjj error, C912190Zji outputData, AlgorithmPackageInfo packageInfo, boolean z3) throws JSONException {
                            int iIntValue;
                            Intrinsics.checkNotNullParameter(error, "error");
                            Intrinsics.checkNotNullParameter(outputData, "outputData");
                            Intrinsics.checkNotNullParameter(packageInfo, "packageInfo");
                            JSONObject jSONObjectPutOpt = new JSONObject().putOpt("result", outputData.LIZ);
                            Integer num = error.LIZ;
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            JSONObject jSONObjectPutOpt2 = jSONObjectPutOpt.putOpt("result_code", Integer.valueOf(iIntValue)).putOpt("error_msg", error.LIZJ);
                            InterfaceC910970Zhk interfaceC910970Zhk2 = interfaceC910970Zhk;
                            if (interfaceC910970Zhk2 != null) {
                                interfaceC910970Zhk2.LIZ(jSONObjectPutOpt2);
                            }
                        }
                    });
                    return;
                }
                return;
            case 2:
                if (jSONObject != null) {
                    strOptString6 = jSONObject.optString("businessName");
                    if (strOptString6 != null) {
                        final String strOptString8 = jSONObject.optString("jsbEventName");
                        C912500ZkD.LIZ().LIZIZ(strOptString6, new InterfaceC912220Zjl() { // from class: X.0Zjk
                            @Override // X.InterfaceC912220Zjl
                            public final JSONObject onMessage(JSONObject jSONObject2) {
                                boolean z2 = C911390ZiQ.LIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("messageHandler: message:");
                                sb3.append(jSONObject2);
                                C911390ZiQ.LIZ("AiServiceActionHandler", StringBuilderCache.release(sb3));
                                IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
                                if (iBaseBrowserService != null) {
                                    String str = strOptString8;
                                    Intrinsics.checkNotNull(str);
                                    iBaseBrowserService.sendEventToAllJsBridges(str, jSONObject2);
                                    return null;
                                }
                                return null;
                            }

                            @Override // X.InterfaceC912220Zjl
                            @Deprecated(message = "methodName is deprecated, Use onMessage(message: JSONObject?) instead", replaceWith = @ReplaceWith(expression = "onMessage(message: JSONObject?)", imports = {}))
                            public final JSONObject onMessage(String methodName, JSONObject jSONObject2) {
                                Intrinsics.checkNotNullParameter(methodName, "methodName");
                                return null;
                            }
                        });
                    }
                } else {
                    strOptString6 = null;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("registerMessageHandler: businessName=");
                sb3.append(strOptString6);
                C911390ZiQ.LIZ("AiServiceActionHandler", StringBuilderCache.release(sb3));
                if (interfaceC910970Zhk != null) {
                    interfaceC910970Zhk.LIZ(null);
                    return;
                }
                return;
            case 3:
                if (jSONObject != null && (strOptString5 = jSONObject.optString("businessName")) != null) {
                    C912500ZkD.LIZ().removeMessageHandler(strOptString5);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("unregisterMessageHandler: businessName=");
                    sb4.append(strOptString5);
                    C911390ZiQ.LIZ("AiServiceActionHandler", StringBuilderCache.release(sb4));
                }
                if (interfaceC910970Zhk != null) {
                    interfaceC910970Zhk.LIZ(null);
                    return;
                }
                return;
            case 4:
                if (jSONObject != null && (strOptString4 = jSONObject.optString("businessName")) != null) {
                    final String strOptString9 = jSONObject.optString("jsbEventName");
                    C912500ZkD.LIZ().LJ(strOptString4, new InterfaceC912490ZkC() { // from class: X.0Zit
                        @Override // X.InterfaceC912490ZkC
                        public final void LIZ(boolean z2, C912200Zjj error, C912190Zji outputData, AlgorithmPackageInfo packageInfo, boolean z3) {
                            Intrinsics.checkNotNullParameter(error, "error");
                            Intrinsics.checkNotNullParameter(outputData, "outputData");
                            Intrinsics.checkNotNullParameter(packageInfo, "packageInfo");
                            boolean z4 = C911390ZiQ.LIZ;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("applogRunEventCallback: outputData:");
                            sb5.append(outputData.LIZ);
                            C911390ZiQ.LIZ("AiServiceActionHandler", StringBuilderCache.release(sb5));
                            IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
                            if (iBaseBrowserService != null) {
                                String str = strOptString9;
                                Intrinsics.checkNotNull(str);
                                iBaseBrowserService.sendEventToAllJsBridges(str, outputData.LIZ);
                            }
                        }
                    });
                }
                if (interfaceC910970Zhk != null) {
                    interfaceC910970Zhk.LIZ(null);
                    return;
                }
                return;
            case 5:
                if (jSONObject != null && (strOptString3 = jSONObject.optString("businessName")) != null) {
                    C912500ZkD.LIZ().LIZLLL(strOptString3);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("unregisterApplogRunEventCallback: businessName=");
                    sb5.append(strOptString3);
                    C911390ZiQ.LIZ("AiServiceActionHandler", StringBuilderCache.release(sb5));
                }
                if (interfaceC910970Zhk != null) {
                    interfaceC910970Zhk.LIZ(null);
                    return;
                }
                return;
            case 6:
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("result", new JSONObject().putOpt("isReady", Boolean.valueOf(C912500ZkD.LIZ().isReady())));
                if (interfaceC910970Zhk != null) {
                    interfaceC910970Zhk.LIZ(jSONObject2);
                    return;
                }
                return;
            case 7:
                if (jSONObject != null && (strOptString2 = jSONObject.optString("businessName")) != null) {
                    C912500ZkD.LIZ().LIZJ(strOptString2, new InterfaceC912540ZkH() { // from class: X.0Zk7
                        @Override // X.InterfaceC912540ZkH
                        public final void LIZ(boolean z2, AlgorithmPackageInfo algorithmPackageInfo) {
                            Intrinsics.checkNotNullParameter(algorithmPackageInfo, "algorithmPackageInfo");
                            JSONObject jSONObject3 = new JSONObject();
                            try {
                                JSONArray jSONArray = new JSONArray();
                                List<InferModelInfo> models = algorithmPackageInfo.getModels();
                                if (models != null) {
                                    for (InferModelInfo inferModelInfo : models) {
                                        jSONArray.put(new JSONObject().putOpt("name", inferModelInfo.LIZ).putOpt("version", inferModelInfo.LIZIZ).putOpt("engineType", Integer.valueOf(inferModelInfo.LIZJ)).putOpt("modelGroup", inferModelInfo.LIZLLL).putOpt("originModelPath", inferModelInfo.getOriginModelPath()));
                                    }
                                }
                                Result.m1866constructorimpl(jSONObject3.putOpt("name", algorithmPackageInfo.LIZ).putOpt("version", algorithmPackageInfo.LIZIZ).putOpt("models_info", jSONArray));
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.l.ai.im.ser.hy.AiServiceActionHandler$queryPackage$1$1", "ores", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                            InterfaceC910970Zhk interfaceC910970Zhk2 = interfaceC910970Zhk;
                            if (interfaceC910970Zhk2 != null) {
                                interfaceC910970Zhk2.LIZ(new JSONObject().putOpt("result", jSONObject3));
                            }
                        }
                    });
                    return;
                }
                return;
            case 8:
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("eventName");
                    jSONObjectOptJSONObject = jSONObject.optJSONObject("eventParams");
                } else {
                    strOptString = null;
                    jSONObjectOptJSONObject = null;
                }
                C912500ZkD.LIZ().onAppLogEvent(strOptString, jSONObjectOptJSONObject);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("addPitayaAppLogEvent: eventName=");
                sb6.append(strOptString);
                sb6.append(", eventParams=");
                sb6.append(jSONObjectOptJSONObject);
                C911390ZiQ.LIZ("AiServiceActionHandler", StringBuilderCache.release(sb6));
                if (interfaceC910970Zhk != null) {
                    interfaceC910970Zhk.LIZ(null);
                    return;
                }
                return;
        }
    }
}
