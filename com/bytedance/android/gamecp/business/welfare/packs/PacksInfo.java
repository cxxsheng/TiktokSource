package com.bytedance.android.gamecp.business.welfare.packs;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2477409gX;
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

@ProtoMessage("webcast.gamecp.api.GameGiftInfo")
/* loaded from: classes51.dex */
public final class PacksInfo implements InterfaceC2508409lX {
    public static final C21247717yi n;

    @SerializedName("gift_name")
    public String a;

    @SerializedName("gift_id")
    public String b;

    @SerializedName("gift_image")
    public String c;

    @SerializedName("prop_items")
    public String d;

    @SerializedName("code_type")
    public Long e;

    @SerializedName("gift_count")
    public long f;

    @SerializedName("use_description")
    public String g;

    @SerializedName("has_receive")
    public boolean h;

    @SerializedName("game_code")
    public String i;

    @SerializedName("effective_end_time")
    public long j;

    @SerializedName("status")
    public long k;

    @SerializedName("play_info")
    public C2477409gX l;

    /* renamed from: m, reason: collision with root package name */
    public final transient ReflectiveFlexDataNode f5487m;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f5487m;
    }

    public PacksInfo() {
        this.k = 1L;
        this.f5487m = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("gift_name", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("gift_id", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("gift_image", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("prop_items", 4, c260390A2g, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("code_type", 5, c0a2z, null);
        C21247917yk c21247917yk6 = new C21247917yk("gift_count", 6, c0a2z, null);
        C21247917yk c21247917yk7 = new C21247917yk("use_description", 7, c260390A2g, null);
        C21247917yk c21247917yk8 = new C21247917yk("has_receive", 8, C260360A2d.LIZJ, null);
        C21247917yk c21247917yk9 = new C21247917yk("game_code", 9, c260390A2g, null);
        C21247917yk c21247917yk10 = new C21247917yk("effective_end_time", 10, c0a2z, null);
        C21247917yk c21247917yk11 = new C21247917yk("status", 11, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk3, c21247917yk4, c21247917yk10, c21247917yk2, c21247917yk7, c21247917yk, new C21247917yk("play_info", 14, new C21247617yh("webcast.gamecp.api.GamePlayInfo"), AFLambdaS301S0000000_5.get$arr$(81)), c21247917yk6, c21247917yk9, c21247917yk5, c21247917yk11};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PacksInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.GameGiftInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        n = new C21247717yi(PacksInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PacksInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.k = 1L;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f5487m = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, n);
    }
}
