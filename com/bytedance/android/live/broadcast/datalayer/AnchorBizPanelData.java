package com.bytedance.android.live.broadcast.datalayer;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2550109sG;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.message.Text;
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

@ProtoMessage("webcast.api.anchor.GetRoomPanelResponse.Data")
/* loaded from: classes51.dex */
public final class AnchorBizPanelData implements InterfaceC2508409lX {
    public static final C2550109sG Companion = new Object() { // from class: X.09sG
    };
    public static final InterfaceC21248117ym<AnchorBizPanelData> META;
    public static final InterfaceC21252217zR meta_abnormal_type;
    public static final InterfaceC21252217zR meta_change_text;
    public static final InterfaceC21252217zR meta_refresh_time;
    public static final InterfaceC21252217zR meta_room_stats_panel_list;
    public static final InterfaceC21252217zR meta_suggest_list;
    public static final InterfaceC21252217zR meta_suggest_text;
    public static final InterfaceC21252217zR meta_url;

    @SerializedName("abnormal_type")
    public String _abnormalType;

    @SerializedName("change_text")
    public Text _changeText;

    @SerializedName("refresh_time")
    public Long _interval;

    @SerializedName("room_stats_panel_list")
    public List<RoomStatsPanel> _roomStatsPanelList;

    @SerializedName("url")
    public String _schema;

    @SerializedName("suggest_list")
    public List<Suggest> _suggestList;

    @SerializedName("suggest_text")
    public Text _suggestText;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorBizPanelData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this._roomStatsPanelList == null) {
            this._roomStatsPanelList = new ArrayList();
        }
        if (this._suggestList == null) {
            this._suggestList = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final String getAbnormalType() {
        return this._abnormalType;
    }

    public final Text getChangeText() {
        return this._changeText;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final Long getInterval() {
        return this._interval;
    }

    public final List<RoomStatsPanel> getRoomStatsPanelList() {
        return this._roomStatsPanelList;
    }

    public final String getSchema() {
        return this._schema;
    }

    public final List<Suggest> getSuggestList() {
        return this._suggestList;
    }

    public final Text getSuggestText() {
        return this._suggestText;
    }

    public final String get_abnormalType() {
        return this._abnormalType;
    }

    public final Text get_changeText() {
        return this._changeText;
    }

    public final Long get_interval() {
        return this._interval;
    }

    public final List<RoomStatsPanel> get_roomStatsPanelList() {
        return this._roomStatsPanelList;
    }

    public final String get_schema() {
        return this._schema;
    }

    public final List<Suggest> get_suggestList() {
        return this._suggestList;
    }

    public final Text get_suggestText() {
        return this._suggestText;
    }

    public final void setAbnormalType(String str) {
        this._abnormalType = str;
    }

    public final void setChangeText(Text text) {
        this._changeText = text;
    }

    public final void setInterval(Long l) {
        this._interval = l;
    }

    public final void setRoomStatsPanelList(List<RoomStatsPanel> list) {
        this._roomStatsPanelList = list;
    }

    public final void setSchema(String str) {
        this._schema = str;
    }

    public final void setSuggestList(List<Suggest> list) {
        this._suggestList = list;
    }

    public final void setSuggestText(Text text) {
        this._suggestText = text;
    }

    public final void set_abnormalType(String str) {
        this._abnormalType = str;
    }

    public final void set_changeText(Text text) {
        this._changeText = text;
    }

    public final void set_interval(Long l) {
        this._interval = l;
    }

    public final void set_roomStatsPanelList(List<RoomStatsPanel> list) {
        this._roomStatsPanelList = list;
    }

    public final void set_schema(String str) {
        this._schema = str;
    }

    public final void set_suggestList(List<Suggest> list) {
        this._suggestList = list;
    }

    public final void set_suggestText(Text text) {
        this._suggestText = text;
    }

    public AnchorBizPanelData() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09sG] */
    static {
        C21247917yk c21247917yk = new C21247917yk("change_text", 1, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(437));
        meta_change_text = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("abnormal_type", 7, c260390A2g, null);
        meta_abnormal_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("suggest_text", 2, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(440));
        meta_suggest_text = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("room_stats_panel_list", 3, new C1607280rop(new C21247617yh("webcast.api.anchor.GetRoomPanelResponse.RoomStatsPanel")), AFLambdaS301S0000000_5.get$arr$(438));
        meta_room_stats_panel_list = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("suggest_list", 4, new C1607280rop(new C21247617yh("webcast.api.anchor.GetRoomPanelResponse.Suggest")), AFLambdaS301S0000000_5.get$arr$(439));
        meta_suggest_list = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("url", 5, c260390A2g, null);
        meta_url = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("refresh_time", 6, C0A2Z.LIZJ, null);
        meta_refresh_time = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk3, c21247917yk2, c21247917yk4, c21247917yk, c21247917yk6, c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AnchorBizPanelData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.anchor.GetRoomPanelResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(AnchorBizPanelData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
