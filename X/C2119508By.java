package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("oppo_seedling_card_config")
/* renamed from: X.08By, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2119508By {
    @JvmStatic
    public static final C09CH LIZ(String serviceId) {
        List<C09CH> listEmptyList;
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        try {
            String stringValue = SettingsManager.getInstance().getStringValue("oppo_seedling_card_config", "[{\"service_id\": \"536875654\", \"feature_name\": \"dailyRecommend\"},{\"service_id\": \"536875649\", \"feature_name\": \"liveAppointment\"},{\"service_id\": \"536875650\", \"feature_name\": \"followLiveBroadcast\"}]");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            Object objFromJson = GsonUtil.getGson().fromJson(stringValue, new TypeToken<List<? extends C09CH>>() { // from class: X.089a
            }.getType());
            Intrinsics.checkNotNull(objFromJson);
            listEmptyList = (List) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.sug.ex.see7", "gconli", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getConfigList failed ");
            sb.append(e.getMessage());
            C463150HzC.LIZ(6, "OppoSeedlingCard", StringBuilderCache.release(sb));
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        for (C09CH c09ch : listEmptyList) {
            if (Intrinsics.areEqual(serviceId, c09ch.LIZIZ())) {
                return c09ch;
            }
        }
        return null;
    }
}
