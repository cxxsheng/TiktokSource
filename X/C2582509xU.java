package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09xU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2582509xU implements InterfaceC2508409lX {
    public static final C21247717yi g;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("target_msg_id")
    public long b;

    @SerializedName("like_count")
    public long c;

    @SerializedName("is_like")
    public boolean d;

    @SerializedName("is_dislike")
    public boolean e;

    @SerializedName("version")
    public long f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2582509xU(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2582509xU() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("target_msg_id", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("like_count", 2, c0a2z, null);
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("is_dislike", 4, c260360A2d, null), c21247917yk2, new C21247917yk("is_like", 3, c260360A2d, null), c21247917yk, new C21247917yk("version", 5, c0a2z, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2582509xU.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ChatOptionPanelStatus");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(C2582509xU.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
