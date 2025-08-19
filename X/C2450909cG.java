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

@ProtoMessage("webcast.open.api.GetRoomLikeCountResponse.Data")
/* renamed from: X.09cG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2450909cG implements InterfaceC2508409lX {
    public static final C21247717yi c;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("room_like_count")
    public Long b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2450909cG(ProtoReader reader) {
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

    public C2450909cG() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("room_like_count", 1, C0A2Z.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2450909cG.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.open.api.GetRoomLikeCountResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        c = new C21247717yi(C2450909cG.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
