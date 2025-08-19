package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C261360A5z;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.liveinteract.plantform.model.IEarlyJoinChannelData;
import com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.linkmic_audience.ReplyResponse.EarlyJoinChannelData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class EarlyJoinChannelData extends FlexModelBase<IEarlyJoinChannelData> implements IEarlyJoinChannelData, InterfaceC2508409lX, C07WH {
    public static final C261360A5z Companion = new C261360A5z();
    public static final InterfaceC21248117ym<EarlyJoinChannelData> META;
    public static final InterfaceC21252217zR meta_already_join_channel;
    public static final InterfaceC21252217zR meta_data;

    @SerializedName("already_join_channel")
    public boolean alreadyJoinChannel;

    @SerializedName("data")
    public IJoinChannelResult joinChannelResp;
    public NullableCachedModelProperty<IJoinChannelResult> joinChannelRespDelegate;

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IEarlyJoinChannelData
    public boolean getAlreadyJoinChannel() {
        return ((Boolean) getDataNode().get(meta_already_join_channel, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IEarlyJoinChannelData
    public IJoinChannelResult getJoinChannelResp() {
        return this.joinChannelRespDelegate.getValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IEarlyJoinChannelData
    public void setAlreadyJoinChannel(boolean z) {
        getDataNode().set(meta_already_join_channel, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IEarlyJoinChannelData
    public void setJoinChannelResp(IJoinChannelResult iJoinChannelResult) {
        this.joinChannelRespDelegate.setValue(iJoinChannelResult);
    }

    public EarlyJoinChannelData() {
        super(IEarlyJoinChannelData.class);
        this.joinChannelRespDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_data, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("alreadyJoinChannel ");
        sb.append(getAlreadyJoinChannel());
        return StringBuilderCache.release(sb);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("already_join_channel", 1, C260360A2d.LIZJ, null);
        meta_already_join_channel = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("data", 2, new C21247617yh("webcast.api.linkmic_audience.JoinChannelResponse.ResponseData"), AFLambdaS301S0000000_5.get$arr$(883));
        meta_data = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(EarlyJoinChannelData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.ReplyResponse.EarlyJoinChannelData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(EarlyJoinChannelData.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EarlyJoinChannelData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.joinChannelRespDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_data, null);
        getDataNode().initWith(reader, META);
    }
}
