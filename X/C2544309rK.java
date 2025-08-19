package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.DataChannelTrackInfo")
/* renamed from: X.09rK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2544309rK implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName("click_id_nature")
    public String a;

    @SerializedName("gamecp_extra")
    public String b;

    @SerializedName("gamecp_pass_through")
    public String c;

    @SerializedName("game_name")
    public String d;

    @SerializedName(Constants.PACKAGE_NAME)
    public String e;
    public final transient ReflectiveFlexDataNode f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2544309rK(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public C2544309rK() {
        this.f = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("gamecp_pass_through", 3, c260390A2g, null), new C21247917yk("game_name", 4, c260390A2g, null), new C21247917yk("click_id_nature", 1, c260390A2g, null), new C21247917yk("gamecp_extra", 2, c260390A2g, null), new C21247917yk(Constants.PACKAGE_NAME, 5, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2544309rK.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.DataChannelTrackInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(C2544309rK.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
