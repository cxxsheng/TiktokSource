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

/* renamed from: X.09dt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2461009dt implements InterfaceC2508409lX {
    public static final C21247717yi h;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("chest_game_id")
    public long b;

    @SerializedName("status")
    public int c;

    @SerializedName("wait_chest_open_info")
    public C2461809e1 d;

    @SerializedName("chest_opened_info")
    public C2460609dp e;

    @SerializedName("card_effective_info")
    public C2461209dv f;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String g;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2461009dt() {
        this.a = new ReflectiveFlexDataNode(this);
        this.g = "";
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("chest_game_id", 1, C0A2Z.LIZJ, null);
        C21247917yk c21247917yk2 = new C21247917yk("status", 2, C260330A2a.LIZJ, null);
        C21247917yk c21247917yk3 = new C21247917yk("wait_chest_open_info", 4, new C21247617yh("webcast.im.WaitChestOpenInfo"), new AObjectS15S0000000_5(264));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, new C21247917yk("card_effective_info", 6, new C21247617yh("webcast.im.CardEffectInfo"), new AObjectS15S0000000_5(272)), new C21247917yk("chest_opened_info", 5, new C21247617yh("webcast.im.ChestOpenedInfo"), new AObjectS15S0000000_5(269)), new C21247917yk(MiPushMessage.KEY_EXTRA, 100, C260390A2g.LIZJ, null), c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2461009dt.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicChestGameStatus");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(C2461009dt.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2461009dt(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.g = "";
        reflectiveFlexDataNode.initWith(reader, h);
    }
}
