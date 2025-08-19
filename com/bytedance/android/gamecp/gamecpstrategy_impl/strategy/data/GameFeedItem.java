package com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2454809ct;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC19711611xX;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.GameFeedItem")
/* loaded from: classes51.dex */
public final class GameFeedItem implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName("content_type")
    public Integer a;

    @SerializedName("aweme_struct")
    public C2454809ct b;

    @SerializedName("room")
    public Room c;
    public InterfaceC19711611xX d;

    @SerializedName("mix_id")
    public String e;
    public final transient ReflectiveFlexDataNode f;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public GameFeedItem() {
        this.a = -1;
        this.e = "";
        this.f = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("mix_id", 5, C260390A2g.LIZJ, null), new C21247917yk("content_type", 1, C260330A2a.LIZJ, null), new C21247917yk("aweme_struct", 2, new C21247617yh("webcast.data.GameAwemeStruct"), AFLambdaS301S0000000_5.get$arr$(87)), new C21247917yk("room", 3, new C21247617yh("webcast.data.Room"), AFLambdaS301S0000000_5.get$arr$(88))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GameFeedItem.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GameFeedItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        g = new C21247717yi(GameFeedItem.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameFeedItem(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = -1;
        this.e = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }
}
