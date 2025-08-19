package X;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0LGf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C544300LGf {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZJ(Intent intent) {
        if (intent == null) {
            return null;
        }
        return LIZLLL(intent.getExtras());
    }

    @JvmStatic
    public static final String LIZLLL(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        String string = bundle.getString("track_params");
        if ((string == null && (string = bundle.getString("activity_mob_json")) == null) || StringsKt__StringsKt.isBlank(string)) {
            Uri uri = (Uri) bundle.getParcelable("extra_uri_data");
            if (uri != null) {
                return uri.getQueryParameter("track_params");
            }
            return string;
        }
        return string;
    }

    @JvmStatic
    public static final String LIZ(String str, Map map) {
        boolean z;
        Intrinsics.checkNotNullParameter(map, "map");
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            String json = GsonUtil.toJson(map);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            return json;
        }
        try {
            str = Uri.decode(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.tra11", "atra8p", "java/lang/Exception", ProfileManager.VERSION);
        }
        try {
            Map mutableMap = MapsKt__MapsKt.toMutableMap(JsonExtKt.toMap(new JSONObject(str)));
            for (Map.Entry entry : map.entrySet()) {
                mutableMap.put((String) entry.getKey(), entry.getValue());
            }
            String json2 = GsonUtil.toJson(mutableMap);
            Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
            return json2;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ut.tra11", "atra8p", "java/lang/Exception", ProfileManager.VERSION);
            String json3 = GsonUtil.toJson(map);
            Intrinsics.checkNotNullExpressionValue(json3, "toJson(...)");
            return json3;
        }
    }

    @JvmStatic
    public static final void LIZIZ(String str, Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            try {
                str = Uri.decode(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.tra11", "aptra8p", "java/lang/Exception", ProfileManager.VERSION);
            }
            try {
                for (Map.Entry<String, Object> entry : JsonExtKt.toMap(new JSONObject(str)).entrySet()) {
                    map.put(entry.getKey(), entry.getValue());
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ut.tra11", "aptra8p", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
