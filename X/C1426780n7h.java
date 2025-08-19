package X;

import com.bytedance.android.live.browser.jsbridge.base.SetMessageBoardDataResultModel;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n7h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1426780n7h extends AbstractC1411920mjj<C1426790n7i, SetMessageBoardDataResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        InterfaceC1702406ep<Object> interfaceC1702406epSl1;
        RoomContext roomContextLIZLLL;
        InterfaceC1702406ep<InterfaceC1607800rpf> interfaceC1702406epCo1;
        InterfaceC1607800rpf value;
        InterfaceC1162704Zy<String> interfaceC1162704ZyC00;
        ReplayDataContext replayDataContextLJFF;
        C1426790n7i params = (C1426790n7i) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = params.LIZ();
        if (strLIZ != null && strLIZ.length() != 0 && Intrinsics.areEqual(strLIZ, "likeRelation")) {
            InterfaceC1753706n6 interfaceC1753706n6LIZJ = C1756906nc.LIZJ();
            if (interfaceC1753706n6LIZJ != null && (replayDataContextLJFF = interfaceC1753706n6LIZJ.LJFF(null)) != null) {
                interfaceC1702406epSl1 = replayDataContextLJFF.sl1();
            } else {
                interfaceC1702406epSl1 = null;
            }
            if ((((interfaceC1702406epSl1 instanceof InterfaceC1702406ep) && interfaceC1702406epSl1 != null && (value = (InterfaceC1607800rpf) interfaceC1702406epSl1.getValue()) != null) || ((roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null && (interfaceC1702406epCo1 = roomContextLIZLLL.Co1()) != null && (value = interfaceC1702406epCo1.getValue()) != null)) && (interfaceC1162704ZyC00 = value.C00()) != null) {
                interfaceC1162704ZyC00.setValue(params.LIZIZ());
            }
            SetMessageBoardDataResultModel setMessageBoardDataResultModel = new SetMessageBoardDataResultModel();
            setMessageBoardDataResultModel.LIZ(SetMessageBoardDataResultModel.Code.Success);
            finishWithResult(setMessageBoardDataResultModel);
        }
    }
}
