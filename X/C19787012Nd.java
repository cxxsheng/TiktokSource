package X;

import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12Nd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19787012Nd {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String state, String group, String str, String str2, Long l, String str3, int i) {
        if ((i & 8) != 0) {
            str = null;
        }
        if ((i & 16) != 0) {
            str2 = null;
        }
        if ((i & 32) != 0) {
            l = null;
        }
        if ((i & 64) != 0) {
            str3 = null;
        }
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(group, "group");
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("state", state);
        jSONObject.putOpt("from", "fe");
        jSONObject.putOpt("group", group);
        jSONObject.putOpt("portrait_list", str);
        jSONObject.putOpt("portrait_name", str2);
        jSONObject.putOpt("duration", l);
        jSONObject.putOpt("fail_reason", str3);
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Json("ad_client_ai_portrait_trace", jSONObject);
        }
    }

    public static void LIZ(String state, String str, Boolean bool, Boolean bool2, Long l, String str2, String str3, int i) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            bool = null;
        }
        if ((i & 16) != 0) {
            bool2 = null;
        }
        if ((i & 32) != 0) {
            l = null;
        }
        if ((i & 64) != 0) {
            str2 = null;
        }
        if ((i & 128) != 0) {
            str3 = null;
        }
        Intrinsics.checkNotNullParameter(state, "state");
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("state", state);
        jSONObject.putOpt("from", "fe");
        jSONObject.putOpt("need_feature", str);
        jSONObject.putOpt("static_success", bool);
        jSONObject.putOpt("dynamic_success", bool2);
        jSONObject.putOpt("duration", l);
        jSONObject.putOpt("creativeId", str2);
        jSONObject.putOpt("fail_reason", str3);
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Json("ad_client_ai_feature_trace", jSONObject);
        }
    }
}
