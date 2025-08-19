package com.bytedance.android.live.base.model.feedback;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C263510AEg;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.FeedbackCard.RoomCardStruct")
/* loaded from: classes51.dex */
public final class RoomCardStruct implements InterfaceC2508409lX {
    public static final C263510AEg Companion = new C263510AEg();
    public static final InterfaceC21248117ym<RoomCardStruct> META;
    public static final InterfaceC21252217zR meta_data;
    public static final InterfaceC21252217zR meta_sub_title;
    public static final InterfaceC21252217zR meta_title;
    public transient FlexDataNode dataNode;
    public boolean isLike;

    @SerializedName("data")
    public Room room;

    @SerializedName("sub_title")
    public String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomCardStruct(ProtoReader reader) {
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

    public final boolean isLike() {
        return this.isLike;
    }

    public RoomCardStruct() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("data", 1, new C21247617yh("webcast.data.Room"), AFLambdaS301S0000000_5.get$arr$(217));
        meta_data = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_TITLE, 2, c260390A2g, null);
        meta_title = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("sub_title", 3, c260390A2g, null);
        meta_sub_title = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomCardStruct.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.FeedbackCard.RoomCardStruct");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(RoomCardStruct.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void setLike(boolean z) {
        this.isLike = z;
    }
}
