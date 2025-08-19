package com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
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

@ProtoMessage("webcast.game_distribute.api.GetGameFeedResponse.Data")
/* loaded from: classes51.dex */
public final class GetGameFeedResponse implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @SerializedName("feed_items")
    public List<GameFeedItem> a;

    @SerializedName("video_offset")
    public Integer b;

    @SerializedName("live_offset")
    public Integer c;

    @SerializedName("has_more")
    public Boolean d;

    @SerializedName("tabs")
    public List<GameFeedTabInfo> e;

    @SerializedName("hide_tab")
    public Boolean f;
    public final transient ReflectiveFlexDataNode g;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public GetGameFeedResponse() {
        this.a = new ArrayList();
        this.b = 0;
        this.c = 0;
        Boolean bool = Boolean.FALSE;
        this.d = bool;
        this.e = new ArrayList();
        this.f = bool;
        this.g = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("feed_items", 1, new C1607280rop(new C21247617yh("webcast.data.GameFeedItem")), AFLambdaS301S0000000_5.get$arr$(92));
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("video_offset", 2, c260330A2a, null);
        C21247917yk c21247917yk3 = new C21247917yk("live_offset", 3, c260330A2a, null);
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("has_more", 4, c260360A2d, null);
        C21247917yk c21247917yk5 = new C21247917yk("tabs", 6, new C1607280rop(new C21247617yh("webcast.data.GameFeedTabInfo")), AFLambdaS301S0000000_5.get$arr$(93));
        C21247917yk c21247917yk6 = new C21247917yk("hide_tab", 8, c260360A2d, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk3, c21247917yk5, c21247917yk4, c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetGameFeedResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.game_distribute.api.GetGameFeedResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(GetGameFeedResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetGameFeedResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = new ArrayList();
        this.b = 0;
        this.c = 0;
        Boolean bool = Boolean.FALSE;
        this.d = bool;
        this.e = new ArrayList();
        this.f = bool;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
        if (this.a == null) {
            this.a = new ArrayList();
        }
        if (this.e == null) {
            this.e = new ArrayList();
        }
    }
}
