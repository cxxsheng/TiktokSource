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

/* renamed from: X.09dp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2460609dp implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("winning_users")
    public List<C2460809dr> b;

    @SerializedName("thanks_card_resource")
    public C2460409dn c;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String d;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2460609dp() {
        this.a = new ReflectiveFlexDataNode(this);
        this.d = "";
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("winning_users", 1, new C1607280rop(new C21247617yh("webcast.im.ChestOpenedInfo.WinningUser")), new AObjectS15S0000000_5(301)), new C21247917yk(MiPushMessage.KEY_EXTRA, 100, C260390A2g.LIZJ, null), new C21247917yk("thanks_card_resource", 2, new C21247617yh("webcast.data.ChestCardResource"), new AObjectS15S0000000_5(304))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2460609dp.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ChestOpenedInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(C2460609dp.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2460609dp(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.d = "";
        reflectiveFlexDataNode.initWith(reader, e);
        if (this.b == null) {
            this.b = new ArrayList();
        }
    }
}
