package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09dl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2460209dl implements InterfaceC2508409lX {
    public static final C21247717yi p;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("card_inst_id")
    public long b;

    @SerializedName("card_id")
    public long c;

    @SerializedName("card_name")
    public String d;

    @SerializedName("card_desc")
    public String e;

    @SerializedName("use_type")
    public int f;

    @SerializedName("effect_type")
    public int g;

    @SerializedName("effect_task")
    public C2459609df h;

    @SerializedName("resource")
    public C2460409dn i;

    @SerializedName("bonus_info")
    public C2452909ca j;

    @SerializedName("get_time")
    public long k;

    @SerializedName("unuse_expire_time")
    public long l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("status")
    public int f1325m;

    @SerializedName("show_content")
    public String n;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String o;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2460209dl() {
        this.a = new ReflectiveFlexDataNode(this);
        this.n = "";
        this.o = "";
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("card_inst_id", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("card_id", 2, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("card_name", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("card_desc", 4, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("use_type", 5, c260330A2a, null);
        C21247917yk c21247917yk6 = new C21247917yk("effect_type", 6, c260330A2a, null);
        C21247917yk c21247917yk7 = new C21247917yk("effect_task", 7, new C21247617yh("webcast.data.ChestCardEffectTask"), new AObjectS15S0000000_5(291));
        C21247917yk c21247917yk8 = new C21247917yk("resource", 8, new C21247617yh("webcast.data.ChestCardResource"), new AObjectS15S0000000_5(293));
        C21247917yk c21247917yk9 = new C21247917yk("bonus_info", 9, new C21247617yh("webcast.data.ChestCardBonusInfo"), new AObjectS15S0000000_5(297));
        C21247917yk c21247917yk10 = new C21247917yk("get_time", 10, c0a2z, null);
        C21247917yk c21247917yk11 = new C21247917yk("unuse_expire_time", 11, c0a2z, null);
        C21247917yk c21247917yk12 = new C21247917yk("status", 12, c260330A2a, null);
        C21247917yk c21247917yk13 = new C21247917yk("show_content", 13, c260390A2g, null);
        C21247917yk c21247917yk14 = new C21247917yk(MiPushMessage.KEY_EXTRA, 100, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk8, c21247917yk10, c21247917yk11, c21247917yk6, c21247917yk, c21247917yk2, c21247917yk5, c21247917yk13, c21247917yk7, c21247917yk14, c21247917yk3, c21247917yk4, c21247917yk12};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2460209dl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ChestCardInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 14);
        p = new C21247717yi(C2460209dl.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2460209dl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.n = "";
        this.o = "";
        reflectiveFlexDataNode.initWith(reader, p);
    }
}
