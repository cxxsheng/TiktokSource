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

@ProtoMessage("webcast.gamecp.api.UserReserveItem")
/* renamed from: X.09lG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2506709lG implements InterfaceC2508409lX {
    public static final C21247717yi f;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("reserved_total_by_game_anchor")
    public String b;

    @SerializedName("reserved_status")
    public int c;

    @SerializedName("reserved_today_by_game_anchor")
    public String d;

    @SerializedName("reserved_total_by_game")
    public String e;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2506709lG() {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = "";
        this.d = "";
        this.e = "";
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("reserved_total_by_game_anchor", 1, c260390A2g, null), new C21247917yk("reserved_status", 2, C260330A2a.LIZJ, null), new C21247917yk("reserved_today_by_game_anchor", 3, c260390A2g, null), new C21247917yk("reserved_total_by_game", 4, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2506709lG.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.UserReserveItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(C2506709lG.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2506709lG(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = "";
        this.d = "";
        this.e = "";
        reflectiveFlexDataNode.initWith(reader, f);
    }
}
