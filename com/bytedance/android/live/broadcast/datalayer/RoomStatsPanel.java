package com.bytedance.android.live.broadcast.datalayer;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2550309sI;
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
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.anchor.GetRoomPanelResponse.RoomStatsPanel")
/* loaded from: classes51.dex */
public final class RoomStatsPanel implements InterfaceC2508409lX {
    public static final C2550309sI Companion = new Object() { // from class: X.09sI
    };
    public static final InterfaceC21248117ym<RoomStatsPanel> META;
    public static final InterfaceC21252217zR meta_panel_title;
    public static final InterfaceC21252217zR meta_room_stats;

    @SerializedName("panel_title")
    public String _panelTitle;

    @SerializedName("room_stats")
    public List<RoomStats> _roomStats;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomStatsPanel(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this._roomStats == null) {
            this._roomStats = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getPanelTitle() {
        return this._panelTitle;
    }

    public final List<RoomStats> getRoomStats() {
        return this._roomStats;
    }

    public final String get_panelTitle() {
        return this._panelTitle;
    }

    public final List<RoomStats> get_roomStats() {
        return this._roomStats;
    }

    public final void setPanelTitle(String str) {
        this._panelTitle = str;
    }

    public final void setRoomStats(List<RoomStats> list) {
        this._roomStats = list;
    }

    public final void set_panelTitle(String str) {
        this._panelTitle = str;
    }

    public final void set_roomStats(List<RoomStats> list) {
        this._roomStats = list;
    }

    public RoomStatsPanel() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09sI] */
    static {
        C21247917yk c21247917yk = new C21247917yk("panel_title", 1, C260390A2g.LIZJ, null);
        meta_panel_title = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("room_stats", 2, new C1607280rop(new C21247617yh("webcast.api.anchor.GetRoomPanelResponse.RoomStats")), AFLambdaS301S0000000_5.get$arr$(442));
        meta_room_stats = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomStatsPanel.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.anchor.GetRoomPanelResponse.RoomStatsPanel");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(RoomStatsPanel.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
