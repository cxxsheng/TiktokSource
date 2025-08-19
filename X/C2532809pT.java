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

@ProtoMessage("webcast.api.room.SetDecorationV2ResponseData")
/* renamed from: X.09pT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2532809pT implements InterfaceC2508409lX {
    public static final C21247717yi d;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("is_success")
    public boolean b;

    @SerializedName("content_is_equal")
    public boolean c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2532809pT(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2532809pT() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("content_is_equal", 2, c260360A2d, null), new C21247917yk("is_success", 1, c260360A2d, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2532809pT.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.SetDecorationV2ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(C2532809pT.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
