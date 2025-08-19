package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2578109wm;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.liveinteract.multiscene.LinkMicTeamFightInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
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

@ProtoMessage("webcast.api.linkmic_profit.UpdateTeamBattleTeamResponse.ResponseData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class UpdateTeamfightTeamResponse extends FlexModelBase<IUpdateTeamfightTeamResponse> implements IUpdateTeamfightTeamResponse, InterfaceC2508409lX, C07WH {
    public static final C2578109wm Companion = new C2578109wm();
    public static final InterfaceC21248117ym<UpdateTeamfightTeamResponse> META;
    public static final InterfaceC21252217zR meta_teamfight_info;

    @SerializedName("teamfight_info")
    public final LinkMicTeamFightInfo linkMicTeamFightInfo;
    public NullableCachedModelProperty<LinkMicTeamFightInfo> linkMicTeamFightInfoDelegate;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IUpdateTeamfightTeamResponse
    public LinkMicTeamFightInfo getLinkMicTeamFightInfo() {
        return this.linkMicTeamFightInfoDelegate.getValue();
    }

    public UpdateTeamfightTeamResponse() {
        super(IUpdateTeamfightTeamResponse.class);
        this.linkMicTeamFightInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_teamfight_info, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("teamfight_info", 1, new C21247617yh("webcast.data.LinkmicTeamfightInfo"), AFLambdaS301S0000000_5.get$arr$(986));
        meta_teamfight_info = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(UpdateTeamfightTeamResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_profit.UpdateTeamBattleTeamResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(UpdateTeamfightTeamResponse.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UpdateTeamfightTeamResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.linkMicTeamFightInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_teamfight_info, null);
        getDataNode().initWith(reader, META);
    }
}
