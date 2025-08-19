package com.bytedance.android.live.liveinteract.revenue.linkroomfight.api;

import X.C07WH;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2560509tw;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightReplyResult;
import com.bytedance.android.livesdkapi.depend.model.live.link.IRoomBattleProcessInfo;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkRoomFightReplyGuestInfo;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkRoomFightReplyResult extends FlexModelBase<ILinkRoomFightReplyResult> implements ILinkRoomFightReplyResult, InterfaceC2508409lX, C07WH {
    public static final C2560509tw Companion = new Object() { // from class: X.09tw
    };
    public static final InterfaceC21248117ym<LinkRoomFightReplyResult> META;
    public static final InterfaceC21252217zR meta_guest_infos;
    public static final InterfaceC21252217zR meta_process_info;

    @SerializedName("guest_infos")
    public List<? extends LinkRoomFightReplyGuestInfo> guestInfos;

    @SerializedName("process_info")
    public IRoomBattleProcessInfo processStatus;
    public NullableCachedModelProperty<IRoomBattleProcessInfo> processStatusDelegate;

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightReplyResult
    public IRoomBattleProcessInfo getProcessStatus() {
        return this.processStatusDelegate.getValue();
    }

    public void setGuestInfos(List<? extends LinkRoomFightReplyGuestInfo> list) {
        getDataNode().set(meta_guest_infos, list);
    }

    public void setProcessStatus(IRoomBattleProcessInfo iRoomBattleProcessInfo) {
        this.processStatusDelegate.setValue(iRoomBattleProcessInfo);
    }

    public LinkRoomFightReplyResult() {
        super(ILinkRoomFightReplyResult.class);
        this.processStatusDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_process_info, null);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightReplyResult
    public List<LinkRoomFightReplyGuestInfo> getGuestInfos() {
        return (List) getDataNode().get(meta_guest_infos, new ArrayList());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09tw] */
    static {
        C21247917yk c21247917yk = new C21247917yk("guest_infos", 1, new C1607280rop(new C21247617yh("webcast.data.CrossRoomLinkReplyGuestInfo")), AFLambdaS301S0000000_5.get$arr$(645));
        meta_guest_infos = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("process_info", 2, new C21247617yh("webcast.data.RoomBattleProcessInfo"), AFLambdaS301S0000000_5.get$arr$(646));
        meta_process_info = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkRoomFightReplyResult.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.ReplyCrossRoomLinkResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(LinkRoomFightReplyResult.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkRoomFightReplyResult(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.processStatusDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_process_info, null);
        getDataNode().initWith(reader, META);
    }
}
