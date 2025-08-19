package com.bytedance.android.live.broadcast.api.model;

import X.C1463710o5G;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.PreBlockInfoResponse.Data")
/* loaded from: classes25.dex */
public final class PreBlockInfoResponse implements InterfaceC2508409lX {
    public static final C1463710o5G Companion = new Object() { // from class: X.0o5G
    };
    public static final InterfaceC21248117ym<PreBlockInfoResponse> META;
    public static final InterfaceC21252217zR meta_block_info;

    @SerializedName("block_info")
    public List<RoomCreateInfo.BlockDetail> _blockInfo;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreBlockInfoResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this._blockInfo == null) {
            this._blockInfo = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final List<RoomCreateInfo.BlockDetail> getBlockInfo() {
        return this._blockInfo;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final List<RoomCreateInfo.BlockDetail> get_blockInfo() {
        return this._blockInfo;
    }

    public final void setBlockInfo(List<RoomCreateInfo.BlockDetail> list) {
        this._blockInfo = list;
    }

    public final void set_blockInfo(List<RoomCreateInfo.BlockDetail> list) {
        this._blockInfo = list;
    }

    public PreBlockInfoResponse() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0o5G] */
    static {
        C21247917yk c21247917yk = new C21247917yk("block_info", 1, new C1607280rop(new C21247617yh("webcast.api.room.BlockDetail")), AFLambdaS328S0000000_30.get$arr$(30));
        meta_block_info = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PreBlockInfoResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.PreBlockInfoResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(PreBlockInfoResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
