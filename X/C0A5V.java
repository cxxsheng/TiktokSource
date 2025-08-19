package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A5V, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A5V implements InterfaceC2508409lX {
    public static final C21247717yi f;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("room_id")
    public Long b;

    @SerializedName("join_chorus")
    public Boolean c;

    @SerializedName("toast")
    public String d;

    @SerializedName("slide_rooms")
    public List<Long> e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0A5V(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
        if (this.e == null) {
            this.e = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C0A5V() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("room_id", 1, c0a2z, null), new C21247917yk("join_chorus", 2, C260360A2d.LIZJ, null), new C21247917yk("toast", 3, C260390A2g.LIZJ, null), new C21247917yk("slide_rooms", 4, new C1607280rop(c0a2z), null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C0A5V.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv.JumpRealTimeChorusRoomResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(C0A5V.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
