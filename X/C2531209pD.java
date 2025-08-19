package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09pD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2531209pD implements InterfaceC2508409lX {
    public static final C21247717yi k;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("room_id")
    public long b;

    @SerializedName("play_id")
    public long c;

    @SerializedName("status")
    public int d;

    @SerializedName("theme_id")
    public long e;

    @SerializedName("bg_id")
    public long f;

    @SerializedName("bg_url")
    public IImageModel g;

    @SerializedName("theme_role")
    public C2531509pG h;

    @SerializedName("show_role_nick_name")
    public boolean i;

    @SerializedName("acting_user_infos")
    public List<C2496009jX> j;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2531209pD(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, k);
        if (this.j == null) {
            this.j = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2531209pD() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("room_id", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("play_id", 2, c0a2z, null);
        C21247917yk c21247917yk3 = new C21247917yk("status", 3, C260330A2a.LIZJ, null);
        C21247917yk c21247917yk4 = new C21247917yk("theme_id", 4, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, new C21247917yk("bg_id", 5, c0a2z, null), new C21247917yk("show_role_nick_name", 8, C260360A2d.LIZJ, null), new C21247917yk("acting_user_infos", 9, new C1607280rop(new C21247617yh("webcast.im.ActUserInfo")), new AObjectS15S0000000_5(241)), c21247917yk2, new C21247917yk("bg_url", 6, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(316)), new C21247917yk("theme_role", 7, new C21247617yh("webcast.data.InteractActingThemeRole"), new AObjectS15S0000000_5(237)), c21247917yk4, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2531209pD.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.CrossRoomInteractActingInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        k = new C21247717yi(C2531209pD.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
