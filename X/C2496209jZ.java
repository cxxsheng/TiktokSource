package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.LinkerEnlargeUpdateContent")
/* renamed from: X.09jZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2496209jZ implements InterfaceC2508409lX {
    public static final C21247717yi g;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("enlarge_user_ids")
    public List<Long> b;

    @SerializedName("from_user_id")
    public Long c;

    @SerializedName("from_openid")
    public String d;

    @SerializedName("ui_image")
    public IImageModel e;

    @SerializedName("target_enlarge_guest_type")
    public Integer f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2496209jZ(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
        if (this.b == null) {
            this.b = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2496209jZ() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("target_enlarge_guest_type", 3, C260330A2a.LIZJ, null), new C21247917yk("from_openid", 5001, C260390A2g.LIZJ, null), new C21247917yk("enlarge_user_ids", 1, new C1607280rop(c0a2z), null), new C21247917yk("ui_image", 5, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(401)), new C21247917yk("from_user_id", 4, c0a2z, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2496209jZ.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerEnlargeUpdateContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(C2496209jZ.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
