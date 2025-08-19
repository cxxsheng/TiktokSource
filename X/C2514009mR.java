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

@ProtoMessage("webcast.gamecp.api.TeamPlayEntrance")
/* renamed from: X.09mR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2514009mR implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("show_entrance")
    public boolean a;

    @SerializedName("status")
    public int b;

    @SerializedName("is_team_play_introducing")
    public boolean c;
    public final transient ReflectiveFlexDataNode d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2514009mR(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public C2514009mR() {
        this.d = new ReflectiveFlexDataNode(this);
    }

    static {
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("show_entrance", 1, c260360A2d, null);
        C21247917yk c21247917yk2 = new C21247917yk("status", 2, C260330A2a.LIZJ, null);
        C21247917yk c21247917yk3 = new C21247917yk("is_team_play_introducing", 3, c260360A2d, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2514009mR.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.TeamPlayEntrance");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(C2514009mR.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
