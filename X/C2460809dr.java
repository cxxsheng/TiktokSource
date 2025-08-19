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

/* renamed from: X.09dr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2460809dr implements InterfaceC2508409lX {
    public static final C21247717yi f;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("user_id")
    public long b;

    @SerializedName("chest_card")
    public C2460209dl c;

    @SerializedName("user_open_id")
    public String d;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String e;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2460809dr() {
        this.a = new ReflectiveFlexDataNode(this);
        this.e = "";
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("user_id", 1, C0A2Z.LIZJ, null);
        C21247917yk c21247917yk2 = new C21247917yk("chest_card", 2, new C21247617yh("webcast.data.ChestCardInfo"), new AObjectS15S0000000_5(310));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, new C21247917yk(MiPushMessage.KEY_EXTRA, 100, c260390A2g, null), new C21247917yk("user_open_id", 5000, c260390A2g, null), c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2460809dr.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ChestOpenedInfo.WinningUser");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(C2460809dr.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2460809dr(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.e = "";
        reflectiveFlexDataNode.initWith(reader, f);
    }
}
