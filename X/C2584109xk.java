package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09xk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2584109xk implements InterfaceC2508409lX {
    public static final C21247717yi h;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("is_together_live")
    public long b;

    @SerializedName(Scene.SCENE_SERVICE)
    public long c;

    @SerializedName("is_show")
    public Boolean d;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String e;

    @SerializedName("schema_url")
    public String f;

    @SerializedName("user_list")
    public List<IBaseUser> g;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final long getLiveTogetherStatus() {
        return this.b;
    }

    public C2584109xk() {
        this.a = new ReflectiveFlexDataNode(this);
        this.d = Boolean.FALSE;
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("is_together_live", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk(Scene.SCENE_SERVICE, 5, c0a2z, null);
        C21247917yk c21247917yk3 = new C21247917yk("is_show", 6, C260360A2d.LIZJ, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, new C21247917yk("schema_url", 4, c260390A2g, null), new C21247917yk("user_list", 2, new C1607280rop(new C21247617yh("webcast.data.User")), new AObjectS15S0000000_5(370)), new C21247917yk(MiPushMessage.KEY_TITLE, 3, c260390A2g, null), c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2584109xk.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AnchorTogetherLive");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(C2584109xk.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2584109xk(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.d = Boolean.FALSE;
        reflectiveFlexDataNode.initWith(reader, h);
        if (this.g == null) {
            this.g = new ArrayList();
        }
    }
}
