package com.bytedance.android.live.base.model.banner;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C261380A6b;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.feed.OperationCard.OperationMultipleRoom")
/* loaded from: classes51.dex */
public final class OperationMultipleRoom implements InterfaceC2508409lX {
    public static final C261380A6b Companion = new C261380A6b();
    public static final InterfaceC21248117ym<OperationMultipleRoom> META;
    public static final InterfaceC21252217zR meta_aggregate_column_title;
    public static final InterfaceC21252217zR meta_cover;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_rooms;
    public static final InterfaceC21252217zR meta_tag;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_type;

    @SerializedName("aggregate_column_title")
    public String columTitle;

    @SerializedName("cover")
    public ImageModel cover;
    public transient FlexDataNode dataNode;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("rooms")
    public List<? extends Room> rooms;

    @SerializedName("tag")
    public OperationMultipleRoomTag tag;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("type")
    public Integer type;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OperationMultipleRoom(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this.rooms == null) {
            this.rooms = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public OperationMultipleRoom() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_TITLE, 1, c260390A2g, null);
        meta_title = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("cover", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(174));
        meta_cover = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("tag", 3, new C21247617yh("webcast.api.feed.OperationCard.OperationMultipleRoom.Tag"), AFLambdaS301S0000000_5.get$arr$(176));
        meta_tag = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("rooms", 4, new C1607280rop(new C21247617yh("webcast.data.Room")), AFLambdaS301S0000000_5.get$arr$(175));
        meta_rooms = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("aggregate_column_title", 5, c260390A2g, null);
        meta_aggregate_column_title = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("type", 6, C260330A2a.LIZJ, null);
        meta_type = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk(MiPushMessage.KEY_EXTRA, 7, c260390A2g, null);
        meta_extra = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk7, c21247917yk5, c21247917yk3, c21247917yk, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(OperationMultipleRoom.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.feed.OperationCard.OperationMultipleRoom");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(OperationMultipleRoom.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
