package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.tt.miniapp.event.Event;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Iti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C485230Iti extends AbstractC487660Ixd {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C485230Iti(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r9v1, types: [int] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    public static void LIZ(C485230Iti c485230Iti, String str, boolean z, boolean z2, String str2, boolean z3, int i) {
        String str3;
        String strOptString;
        String strOptString2;
        JSONObject bdpLog;
        JSONObject jSONObjectOptJSONObject;
        JSONObject bdpLog2;
        ?? r9 = z;
        if ((i & 2) != 0) {
            r9 = 0;
        }
        ?? r10 = z2;
        if ((i & 4) != 0) {
            r10 = 1;
        }
        Map<String, String> startPageQuery = null;
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            z3 = false;
        }
        Event.Builder builder = Event.builder("mp_get_phone_number_result", c485230Iti.LIZ, null, null);
        builder.kv("result_type", str);
        builder.kv("support_user_defined", Integer.valueOf((int) r9));
        builder.kv("fail_reason", str2);
        if (z3) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        builder.kv("need_second_confirm", str3);
        if (Intrinsics.areEqual(str, "success")) {
            builder.kv("is_douyin_bind", Integer.valueOf(r10 ^ 1));
        }
        SchemaInfo schemeInfo = c485230Iti.LIZ.getAppInfo().getSchemeInfo();
        if (schemeInfo != null && (bdpLog2 = schemeInfo.getBdpLog()) != null) {
            strOptString = bdpLog2.optString("group_id");
        } else {
            strOptString = null;
        }
        SchemaInfo schemeInfo2 = c485230Iti.LIZ.getAppInfo().getSchemeInfo();
        if (schemeInfo2 != null && (bdpLog = schemeInfo2.getBdpLog()) != null && (jSONObjectOptJSONObject = bdpLog.optJSONObject("log_extra")) != null) {
            strOptString2 = jSONObjectOptJSONObject.optString("rit", "");
        } else {
            strOptString2 = null;
        }
        SchemaInfo schemeInfo3 = c485230Iti.LIZ.getAppInfo().getSchemeInfo();
        if (schemeInfo3 != null) {
            startPageQuery = schemeInfo3.getStartPageQuery();
        }
        if (!TextUtils.isEmpty(strOptString)) {
            builder.kv("group_id", strOptString);
        }
        if (!TextUtils.isEmpty(strOptString2)) {
            builder.kv("rit", strOptString2);
        }
        if (startPageQuery != null && startPageQuery.containsKey("adid")) {
            builder.kv("adid", startPageQuery.get("adid"));
        }
        builder.flush();
    }
}
