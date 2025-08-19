package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.service.protocol.setting.SettingService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0wni, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1798790wni extends AbstractC1798800wnj {
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"openudid", "oaid"});

    public final void callbackExceptPrivateData(JSONObject jSONObject) {
        JSONObject sDKRootSetting = ((SettingService) this.LIZ.getService(SettingService.class)).getSDKRootSetting("bdp_general_info_settings");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("generalInfoSettings: ");
        sb.append(sDKRootSetting);
        BdpLogger.i("GetGeneralInfoApiHandler", StringBuilderCache.release(sb));
        if (sDKRootSetting != null) {
            JSONArray jSONArrayOptJSONArray = sDKRootSetting.optJSONArray("private_fields");
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                jSONObject.remove(jSONArrayOptJSONArray.optString(i));
            }
        } else {
            Iterator<String> it = LIZIZ.iterator();
            while (it.hasNext()) {
                jSONObject.remove(it.next());
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("callbackExceptPrivateData: ");
        sb2.append(jSONObject);
        BdpLogger.i("GetGeneralInfoApiHandler", StringBuilderCache.release(sb2));
        C1798830wnm c1798830wnm = new C1798830wnm();
        c1798830wnm.LIZ.put("info", jSONObject);
        callbackOk(c1798830wnm.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1798790wni(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
