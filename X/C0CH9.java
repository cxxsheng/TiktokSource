package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.jsbridge.base.GetRevenueLotteryLogParamsResultModel;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.model.UserType;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CH9, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CH9 extends C0CHA<JsonObject, GetRevenueLotteryLogParamsResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.0CHB] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        String currentUserIdStr;
        int i;
        String str;
        String str2;
        LiveMode value;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        String str3 = "";
        if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("function_type2", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionTypeForLog());
        InterfaceC1702306eo<LiveMode> liveMode = C313670CBe.LJ().getLiveMode();
        if (liveMode != null && (value = liveMode.getValue()) != null) {
            i = C0CH8.LIZ[value.ordinal()];
        } else {
            i = -1;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            str3 = "media";
                        }
                    } else {
                        str3 = "voice_live";
                    }
                } else {
                    str3 = "third_party";
                }
            } else {
                str3 = "game";
            }
        } else {
            str3 = "video_live";
        }
        linkedHashMap.put("live_type", str3);
        linkedHashMap.put("play_mode", C295200Bat.LIZ());
        UserType userTypeTryGetTargetUserType = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).tryGetTargetUserType(currentUserIdStr);
        if (userTypeTryGetTargetUserType != null) {
            int i2 = C0CH8.LIZIZ[userTypeTryGetTargetUserType.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3 && i2 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str2 = "user";
                } else {
                    str2 = "guest";
                }
            } else {
                str2 = "anchor";
            }
            linkedHashMap.put("user_type", str2);
        }
        if (((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isAudienceSingEnableSwitchOn()) {
            str = "on";
        } else {
            str = "off";
        }
        linkedHashMap.put("order_status", str);
        GetRevenueLotteryLogParamsResultModel getRevenueLotteryLogParamsResultModel = new GetRevenueLotteryLogParamsResultModel();
        getRevenueLotteryLogParamsResultModel.LIZ(GetRevenueLotteryLogParamsResultModel.Code.Success);
        ?? r1 = new Object() { // from class: X.0CHB

            @SerializedName("logParams")
            public String LIZ;

            public final void LIZ(String str4) {
                this.LIZ = str4;
            }
        };
        r1.LIZ(GsonProtectorUtils.toJson(GsonHelper.get(), linkedHashMap));
        getRevenueLotteryLogParamsResultModel.LIZIZ(r1);
        finishWithResult(getRevenueLotteryLogParamsResultModel);
    }
}
