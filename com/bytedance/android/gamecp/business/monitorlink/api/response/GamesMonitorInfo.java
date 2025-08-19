package com.bytedance.android.gamecp.business.monitorlink.api.response;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2544509rM;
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

@ProtoMessage("webcast.gamecp.api.GamesMonitorInfo")
/* loaded from: classes51.dex */
public final class GamesMonitorInfo implements InterfaceC2508409lX {
    public static final C21247717yi k;

    @SerializedName("game_id")
    public String a;

    @SerializedName("show_monitor_url")
    public String b;

    @SerializedName("click_down_monitor_url")
    public String c;

    @SerializedName("click_icon_monitor_url")
    public String d;

    @SerializedName("track_info")
    public C2544509rM e;

    @SerializedName("allow_personal_device_info")
    public Boolean f;

    @SerializedName("group_leader_id")
    public String g;

    @SerializedName("group_task_id")
    public String h;

    @SerializedName("reserve_monitor_url")
    public String i;
    public final transient ReflectiveFlexDataNode j;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.j;
    }

    public GamesMonitorInfo() {
        this.f = Boolean.FALSE;
        this.j = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("game_id", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("show_monitor_url", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("click_down_monitor_url", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("click_icon_monitor_url", 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("track_info", 5, new C21247617yh("webcast.gamecp.api.TrackInfo"), AFLambdaS301S0000000_5.get$arr$(65));
        C21247917yk c21247917yk6 = new C21247917yk("allow_personal_device_info", 6, C260360A2d.LIZJ, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, new C21247917yk("reserve_monitor_url", 9, c260390A2g, null), new C21247917yk("group_leader_id", 7, c260390A2g, null), c21247917yk4, new C21247917yk("group_task_id", 8, c260390A2g, null), c21247917yk2, c21247917yk5, c21247917yk6, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GamesMonitorInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.GamesMonitorInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        k = new C21247717yi(GamesMonitorInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GamesMonitorInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.f = Boolean.FALSE;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.j = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, k);
    }
}
