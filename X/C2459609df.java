package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09df, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2459609df implements InterfaceC2508409lX {
    public static final C21247717yi h;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("with_task")
    public boolean b;

    @SerializedName("type")
    public long c;

    @SerializedName("duration")
    public long d;

    @SerializedName("desc")
    public String e;

    @SerializedName("send_gift_user_num")
    public long f;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String g;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2459609df() {
        this.a = new ReflectiveFlexDataNode(this);
        this.g = "";
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("with_task", 1, C260360A2d.LIZJ, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("type", 2, c0a2z, null);
        C21247917yk c21247917yk3 = new C21247917yk("duration", 3, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("desc", 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("send_gift_user_num", 5, c0a2z, null);
        C21247917yk c21247917yk6 = new C21247917yk(MiPushMessage.KEY_EXTRA, 100, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk6, c21247917yk, c21247917yk5, c21247917yk2, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2459609df.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ChestCardEffectTask");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(C2459609df.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2459609df(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.g = "";
        reflectiveFlexDataNode.initWith(reader, h);
    }
}
