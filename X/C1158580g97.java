package X;

import com.bytedance.ug.sdk.luckycat.container.inject.InjectDataManager;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0g97, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1158580g97 {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        JSONObject jSONObjectOptJSONObject = null;
        C1501000p3P.LJ("interactive_settings", "getStaticSetting start run", null);
        if (url.length() == 0) {
            return null;
        }
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(url, "://", "://polaris/", false, 4, (Object) null);
        InterfaceC1157170g6q injectDataManager = (InterfaceC1157170g6q) UgServiceMgr.get(InterfaceC1157170g6q.class);
        if (injectDataManager == null) {
            injectDataManager = new InjectDataManager();
        }
        JSONObject injectData = injectDataManager.getInjectData(strReplace$default, false);
        if (injectData != null) {
            jSONObjectOptJSONObject = injectData.optJSONObject("STATIC_SETTINGS_DATA");
        }
        C1501000p3P.LJ("interactive_settings", "getStaticSetting", MapsKt__MapsKt.mapOf(TuplesKt.to("res", jSONObjectOptJSONObject), TuplesKt.to("ugUrl", strReplace$default)));
        return jSONObjectOptJSONObject;
    }
}
