package X;

import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.hybrid_impl.jsb.GameGetDownloadListResultModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0PEF, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PEF extends AbstractC667250Pzc<JsonObject, GameGetDownloadListResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0PE2] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != 0) {
            context.getContext();
            iGameCPService.b(new C0PE4() { // from class: X.0PE2
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r5v0, types: [X.0PE3] */
                @Override // X.C0PE4
                public final void onResult(JSONObject jSONObject) {
                    C0PEF c0pef = this.LIZ;
                    GameGetDownloadListResultModel gameGetDownloadListResultModel = new GameGetDownloadListResultModel();
                    gameGetDownloadListResultModel.LIZ(GameGetDownloadListResultModel.Code.Success);
                    ?? r5 = new Object() { // from class: X.0PE3

                        @SerializedName("result")
                        public String LIZ;

                        public final void LIZ(String str) {
                            this.LIZ = str;
                        }
                    };
                    try {
                        r5.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.g.hyb.js.GameGetDownloadListMethod$invoke$1", "ores", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    gameGetDownloadListResultModel.LIZIZ(r5);
                    c0pef.finishWithResult(gameGetDownloadListResultModel);
                }
            });
        }
    }
}
