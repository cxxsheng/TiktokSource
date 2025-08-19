package com.bytedance.android.gamecp.host_api.model.toolbar;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2547309ro;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.RoomGameDataChannelConfig")
/* loaded from: classes51.dex */
public final class RoomGameDataChannelConfig implements InterfaceC2508409lX {
    public static final C2547309ro Companion = new Object() { // from class: X.09ro
    };
    public static final InterfaceC21248117ym<RoomGameDataChannelConfig> META;
    public static final InterfaceC21252217zR meta_fusion_tag_id;
    public static final InterfaceC21252217zR meta_game_id;
    public static final InterfaceC21252217zR meta_live_stay_limit;

    @SerializedName("fusion_tag_id")
    public String _fusionTagId;

    @SerializedName("game_id")
    public String _gameId;

    @SerializedName("live_stay_limit")
    public Long _liveStayLimit;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getFusionTagId() {
        return this._fusionTagId;
    }

    public final String getGameId() {
        return this._gameId;
    }

    public final Long getLiveStayLimit() {
        return this._liveStayLimit;
    }

    public final String get_fusionTagId() {
        return this._fusionTagId;
    }

    public final String get_gameId() {
        return this._gameId;
    }

    public final Long get_liveStayLimit() {
        return this._liveStayLimit;
    }

    public final void setFusionTagId(String str) {
        this._fusionTagId = str;
    }

    public final void setGameId(String str) {
        this._gameId = str;
    }

    public final void setLiveStayLimit(Long l) {
        this._liveStayLimit = l;
    }

    public final void set_fusionTagId(String str) {
        this._fusionTagId = str;
    }

    public final void set_gameId(String str) {
        this._gameId = str;
    }

    public final void set_liveStayLimit(Long l) {
        this._liveStayLimit = l;
    }

    public RoomGameDataChannelConfig() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._liveStayLimit = 0L;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09ro] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("fusion_tag_id", 1, c260390A2g, null);
        meta_fusion_tag_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("game_id", 2, c260390A2g, null);
        meta_game_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("live_stay_limit", 3, C0A2Z.LIZJ, null);
        meta_live_stay_limit = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomGameDataChannelConfig.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomGameDataChannelConfig");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(RoomGameDataChannelConfig.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomGameDataChannelConfig(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._liveStayLimit = 0L;
        getDataNode().initWith(reader, META);
    }
}
