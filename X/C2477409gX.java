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

@ProtoMessage("webcast.gamecp.api.GamePlayInfo")
/* renamed from: X.09gX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2477409gX implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("type")
    public Long a;

    @SerializedName("platform_receive_condition")
    public Long b;

    @SerializedName("platform_receive_param")
    public String c;
    public final transient ReflectiveFlexDataNode d;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public C2477409gX() {
        this.a = 0L;
        this.b = 0L;
        this.d = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("platform_receive_param", 3, C260390A2g.LIZJ, null), new C21247917yk("platform_receive_condition", 2, c0a2z, null), new C21247917yk("type", 1, c0a2z, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2477409gX.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.GamePlayInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(C2477409gX.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2477409gX(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = 0L;
        this.b = 0L;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }
}
