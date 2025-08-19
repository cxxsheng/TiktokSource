package X;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0kVY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1326250kVY {
    public static final String LIZJ(Intent intent) {
        Uri uri;
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Bundle extras = intent.getExtras();
        if (extras == null) {
            return null;
        }
        String string = extras.getString("aweme_id");
        if ((string == null || StringsKt__StringsKt.isBlank(string)) && (uri = (Uri) extras.getParcelable("extra_uri_data")) != null) {
            return uri.getQueryParameter("aweme_id");
        }
        return string;
    }

    public static final String LIZLLL(Intent intent) {
        Uri uri;
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Bundle extras = intent.getExtras();
        if (extras == null) {
            return null;
        }
        String string = extras.getString("direct_to_detail_feed");
        if ((string == null || StringsKt__StringsKt.isBlank(string)) && (uri = (Uri) extras.getParcelable("extra_uri_data")) != null) {
            return uri.getQueryParameter("direct_to_detail_feed");
        }
        return string;
    }

    public static final void LIZIZ(String str, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C544300LGf.LIZIZ(str, linkedHashMap);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str2 = (String) entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                if (value instanceof String) {
                    eventMapBuilder.appendParam(str2, (String) value);
                } else {
                    eventMapBuilder.appendParam(str2, value);
                }
            }
        }
    }

    public static final void LJ(Bundle bundle, String str, JSONObject trackingParams) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(trackingParams, "trackingParams");
        if (ArraysKt___ArraysKt.contains(new String[]{"general_search", "search_result"}, str)) {
            trackingParams.put("search_related", "prop");
            bundle.putString("track_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(trackingParams));
        }
    }

    public static final void LIZ(String eventName, String str, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            try {
                str = Uri.decode(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.tra11", "appre13tra8p", "java/lang/Exception", ProfileManager.VERSION);
            }
            try {
                Type type = new TypeToken<Map<String, ? extends Map<String, ? extends String>>>() { // from class: X.0886
                }.getType();
                Gson gson = GsonUtil.getGson();
                Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
                Map map = (Map) ((Map) gson.fromJson(str, type)).get(eventName);
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        linkedHashMap.put((String) entry.getKey(), (String) entry.getValue());
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ut.tra11", "appre13tra8p", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            String str2 = (String) entry2.getKey();
            Object value = entry2.getValue();
            if (value != null) {
                if (value instanceof String) {
                    eventMapBuilder.appendParam(str2, (String) value);
                } else {
                    eventMapBuilder.appendParam(str2, value);
                }
            }
        }
    }
}
