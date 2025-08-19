package com.bytedance.android.live.broadcast.api.model;

import X.C1463730o5I;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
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
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.gamelive.GameRoomStatsResponse.Data")
/* loaded from: classes25.dex */
public final class RoomStatusResponse implements InterfaceC2508409lX {
    public static final C1463730o5I Companion = new Object() { // from class: X.0o5I
    };
    public static final InterfaceC21248117ym<RoomStatusResponse> META;
    public static final InterfaceC21252217zR meta_close_title;
    public static final InterfaceC21252217zR meta_is_match;
    public static final InterfaceC21252217zR meta_room_stats;

    @SerializedName("close_title")
    public String _closeTitle;

    @SerializedName("is_match")
    public boolean _shouldShow;

    @SerializedName("room_stats")
    public RoomStatusData _statusData;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final String getCloseTitle() {
        return this._closeTitle;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final boolean getShouldShow() {
        return this._shouldShow;
    }

    public final RoomStatusData getStatusData() {
        return this._statusData;
    }

    public final String get_closeTitle() {
        return this._closeTitle;
    }

    public final boolean get_shouldShow() {
        return this._shouldShow;
    }

    public final RoomStatusData get_statusData() {
        return this._statusData;
    }

    public final void setCloseTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._closeTitle = str;
    }

    public final void setShouldShow(boolean z) {
        this._shouldShow = z;
    }

    public final void setStatusData(RoomStatusData roomStatusData) {
        this._statusData = roomStatusData;
    }

    public final void set_closeTitle(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._closeTitle = value;
    }

    public final void set_shouldShow(boolean z) {
        this._shouldShow = z;
    }

    public final void set_statusData(RoomStatusData roomStatusData) {
        this._statusData = roomStatusData;
    }

    public RoomStatusResponse() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._closeTitle = "";
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0o5I] */
    static {
        C21247917yk c21247917yk = new C21247917yk("room_stats", 1, new C21247617yh("webcast.api.gamelive.GameRoomStatsData"), AFLambdaS328S0000000_30.get$arr$(69));
        meta_room_stats = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("close_title", 2, C260390A2g.LIZJ, null);
        meta_close_title = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("is_match", 3, C260360A2d.LIZJ, null);
        meta_is_match = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomStatusResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gamelive.GameRoomStatsResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(RoomStatusResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomStatusResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._closeTitle = "";
        getDataNode().initWith(reader, META);
    }
}
