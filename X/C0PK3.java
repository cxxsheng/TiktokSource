package X;

import com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.GamePropIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceCardType;
import com.bytedance.android.gamecp.hybrid_impl.jsb.GetGameCPCurrentExplainPropInfoResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PK3, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PK3 extends AbstractC667150PzS<JsonObject, GetGameCPCurrentExplainPropInfoResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0PK4] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0PK4] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        GameIntroduceCardItem cardData;
        Boolean boolIsIntroducingCardManually;
        String str;
        String string;
        Long roomId;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
        String str2 = null;
        if (interfaceC19606011gV != null) {
            cardData = interfaceC19606011gV.getCardData();
        } else {
            cardData = null;
        }
        IGameCpLiveOuterService iGameCpLiveOuterService = (IGameCpLiveOuterService) C646030PFm.LIZ(InterfaceC19606011gV.class);
        if (iGameCpLiveOuterService != null) {
            Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
            if (roomLIZJ != null && (roomId = roomLIZJ.getRoomId()) != null) {
                string = roomId.toString();
            } else {
                string = null;
            }
            boolIsIntroducingCardManually = iGameCpLiveOuterService.isIntroducingCardManually(string, null, "DEFAULT");
        } else {
            boolIsIntroducingCardManually = null;
        }
        if (cardData != null && cardData.e == IntroduceCardType.PROP.getType() && Intrinsics.areEqual(boolIsIntroducingCardManually, Boolean.TRUE)) {
            GetGameCPCurrentExplainPropInfoResultModel getGameCPCurrentExplainPropInfoResultModel = new GetGameCPCurrentExplainPropInfoResultModel();
            getGameCPCurrentExplainPropInfoResultModel.LIZ(GetGameCPCurrentExplainPropInfoResultModel.Code.Success);
            ?? r1 = new Object() { // from class: X.0PK4

                @SerializedName("propId")
                public String LIZ;

                @SerializedName("propName")
                public String LIZIZ;

                public final void LIZ(String str3) {
                    this.LIZ = str3;
                }

                public final void LIZIZ(String str3) {
                    this.LIZIZ = str3;
                }
            };
            GamePropIntroduceCardItem gamePropIntroduceCardItem = cardData.i;
            if (gamePropIntroduceCardItem != null) {
                str = gamePropIntroduceCardItem.f;
            } else {
                str = null;
            }
            r1.LIZ(str);
            GamePropIntroduceCardItem gamePropIntroduceCardItem2 = cardData.i;
            if (gamePropIntroduceCardItem2 != null) {
                str2 = gamePropIntroduceCardItem2.e;
            }
            r1.LIZIZ(str2);
            getGameCPCurrentExplainPropInfoResultModel.LIZIZ(r1);
            finishWithResult(getGameCPCurrentExplainPropInfoResultModel);
            return;
        }
        GetGameCPCurrentExplainPropInfoResultModel getGameCPCurrentExplainPropInfoResultModel2 = new GetGameCPCurrentExplainPropInfoResultModel();
        getGameCPCurrentExplainPropInfoResultModel2.LIZ(GetGameCPCurrentExplainPropInfoResultModel.Code.Success);
        getGameCPCurrentExplainPropInfoResultModel2.LIZIZ(new Object() { // from class: X.0PK4

            @SerializedName("propId")
            public String LIZ;

            @SerializedName("propName")
            public String LIZIZ;

            public final void LIZ(String str3) {
                this.LIZ = str3;
            }

            public final void LIZIZ(String str3) {
                this.LIZIZ = str3;
            }
        });
        finishWithResult(getGameCPCurrentExplainPropInfoResultModel2);
    }
}
