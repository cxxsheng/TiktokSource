package com.bytedance.android.live.liveinteract.wrds;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2506409lD;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class RoomLinkmicMicDisplayInfoSyncData implements InterfaceC2508409lX {
    public static final C2506409lD Companion = new Object() { // from class: X.09lD
    };
    public static final InterfaceC21248117ym<RoomLinkmicMicDisplayInfoSyncData> META;
    public static final InterfaceC21252217zR meta_room_display_info;
    public static final InterfaceC21252217zR meta_room_id;
    public transient FlexDataNode dataNode;

    @SerializedName("room_display_info")
    public Map<Long, ? extends RoomLinkmicMicDisplayInfo> roomDisplayInfo;

    @SerializedName("room_id")
    public long roomId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomLinkmicMicDisplayInfoSyncData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this.roomDisplayInfo == null) {
            this.roomDisplayInfo = new LinkedHashMap();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public RoomLinkmicMicDisplayInfoSyncData() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomLinkmicMicDisplayInfoSyncData(roomId=");
        sb.append(this.roomId);
        sb.append(", roomDisplayInfo=");
        sb.append(this.roomDisplayInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09lD] */
    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("room_id", 1, c0a2z, null);
        meta_room_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("room_display_info", 2, new C1607300ror(c0a2z, new C21247617yh("webcast.im.RoomLinkmicMicDisplayInfo")), AFLambdaS301S0000000_5.get$arr$(662));
        meta_room_display_info = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomLinkmicMicDisplayInfoSyncData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomLinkmicMicDisplayInfoSyncData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(RoomLinkmicMicDisplayInfoSyncData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
