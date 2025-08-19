package com.bytedance.android.live.broadcast.datalayer;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2550209sH;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.anchor.GetRoomPanelResponse.RoomStats")
/* loaded from: classes51.dex */
public final class RoomStats implements InterfaceC2508409lX {
    public static final C2550209sH Companion = new Object() { // from class: X.09sH
    };
    public static final InterfaceC21248117ym<RoomStats> META;
    public static final InterfaceC21252217zR meta_stats_title;
    public static final InterfaceC21252217zR meta_stats_value;
    public static final InterfaceC21252217zR meta_text;

    @SerializedName("stats_title")
    public String _statsTitle;

    @SerializedName("stats_value")
    public String _statsValue;

    @SerializedName("text")
    public Text _text;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomStats(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getStatsTitle() {
        return this._statsTitle;
    }

    public final String getStatsValue() {
        return this._statsValue;
    }

    public final Text getText() {
        return this._text;
    }

    public final String get_statsTitle() {
        return this._statsTitle;
    }

    public final String get_statsValue() {
        return this._statsValue;
    }

    public final Text get_text() {
        return this._text;
    }

    public final void setStatsTitle(String str) {
        this._statsTitle = str;
    }

    public final void setStatsValue(String str) {
        this._statsValue = str;
    }

    public final void setText(Text text) {
        this._text = text;
    }

    public final void set_statsTitle(String str) {
        this._statsTitle = str;
    }

    public final void set_statsValue(String str) {
        this._statsValue = str;
    }

    public final void set_text(Text text) {
        this._text = text;
    }

    public RoomStats() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09sH] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("stats_title", 1, c260390A2g, null);
        meta_stats_title = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("stats_value", 2, c260390A2g, null);
        meta_stats_value = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("text", 3, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(441));
        meta_text = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomStats.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.anchor.GetRoomPanelResponse.RoomStats");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(RoomStats.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
