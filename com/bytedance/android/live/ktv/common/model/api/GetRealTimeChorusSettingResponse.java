package com.bytedance.android.live.ktv.common.model.api;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2567509v4;
import X.C260330A2a;
import X.C260360A2d;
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
public final class GetRealTimeChorusSettingResponse implements InterfaceC2508409lX {

    /* renamed from: m, reason: collision with root package name */
    public static final C21247717yi f5824m;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("order_permission_type")
    public int b;

    @SerializedName("join_permission_type")
    public int c;

    @SerializedName("lead_chorus_switch")
    public int d;

    @SerializedName("assign_user_order_threshold")
    public long e;

    @SerializedName("assign_user_join_threshold")
    public long f;

    @SerializedName("assign_user_lead_threshold")
    public long g;

    @SerializedName("is_mass_chorus")
    public boolean h;

    @SerializedName("is_support_chorus_guest")
    public boolean i;

    @SerializedName("is_join_chorus_gift_invalid")
    public boolean j;

    @SerializedName("is_order_song_gift_invalid")
    public boolean k;

    @SerializedName("mix_stream_info")
    public C2567509v4 l;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public GetRealTimeChorusSettingResponse() {
        this.a = new ReflectiveFlexDataNode(this);
        this.d = 1;
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("order_permission_type", 1, c260330A2a, null);
        C21247917yk c21247917yk2 = new C21247917yk("join_permission_type", 2, c260330A2a, null);
        C21247917yk c21247917yk3 = new C21247917yk("lead_chorus_switch", 3, c260330A2a, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("assign_user_order_threshold", 4, c0a2z, null);
        C21247917yk c21247917yk5 = new C21247917yk("assign_user_join_threshold", 5, c0a2z, null);
        C21247917yk c21247917yk6 = new C21247917yk("assign_user_lead_threshold", 6, c0a2z, null);
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk6, c21247917yk, c21247917yk5, new C21247917yk("is_mass_chorus", 7, c260360A2d, null), c21247917yk3, new C21247917yk("is_support_chorus_guest", 8, c260360A2d, null), new C21247917yk("is_join_chorus_gift_invalid", 9, c260360A2d, null), new C21247917yk("is_order_song_gift_invalid", 10, c260360A2d, null), new C21247917yk("mix_stream_info", 12, new C21247617yh("webcast.data.ChorusMixStreamInfo"), AFLambdaS301S0000000_5.get$arr$(498))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetRealTimeChorusSettingResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv.GetRealTimeChorusSettingResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        f5824m = new C21247717yi(GetRealTimeChorusSettingResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetRealTimeChorusSettingResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.d = 1;
        reflectiveFlexDataNode.initWith(reader, f5824m);
    }
}
