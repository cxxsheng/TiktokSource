package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.message.model.LeadChorusSetting;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.ChorusLeaderSettingContent")
/* renamed from: X.09nL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2519609nL implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("lead_chorus_switch")
    public int b;

    @SerializedName("assign_user_ids")
    public List<Long> c;

    @SerializedName("assign_open_user_ids")
    public List<String> d;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2519609nL() {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = LeadChorusSetting.Close.getValue();
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("assign_open_user_ids", 5000, new C1607280rop(C260390A2g.LIZJ), null), new C21247917yk("lead_chorus_switch", 1, C260330A2a.LIZJ, null), new C21247917yk("assign_user_ids", 2, new C1607280rop(C0A2Z.LIZJ), null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2519609nL.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ChorusLeaderSettingContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(C2519609nL.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2519609nL(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = LeadChorusSetting.Close.getValue();
        this.c = new ArrayList();
        this.d = new ArrayList();
        reflectiveFlexDataNode.initWith(reader, e);
    }
}
