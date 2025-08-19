package X;

import com.bytedance.android.live.browser.jsbridge.base.GetBatchClientSettingsResultModel;
import com.bytedance.android.livesdk.config.LIVE_DRAWER_ENTRANCE_KEY;
import com.bytedance.android.livesdk.config.LIVE_DRAWER_NEED_REPLACE_FEED;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B3D, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B3D extends AbstractC287260B7p<C270820Acf, GetBatchClientSettingsResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0B3G] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        GetBatchClientSettingsResultModel getBatchClientSettingsResultModel = new GetBatchClientSettingsResultModel();
        ?? r4 = new Object() { // from class: X.0B3G

            @SerializedName("settings")
            public JsonObject LIZ;

            public final void LIZ(JsonObject jsonObject) {
                this.LIZ = jsonObject;
            }
        };
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("new_dynamic_drawer_title_style", C0B3F.LIZ.getValue());
        Gson gson = C0E5W.LIZJ;
        jsonObject.add("live_history_pop_config", GsonProtectorUtils.toJsonTree(gson, C0B3I.LIZ.getValue()));
        jsonObject.addProperty("live_feed_drawer_concern_list_guide_continued_seconds", C276620Am1.LIZ.getValue());
        jsonObject.add("live_follow_moment_schema", GsonProtectorUtils.toJsonTree(gson, C285620B1h.LIZ.getValue()));
        jsonObject.add("live_enable_open_topic", GsonProtectorUtils.toJsonTree(gson, C0B3E.LIZ.getValue()));
        jsonObject.add("live_drawer_entrance_key", GsonProtectorUtils.toJsonTree(gson, LIVE_DRAWER_ENTRANCE_KEY.INSTANCE.getValue()));
        jsonObject.add("live_drawer_need_replace_feed", GsonProtectorUtils.toJsonTree(gson, LIVE_DRAWER_NEED_REPLACE_FEED.INSTANCE.getValue()));
        jsonObject.add("feed_drawer_urls", GsonProtectorUtils.toJsonTree(gson, C278050AoK.LIZ.getValue()));
        jsonObject.add("live_drawer_multi_tab_config", GsonProtectorUtils.toJsonTree(gson, C0B3C.LIZ.getValue()));
        jsonObject.add("nearby_tv_drawer_info", GsonProtectorUtils.toJsonTree(gson, C278070AoM.LIZ.getValue()));
        r4.LIZ(jsonObject);
        getBatchClientSettingsResultModel.LIZIZ(r4);
        getBatchClientSettingsResultModel.LIZ(GetBatchClientSettingsResultModel.Code.Success);
        finishWithResult(getBatchClientSettingsResultModel);
    }
}
