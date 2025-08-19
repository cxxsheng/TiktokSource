package com.bytedance.android.live.ktv.common.model.api;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2566809ux;
import X.C260330A2a;
import X.C260370A2e;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class JoinRealTimeChorusResponse implements InterfaceC2508409lX {
    public static final C21247717yi h;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("user_type")
    public int b;

    @SerializedName("rtc_ext_info")
    public String c;

    @SerializedName("live_core_ext_info")
    public String d;

    @SerializedName("sub_rtc_ext_info")
    public String e;

    @SerializedName("chorus_cdn_info")
    public C2566809ux f;

    @SerializedName("concert_volume")
    public double g;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public JoinRealTimeChorusResponse() {
        this.a = new ReflectiveFlexDataNode(this);
        this.c = "";
        this.d = "";
        this.e = "";
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("user_type", 1, C260330A2a.LIZJ, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("rtc_ext_info", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("live_core_ext_info", 4, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("sub_rtc_ext_info", 3, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, new C21247917yk("concert_volume", 8, C260370A2e.LIZJ, null), c21247917yk, c21247917yk2, new C21247917yk("chorus_cdn_info", 5, new C21247617yh("webcast.data.ChorusCDNInfo"), AFLambdaS301S0000000_5.get$arr$(509)), c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(JoinRealTimeChorusResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv.JoinChorusResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(JoinRealTimeChorusResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public JoinRealTimeChorusResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.c = "";
        this.d = "";
        this.e = "";
        reflectiveFlexDataNode.initWith(reader, h);
    }
}
