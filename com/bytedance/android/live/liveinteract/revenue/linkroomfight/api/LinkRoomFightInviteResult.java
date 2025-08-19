package com.bytedance.android.live.liveinteract.revenue.linkroomfight.api;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2560409tv;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightInviteResult;
import com.bytedance.android.livesdkapi.depend.model.live.link.IRoomBattleProcessInfo;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkRoomFightInviteResult extends FlexModelBase<ILinkRoomFightInviteResult> implements ILinkRoomFightInviteResult, InterfaceC2508409lX, C07WH {
    public static final C2560409tv Companion = new Object() { // from class: X.09tv
    };
    public static final InterfaceC21248117ym<LinkRoomFightInviteResult> META;
    public static final InterfaceC21252217zR meta_Toast;
    public static final InterfaceC21252217zR meta_process_info;

    @SerializedName("process_info")
    public IRoomBattleProcessInfo processStatus;
    public NullableCachedModelProperty<IRoomBattleProcessInfo> processStatusDelegate;

    @SerializedName("Toast")
    public String toast;

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightInviteResult
    public IRoomBattleProcessInfo getProcessStatus() {
        return this.processStatusDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightInviteResult
    public String getToast() {
        return (String) getDataNode().get(meta_Toast, null);
    }

    public void setProcessStatus(IRoomBattleProcessInfo iRoomBattleProcessInfo) {
        this.processStatusDelegate.setValue(iRoomBattleProcessInfo);
    }

    public void setToast(String str) {
        getDataNode().set(meta_Toast, str);
    }

    public LinkRoomFightInviteResult() {
        super(ILinkRoomFightInviteResult.class);
        this.processStatusDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_process_info, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09tv] */
    static {
        C21247917yk c21247917yk = new C21247917yk("process_info", 1, new C21247617yh("webcast.data.RoomBattleProcessInfo"), AFLambdaS301S0000000_5.get$arr$(642));
        meta_process_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("Toast", 2, C260390A2g.LIZJ, null);
        meta_Toast = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkRoomFightInviteResult.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.InviteCrossRoomLinkResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(LinkRoomFightInviteResult.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkRoomFightInviteResult(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.processStatusDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_process_info, null);
        getDataNode().initWith(reader, META);
    }
}
