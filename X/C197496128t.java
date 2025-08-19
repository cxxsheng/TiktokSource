package X;

import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.hybrid_impl.jsb.GetGameCPLiveCommonTrackContextResultModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.128t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197496128t extends AbstractC1414770moK<JsonObject, GetGameCPLiveCommonTrackContextResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.128w] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            String json = C19776212Iz.LIZ.create().toJson(GamecpTracker.LJIIJ(null, null));
            GetGameCPLiveCommonTrackContextResultModel getGameCPLiveCommonTrackContextResultModel = new GetGameCPLiveCommonTrackContextResultModel();
            getGameCPLiveCommonTrackContextResultModel.LIZ(GetGameCPLiveCommonTrackContextResultModel.Code.Success);
            ?? r1 = new Object() { // from class: X.128w

                @SerializedName("commonParams")
                public JsonObject LIZ;

                public final void LIZ(JsonObject jsonObject) {
                    this.LIZ = jsonObject;
                }
            };
            r1.LIZ(C19776212Iz.LIZLLL.parse(json).getAsJsonObject());
            getGameCPLiveCommonTrackContextResultModel.LIZIZ(r1);
            finishWithResult(getGameCPLiveCommonTrackContextResultModel);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.hyb.js.get86", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C1484260ocP.LIZJ("Error getting common track data from JSB", th, false);
            GetGameCPLiveCommonTrackContextResultModel getGameCPLiveCommonTrackContextResultModel2 = new GetGameCPLiveCommonTrackContextResultModel();
            getGameCPLiveCommonTrackContextResultModel2.LIZ(GetGameCPLiveCommonTrackContextResultModel.Code.Failed);
            getGameCPLiveCommonTrackContextResultModel2.LIZJ("Error in getting common track data");
            finishWithResult(getGameCPLiveCommonTrackContextResultModel2);
        }
    }
}
