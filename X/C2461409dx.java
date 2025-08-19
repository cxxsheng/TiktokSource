package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09dx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2461409dx implements InterfaceC2508409lX {
    public static final C21247717yi f;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("from_user")
    public C2461609dz b;

    @SerializedName("to_users")
    public List<C2461609dz> c;

    @SerializedName("card_info")
    public C2460209dl d;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String e;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2461409dx() {
        this.a = new ReflectiveFlexDataNode(this);
        this.e = "";
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk(MiPushMessage.KEY_EXTRA, 100, C260390A2g.LIZJ, null), new C21247917yk("to_users", 2, new C1607280rop(new C21247617yh("webcast.data.EffectChestCard.User")), new AObjectS15S0000000_5(242)), new C21247917yk("card_info", 3, new C21247617yh("webcast.data.ChestCardInfo"), new AObjectS15S0000000_5(246)), new C21247917yk("from_user", 1, new C21247617yh("webcast.data.EffectChestCard.User"), new AObjectS15S0000000_5(238))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2461409dx.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.EffectChestCard");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(C2461409dx.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2461409dx(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.e = "";
        reflectiveFlexDataNode.initWith(reader, f);
        if (this.c == null) {
            this.c = new ArrayList();
        }
    }
}
