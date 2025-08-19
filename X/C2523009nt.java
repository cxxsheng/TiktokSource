package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gameplay.api.TeamPlayGame")
/* renamed from: X.09nt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2523009nt implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName("game_id")
    public String a;

    @SerializedName("game_name")
    public String b;

    @SerializedName(Constants.PACKAGE_NAME)
    public String c;

    @SerializedName("package_name_list")
    public List<String> d;
    public final transient ReflectiveFlexDataNode e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2523009nt(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
        if (this.d == null) {
            this.d = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public C2523009nt() {
        this.e = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("game_name", 2, c260390A2g, null), new C21247917yk(Constants.PACKAGE_NAME, 3, c260390A2g, null), new C21247917yk("package_name_list", 6, new C1607280rop(c260390A2g), null), new C21247917yk("game_id", 1, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2523009nt.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gameplay.api.TeamPlayGame");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(C2523009nt.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
