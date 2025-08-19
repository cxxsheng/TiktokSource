package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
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

/* renamed from: X.0aSM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C939870aSM extends AbstractC939880aSN<C939860aSL, JsonObject> {
    public final String a = "data.";

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C939860aSL params = (C939860aSL) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            List<String> listLIZ = params.LIZ();
            if (listLIZ != null && !listLIZ.isEmpty()) {
                List<String> listLIZ2 = params.LIZ();
                if (listLIZ2 != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : listLIZ2) {
                        if (((String) obj2).length() > 0) {
                            arrayList.add(obj2);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.a);
                        sb.append(str);
                        arrayList2.add(StringBuilderCache.release(sb));
                    }
                    ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getUgSettingsByKey(1, arrayList2, new InterfaceC462501kK() { // from class: X.01kI
                        @Override // X.InterfaceC462501kK
                        public final void LIZ(Map<String, Object> map) {
                            JsonElement jsonTree;
                            if (map == null) {
                                this.LIZ.finishWithFailure();
                                return;
                            }
                            JsonObject jsonObject = new JsonObject();
                            JsonObject jsonObject2 = new JsonObject();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Map.Entry<String, Object> entry : map.entrySet()) {
                                if (entry.getValue() != null) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            C939870aSM c939870aSM = this.LIZ;
                            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                Object value = entry2.getValue();
                                c939870aSM.getClass();
                                Gson gson = GsonHelper.get();
                                if (value != null) {
                                    if (value instanceof JSONObject) {
                                        jsonTree = GsonProtectorUtils.toJsonTree(gson, GsonProtectorUtils.fromJson(gson, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) value), Object.class));
                                    } else if (value instanceof JSONArray) {
                                        jsonTree = GsonProtectorUtils.toJsonTree(gson, GsonProtectorUtils.fromJson(gson, ((JSONArray) value).toString(), new TypeToken<List<? extends Object>>() { // from class: X.01it
                                        }.getType()));
                                    } else {
                                        jsonTree = GsonProtectorUtils.toJsonTree(gson, value);
                                    }
                                } else {
                                    jsonTree = null;
                                }
                                Object key = entry2.getKey();
                                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                                jsonObject2.add(StringsKt__StringsKt.removePrefix((String) key, (CharSequence) c939870aSM.a), jsonTree);
                            }
                            jsonObject.add("data", jsonObject2);
                            this.LIZ.finishWithResult(jsonObject);
                        }
                    });
                    return;
                }
                finishWithFailure(new Throwable("suffixList is null"));
                return;
            }
            finishWithFailure(new Throwable("keys is null"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.get47", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            finishWithFailure(e);
        }
    }
}
