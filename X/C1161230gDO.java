package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.ug.sdk.luckydog.api.ab.ABServiceManager;
import com.bytedance.ug.sdk.luckydog.api.ab.IABService;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogMonitor;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogSettingsService;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gDO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1161230gDO extends XCoreBridgeMethod implements StatefulMethod {
    public final String a = "LuckyDogGetSettingsMethod";
    public final XBridgeMethod.Access b = XBridgeMethod.Access.PROTECT;
    public final Gson c = new Gson();

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public String getName() {
        return "luckycatGetCommonSettingsInfo";
    }

    public String LIZIZ() {
        return this.a;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public final XBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public void handle(XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
        LIZJ(xReadableMap, callback, false);
    }

    public final void LIZJ(XReadableMap xReadableMap, XBridgeMethod.Callback callback, boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        List list;
        List list2;
        List list3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strOptString = XCollectionsKt.optString(xReadableMap, "activity_id", "");
        int intValue = XBaseParamModel.Companion.getIntValue(xReadableMap, "settings_type", 0);
        XReadableArray xReadableArrayOptArray = XCollectionsKt.optArray(xReadableMap, "static_settings_keys", null);
        XReadableArray xReadableArrayOptArray2 = XCollectionsKt.optArray(xReadableMap, "personal_settings_keys", null);
        XReadableArray xReadableArrayOptArray3 = XCollectionsKt.optArray(xReadableMap, "polling_settings_keys", null);
        C1161240gDP c1161240gDP = new C1161240gDP();
        c1161240gDP.LIZ = strOptString;
        c1161240gDP.LIZIZ = intValue;
        if (xReadableArrayOptArray != null) {
            arrayList = new ArrayList();
            int size = xReadableArrayOptArray.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(xReadableArrayOptArray.get(i).asString());
            }
        } else if (!xReadableMap.hasKey("static_settings_keys")) {
            arrayList = new ArrayList();
        } else {
            arrayList = null;
        }
        c1161240gDP.LIZJ = arrayList;
        if (xReadableArrayOptArray2 != null) {
            arrayList2 = new ArrayList();
            int size2 = xReadableArrayOptArray2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                arrayList2.add(xReadableArrayOptArray2.get(i2).asString());
            }
        } else if (!xReadableMap.hasKey("personal_settings_keys")) {
            arrayList2 = new ArrayList();
        } else {
            arrayList2 = null;
        }
        c1161240gDP.LIZLLL = arrayList2;
        if (xReadableArrayOptArray3 != null) {
            arrayList3 = new ArrayList();
            int size3 = xReadableArrayOptArray3.size();
            for (int i3 = 0; i3 < size3; i3++) {
                arrayList3.add(xReadableArrayOptArray3.get(i3).asString());
            }
        } else if (!xReadableMap.hasKey("polling_settings_keys")) {
            arrayList3 = new ArrayList();
        } else {
            arrayList3 = null;
        }
        c1161240gDP.LJ = arrayList3;
        if (c1161240gDP.LIZLLL != null && c1161240gDP.LIZJ != null && arrayList3 != null) {
            String strLIZIZ = LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("the activity id is : ");
            String str = c1161240gDP.LIZ;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activityId");
            }
            sb.append(str);
            sb.append(", the setting type is : ");
            sb.append(Integer.valueOf(c1161240gDP.LIZIZ).intValue());
            sb.append(", ");
            sb.append("the static settingsKeys is: ");
            sb.append(c1161240gDP.LIZJ);
            sb.append(" the personal settings keys is : ");
            sb.append(c1161240gDP.LIZLLL);
            sb.append(" the polling settings keys is ");
            sb.append(c1161240gDP.LJ);
            LuckyDogLogger.d(strLIZIZ, StringBuilderCache.release(sb));
            if ((Integer.valueOf(c1161240gDP.LIZIZ).intValue() & 1) != 0 && (list3 = c1161240gDP.LIZJ) != null) {
                String str2 = c1161240gDP.LIZ;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("activityId");
                }
                linkedHashMap.put("static_settings", LIZ(1, str2, z, list3));
            }
            if ((Integer.valueOf(c1161240gDP.LIZIZ).intValue() & 2) != 0 && (list2 = c1161240gDP.LIZLLL) != null) {
                String str3 = c1161240gDP.LIZ;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("activityId");
                }
                linkedHashMap.put("personal_settings", LIZ(2, str3, z, list2));
            }
            if ((Integer.valueOf(c1161240gDP.LIZIZ).intValue() & 4) != 0 && (list = c1161240gDP.LJ) != null) {
                String str4 = c1161240gDP.LIZ;
                if (str4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("activityId");
                }
                linkedHashMap.put("polling_settings", LIZ(4, str4, z, list));
            }
            if (Integer.valueOf(c1161240gDP.LIZIZ).intValue() != 0 && (Integer.valueOf(c1161240gDP.LIZIZ).intValue() & 1) == 0 && (Integer.valueOf(c1161240gDP.LIZIZ).intValue() & 2) == 0 && (Integer.valueOf(c1161240gDP.LIZIZ).intValue() & 4) == 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("unknow type");
                sb2.append(Integer.valueOf(c1161240gDP.LIZIZ).intValue());
                onFailure(callback, -3, StringBuilderCache.release(sb2), new LinkedHashMap<>());
                return;
            }
            String strLIZIZ2 = LIZIZ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("the data size is : ");
            sb3.append(linkedHashMap.size());
            LuckyDogLogger.d(strLIZIZ2, StringBuilderCache.release(sb3));
            onSuccess(callback, linkedHashMap, "success");
            return;
        }
        onFailure(callback, -3, "Value did not match expected type", new LinkedHashMap<>());
        LuckyDogLogger.d(LIZIZ(), "the param is illegal");
    }

    public final Map LIZ(int i, String str, boolean z, List list) throws JSONException {
        ILuckyDogCommonSettingsService.Channel channel;
        ILuckyDogCommonSettingsService.Channel channel2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IABService iABService = ABServiceManager.get(ILuckyDogSettingsService.class);
        if (iABService != null && (iABService instanceof ILuckyDogSettingsService)) {
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    ILuckyDogCommonSettingsService iLuckyDogCommonSettingsService = (ILuckyDogCommonSettingsService) iABService;
                    if (i != 2) {
                        if (i != 4) {
                            channel2 = ILuckyDogCommonSettingsService.Channel.STATIC;
                        } else {
                            channel2 = ILuckyDogCommonSettingsService.Channel.POLL;
                        }
                    } else {
                        channel2 = ILuckyDogCommonSettingsService.Channel.DYNAMIC;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("data.");
                    sb.append(str2);
                    Object settingsByKey = iLuckyDogCommonSettingsService.getSettingsByKey(channel2, StringBuilderCache.release(sb));
                    if (settingsByKey != null) {
                        if (z && (settingsByKey instanceof String)) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("key", str2);
                            try {
                                linkedHashMap.put(str2, new JSONObject(settingsByKey.toString()));
                                jSONObject.put("result", "success");
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.js.luc50", "gset1", "java/lang/Exception", ProfileManager.VERSION);
                                linkedHashMap.put(str2, settingsByKey);
                                jSONObject.put("result", "fail");
                                LuckyDogLogger.e(LIZIZ(), e.toString());
                            }
                            LuckyDogMonitor.onMonitorEvent("luckydog_get_settings_decode", jSONObject);
                        } else {
                            linkedHashMap.put(str2, settingsByKey);
                        }
                    }
                }
            } else {
                ILuckyDogCommonSettingsService iLuckyDogCommonSettingsService2 = (ILuckyDogCommonSettingsService) iABService;
                if (i != 2) {
                    if (i != 4) {
                        channel = ILuckyDogCommonSettingsService.Channel.STATIC;
                    } else {
                        channel = ILuckyDogCommonSettingsService.Channel.POLL;
                    }
                } else {
                    channel = ILuckyDogCommonSettingsService.Channel.DYNAMIC;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("data.");
                sb2.append(str);
                Object settingsByKey2 = iLuckyDogCommonSettingsService2.getSettingsByKey(channel, StringBuilderCache.release(sb2));
                if (settingsByKey2 != null) {
                    Object objFromJson = GsonProtectorUtils.fromJson(this.c, settingsByKey2.toString(), (Type) Map.class);
                    Intrinsics.checkExpressionValueIsNotNull(objFromJson, "mGson.fromJson<Map<Strin…                        )");
                    linkedHashMap.putAll((Map) objFromJson);
                }
            }
        }
        return linkedHashMap;
    }
}
