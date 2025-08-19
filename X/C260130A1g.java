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

@ProtoMessage("webcast.api.privilege.ScreenChatSetting")
/* renamed from: X.0A1g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C260130A1g implements InterfaceC2508409lX {
    public static final C21247717yi f;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("allow")
    public Boolean b;

    @SerializedName("follow_type")
    public Integer c;

    @SerializedName("fansclub_type")
    public Integer d;

    @SerializedName("active_type")
    public Integer e;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C260130A1g() {
        this.a = new ReflectiveFlexDataNode(this);
        this.d = 1;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("allow", 1, C260360A2d.LIZJ, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("follow_type", 2, c0a2z, null);
        C21247917yk c21247917yk3 = new C21247917yk("fansclub_type", 3, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("active_type", 4, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C260130A1g.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.privilege.ScreenChatSetting");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(C260130A1g.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C260130A1g(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.d = 1;
        reflectiveFlexDataNode.initWith(reader, f);
    }
}
