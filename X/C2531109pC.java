package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09pC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2531109pC implements InterfaceC2508409lX {

    /* renamed from: m, reason: collision with root package name */
    public static final C21247717yi f1327m;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("play_id")
    public long b;

    @SerializedName("status")
    public int c;

    @SerializedName("theme_id")
    public long d;

    @SerializedName("bg_id")
    public long e;

    @SerializedName("bg_url")
    public IImageModel f;

    @SerializedName("theme_role")
    public C2531509pG g;

    @SerializedName("show_role_nick_name")
    public boolean h;

    @SerializedName("acting_user_infos")
    public List<C2496009jX> i;

    @SerializedName("gift_content")
    public C2521709ng j;

    @SerializedName("cross_room_info")
    public C2531209pD k;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String l;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2531109pC() {
        this.a = new ReflectiveFlexDataNode(this);
        this.l = "";
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("play_id", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("status", 2, C260330A2a.LIZJ, null);
        C21247917yk c21247917yk3 = new C21247917yk("theme_id", 3, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("bg_id", 4, c0a2z, null);
        C21247917yk c21247917yk5 = new C21247917yk("bg_url", 5, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(311));
        C21247917yk c21247917yk6 = new C21247917yk("theme_role", 6, new C21247617yh("webcast.data.InteractActingThemeRole"), new AObjectS15S0000000_5(314));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, new C21247917yk("show_role_nick_name", 7, C260360A2d.LIZJ, null), new C21247917yk("acting_user_infos", 8, new C1607280rop(new C21247617yh("webcast.im.ActUserInfo")), new AObjectS15S0000000_5(317)), c21247917yk, c21247917yk5, c21247917yk6, new C21247917yk("cross_room_info", 20, new C21247617yh("webcast.im.CrossRoomInteractActingInfo"), new AObjectS15S0000000_5(243)), new C21247917yk(MiPushMessage.KEY_EXTRA, 100, C260390A2g.LIZJ, null), c21247917yk3, new C21247917yk("gift_content", 9, new C21247617yh("webcast.data.InteractActingGiftContent"), new AObjectS15S0000000_5(239)), c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2531109pC.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.InteractActingMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        f1327m = new C21247717yi(C2531109pC.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2531109pC(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.l = "";
        reflectiveFlexDataNode.initWith(reader, f1327m);
        if (this.i == null) {
            this.i = new ArrayList();
        }
    }
}
