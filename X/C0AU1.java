package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.livesdk.link.model.IAutoMatchLogPb;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AU1, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AU1 extends Extra implements InterfaceC2508409lX {
    public static final C21247717yi c;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("log_pb")
    public IAutoMatchLogPb b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0AU1(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, c);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C0AU1() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("log_pb", 1, new C21247617yh("webcast.api.battle.BattleAutoMatchResult.Extra.LogPb"), new AObjectS15S0000000_5(487))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C0AU1.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.battle.BattleAutoMatchResult.Extra");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        c = new C21247717yi(C0AU1.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
