package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0mp4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1415230mp4 extends AbstractC1410540mhV<C528070Kgc, JsonObject> {
    public final String a = "data.common_info.extra.";

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C528070Kgc params = (C528070Kgc) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            List<String> listLIZ = params.LIZ();
            if (listLIZ != null && !listLIZ.isEmpty()) {
                List<String> listLIZ2 = params.LIZ();
                if (listLIZ2 != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : listLIZ2) {
                        String str = (String) obj2;
                        if (str != null && str.length() > 0) {
                            arrayList.add(obj2);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str2 = (String) it.next();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.a);
                        sb.append(str2);
                        arrayList2.add(StringBuilderCache.release(sb));
                    }
                    LuckyDogSDKApiManager.getInstance().getClass();
                    ILuckyDogCommonSettingsService iLuckyDogCommonSettingsServiceLIZIZ = LuckyDogSDKApiManager.LIZIZ();
                    if (iLuckyDogCommonSettingsServiceLIZIZ != null) {
                        iLuckyDogCommonSettingsServiceLIZIZ.getSettingsByKey(ILuckyDogCommonSettingsService.Channel.STATIC, arrayList2, new InterfaceC463101kQ() { // from class: X.01kN
                            @Override // X.InterfaceC463101kQ
                            public final void LIZ(Map<String, ? extends Object> map) {
                                JsonElement jsonTree;
                                JsonObject jsonObject = new JsonObject();
                                JsonObject jsonObject2 = new JsonObject();
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                                    if (entry.getValue() != null) {
                                        linkedHashMap.put(entry.getKey(), entry.getValue());
                                    }
                                }
                                C1415230mp4 c1415230mp4 = this.LIZ;
                                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                    Object value = entry2.getValue();
                                    c1415230mp4.getClass();
                                    Gson gson = GsonHelper.get();
                                    if (value != null) {
                                        if (value instanceof JSONObject) {
                                            jsonTree = GsonProtectorUtils.toJsonTree(gson, GsonProtectorUtils.fromJson(gson, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) value), Object.class));
                                        } else if (value instanceof JSONArray) {
                                            jsonTree = GsonProtectorUtils.toJsonTree(gson, GsonProtectorUtils.fromJson(gson, ((JSONArray) value).toString(), new TypeToken<List<? extends Object>>() { // from class: X.01kO
                                            }.getType()));
                                        } else {
                                            jsonTree = GsonProtectorUtils.toJsonTree(gson, value);
                                        }
                                    } else {
                                        jsonTree = null;
                                    }
                                    jsonObject2.add(StringsKt__StringsKt.removePrefix((String) entry2.getKey(), (CharSequence) c1415230mp4.a), jsonTree);
                                }
                                jsonObject.add("data", jsonObject2);
                                this.LIZ.finishWithResult(jsonObject);
                                C1EWF.LIZIZ(4, "GetActivitySettingMethod", "LuckyDogSDKApiManager callback success, size = " + map.size());
                            }
                        });
                        return;
                    }
                    return;
                }
                finishWithFailure(new Throwable("suffixList is null"));
                return;
            }
            finishWithFailure(new Throwable("keys is null"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.js.mat3.get75", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            finishWithFailure(e);
            C1EWF.LIZJ("GetActivitySettingMethod", null, e);
        }
    }
}
