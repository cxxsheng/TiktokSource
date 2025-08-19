package X;

import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.browser.jsbridge.base.OpenVSMessageBoardInputPanelResultModel;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdkapi.interact.OpenVSMsgBoardInputEvent;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n8A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1427070n8A extends AbstractC1411830mja<C1427090n8C, OpenVSMessageBoardInputPanelResultModel> implements OpenVSMsgBoardInputEvent.Callback {
    @Override // com.bytedance.android.livesdkapi.interact.OpenVSMsgBoardInputEvent.Callback
    public final void onCancel() {
        OpenVSMessageBoardInputPanelResultModel openVSMessageBoardInputPanelResultModel = new OpenVSMessageBoardInputPanelResultModel();
        openVSMessageBoardInputPanelResultModel.LIZ(OpenVSMessageBoardInputPanelResultModel.Code.Success);
        openVSMessageBoardInputPanelResultModel.LIZIZ(new C1427080n8B());
        finishWithResult(openVSMessageBoardInputPanelResultModel);
    }

    public final void LJIIIIZZ(C1427090n8C c1427090n8C) {
        String asString;
        String asString2;
        int asInt;
        String str;
        JsonElement jsonElement;
        String asString3;
        String asString4;
        String asString5;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        JsonElement jsonElement4;
        JsonElement jsonElement5;
        JsonElement jsonElement6;
        JsonElement jsonElement7;
        JsonElement jsonElement8;
        JsonElement jsonElement9;
        RxBus rxBusLIZJ = RxBus.LIZJ();
        JsonObject jsonObjectLIZ = c1427090n8C.LIZ();
        String asString6 = null;
        if (jsonObjectLIZ != null && (jsonElement9 = jsonObjectLIZ.get("source")) != null) {
            asString = jsonElement9.getAsString();
        } else {
            asString = null;
        }
        JsonObject jsonObjectLIZ2 = c1427090n8C.LIZ();
        if (jsonObjectLIZ2 != null && (jsonElement8 = jsonObjectLIZ2.get("show_type")) != null) {
            asString2 = jsonElement8.getAsString();
        } else {
            asString2 = null;
        }
        JsonObject jsonObjectLIZ3 = c1427090n8C.LIZ();
        if (jsonObjectLIZ3 != null && (jsonElement7 = jsonObjectLIZ3.get("gradient_type")) != null) {
            asInt = jsonElement7.getAsInt();
        } else {
            asInt = 0;
        }
        JsonObject jsonObjectLIZ4 = c1427090n8C.LIZ();
        if (jsonObjectLIZ4 != null && (jsonElement6 = jsonObjectLIZ4.get("tab_type")) != null && jsonElement6.getAsInt() == 0) {
            str = "hot";
        } else {
            JsonObject jsonObjectLIZ5 = c1427090n8C.LIZ();
            if (jsonObjectLIZ5 != null && (jsonElement = jsonObjectLIZ5.get("tab_type")) != null && jsonElement.getAsInt() == 1) {
                str = "latest";
            } else {
                str = "";
            }
        }
        JsonObject jsonObjectLIZ6 = c1427090n8C.LIZ();
        if (jsonObjectLIZ6 != null && (jsonElement5 = jsonObjectLIZ6.get("parent_comment_id")) != null) {
            asString3 = jsonElement5.getAsString();
        } else {
            asString3 = null;
        }
        JsonObject jsonObjectLIZ7 = c1427090n8C.LIZ();
        if (jsonObjectLIZ7 != null && (jsonElement4 = jsonObjectLIZ7.get("reply_comment_id")) != null) {
            asString4 = jsonElement4.getAsString();
        } else {
            asString4 = null;
        }
        JsonObject jsonObjectLIZ8 = c1427090n8C.LIZ();
        if (jsonObjectLIZ8 != null && (jsonElement3 = jsonObjectLIZ8.get("reply_user_id")) != null) {
            asString5 = jsonElement3.getAsString();
        } else {
            asString5 = null;
        }
        JsonObject jsonObjectLIZ9 = c1427090n8C.LIZ();
        if (jsonObjectLIZ9 != null && (jsonElement2 = jsonObjectLIZ9.get("enter_from_merge")) != null) {
            asString6 = jsonElement2.getAsString();
        }
        rxBusLIZJ.LIZ(new OpenVSMsgBoardInputEvent(this, asString, asString2, asInt, str, asString3, asString4, asString5, asString6));
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        Observable<IBaseUser> observableLogin;
        InterfaceC1485280oe3 interfaceC1485280oe3User2;
        C1427090n8C params = (C1427090n8C) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User2 = iUserService.user()) != null && interfaceC1485280oe3User2.isLogin()) {
            LJIIIIZZ(params);
            return;
        }
        IUserService iUserService2 = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService2 == null || (interfaceC1485280oe3User = iUserService2.user()) == null || (observableLogin = interfaceC1485280oe3User.login(context.getContext(), MiddlewareLoginParams.builder().build())) == null) {
            return;
        }
        observableLogin.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS253S0300000_30(this, params, context, 23), 334), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 760), 334));
    }

    @Override // com.bytedance.android.livesdkapi.interact.OpenVSMsgBoardInputEvent.Callback
    public final void LIZLLL(String str, String str2, String str3, String str4, String str5, String str6) {
        OpenVSMessageBoardInputPanelResultModel openVSMessageBoardInputPanelResultModel = new OpenVSMessageBoardInputPanelResultModel();
        openVSMessageBoardInputPanelResultModel.LIZ(OpenVSMessageBoardInputPanelResultModel.Code.Success);
        C1427080n8B c1427080n8B = new C1427080n8B();
        c1427080n8B.LIZJ(str);
        c1427080n8B.LIZIZ(str2);
        c1427080n8B.LJI(str3);
        c1427080n8B.LIZ(str4);
        c1427080n8B.LIZLLL(str5);
        c1427080n8B.LJ(str6);
        c1427080n8B.LJFF(str6);
        openVSMessageBoardInputPanelResultModel.LIZIZ(c1427080n8B);
        finishWithResult(openVSMessageBoardInputPanelResultModel);
    }
}
