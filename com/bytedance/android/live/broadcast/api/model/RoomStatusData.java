package com.bytedance.android.live.broadcast.api.model;

import X.C0A2Z;
import X.C1463720o5H;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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

@ProtoMessage("webcast.api.gamelive.GameRoomStatsData")
/* loaded from: classes25.dex */
public final class RoomStatusData implements InterfaceC2508409lX {
    public static final C1463720o5H Companion = new Object() { // from class: X.0o5H
    };
    public static final InterfaceC21248117ym<RoomStatusData> META;
    public static final InterfaceC21252217zR meta_live_comment_ucnt;
    public static final InterfaceC21252217zR meta_live_consume_ucnt;
    public static final InterfaceC21252217zR meta_live_new_fans_ucnt;
    public static final InterfaceC21252217zR meta_live_watch_ucnt;
    public static final InterfaceC21252217zR meta_room_id;

    @SerializedName("live_comment_ucnt")
    public long _commentCount;

    @SerializedName("live_consume_ucnt")
    public long _giftCount;

    @SerializedName("live_new_fans_ucnt")
    public long _newFansCount;

    @SerializedName("room_id")
    public long _roomId;

    @SerializedName("live_watch_ucnt")
    public long _watchCount;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomStatusData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final long getCommentCount() {
        return this._commentCount;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final long getGiftCount() {
        return this._giftCount;
    }

    public final long getNewFansCount() {
        return this._newFansCount;
    }

    public final long getRoomId() {
        return this._roomId;
    }

    public final long getWatchCount() {
        return this._watchCount;
    }

    public final long get_commentCount() {
        return this._commentCount;
    }

    public final long get_giftCount() {
        return this._giftCount;
    }

    public final long get_newFansCount() {
        return this._newFansCount;
    }

    public final long get_roomId() {
        return this._roomId;
    }

    public final long get_watchCount() {
        return this._watchCount;
    }

    public final void setCommentCount(long j) {
        this._commentCount = j;
    }

    public final void setGiftCount(long j) {
        this._giftCount = j;
    }

    public final void setNewFansCount(long j) {
        this._newFansCount = j;
    }

    public final void setRoomId(long j) {
        this._roomId = j;
    }

    public final void setWatchCount(long j) {
        this._watchCount = j;
    }

    public final void set_commentCount(long j) {
        this._commentCount = j;
    }

    public final void set_giftCount(long j) {
        this._giftCount = j;
    }

    public final void set_newFansCount(long j) {
        this._newFansCount = j;
    }

    public final void set_roomId(long j) {
        this._roomId = j;
    }

    public final void set_watchCount(long j) {
        this._watchCount = j;
    }

    public RoomStatusData() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0o5H] */
    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("room_id", 1, c0a2z, null);
        meta_room_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("live_watch_ucnt", 2, c0a2z, null);
        meta_live_watch_ucnt = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("live_new_fans_ucnt", 3, c0a2z, null);
        meta_live_new_fans_ucnt = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("live_consume_ucnt", 4, c0a2z, null);
        meta_live_consume_ucnt = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("live_comment_ucnt", 5, c0a2z, null);
        meta_live_comment_ucnt = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2, c21247917yk5, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomStatusData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gamelive.GameRoomStatsData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(RoomStatusData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
