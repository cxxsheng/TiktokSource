package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService;
import com.bytedance.android.livesdk.jsbridge.methods.GetLiveLocalLifeRoomInfoResultModel;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0mxS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1420430mxS extends AbstractC1414960mod<JsonObject, GetLiveLocalLifeRoomInfoResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0mxT] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        ILiveLocalLifeService iLiveLocalLifeService;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.getContext() instanceof FragmentActivity) {
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null && (iLiveLocalLifeService = (ILiveLocalLifeService) liveService.liveLocalLifeService(ILiveLocalLifeService.class)) != null) {
                Context context2 = context.getContext();
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                JSONObject currentRoomInfo = iLiveLocalLifeService.getCurrentRoomInfo((FragmentActivity) context2);
                if (currentRoomInfo != null) {
                    GetLiveLocalLifeRoomInfoResultModel getLiveLocalLifeRoomInfoResultModel = new GetLiveLocalLifeRoomInfoResultModel();
                    getLiveLocalLifeRoomInfoResultModel.LIZ(GetLiveLocalLifeRoomInfoResultModel.Code.Success);
                    ?? r1 = new Object() { // from class: X.0mxT

                        @SerializedName("code")
                        public Number LIZ;

                        @SerializedName("live_room_info")
                        public String LIZIZ;

                        public final void LIZ(Number number) {
                            this.LIZ = number;
                        }

                        public final void LIZIZ(String str) {
                            this.LIZIZ = str;
                        }
                    };
                    r1.LIZ(1);
                    r1.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(currentRoomInfo));
                    getLiveLocalLifeRoomInfoResultModel.LIZIZ(r1);
                    finishWithResult(getLiveLocalLifeRoomInfoResultModel);
                    return;
                }
            }
            finishWithFailure(new Throwable("context is not FragmentActivity"));
        }
    }
}
