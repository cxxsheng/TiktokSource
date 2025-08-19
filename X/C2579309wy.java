package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.UpdateGameScoreMessage.GameScoreInfo")
/* renamed from: X.09wy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2579309wy implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName("join_uid")
    public String a;

    @SerializedName("join_game")
    public boolean b;

    @SerializedName("score")
    public String c;

    @SerializedName("join_open_id")
    public String d;
    public final transient ReflectiveFlexDataNode e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2579309wy(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public C2579309wy() {
        this.e = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("join_game", 2, C260360A2d.LIZJ, null), new C21247917yk("score", 3, c260390A2g, null), new C21247917yk("join_uid", 1, c260390A2g, null), new C21247917yk("join_open_id", 5000, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2579309wy.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.UpdateGameScoreMessage.GameScoreInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(C2579309wy.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
