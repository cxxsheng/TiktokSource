package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cXz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1020240cXz {
    public static final String[] LIZ = {"detail_enter_page", "detail_enter_method", "poi_enter_page", "poi_enter_method", "showcase_enter_page", "showcase_enter_method", "personal_enter_page", "personal_enter_method", "room_id", "enter_method", "action_type", "enter_from_merge"};

    @JvmStatic
    public static final Map<String, String> LIZLLL(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String string = sharePackage.getExtras().getString("business_log_params");
        if (string == null) {
            return linkedHashMap;
        }
        try {
            linkedHashMap.putAll(LIZ(string));
            Result.m1866constructorimpl(Unit.INSTANCE);
            return linkedHashMap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.hos.sha.pd.sha95", "getCouponShareParams", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return linkedHashMap;
        }
    }

    @JvmStatic
    public static final Map<String, String> LIZ(String str) {
        String json;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Gson gson = GsonProvider.CC.get().getGson();
        try {
            Object objFromJson = gson.fromJson(str, new TypeToken<Map<String, Object>>() { // from class: X.01m3
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            for (Map.Entry entry : MapsKt__MapsKt.toMap((Map) objFromJson).entrySet()) {
                Object value = entry.getValue();
                if (value instanceof String) {
                    json = (String) value;
                } else {
                    json = gson.toJson(value);
                }
                linkedHashMap.put(entry.getKey(), json);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return linkedHashMap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.hos.sha.pd.sha95", "jsontstrma", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return linkedHashMap;
        }
    }

    @JvmStatic
    public static final void LIZJ(Map map, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        for (Map.Entry entry : map.entrySet()) {
            eventMapBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final String LIZIZ(String str, Map<String, String> map) {
        String str2;
        if (map == null) {
            return str;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean z = false;
        for (String str3 : LIZ) {
            String str4 = map.get(str3);
            if (str4 != null) {
                linkedHashMap.put(str3, str4);
            }
        }
        linkedHashMap.put("enter_from", "project_detail_page");
        if (str != null) {
            if (linkedHashMap.isEmpty()) {
                z = true;
            }
            if (!z) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        jSONObject.put((String) entry.getKey(), entry.getValue());
                    }
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Result.m1866constructorimpl(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    str2 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.hos.sha.pd.sha95", "aptlifshext1", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    str2 = objCreateFailure;
                }
                if (Result.m1869exceptionOrNullimpl(str2) == null) {
                    str = str2;
                }
                return str;
            }
            return str;
        }
        return str;
    }
}
