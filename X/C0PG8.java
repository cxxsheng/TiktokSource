package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livesdk.jsbridge.methods.GetLiveLifeCouponInfoResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PG8, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PG8 extends C0Q0O<C07IP, GetLiveLifeCouponInfoResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0PG9] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        List<Object> invalidCouponInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        GetLiveLifeCouponInfoResultModel getLiveLifeCouponInfoResultModel = new GetLiveLifeCouponInfoResultModel();
        IHostLiveLocalLife iHostLiveLocalLife = (IHostLiveLocalLife) ServiceManager.getService(IHostLiveLocalLife.class);
        List<Object> fullCouponInfo = null;
        if (iHostLiveLocalLife != null) {
            invalidCouponInfo = iHostLiveLocalLife.getInvalidCouponInfo();
            fullCouponInfo = iHostLiveLocalLife.getFullCouponInfo();
        } else {
            invalidCouponInfo = null;
        }
        ?? r1 = new Object() { // from class: X.0PG9

            @SerializedName("collected_list")
            public List<? extends Object> LIZ;

            @SerializedName("all_list")
            public List<? extends Object> LIZIZ;

            @SerializedName(MiPushMessage.KEY_EXTRA)
            public Object LIZJ;

            public final void LIZ(List<? extends Object> list) {
                this.LIZIZ = list;
            }

            public final void LIZIZ(List<? extends Object> list) {
                this.LIZ = list;
            }
        };
        r1.LIZIZ(invalidCouponInfo);
        r1.LIZ(fullCouponInfo);
        getLiveLifeCouponInfoResultModel.LIZ(GetLiveLifeCouponInfoResultModel.Code.Success);
        getLiveLifeCouponInfoResultModel.LIZIZ(r1);
        finishWithResult(getLiveLifeCouponInfoResultModel);
    }
}
