package com.bytedance.android.gamecp.business.datachannelmonitorlink.api.response;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2544309rK;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.GameDataChannelMonitorInfo")
/* loaded from: classes51.dex */
public final class GameDataChannelMonitorInfo implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName("game_id")
    public String a;

    @SerializedName("android_monitor_url")
    public String b;

    @SerializedName("ios_monitor_url")
    public String c;

    @SerializedName("track_info")
    public C2544309rK d;

    @SerializedName("allow_personal_device_info")
    public Boolean e;
    public final transient ReflectiveFlexDataNode f;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public GameDataChannelMonitorInfo() {
        this.e = Boolean.FALSE;
        this.f = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("android_monitor_url", 2, c260390A2g, null), new C21247917yk("ios_monitor_url", 3, c260390A2g, null), new C21247917yk("track_info", 4, new C21247617yh("webcast.gamecp.api.DataChannelTrackInfo"), AFLambdaS301S0000000_5.get$arr$(54)), new C21247917yk("allow_personal_device_info", 5, C260360A2d.LIZJ, null), new C21247917yk("game_id", 1, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GameDataChannelMonitorInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.GameDataChannelMonitorInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(GameDataChannelMonitorInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameDataChannelMonitorInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.e = Boolean.FALSE;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }
}
