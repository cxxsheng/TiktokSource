package com.bytedance.android.live.ktv.common.model.api;

import X.C0A2Z;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2578009wl;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class MultiChorusInfo implements InterfaceC2508409lX {
    public static final C21247717yi k;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("user_ids")
    public List<Long> b;

    @SerializedName("user_open_ids")
    public List<String> c;

    @SerializedName("leader_user_id")
    public long d;

    @SerializedName("leader_user_open_id")
    public String e;

    @SerializedName("song_id")
    public long f;

    @SerializedName("song_type")
    public int g;

    @SerializedName("chorus_id")
    public String h;

    @SerializedName("user_base_map")
    public Map<Long, MultiChorusUserBase> i;

    @SerializedName("open_user_base_map")
    public Map<String, MultiChorusUserBase> j;

    public final String getChorusId() {
        return this.h;
    }

    public final List<Long> getChorusUsers() {
        return this.b;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final long getSongId() {
        return this.f;
    }

    public final int getSongType() {
        return this.g;
    }

    public final Map<String, MultiChorusUserBase> getUserBaseMapString() {
        return C2578009wl.LJFF(this.i);
    }

    public final List<String> LIZ() {
        return C2578009wl.LJ(getChorusUsers());
    }

    public final String getLeadUserIdString() {
        return C2578009wl.LIZLLL(Long.valueOf(this.d), this.e);
    }

    public MultiChorusInfo() {
        this.a = new ReflectiveFlexDataNode(this);
        this.e = "";
        this.h = "";
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("user_ids", 1, new C1607280rop(c0a2z), null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("user_open_ids", 5000, new C1607280rop(c260390A2g), null);
        C21247917yk c21247917yk3 = new C21247917yk("leader_user_id", 2, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("leader_user_open_id", 5001, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("song_id", 3, c0a2z, null);
        C21247917yk c21247917yk6 = new C21247917yk("song_type", 4, C260330A2a.LIZJ, null);
        C21247917yk c21247917yk7 = new C21247917yk("chorus_id", 6, c260390A2g, null);
        C21247917yk c21247917yk8 = new C21247917yk("user_base_map", 5, new C1607300ror(c0a2z, new C21247617yh("webcast.data.MultiChorusUserBase")), AFLambdaS301S0000000_5.get$arr$(521));
        C21247917yk c21247917yk9 = new C21247917yk("open_user_base_map", 5002, new C1607300ror(c260390A2g, new C21247617yh("webcast.data.MultiChorusUserBase")), AFLambdaS301S0000000_5.get$arr$(520));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk4, c21247917yk2, c21247917yk, c21247917yk6, c21247917yk7, c21247917yk3, c21247917yk9, c21247917yk8};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MultiChorusInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MultiChorusInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        k = new C21247717yi(MultiChorusInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiChorusInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.e = "";
        this.h = "";
        reflectiveFlexDataNode.initWith(reader, k);
        if (this.b == null) {
            this.b = new ArrayList();
        }
        if (this.c == null) {
            this.c = new ArrayList();
        }
        if (this.i == null) {
            this.i = new LinkedHashMap();
        }
        if (this.j == null) {
            this.j = new LinkedHashMap();
        }
    }
}
